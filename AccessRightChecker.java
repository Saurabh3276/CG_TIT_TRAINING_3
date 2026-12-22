public class AccessRightChecker {

    static void checkAccessRights(){
        int permissionCode = 5;
        int VIEW = 1;
        int EDIT = 2;
        int DELETE = 4;

        System.out.println("View: "+((permissionCode & VIEW) != 0 ? "Yes":"No"));
        System.out.println("Edit: "+((permissionCode & EDIT) != 0 ? "Yes":"No"));
        System.out.println("Delete: "+((permissionCode & DELETE) != 0 ? "Yes":"No"));
    }
    public static void main(String[] args) {
        checkAccessRights();
    }
}
