public class ShortWordFilter implements Filter {
    @Override
    public boolean accept(Object x) {
        if (!(x instanceof String))
            return false;
        String s = (String) x;
        return s.length() < 5; // "short" = length < 5 per the lab
    }
}
