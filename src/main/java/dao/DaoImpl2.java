package dao;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Primary;

//dao/DaoImpl2.java
@Primary
@Component("dao2")
public class DaoImpl2 implements IDao {
@Override public double getValue(){ return 150.0; }
}