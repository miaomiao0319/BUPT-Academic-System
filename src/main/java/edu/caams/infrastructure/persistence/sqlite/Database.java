package edu.caams.infrastructure.persistence.sqlite;
import java.sql.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.io.*;
public final class Database {
    private final String url;
    public Database(Path path) { url="jdbc:sqlite:"+path.toAbsolutePath(); }
    public Connection open() throws SQLException {
        Connection c=DriverManager.getConnection(url);
        try(Statement s=c.createStatement()) { s.execute("PRAGMA foreign_keys=ON"); s.execute("PRAGMA busy_timeout=5000"); }
        catch(SQLException e) { c.close(); throw e; }
        return c;
    }
    public void initialize() throws SQLException, IOException {
        try(InputStream in=Database.class.getResourceAsStream("/db/schema.sql")) {
            if(in==null) throw new IOException("Missing schema.sql");
            String sql=new String(in.readAllBytes(),StandardCharsets.UTF_8);
            try(Connection c=open(); Statement s=c.createStatement()) {
                c.setAutoCommit(false);
                try { for(String statement:sql.split(";")) if(!statement.isBlank()) s.execute(statement); c.commit(); }
                catch(SQLException e) { c.rollback(); throw e; }
            }
        }
    }
}
