public class passwordEntry {
    private String website;
    private String username;
    private String password;

    public passwordEntry(String site, String username, String password) {
        this.website = site;
        this.username = username;
        this.password = password;
    }

    public String getWebsite() {
        return website;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    @Override
    public String toString() {
        return website + "," + username + "," + password;
    }

    public static passwordEntry fromString(String line) {
        String[] parts = line.split(",");
        return new passwordEntry(parts[0], parts[1], parts[2]);
    }
}
