/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package org.uv.tcswpractica03;

import java.sql.Connection;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;


public class DAOEmpleado implements IDAOGeneral<Empleado, Long> {

    @Override
    public boolean guardar(Empleado pojo) {
        
        
        Session sc = HibernateUtils.getSession();
        Transaction ts = sc.beginTransaction();
        sc.save(pojo);
        
        ts.commit();
        sc.close();
        
        
        return true;
    }
    
    //hacer el delete
    // modificar (hacer primero un get y despues un load (buscar la diff) session get y session load) despues save,
    //find load o get, referenciado? 
    // revisar ambiente y crud completo con hibernate

 
    @Override
    public Empleado eliminar(Long id) {
        Session sc = HibernateUtils.getSession();
        Transaction ts = sc.beginTransaction();
        Empleado empleado = findById(id);
        if (empleado != null) {
            sc.delete(empleado);
            ts.commit();
        } else {
            ts.rollback();
        }
        sc.close();
        return empleado;
    }

    
    @Override
    public Empleado modificar(Empleado pojo, Long id) {
        Session sc = HibernateUtils.getSession();
        Transaction ts = sc.beginTransaction();
        Empleado empleado = findById(id);
        if (empleado != null) {
            empleado.setNombre(pojo.getNombre());
            empleado.setDireccion(pojo.getDireccion());
            empleado.setTelefono(pojo.getTelefono());
            sc.update(empleado);
            ts.commit();
        } else {
            ts.rollback();
        }
        sc.close();
        return empleado;
    }

    @Override
    public Empleado findById(Long id) {
        Session sc = HibernateUtils.getSession();
        Empleado empleado = (Empleado) sc.get(Empleado.class, id);
        sc.close();
        return empleado;
    }

    public List<Empleado> findAll() {
        Session sc = HibernateUtils.getSession();
        @SuppressWarnings("unchecked")
        List<Empleado> lista = sc.createQuery("FROM Empleado").list();
        sc.close();
        return lista;
    }


}
