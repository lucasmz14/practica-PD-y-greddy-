package combinatoria;

public class Par {
    int m;
    int n;

    public Par(int n, int m){
        this.n = n;
        this.m = m;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Par)) return false;
        Par other = (Par) o;
        return n == other.n && m == other.m;
    }

    @Override
    public int hashCode() {
        return 31 * n + m;
    }
}
