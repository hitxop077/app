package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class ROakya {

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        byte eszJ2B0a(int i10);

        int size();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements AAnYcst {
        public final /* synthetic */ GU39Hcg eszJ2B0a;

        public MY3jR(GU39Hcg gU39Hcg) {
            this.eszJ2B0a = gU39Hcg;
        }

        @Override // androidx.datastore.preferences.protobuf.ROakya.AAnYcst
        public byte eszJ2B0a(int i10) {
            return this.eszJ2B0a.byteAt(i10);
        }

        @Override // androidx.datastore.preferences.protobuf.ROakya.AAnYcst
        public int size() {
            return this.eszJ2B0a.size();
        }
    }

    public static String aXYSYCVY(AAnYcst aAnYcst) {
        StringBuilder sb2 = new StringBuilder(aAnYcst.size());
        for (int i10 = 0; i10 < aAnYcst.size(); i10++) {
            byte bEszJ2B0a = aAnYcst.eszJ2B0a(i10);
            if (bEszJ2B0a == 34) {
                sb2.append("\\\"");
            } else if (bEszJ2B0a == 39) {
                sb2.append("\\'");
            } else if (bEszJ2B0a != 92) {
                switch (bEszJ2B0a) {
                    case 7:
                        sb2.append("\\a");
                        break;
                    case 8:
                        sb2.append("\\b");
                        break;
                    case 9:
                        sb2.append("\\t");
                        break;
                    case 10:
                        sb2.append("\\n");
                        break;
                    case 11:
                        sb2.append("\\v");
                        break;
                    case 12:
                        sb2.append("\\f");
                        break;
                    case 13:
                        sb2.append("\\r");
                        break;
                    default:
                        if (bEszJ2B0a < 32 || bEszJ2B0a > 126) {
                            sb2.append('\\');
                            sb2.append((char) (((bEszJ2B0a >>> 6) & 3) + 48));
                            sb2.append((char) (((bEszJ2B0a >>> 3) & 7) + 48));
                            sb2.append((char) ((bEszJ2B0a & 7) + 48));
                        } else {
                            sb2.append((char) bEszJ2B0a);
                        }
                        break;
                }
            } else {
                sb2.append("\\\\");
            }
        }
        return sb2.toString();
    }

    public static String eLbhX59K(String str) {
        return eszJ2B0a(GU39Hcg.copyFromUtf8(str));
    }

    public static String eszJ2B0a(GU39Hcg gU39Hcg) {
        return aXYSYCVY(new MY3jR(gU39Hcg));
    }
}
