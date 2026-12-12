package com.hospital.controller;
import jakarta.servlet.*; import jakarta.servlet.http.*;
import java.io.*; import java.sql.*; import java.util.*;
import com.hospital.dao.BaseDao;
public abstract class CrudServlet extends HttpServlet {
 private final BaseDao dao; private final String table,key; private final String[] fields;
 protected CrudServlet(BaseDao dao,String table,String key,String... fields){this.dao=dao;this.table=table;this.key=key;this.fields=fields;}
 protected void doGet(HttpServletRequest q,HttpServletResponse p) throws ServletException,IOException {
  try { q.setAttribute("table",table); q.setAttribute("key",key); q.setAttribute("fields",fields); q.setAttribute("rows",dao.findAll());
   if(q.getParameter("id")!=null) q.setAttribute("edit",dao.findById(Integer.valueOf(q.getParameter("id"))));
   q.getRequestDispatcher("/WEB-INF/views/crud.jsp").forward(q,p);
  } catch(IllegalArgumentException e){p.sendError(400);} catch(SQLException e){throw new ServletException(e);}
 }
 protected void doPost(HttpServletRequest q,HttpServletResponse p) throws ServletException,IOException {
  if(!Objects.equals(q.getSession().getAttribute("csrf"),q.getParameter("csrf"))){p.sendError(403);return;}
  try { String action=q.getParameter("action");
   if("delete".equals(action)){dao.delete(Integer.valueOf(q.getParameter("id")));}
   else if("add".equals(action)||"update".equals(action)){
    Map<String,Object> values=new LinkedHashMap<>();
    for(String spec:fields){String[] f=spec.split(":");String v=q.getParameter(f[0]); Object value=null;
     if(v!=null&&!v.isBlank()) value=switch(f[1]){case "i"->Integer.valueOf(v);case "n"->new java.math.BigDecimal(v);case "d"->java.sql.Date.valueOf(v);case "h"->java.sql.Time.valueOf(v.length()==5?v+":00":v);default->v;}; values.put(f[0],value);}
    if("add".equals(action))dao.insert(values);else dao.update(Integer.valueOf(q.getParameter("id")),values);
   }else{p.sendError(400);return;} p.sendRedirect(q.getContextPath()+"/"+table);
  }catch(IllegalArgumentException e){p.sendError(400,"Invalid input");}catch(SQLException e){p.sendError(409,"Database rejected operation; check required values and related records.");}
 }
}
