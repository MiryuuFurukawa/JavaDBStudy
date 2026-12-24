
public class AuthorDTO {
    // authorテーブルの列に対応したフィールドを作成
    private String authorId;
    private String name;
    private String nameKana;
    
    public AuthorDTO() {}
    
    public AuthorDTO(String authorId, String name, String nameKana) {
        this.authorId = authorId;
        this.name = name;
        this.nameKana = nameKana;
    }
    
    public String getAuthorId() {
        return authorId;
    }

    public String getName() {
        return name;
    }


    public String getNameKana() {
        return nameKana;
    }
}
