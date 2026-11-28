package qszy7qz;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst extends W7Cnq5 {
    public final Integer eszJ2B0a;

    public AAnYcst(Integer num) {
        this.eszJ2B0a = num;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof W7Cnq5)) {
            return false;
        }
        Integer num = this.eszJ2B0a;
        Integer numEszJ2B0a = ((W7Cnq5) obj).eszJ2B0a();
        if (num == null) {
            return numEszJ2B0a == null;
        }
        return num.equals(numEszJ2B0a);
    }

    @Override // qszy7qz.W7Cnq5
    public Integer eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        Integer num = this.eszJ2B0a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public String toString() {
        return "ProductData{productId=" + this.eszJ2B0a + "}";
    }
}
