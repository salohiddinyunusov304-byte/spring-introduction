package org.example;

public class BaseDao {
    private String url;
    private String db;
    private String user;
    private String password;
    private String driver;

    public BaseDao(String url, String db, String user, String password, String driver) {
        this.url = url;
        this.db = db;
        this.user = user;
        this.password = password;
        this.driver = driver;
    }

    @Override
    public String toString() {
        return "BaseDao{" +
                "url='" + url + '\'' +
                ", db='" + db + '\'' +
                ", user='" + user + '\'' +
                ", password='" + password + '\'' +
                ", driver='" + driver + '\'' +
                '}';
    }
}
