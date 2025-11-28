package projectmanagement;

public class Task {
    private String title;
    private String type;
    private String content;
    
    public Task(String title, String type, String content) {
        this.title = title;
        this.type = type;
        this.content = content;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getTitle() {
        return title;
    }

    public String getType() {
        return type;
    }

    public String getContent() {
        return content;
    }
    
}



//CREATE TABLE tasks (
//    id INT AUTO_INCREMENT PRIMARY KEY,
//    title VARCHAR(255) NOT NULL,
//    type VARCHAR(100) NOT NULL,
//    content TEXT
//);
