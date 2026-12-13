package Exceptionex;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;

class Parent {
    void show() throws Exception {}
}

class Child extends Parent{
    @Override
    void show() throws SQLException {}
}
