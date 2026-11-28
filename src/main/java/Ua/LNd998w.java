package Ua;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class LNd998w implements Ra.RFQ3AA8, Ra.LNd998w {
    public List njNibPNp;
    public volatile boolean vo5p9AUA;

    @Override // Ra.LNd998w
    public boolean aXYSYCVY(Ra.RFQ3AA8 rfq3aa8) {
        if (!eLbhX59K(rfq3aa8)) {
            return false;
        }
        rfq3aa8.dispose();
        return true;
    }

    @Override // Ra.RFQ3AA8
    public void dispose() {
        if (this.vo5p9AUA) {
            return;
        }
        synchronized (this) {
            try {
                if (this.vo5p9AUA) {
                    return;
                }
                this.vo5p9AUA = true;
                List list = this.njNibPNp;
                this.njNibPNp = null;
                ivfTYNl(list);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // Ra.LNd998w
    public boolean eLbhX59K(Ra.RFQ3AA8 rfq3aa8) {
        Objects.requireNonNull(rfq3aa8, "Disposable item is null");
        if (this.vo5p9AUA) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.vo5p9AUA) {
                    return false;
                }
                List list = this.njNibPNp;
                if (list != null && list.remove(rfq3aa8)) {
                    return true;
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // Ra.RFQ3AA8
    public boolean isDisposed() {
        return this.vo5p9AUA;
    }

    public void ivfTYNl(List list) {
        if (list == null) {
            return;
        }
        Iterator it2 = list.iterator();
        ArrayList arrayList = null;
        while (it2.hasNext()) {
            try {
                ((Ra.RFQ3AA8) it2.next()).dispose();
            } catch (Throwable th2) {
                Sa.AAnYcst.aXYSYCVY(th2);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(th2);
            }
        }
        if (arrayList != null) {
            if (arrayList.size() != 1) {
                throw new Sa.MY3jR(arrayList);
            }
            throw p269io.reactivex.rxjava3.internal.util.N1vNRFSd.osx7Pl0E((Throwable) arrayList.get(0));
        }
    }

    @Override // Ra.LNd998w
    public boolean zDWsfFRp(Ra.RFQ3AA8 rfq3aa8) {
        Objects.requireNonNull(rfq3aa8, "d is null");
        if (!this.vo5p9AUA) {
            synchronized (this) {
                try {
                    if (!this.vo5p9AUA) {
                        List linkedList = this.njNibPNp;
                        if (linkedList == null) {
                            linkedList = new LinkedList();
                            this.njNibPNp = linkedList;
                        }
                        linkedList.add(rfq3aa8);
                        return true;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        rfq3aa8.dispose();
        return false;
    }
}
