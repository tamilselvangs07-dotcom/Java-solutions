public class Locker {
    public static final int ENTER = 1;
    public static final int LOCK = 2;
    public static final int GUEST = 4;
    public static final int FREEZE = 8;

    public static int grant(int current, int flag) {
        return current | flag;
    }

    public static int revoke(int current, int flag) {
        return current & ~flag;
    }

    public static boolean has(int current, int flag) {
        return (current & flag) == flag;
    }

    public static int toggle(int current, int flag) {
        return current ^ flag;
    }

    public static String describe(int current) {
        StringBuilder sb = new StringBuilder();
        if (has(current, ENTER)) sb.append(sb.length() > 0 ? "|ENTER" : "ENTER");
        if (has(current, LOCK)) sb.append(sb.length() > 0 ? "|LOCK" : "LOCK");
        if (has(current, GUEST)) sb.append(sb.length() > 0 ? "|GUEST" : "GUEST");
        if (has(current, FREEZE)) sb.append(sb.length() > 0 ? "|FREEZE" : "FREEZE");
        return sb.toString();
    }

    public static void main(String[] args) {
        int perms = 0;
        System.out.println("Start: " + describe(perms));

        perms = grant(perms, ENTER);
        System.out.println("Grant ENTER: " + describe(perms));

        perms = grant(perms, GUEST);
        System.out.println("Grant GUEST: " + describe(perms));

        perms = toggle(perms, LOCK);
        System.out.println("Toggle LOCK: " + describe(perms));

        perms = revoke(perms, ENTER);
        System.out.println("Revoke ENTER: " + describe(perms));
    }
}
