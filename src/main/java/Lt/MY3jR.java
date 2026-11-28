package Lt;

import It.GU39Hcg;
import Rt.LNd998w;
import Rt.N1vNRFSd;
import java.util.Enumeration;
import java.util.Hashtable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class MY3jR implements GU39Hcg {
    public Hashtable eszJ2B0a;

    @Override // It.GU39Hcg
    public void aXYSYCVY(String str, LNd998w lNd998w) throws N1vNRFSd {
        ivfTYNl();
        this.eszJ2B0a.put(str, lNd998w);
    }

    @Override // It.GU39Hcg
    public void clear() throws N1vNRFSd {
        ivfTYNl();
        this.eszJ2B0a.clear();
    }

    @Override // It.GU39Hcg
    public void close() {
        Hashtable hashtable = this.eszJ2B0a;
        if (hashtable != null) {
            hashtable.clear();
        }
    }

    @Override // It.GU39Hcg
    public Enumeration eLbhX59K() throws N1vNRFSd {
        ivfTYNl();
        return this.eszJ2B0a.keys();
    }

    @Override // It.GU39Hcg
    public void eszJ2B0a(String str) {
        this.eszJ2B0a = new Hashtable();
    }

    @Override // It.GU39Hcg
    public LNd998w get(String str) throws N1vNRFSd {
        ivfTYNl();
        return (LNd998w) this.eszJ2B0a.get(str);
    }

    public final void ivfTYNl() throws N1vNRFSd {
        if (this.eszJ2B0a == null) {
            throw new N1vNRFSd();
        }
    }

    @Override // It.GU39Hcg
    public void remove(String str) throws N1vNRFSd {
        ivfTYNl();
        this.eszJ2B0a.remove(str);
    }

    @Override // It.GU39Hcg
    public boolean zDWsfFRp(String str) throws N1vNRFSd {
        ivfTYNl();
        return this.eszJ2B0a.containsKey(str);
    }
}
