package androidx.mediarouter.media;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.v4.media.session.MediaSessionCompat;
import android.text.TextUtils;
import android.util.Log;
import android.view.Display;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import jjxrs.CPitRVD;
import jjxrs.UhFXwfhx;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class W7Cnq5 {
    public static final boolean eLbhX59K = Log.isLoggable("MediaRouter", 3);
    public static N1vNRFSd zDWsfFRp;
    public final ArrayList aXYSYCVY = new ArrayList();
    public final Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg {
        public final List aXYSYCVY = new ArrayList();
        public final androidx.mediarouter.media.LNd998w.C0626LNd998w eLbhX59K;
        public final androidx.mediarouter.media.LNd998w eszJ2B0a;
        public androidx.mediarouter.media.N1vNRFSd zDWsfFRp;

        public GU39Hcg(androidx.mediarouter.media.LNd998w lNd998w) {
            this.eszJ2B0a = lNd998w;
            this.eLbhX59K = lNd998w.rJCQt16();
        }

        public int aXYSYCVY(String str) {
            int size = this.aXYSYCVY.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (((HicDZW) this.aXYSYCVY.get(i10)).aXYSYCVY.equals(str)) {
                    return i10;
                }
            }
            return -1;
        }

        public boolean dUI84() {
            androidx.mediarouter.media.N1vNRFSd n1vNRFSd = this.zDWsfFRp;
            return n1vNRFSd != null && n1vNRFSd.ivfTYNl();
        }

        public ComponentName eLbhX59K() {
            return this.eLbhX59K.eszJ2B0a();
        }

        public HicDZW eszJ2B0a(String str) {
            int size = this.aXYSYCVY.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (((HicDZW) this.aXYSYCVY.get(i10)).aXYSYCVY.equals(str)) {
                    return (HicDZW) this.aXYSYCVY.get(i10);
                }
            }
            return null;
        }

        public androidx.mediarouter.media.LNd998w ivfTYNl() {
            W7Cnq5.zDWsfFRp();
            return this.eszJ2B0a;
        }

        public boolean oZ7qYn(androidx.mediarouter.media.N1vNRFSd n1vNRFSd) {
            if (this.zDWsfFRp == n1vNRFSd) {
                return false;
            }
            this.zDWsfFRp = n1vNRFSd;
            return true;
        }

        public List osx7Pl0E() {
            W7Cnq5.zDWsfFRp();
            return Collections.unmodifiableList(this.aXYSYCVY);
        }

        public String toString() {
            return "MediaRouter.RouteProviderInfo{ packageName=" + zDWsfFRp() + " }";
        }

        public String zDWsfFRp() {
            return this.eLbhX59K.aXYSYCVY();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class HicDZW {
        public final String aXYSYCVY;
        public boolean dUI84;
        public final String eLbhX59K;
        public final GU39Hcg eszJ2B0a;
        public String ivfTYNl;
        public int mTWLV;
        public androidx.mediarouter.media.RFQ3AA8 n84TFkA9;
        public int oZ7qYn;
        public Uri osx7Pl0E;
        public IntentSender oyaOvpOs;
        public int q1ORKN;
        public int qLLw0g;
        public Display rJCQt16;
        public boolean rjljd6i;
        public Bundle rtsRj;
        public Map sMxPLer;
        public int uTIfLNK0;
        public int uYRSwDm;
        public int yxejkub;
        public String zDWsfFRp;
        public final ArrayList zPJpxWz = new ArrayList();
        public int jAM6dcNA = -1;
        public List bsO5Vo = new ArrayList();

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public final androidx.mediarouter.media.LNd998w.AAnYcst.RFQ3AA8 eszJ2B0a;

            public MY3jR(androidx.mediarouter.media.LNd998w.AAnYcst.RFQ3AA8 rfq3aa8) {
                this.eszJ2B0a = rfq3aa8;
            }

            public boolean aXYSYCVY() {
                androidx.mediarouter.media.LNd998w.AAnYcst.RFQ3AA8 rfq3aa8 = this.eszJ2B0a;
                return rfq3aa8 != null && rfq3aa8.zDWsfFRp();
            }

            public boolean eLbhX59K() {
                androidx.mediarouter.media.LNd998w.AAnYcst.RFQ3AA8 rfq3aa8 = this.eszJ2B0a;
                return rfq3aa8 != null && rfq3aa8.ivfTYNl();
            }

            public int eszJ2B0a() {
                androidx.mediarouter.media.LNd998w.AAnYcst.RFQ3AA8 rfq3aa8 = this.eszJ2B0a;
                if (rfq3aa8 != null) {
                    return rfq3aa8.eLbhX59K();
                }
                return 1;
            }

            public boolean zDWsfFRp() {
                androidx.mediarouter.media.LNd998w.AAnYcst.RFQ3AA8 rfq3aa8 = this.eszJ2B0a;
                return rfq3aa8 == null || rfq3aa8.osx7Pl0E();
            }
        }

        public HicDZW(GU39Hcg gU39Hcg, String str, String str2) {
            this.eszJ2B0a = gU39Hcg;
            this.aXYSYCVY = str;
            this.eLbhX59K = str2;
        }

        public static boolean jdF33N(HicDZW hicDZW) {
            return TextUtils.equals(hicDZW.jAM6dcNA().rJCQt16().aXYSYCVY(), "android");
        }

        public HicDZW aXYSYCVY(androidx.mediarouter.media.LNd998w.AAnYcst.RFQ3AA8 rfq3aa8) {
            return rJCQt16().eszJ2B0a(rfq3aa8.aXYSYCVY().uTIfLNK0());
        }

        public boolean bsO5Vo() {
            W7Cnq5.zDWsfFRp();
            return W7Cnq5.zDWsfFRp.uTIfLNK0() == this;
        }

        public boolean c1pvtY() {
            return this.dUI84;
        }

        public void ceTXybVl() {
            W7Cnq5.zDWsfFRp();
            W7Cnq5.zDWsfFRp.fk0tr(this, 3);
        }

        public boolean d3penA(String str) {
            if (str == null) {
                throw new IllegalArgumentException("category must not be null");
            }
            W7Cnq5.zDWsfFRp();
            int size = this.zPJpxWz.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (((IntentFilter) this.zPJpxWz.get(i10)).hasCategory(str)) {
                    return true;
                }
            }
            return false;
        }

        public androidx.mediarouter.media.LNd998w.AAnYcst dUI84() {
            androidx.mediarouter.media.LNd998w.N1vNRFSd n1vNRFSd = W7Cnq5.zDWsfFRp.oyaOvpOs;
            if (n1vNRFSd instanceof androidx.mediarouter.media.LNd998w.AAnYcst) {
                return (androidx.mediarouter.media.LNd998w.AAnYcst) n1vNRFSd;
            }
            return null;
        }

        public boolean eImdmIyv() {
            return q1ORKN().size() >= 1;
        }

        public int eLbhX59K() {
            return this.oZ7qYn;
        }

        public final boolean eTQUrp(List list, List list2) {
            if (list == list2) {
                return true;
            }
            if (list != null && list2 != null) {
                ListIterator listIterator = list.listIterator();
                ListIterator listIterator2 = list2.listIterator();
                while (listIterator.hasNext() && listIterator2.hasNext()) {
                    if (!mK94T((IntentFilter) listIterator.next(), (IntentFilter) listIterator2.next())) {
                        return false;
                    }
                }
                if (!listIterator.hasNext() && !listIterator2.hasNext()) {
                    return true;
                }
            }
            return false;
        }

        public void egsKh(int i10) {
            W7Cnq5.zDWsfFRp();
            if (i10 != 0) {
                W7Cnq5.zDWsfFRp.gA0EO(this, i10);
            }
        }

        public boolean eszJ2B0a() {
            return this.rjljd6i;
        }

        public int f4bPf(androidx.mediarouter.media.RFQ3AA8 rfq3aa8) {
            int i10;
            this.n84TFkA9 = rfq3aa8;
            if (rfq3aa8 == null) {
                return 0;
            }
            if (wodoxfe.LNd998w.eszJ2B0a(this.zDWsfFRp, rfq3aa8.mTWLV())) {
                i10 = 0;
            } else {
                this.zDWsfFRp = rfq3aa8.mTWLV();
                i10 = 1;
            }
            if (!wodoxfe.LNd998w.eszJ2B0a(this.ivfTYNl, rfq3aa8.oZ7qYn())) {
                this.ivfTYNl = rfq3aa8.oZ7qYn();
                i10 = 1;
            }
            if (!wodoxfe.LNd998w.eszJ2B0a(this.osx7Pl0E, rfq3aa8.q1ORKN())) {
                this.osx7Pl0E = rfq3aa8.q1ORKN();
                i10 = 1;
            }
            if (this.dUI84 != rfq3aa8.c1pvtY()) {
                this.dUI84 = rfq3aa8.c1pvtY();
                i10 = 1;
            }
            if (this.oZ7qYn != rfq3aa8.osx7Pl0E()) {
                this.oZ7qYn = rfq3aa8.osx7Pl0E();
                i10 = 1;
            }
            if (!eTQUrp(this.zPJpxWz, rfq3aa8.dUI84())) {
                this.zPJpxWz.clear();
                this.zPJpxWz.addAll(rfq3aa8.dUI84());
                i10 = 1;
            }
            if (this.qLLw0g != rfq3aa8.jAM6dcNA()) {
                this.qLLw0g = rfq3aa8.jAM6dcNA();
                i10 = 1;
            }
            if (this.q1ORKN != rfq3aa8.rJCQt16()) {
                this.q1ORKN = rfq3aa8.rJCQt16();
                i10 = 1;
            }
            if (this.uTIfLNK0 != rfq3aa8.rjljd6i()) {
                this.uTIfLNK0 = rfq3aa8.rjljd6i();
                i10 = 1;
            }
            int i11 = 3;
            if (this.uYRSwDm != rfq3aa8.bsO5Vo()) {
                this.uYRSwDm = rfq3aa8.bsO5Vo();
                i10 = 3;
            }
            if (this.yxejkub != rfq3aa8.n84TFkA9()) {
                this.yxejkub = rfq3aa8.n84TFkA9();
                i10 = 3;
            }
            if (this.mTWLV != rfq3aa8.sMxPLer()) {
                this.mTWLV = rfq3aa8.sMxPLer();
            } else {
                i11 = i10;
            }
            if (this.jAM6dcNA != rfq3aa8.rtsRj()) {
                this.jAM6dcNA = rfq3aa8.rtsRj();
                this.rJCQt16 = null;
                i11 |= 5;
            }
            if (!wodoxfe.LNd998w.eszJ2B0a(this.rtsRj, rfq3aa8.zPJpxWz())) {
                this.rtsRj = rfq3aa8.zPJpxWz();
                i11 |= 1;
            }
            if (!wodoxfe.LNd998w.eszJ2B0a(this.oyaOvpOs, rfq3aa8.oyaOvpOs())) {
                this.oyaOvpOs = rfq3aa8.oyaOvpOs();
                i11 |= 1;
            }
            if (this.rjljd6i != rfq3aa8.aXYSYCVY()) {
                this.rjljd6i = rfq3aa8.aXYSYCVY();
                i11 |= 5;
            }
            List listQLLw0g = rfq3aa8.qLLw0g();
            ArrayList arrayList = new ArrayList();
            boolean z10 = listQLLw0g.size() != this.bsO5Vo.size();
            Iterator it2 = listQLLw0g.iterator();
            while (it2.hasNext()) {
                HicDZW hicDZWMTWLV = W7Cnq5.zDWsfFRp.mTWLV(W7Cnq5.zDWsfFRp.n84TFkA9(rJCQt16(), (String) it2.next()));
                if (hicDZWMTWLV != null) {
                    arrayList.add(hicDZWMTWLV);
                    if (!z10 && !this.bsO5Vo.contains(hicDZWMTWLV)) {
                        z10 = true;
                    }
                }
            }
            if (!z10) {
                return i11;
            }
            this.bsO5Vo = arrayList;
            return i11 | 1;
        }

        public int fk0tr(androidx.mediarouter.media.RFQ3AA8 rfq3aa8) {
            if (this.n84TFkA9 != rfq3aa8) {
                return f4bPf(rfq3aa8);
            }
            return 0;
        }

        public boolean gA0EO(androidx.mediarouter.media.XbU7b xbU7b) {
            if (xbU7b == null) {
                throw new IllegalArgumentException("selector must not be null");
            }
            W7Cnq5.zDWsfFRp();
            return xbU7b.oZ7qYn(this.zPJpxWz);
        }

        public String ivfTYNl() {
            return this.aXYSYCVY;
        }

        public androidx.mediarouter.media.LNd998w jAM6dcNA() {
            return this.eszJ2B0a.ivfTYNl();
        }

        public final boolean mK94T(IntentFilter intentFilter, IntentFilter intentFilter2) {
            int iCountActions;
            if (intentFilter == intentFilter2) {
                return true;
            }
            if (intentFilter == null || intentFilter2 == null || (iCountActions = intentFilter.countActions()) != intentFilter2.countActions()) {
                return false;
            }
            for (int i10 = 0; i10 < iCountActions; i10++) {
                if (!intentFilter.getAction(i10).equals(intentFilter2.getAction(i10))) {
                    return false;
                }
            }
            int iCountCategories = intentFilter.countCategories();
            if (iCountCategories != intentFilter2.countCategories()) {
                return false;
            }
            for (int i11 = 0; i11 < iCountCategories; i11++) {
                if (!intentFilter.getCategory(i11).equals(intentFilter2.getCategory(i11))) {
                    return false;
                }
            }
            return true;
        }

        public int mTWLV() {
            return this.jAM6dcNA;
        }

        public void myMyVU(Collection collection) {
            this.bsO5Vo.clear();
            if (this.sMxPLer == null) {
                this.sMxPLer = new androidx.collection.MY3jR();
            }
            this.sMxPLer.clear();
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                androidx.mediarouter.media.LNd998w.AAnYcst.RFQ3AA8 rfq3aa8 = (androidx.mediarouter.media.LNd998w.AAnYcst.RFQ3AA8) it2.next();
                HicDZW hicDZWAXYSYCVY = aXYSYCVY(rfq3aa8);
                if (hicDZWAXYSYCVY != null) {
                    this.sMxPLer.put(hicDZWAXYSYCVY.eLbhX59K, rfq3aa8);
                    if (rfq3aa8.eLbhX59K() == 2 || rfq3aa8.eLbhX59K() == 3) {
                        this.bsO5Vo.add(hicDZWAXYSYCVY);
                    }
                }
            }
            W7Cnq5.zDWsfFRp.qLLw0g.aXYSYCVY(259, this);
        }

        public int n84TFkA9() {
            return this.mTWLV;
        }

        public boolean nyeBEo() {
            return this.n84TFkA9 != null && this.dUI84;
        }

        public MY3jR oZ7qYn(HicDZW hicDZW) {
            Map map = this.sMxPLer;
            if (map == null || !map.containsKey(hicDZW.eLbhX59K)) {
                return null;
            }
            return new MY3jR((androidx.mediarouter.media.LNd998w.AAnYcst.RFQ3AA8) this.sMxPLer.get(hicDZW.eLbhX59K));
        }

        public int osx7Pl0E() {
            return this.uTIfLNK0;
        }

        public int oyaOvpOs() {
            return this.uYRSwDm;
        }

        public List q1ORKN() {
            return Collections.unmodifiableList(this.bsO5Vo);
        }

        public String qLLw0g() {
            return this.eLbhX59K;
        }

        public GU39Hcg rJCQt16() {
            return this.eszJ2B0a;
        }

        public Bundle rjljd6i() {
            return this.rtsRj;
        }

        public int rtsRj() {
            return this.yxejkub;
        }

        public boolean sMxPLer() {
            if (bsO5Vo() || this.uTIfLNK0 == 3) {
                return true;
            }
            return jdF33N(this) && d3penA("android.media.intent.category.LIVE_AUDIO") && !d3penA("android.media.intent.category.LIVE_VIDEO");
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("MediaRouter.RouteInfo{ uniqueId=" + this.eLbhX59K + ", name=" + this.zDWsfFRp + ", description=" + this.ivfTYNl + ", iconUri=" + this.osx7Pl0E + ", enabled=" + this.dUI84 + ", connectionState=" + this.oZ7qYn + ", canDisconnect=" + this.rjljd6i + ", playbackType=" + this.qLLw0g + ", playbackStream=" + this.q1ORKN + ", deviceType=" + this.uTIfLNK0 + ", volumeHandling=" + this.uYRSwDm + ", volume=" + this.yxejkub + ", volumeMax=" + this.mTWLV + ", presentationDisplayId=" + this.jAM6dcNA + ", extras=" + this.rtsRj + ", settingsIntent=" + this.oyaOvpOs + ", providerPackageName=" + this.eszJ2B0a.zDWsfFRp());
            if (eImdmIyv()) {
                sb2.append(", members=[");
                int size = this.bsO5Vo.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (i10 > 0) {
                        sb2.append(", ");
                    }
                    if (this.bsO5Vo.get(i10) != this) {
                        sb2.append(((HicDZW) this.bsO5Vo.get(i10)).qLLw0g());
                    }
                }
                sb2.append(']');
            }
            sb2.append(" }");
            return sb2.toString();
        }

        public String uTIfLNK0() {
            return this.zDWsfFRp;
        }

        public int uYRSwDm() {
            return this.q1ORKN;
        }

        public boolean wtGiK9b() {
            W7Cnq5.zDWsfFRp();
            return W7Cnq5.zDWsfFRp.oyaOvpOs() == this;
        }

        public int yxejkub() {
            return this.qLLw0g;
        }

        public void z3luKc(int i10) {
            W7Cnq5.zDWsfFRp();
            W7Cnq5.zDWsfFRp.jdF33N(this, Math.min(this.mTWLV, Math.max(0, i10)));
        }

        public String zDWsfFRp() {
            return this.ivfTYNl;
        }

        public Uri zPJpxWz() {
            return this.osx7Pl0E;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class LNd998w {
        public abstract void aXYSYCVY(Bundle bundle);

        public abstract void eszJ2B0a(String str, Bundle bundle);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements U080F.N1vNRFSd, VVpVRy.RFQ3AA8 {
        public final boolean aXYSYCVY;
        public androidx.mediarouter.media.LNd998w.N1vNRFSd bsO5Vo;
        public CPitRVD c1pvtY;
        public CPitRVD eImdmIyv;
        public final androidx.mediarouter.media.MY3jR eLbhX59K;
        public XbU7b eTQUrp;
        public final Context eszJ2B0a;
        public HicDZW jAM6dcNA;
        public MediaSessionCompat jdF33N;
        public int mK94T;
        public VVpVRy mTWLV;
        public HicDZW n84TFkA9;
        public C0633W7Cnq5 nyeBEo;
        public androidx.mediarouter.media.LNd998w.N1vNRFSd oyaOvpOs;
        public final r4vh0tk6.MY3jR q1ORKN;
        public HicDZW rJCQt16;
        public HicDZW rtsRj;
        public final U080F uTIfLNK0;
        public final boolean uYRSwDm;
        public LNd998w wtGiK9b;
        public UhFXwfhx yxejkub;
        public final ArrayList zDWsfFRp = new ArrayList();
        public final ArrayList ivfTYNl = new ArrayList();
        public final Map osx7Pl0E = new HashMap();
        public final ArrayList dUI84 = new ArrayList();
        public final ArrayList oZ7qYn = new ArrayList();
        public final SFMiYa rjljd6i = new SFMiYa();
        public final XbU7b zPJpxWz = new XbU7b();
        public final RFQ3AA8 qLLw0g = new RFQ3AA8();
        public final Map sMxPLer = new HashMap();
        public MediaSessionCompat.MY3jR gA0EO = new MY3jR();
        public androidx.mediarouter.media.LNd998w.AAnYcst.InterfaceC0625LNd998w fk0tr = new AAnYcst();

        /* JADX INFO: compiled from: Obfuscated */
        public class AAnYcst implements androidx.mediarouter.media.LNd998w.AAnYcst.InterfaceC0625LNd998w {
            public AAnYcst() {
            }

            @Override // androidx.mediarouter.media.LNd998w.AAnYcst.InterfaceC0625LNd998w
            public void eszJ2B0a(androidx.mediarouter.media.LNd998w.AAnYcst aAnYcst, androidx.mediarouter.media.RFQ3AA8 rfq3aa8, Collection collection) {
                N1vNRFSd n1vNRFSd = N1vNRFSd.this;
                if (aAnYcst != n1vNRFSd.bsO5Vo || rfq3aa8 == null) {
                    if (aAnYcst == n1vNRFSd.oyaOvpOs) {
                        if (rfq3aa8 != null) {
                            n1vNRFSd.aNB31q(n1vNRFSd.rtsRj, rfq3aa8);
                        }
                        N1vNRFSd.this.rtsRj.myMyVU(collection);
                        return;
                    }
                    return;
                }
                GU39Hcg gU39HcgRJCQt16 = n1vNRFSd.n84TFkA9.rJCQt16();
                String strUTIfLNK0 = rfq3aa8.uTIfLNK0();
                HicDZW hicDZW = new HicDZW(gU39HcgRJCQt16, strUTIfLNK0, N1vNRFSd.this.dUI84(gU39HcgRJCQt16, strUTIfLNK0));
                hicDZW.fk0tr(rfq3aa8);
                N1vNRFSd n1vNRFSd2 = N1vNRFSd.this;
                if (n1vNRFSd2.rtsRj == hicDZW) {
                    return;
                }
                n1vNRFSd2.nyeBEo(n1vNRFSd2, hicDZW, n1vNRFSd2.bsO5Vo, 3, n1vNRFSd2.n84TFkA9, collection);
                N1vNRFSd n1vNRFSd3 = N1vNRFSd.this;
                n1vNRFSd3.n84TFkA9 = null;
                n1vNRFSd3.bsO5Vo = null;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public final class LNd998w {
            public abstract void aXYSYCVY(int i10, int i11, int i12, String str);

            public abstract MediaSessionCompat.Token eLbhX59K();

            public abstract void eszJ2B0a();
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements MediaSessionCompat.MY3jR {
            public MY3jR() {
            }
        }

        /* JADX INFO: renamed from: androidx.mediarouter.media.W7Cnq5$N1vNRFSd$N1vNRFSd, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public final class C0631N1vNRFSd extends androidx.mediarouter.media.MY3jR.AbstractC0627MY3jR {
            public C0631N1vNRFSd() {
            }

            @Override // androidx.mediarouter.media.MY3jR.AbstractC0627MY3jR
            public void aXYSYCVY(int i10) {
                zDWsfFRp(i10);
            }

            @Override // androidx.mediarouter.media.MY3jR.AbstractC0627MY3jR
            public void eLbhX59K(String str, int i10) {
                HicDZW hicDZW;
                Iterator it2 = N1vNRFSd.this.rtsRj().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        hicDZW = null;
                        break;
                    }
                    hicDZW = (HicDZW) it2.next();
                    if (hicDZW.jAM6dcNA() == N1vNRFSd.this.eLbhX59K && TextUtils.equals(str, hicDZW.ivfTYNl())) {
                        break;
                    }
                }
                if (hicDZW == null) {
                    return;
                }
                N1vNRFSd.this.z3luKc(hicDZW, i10);
            }

            @Override // androidx.mediarouter.media.MY3jR.AbstractC0627MY3jR
            public void eszJ2B0a(androidx.mediarouter.media.LNd998w.N1vNRFSd n1vNRFSd) {
                if (n1vNRFSd == N1vNRFSd.this.oyaOvpOs) {
                    zDWsfFRp(2);
                } else if (W7Cnq5.eLbhX59K) {
                    Objects.toString(n1vNRFSd);
                }
            }

            public void zDWsfFRp(int i10) {
                HicDZW hicDZWOZ7qYn = N1vNRFSd.this.oZ7qYn();
                if (N1vNRFSd.this.oyaOvpOs() != hicDZWOZ7qYn) {
                    N1vNRFSd.this.z3luKc(hicDZWOZ7qYn, i10);
                }
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public final class RFQ3AA8 extends Handler {
            public final ArrayList eszJ2B0a = new ArrayList();
            public final List aXYSYCVY = new ArrayList();

            public RFQ3AA8() {
            }

            public void aXYSYCVY(int i10, Object obj) {
                obtainMessage(i10, obj).sendToTarget();
            }

            public void eLbhX59K(int i10, Object obj, int i11) {
                Message messageObtainMessage = obtainMessage(i10, obj);
                messageObtainMessage.arg1 = i11;
                messageObtainMessage.sendToTarget();
            }

            public final void eszJ2B0a(RFQ3AA8 rfq3aa8, int i10, Object obj, int i11) {
                W7Cnq5 w7Cnq5 = rfq3aa8.eszJ2B0a;
                AAnYcst aAnYcst = rfq3aa8.aXYSYCVY;
                int i12 = 65280 & i10;
                if (i12 != 256) {
                    if (i12 != 512) {
                        return;
                    }
                    GU39Hcg gU39Hcg = (GU39Hcg) obj;
                    switch (i10) {
                        case p497q7.SFMiYa.SIGN_IN_SIGN_UP_EMI /* 513 */:
                            aAnYcst.eszJ2B0a(w7Cnq5, gU39Hcg);
                            break;
                        case p497q7.SFMiYa.GET_ADDRESS_REQUEST /* 514 */:
                            aAnYcst.eLbhX59K(w7Cnq5, gU39Hcg);
                            break;
                        case 515:
                            aAnYcst.aXYSYCVY(w7Cnq5, gU39Hcg);
                            break;
                    }
                }
                HicDZW hicDZW = (i10 == 264 || i10 == 262) ? (HicDZW) ((wodoxfe.N1vNRFSd) obj).aXYSYCVY : (HicDZW) obj;
                HicDZW hicDZW2 = (i10 == 264 || i10 == 262) ? (HicDZW) ((wodoxfe.N1vNRFSd) obj).eszJ2B0a : null;
                if (hicDZW == null || !rfq3aa8.eszJ2B0a(hicDZW, i10, hicDZW2, i11)) {
                    return;
                }
                switch (i10) {
                    case 257:
                        aAnYcst.zDWsfFRp(w7Cnq5, hicDZW);
                        break;
                    case 258:
                        aAnYcst.dUI84(w7Cnq5, hicDZW);
                        break;
                    case 259:
                        aAnYcst.ivfTYNl(w7Cnq5, hicDZW);
                        break;
                    case 260:
                        aAnYcst.uTIfLNK0(w7Cnq5, hicDZW);
                        break;
                    case 261:
                        aAnYcst.osx7Pl0E(w7Cnq5, hicDZW);
                        break;
                    case 262:
                        aAnYcst.zPJpxWz(w7Cnq5, hicDZW, i11, hicDZW);
                        break;
                    case 263:
                        aAnYcst.q1ORKN(w7Cnq5, hicDZW, i11);
                        break;
                    case 264:
                        aAnYcst.zPJpxWz(w7Cnq5, hicDZW, i11, hicDZW2);
                        break;
                }
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i10 = message.what;
                Object obj = message.obj;
                int i11 = message.arg1;
                if (i10 == 259 && N1vNRFSd.this.oyaOvpOs().qLLw0g().equals(((HicDZW) obj).qLLw0g())) {
                    N1vNRFSd.this.fIz14cTt(true);
                }
                zDWsfFRp(i10, obj);
                try {
                    int size = N1vNRFSd.this.zDWsfFRp.size();
                    while (true) {
                        size--;
                        if (size < 0) {
                            break;
                        }
                        W7Cnq5 w7Cnq5 = (W7Cnq5) ((WeakReference) N1vNRFSd.this.zDWsfFRp.get(size)).get();
                        if (w7Cnq5 == null) {
                            N1vNRFSd.this.zDWsfFRp.remove(size);
                        } else {
                            this.eszJ2B0a.addAll(w7Cnq5.aXYSYCVY);
                        }
                    }
                    int size2 = this.eszJ2B0a.size();
                    for (int i12 = 0; i12 < size2; i12++) {
                        eszJ2B0a((RFQ3AA8) this.eszJ2B0a.get(i12), i10, obj, i11);
                    }
                } finally {
                    this.eszJ2B0a.clear();
                }
            }

            public final void zDWsfFRp(int i10, Object obj) {
                if (i10 == 262) {
                    HicDZW hicDZW = (HicDZW) ((wodoxfe.N1vNRFSd) obj).aXYSYCVY;
                    N1vNRFSd.this.uTIfLNK0.jdF33N(hicDZW);
                    if (N1vNRFSd.this.rJCQt16 == null || !hicDZW.sMxPLer()) {
                        return;
                    }
                    Iterator it2 = this.aXYSYCVY.iterator();
                    while (it2.hasNext()) {
                        N1vNRFSd.this.uTIfLNK0.wtGiK9b((HicDZW) it2.next());
                    }
                    this.aXYSYCVY.clear();
                    return;
                }
                if (i10 == 264) {
                    HicDZW hicDZW2 = (HicDZW) ((wodoxfe.N1vNRFSd) obj).aXYSYCVY;
                    this.aXYSYCVY.add(hicDZW2);
                    N1vNRFSd.this.uTIfLNK0.eTQUrp(hicDZW2);
                    N1vNRFSd.this.uTIfLNK0.jdF33N(hicDZW2);
                    return;
                }
                switch (i10) {
                    case 257:
                        N1vNRFSd.this.uTIfLNK0.eTQUrp((HicDZW) obj);
                        break;
                    case 258:
                        N1vNRFSd.this.uTIfLNK0.wtGiK9b((HicDZW) obj);
                        break;
                    case 259:
                        N1vNRFSd.this.uTIfLNK0.nyeBEo((HicDZW) obj);
                        break;
                }
            }
        }

        /* JADX INFO: renamed from: androidx.mediarouter.media.W7Cnq5$N1vNRFSd$W7Cnq5, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public final class C0632W7Cnq5 {
            public abstract void eszJ2B0a();
        }

        /* JADX INFO: compiled from: Obfuscated */
        public final class XbU7b extends androidx.mediarouter.media.LNd998w.MY3jR {
            public XbU7b() {
            }

            @Override // androidx.mediarouter.media.LNd998w.MY3jR
            public void eszJ2B0a(androidx.mediarouter.media.LNd998w lNd998w, androidx.mediarouter.media.N1vNRFSd n1vNRFSd) {
                N1vNRFSd.this.ydGaB1bU(lNd998w, n1vNRFSd);
            }
        }

        public N1vNRFSd(Context context) {
            this.eszJ2B0a = context;
            this.q1ORKN = r4vh0tk6.MY3jR.eszJ2B0a(context);
            this.uYRSwDm = ypmo8tp.LNd998w.eszJ2B0a((ActivityManager) context.getSystemService("activity"));
            if (Build.VERSION.SDK_INT >= 30) {
                this.aXYSYCVY = MediaTransferReceiver.eszJ2B0a(context);
            } else {
                this.aXYSYCVY = false;
            }
            if (this.aXYSYCVY) {
                this.eLbhX59K = new androidx.mediarouter.media.MY3jR(context, new C0631N1vNRFSd());
            } else {
                this.eLbhX59K = null;
            }
            this.uTIfLNK0 = U080F.mK94T(context, this);
        }

        public int aNB31q(HicDZW hicDZW, androidx.mediarouter.media.RFQ3AA8 rfq3aa8) {
            int iFk0tr = hicDZW.fk0tr(rfq3aa8);
            if (iFk0tr != 0) {
                if ((iFk0tr & 1) != 0) {
                    if (W7Cnq5.eLbhX59K) {
                        hicDZW.toString();
                    }
                    this.qLLw0g.aXYSYCVY(259, hicDZW);
                }
                if ((iFk0tr & 2) != 0) {
                    if (W7Cnq5.eLbhX59K) {
                        hicDZW.toString();
                    }
                    this.qLLw0g.aXYSYCVY(260, hicDZW);
                }
                if ((iFk0tr & 4) != 0) {
                    if (W7Cnq5.eLbhX59K) {
                        hicDZW.toString();
                    }
                    this.qLLw0g.aXYSYCVY(261, hicDZW);
                }
            }
            return iFk0tr;
        }

        @Override // androidx.mediarouter.media.VVpVRy.RFQ3AA8
        public void aXYSYCVY(androidx.mediarouter.media.LNd998w lNd998w) {
            GU39Hcg gU39HcgRjljd6i = rjljd6i(lNd998w);
            if (gU39HcgRjljd6i != null) {
                lNd998w.bsO5Vo(null);
                lNd998w.c1pvtY(null);
                sgXstV(gU39HcgRjljd6i, null);
                if (W7Cnq5.eLbhX59K) {
                    gU39HcgRjljd6i.toString();
                }
                this.qLLw0g.aXYSYCVY(p497q7.SFMiYa.GET_ADDRESS_REQUEST, gU39HcgRjljd6i);
                this.dUI84.remove(gU39HcgRjljd6i);
            }
        }

        public boolean bsO5Vo() {
            return this.aXYSYCVY;
        }

        public final boolean c1pvtY(HicDZW hicDZW) {
            return hicDZW.jAM6dcNA() == this.uTIfLNK0 && hicDZW.aXYSYCVY.equals("DEFAULT_ROUTE");
        }

        public void ceTXybVl(HicDZW hicDZW) {
            if (!(this.oyaOvpOs instanceof androidx.mediarouter.media.LNd998w.AAnYcst)) {
                throw new IllegalStateException("There is no currently selected dynamic group route.");
            }
            HicDZW.MY3jR mY3jRUYRSwDm = uYRSwDm(hicDZW);
            if (mY3jRUYRSwDm == null || !mY3jRUYRSwDm.eLbhX59K()) {
                return;
            }
            ((androidx.mediarouter.media.LNd998w.AAnYcst) this.oyaOvpOs).mTWLV(Collections.singletonList(hicDZW.ivfTYNl()));
        }

        public void d3penA() {
            androidx.mediarouter.media.XbU7b.MY3jR mY3jR = new androidx.mediarouter.media.XbU7b.MY3jR();
            int size = this.zDWsfFRp.size();
            int i10 = 0;
            boolean z10 = false;
            boolean z11 = false;
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                W7Cnq5 w7Cnq5 = (W7Cnq5) ((WeakReference) this.zDWsfFRp.get(size)).get();
                if (w7Cnq5 == null) {
                    this.zDWsfFRp.remove(size);
                } else {
                    int size2 = w7Cnq5.aXYSYCVY.size();
                    i10 += size2;
                    for (int i11 = 0; i11 < size2; i11++) {
                        RFQ3AA8 rfq3aa8 = (RFQ3AA8) w7Cnq5.aXYSYCVY.get(i11);
                        mY3jR.eLbhX59K(rfq3aa8.eLbhX59K);
                        int i12 = rfq3aa8.zDWsfFRp;
                        if ((i12 & 1) != 0) {
                            z10 = true;
                            z11 = true;
                        }
                        if ((i12 & 4) != 0 && !this.uYRSwDm) {
                            z10 = true;
                        }
                        if ((i12 & 8) != 0) {
                            z10 = true;
                        }
                    }
                }
            }
            this.mK94T = i10;
            androidx.mediarouter.media.XbU7b xbU7bZDWsfFRp = z10 ? mY3jR.zDWsfFRp() : androidx.mediarouter.media.XbU7b.eLbhX59K;
            f4bPf(mY3jR.zDWsfFRp(), z11);
            CPitRVD cPitRVD = this.c1pvtY;
            if (cPitRVD != null && cPitRVD.zDWsfFRp().equals(xbU7bZDWsfFRp) && this.c1pvtY.ivfTYNl() == z11) {
                return;
            }
            if (!xbU7bZDWsfFRp.osx7Pl0E() || z11) {
                this.c1pvtY = new CPitRVD(xbU7bZDWsfFRp, z11);
            } else if (this.c1pvtY == null) {
                return;
            } else {
                this.c1pvtY = null;
            }
            if (W7Cnq5.eLbhX59K) {
                Objects.toString(this.c1pvtY);
            }
            int size3 = this.dUI84.size();
            for (int i13 = 0; i13 < size3; i13++) {
                androidx.mediarouter.media.LNd998w lNd998w = ((GU39Hcg) this.dUI84.get(i13)).eszJ2B0a;
                if (lNd998w != this.eLbhX59K) {
                    lNd998w.c1pvtY(this.c1pvtY);
                }
            }
        }

        public String dUI84(GU39Hcg gU39Hcg, String str) {
            String strFlattenToShortString = gU39Hcg.eLbhX59K().flattenToShortString();
            String str2 = strFlattenToShortString + p497q7.SFMiYa.COLON + str;
            if (zPJpxWz(str2) < 0) {
                this.osx7Pl0E.put(new wodoxfe.N1vNRFSd(strFlattenToShortString, str), str2);
                return str2;
            }
            int i10 = 2;
            while (true) {
                String str3 = String.format(Locale.US, "%s_%d", str2, Integer.valueOf(i10));
                if (zPJpxWz(str3) < 0) {
                    this.osx7Pl0E.put(new wodoxfe.N1vNRFSd(strFlattenToShortString, str), str3);
                    return str3;
                }
                i10++;
            }
        }

        public final boolean eImdmIyv(HicDZW hicDZW) {
            return hicDZW.jAM6dcNA() == this.uTIfLNK0 && hicDZW.d3penA("android.media.intent.category.LIVE_AUDIO") && !hicDZW.d3penA("android.media.intent.category.LIVE_VIDEO");
        }

        @Override // androidx.mediarouter.media.U080F.N1vNRFSd
        public void eLbhX59K(String str) {
            HicDZW hicDZWEszJ2B0a;
            this.qLLw0g.removeMessages(262);
            GU39Hcg gU39HcgRjljd6i = rjljd6i(this.uTIfLNK0);
            if (gU39HcgRjljd6i == null || (hicDZWEszJ2B0a = gU39HcgRjljd6i.eszJ2B0a(str)) == null) {
                return;
            }
            hicDZWEszJ2B0a.ceTXybVl();
        }

        public void eTQUrp() {
            if (this.rtsRj.eImdmIyv()) {
                List<HicDZW> listQ1ORKN = this.rtsRj.q1ORKN();
                HashSet hashSet = new HashSet();
                Iterator it2 = listQ1ORKN.iterator();
                while (it2.hasNext()) {
                    hashSet.add(((HicDZW) it2.next()).eLbhX59K);
                }
                Iterator it3 = this.sMxPLer.entrySet().iterator();
                while (it3.hasNext()) {
                    Map.Entry entry = (Map.Entry) it3.next();
                    if (!hashSet.contains(entry.getKey())) {
                        androidx.mediarouter.media.LNd998w.N1vNRFSd n1vNRFSd = (androidx.mediarouter.media.LNd998w.N1vNRFSd) entry.getValue();
                        n1vNRFSd.rjljd6i(0);
                        n1vNRFSd.ivfTYNl();
                        it3.remove();
                    }
                }
                for (HicDZW hicDZW : listQ1ORKN) {
                    if (!this.sMxPLer.containsKey(hicDZW.eLbhX59K)) {
                        androidx.mediarouter.media.LNd998w.N1vNRFSd n1vNRFSdOyaOvpOs = hicDZW.jAM6dcNA().oyaOvpOs(hicDZW.aXYSYCVY, this.rtsRj.aXYSYCVY);
                        n1vNRFSdOyaOvpOs.osx7Pl0E();
                        this.sMxPLer.put(hicDZW.eLbhX59K, n1vNRFSdOyaOvpOs);
                    }
                }
            }
        }

        public void egsKh() {
            eszJ2B0a(this.uTIfLNK0);
            androidx.mediarouter.media.MY3jR mY3jR = this.eLbhX59K;
            if (mY3jR != null) {
                eszJ2B0a(mY3jR);
            }
            VVpVRy vVpVRy = new VVpVRy(this.eszJ2B0a, this);
            this.mTWLV = vVpVRy;
            vVpVRy.dUI84();
        }

        @Override // androidx.mediarouter.media.VVpVRy.RFQ3AA8
        public void eszJ2B0a(androidx.mediarouter.media.LNd998w lNd998w) {
            if (rjljd6i(lNd998w) == null) {
                GU39Hcg gU39Hcg = new GU39Hcg(lNd998w);
                this.dUI84.add(gU39Hcg);
                if (W7Cnq5.eLbhX59K) {
                    gU39Hcg.toString();
                }
                this.qLLw0g.aXYSYCVY(p497q7.SFMiYa.SIGN_IN_SIGN_UP_EMI, gU39Hcg);
                sgXstV(gU39Hcg, lNd998w.yxejkub());
                lNd998w.bsO5Vo(this.zPJpxWz);
                lNd998w.c1pvtY(this.c1pvtY);
            }
        }

        public final void f4bPf(androidx.mediarouter.media.XbU7b xbU7b, boolean z10) {
            if (bsO5Vo()) {
                CPitRVD cPitRVD = this.eImdmIyv;
                if (cPitRVD != null && cPitRVD.zDWsfFRp().equals(xbU7b) && this.eImdmIyv.ivfTYNl() == z10) {
                    return;
                }
                if (!xbU7b.osx7Pl0E() || z10) {
                    this.eImdmIyv = new CPitRVD(xbU7b, z10);
                } else if (this.eImdmIyv == null) {
                    return;
                } else {
                    this.eImdmIyv = null;
                }
                if (W7Cnq5.eLbhX59K) {
                    Objects.toString(this.eImdmIyv);
                }
                this.eLbhX59K.c1pvtY(this.eImdmIyv);
            }
        }

        public void fIz14cTt(boolean z10) {
            HicDZW hicDZW = this.rJCQt16;
            if (hicDZW != null && !hicDZW.nyeBEo()) {
                Objects.toString(this.rJCQt16);
                this.rJCQt16 = null;
            }
            if (this.rJCQt16 == null && !this.ivfTYNl.isEmpty()) {
                for (HicDZW hicDZW2 : this.ivfTYNl) {
                    if (c1pvtY(hicDZW2) && hicDZW2.nyeBEo()) {
                        this.rJCQt16 = hicDZW2;
                        Objects.toString(this.rJCQt16);
                        break;
                    }
                }
            }
            HicDZW hicDZW3 = this.jAM6dcNA;
            if (hicDZW3 != null && !hicDZW3.nyeBEo()) {
                Objects.toString(this.jAM6dcNA);
                this.jAM6dcNA = null;
            }
            if (this.jAM6dcNA == null && !this.ivfTYNl.isEmpty()) {
                for (HicDZW hicDZW4 : this.ivfTYNl) {
                    if (eImdmIyv(hicDZW4) && hicDZW4.nyeBEo()) {
                        this.jAM6dcNA = hicDZW4;
                        Objects.toString(this.jAM6dcNA);
                        break;
                    }
                }
            }
            HicDZW hicDZW5 = this.rtsRj;
            if (hicDZW5 == null || !hicDZW5.c1pvtY()) {
                Objects.toString(this.rtsRj);
                z3luKc(oZ7qYn(), 0);
            } else if (z10) {
                eTQUrp();
                myMyVU();
            }
        }

        public void fk0tr(HicDZW hicDZW, int i10) {
            if (!this.ivfTYNl.contains(hicDZW)) {
                Objects.toString(hicDZW);
                return;
            }
            if (!hicDZW.dUI84) {
                hicDZW.toString();
                return;
            }
            if (Build.VERSION.SDK_INT >= 30) {
                androidx.mediarouter.media.LNd998w lNd998wJAM6dcNA = hicDZW.jAM6dcNA();
                androidx.mediarouter.media.MY3jR mY3jR = this.eLbhX59K;
                if (lNd998wJAM6dcNA == mY3jR && this.rtsRj != hicDZW) {
                    mY3jR.fk0tr(hicDZW.ivfTYNl());
                    return;
                }
            }
            z3luKc(hicDZW, i10);
        }

        public void gA0EO(HicDZW hicDZW, int i10) {
            androidx.mediarouter.media.LNd998w.N1vNRFSd n1vNRFSd;
            androidx.mediarouter.media.LNd998w.N1vNRFSd n1vNRFSd2;
            if (hicDZW == this.rtsRj && (n1vNRFSd2 = this.oyaOvpOs) != null) {
                n1vNRFSd2.zPJpxWz(i10);
            } else {
                if (this.sMxPLer.isEmpty() || (n1vNRFSd = (androidx.mediarouter.media.LNd998w.N1vNRFSd) this.sMxPLer.get(hicDZW.eLbhX59K)) == null) {
                    return;
                }
                n1vNRFSd.zPJpxWz(i10);
            }
        }

        public UhFXwfhx jAM6dcNA() {
            return this.yxejkub;
        }

        public void jdF33N(HicDZW hicDZW, int i10) {
            androidx.mediarouter.media.LNd998w.N1vNRFSd n1vNRFSd;
            androidx.mediarouter.media.LNd998w.N1vNRFSd n1vNRFSd2;
            if (hicDZW == this.rtsRj && (n1vNRFSd2 = this.oyaOvpOs) != null) {
                n1vNRFSd2.dUI84(i10);
            } else {
                if (this.sMxPLer.isEmpty() || (n1vNRFSd = (androidx.mediarouter.media.LNd998w.N1vNRFSd) this.sMxPLer.get(hicDZW.eLbhX59K)) == null) {
                    return;
                }
                n1vNRFSd.dUI84(i10);
            }
        }

        public boolean mK94T() {
            return false;
        }

        public HicDZW mTWLV(String str) {
            for (HicDZW hicDZW : this.ivfTYNl) {
                if (hicDZW.eLbhX59K.equals(str)) {
                    return hicDZW;
                }
            }
            return null;
        }

        public void myMyVU() {
            HicDZW hicDZW = this.rtsRj;
            if (hicDZW != null) {
                this.rjljd6i.eszJ2B0a = hicDZW.rtsRj();
                this.rjljd6i.aXYSYCVY = this.rtsRj.n84TFkA9();
                this.rjljd6i.eLbhX59K = this.rtsRj.oyaOvpOs();
                this.rjljd6i.zDWsfFRp = this.rtsRj.uYRSwDm();
                this.rjljd6i.ivfTYNl = this.rtsRj.yxejkub();
                if (this.aXYSYCVY && this.rtsRj.jAM6dcNA() == this.eLbhX59K) {
                    this.rjljd6i.osx7Pl0E = androidx.mediarouter.media.MY3jR.wtGiK9b(this.oyaOvpOs);
                } else {
                    this.rjljd6i.osx7Pl0E = null;
                }
                int size = this.oZ7qYn.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((C0632W7Cnq5) this.oZ7qYn.get(i10)).eszJ2B0a();
                }
            }
        }

        public String n84TFkA9(GU39Hcg gU39Hcg, String str) {
            return (String) this.osx7Pl0E.get(new wodoxfe.N1vNRFSd(gU39Hcg.eLbhX59K().flattenToShortString(), str));
        }

        public void nyeBEo(N1vNRFSd n1vNRFSd, HicDZW hicDZW, androidx.mediarouter.media.LNd998w.N1vNRFSd n1vNRFSd2, int i10, HicDZW hicDZW2, Collection collection) {
            XbU7b xbU7b;
            C0633W7Cnq5 c0633W7Cnq5 = this.nyeBEo;
            if (c0633W7Cnq5 != null) {
                c0633W7Cnq5.aXYSYCVY();
                this.nyeBEo = null;
            }
            C0633W7Cnq5 c0633W7Cnq6 = new C0633W7Cnq5(n1vNRFSd, hicDZW, n1vNRFSd2, i10, hicDZW2, collection);
            this.nyeBEo = c0633W7Cnq6;
            if (c0633W7Cnq6.aXYSYCVY != 3 || (xbU7b = this.eTQUrp) == null) {
                c0633W7Cnq6.eLbhX59K();
                return;
            }
            kh5243.N1vNRFSd n1vNRFSdEszJ2B0a = xbU7b.eszJ2B0a(this.rtsRj, c0633W7Cnq6.zDWsfFRp);
            if (n1vNRFSdEszJ2B0a == null) {
                this.nyeBEo.eLbhX59K();
            } else {
                this.nyeBEo.ivfTYNl(n1vNRFSdEszJ2B0a);
            }
        }

        public HicDZW oZ7qYn() {
            for (HicDZW hicDZW : this.ivfTYNl) {
                if (hicDZW != this.rJCQt16 && eImdmIyv(hicDZW) && hicDZW.nyeBEo()) {
                    return hicDZW;
                }
            }
            return this.rJCQt16;
        }

        public void osx7Pl0E(HicDZW hicDZW) {
            if (!(this.oyaOvpOs instanceof androidx.mediarouter.media.LNd998w.AAnYcst)) {
                throw new IllegalStateException("There is no currently selected dynamic group route.");
            }
            HicDZW.MY3jR mY3jRUYRSwDm = uYRSwDm(hicDZW);
            if (this.rtsRj.q1ORKN().contains(hicDZW) || mY3jRUYRSwDm == null || !mY3jRUYRSwDm.aXYSYCVY()) {
                Objects.toString(hicDZW);
            } else {
                ((androidx.mediarouter.media.LNd998w.AAnYcst) this.oyaOvpOs).uYRSwDm(hicDZW.ivfTYNl());
            }
        }

        public HicDZW oyaOvpOs() {
            HicDZW hicDZW = this.rtsRj;
            if (hicDZW != null) {
                return hicDZW;
            }
            throw new IllegalStateException("There is no currently selected route.  The media router has not yet been fully initialized.");
        }

        public int q1ORKN() {
            return this.mK94T;
        }

        public HicDZW qLLw0g() {
            return this.jAM6dcNA;
        }

        public W7Cnq5 rJCQt16(Context context) {
            int size = this.zDWsfFRp.size();
            while (true) {
                size--;
                if (size < 0) {
                    W7Cnq5 w7Cnq5 = new W7Cnq5(context);
                    this.zDWsfFRp.add(new WeakReference(w7Cnq5));
                    return w7Cnq5;
                }
                W7Cnq5 w7Cnq6 = (W7Cnq5) ((WeakReference) this.zDWsfFRp.get(size)).get();
                if (w7Cnq6 == null) {
                    this.zDWsfFRp.remove(size);
                } else if (w7Cnq6.eszJ2B0a == context) {
                    return w7Cnq6;
                }
            }
        }

        public final GU39Hcg rjljd6i(androidx.mediarouter.media.LNd998w lNd998w) {
            int size = this.dUI84.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (((GU39Hcg) this.dUI84.get(i10)).eszJ2B0a == lNd998w) {
                    return (GU39Hcg) this.dUI84.get(i10);
                }
            }
            return null;
        }

        public List rtsRj() {
            return this.ivfTYNl;
        }

        public boolean sMxPLer(androidx.mediarouter.media.XbU7b xbU7b, int i10) {
            if (xbU7b.osx7Pl0E()) {
                return false;
            }
            if ((i10 & 2) == 0 && this.uYRSwDm) {
                return true;
            }
            int size = this.ivfTYNl.size();
            for (int i11 = 0; i11 < size; i11++) {
                HicDZW hicDZW = (HicDZW) this.ivfTYNl.get(i11);
                if (((i10 & 1) == 0 || !hicDZW.sMxPLer()) && hicDZW.gA0EO(xbU7b)) {
                    return true;
                }
            }
            return false;
        }

        public final void sgXstV(GU39Hcg gU39Hcg, androidx.mediarouter.media.N1vNRFSd n1vNRFSd) {
            boolean z10;
            if (gU39Hcg.oZ7qYn(n1vNRFSd)) {
                int i10 = 0;
                if (n1vNRFSd == null || !(n1vNRFSd.zDWsfFRp() || n1vNRFSd == this.uTIfLNK0.yxejkub())) {
                    Objects.toString(n1vNRFSd);
                    z10 = false;
                } else {
                    List<androidx.mediarouter.media.RFQ3AA8> listELbhX59K = n1vNRFSd.eLbhX59K();
                    ArrayList<wodoxfe.N1vNRFSd> arrayList = new ArrayList();
                    ArrayList<wodoxfe.N1vNRFSd> arrayList2 = new ArrayList();
                    z10 = false;
                    for (androidx.mediarouter.media.RFQ3AA8 rfq3aa8 : listELbhX59K) {
                        if (rfq3aa8 == null || !rfq3aa8.eImdmIyv()) {
                            Objects.toString(rfq3aa8);
                        } else {
                            String strUTIfLNK0 = rfq3aa8.uTIfLNK0();
                            int iAXYSYCVY = gU39Hcg.aXYSYCVY(strUTIfLNK0);
                            if (iAXYSYCVY < 0) {
                                HicDZW hicDZW = new HicDZW(gU39Hcg, strUTIfLNK0, dUI84(gU39Hcg, strUTIfLNK0));
                                int i11 = i10 + 1;
                                gU39Hcg.aXYSYCVY.add(i10, hicDZW);
                                this.ivfTYNl.add(hicDZW);
                                if (rfq3aa8.qLLw0g().size() > 0) {
                                    arrayList.add(new wodoxfe.N1vNRFSd(hicDZW, rfq3aa8));
                                } else {
                                    hicDZW.fk0tr(rfq3aa8);
                                    if (W7Cnq5.eLbhX59K) {
                                        hicDZW.toString();
                                    }
                                    this.qLLw0g.aXYSYCVY(257, hicDZW);
                                }
                                i10 = i11;
                            } else if (iAXYSYCVY < i10) {
                                rfq3aa8.toString();
                            } else {
                                HicDZW hicDZW2 = (HicDZW) gU39Hcg.aXYSYCVY.get(iAXYSYCVY);
                                int i12 = i10 + 1;
                                Collections.swap(gU39Hcg.aXYSYCVY, iAXYSYCVY, i10);
                                if (rfq3aa8.qLLw0g().size() > 0) {
                                    arrayList2.add(new wodoxfe.N1vNRFSd(hicDZW2, rfq3aa8));
                                } else if (aNB31q(hicDZW2, rfq3aa8) != 0 && hicDZW2 == this.rtsRj) {
                                    z10 = true;
                                }
                                i10 = i12;
                            }
                        }
                    }
                    for (wodoxfe.N1vNRFSd n1vNRFSd2 : arrayList) {
                        HicDZW hicDZW3 = (HicDZW) n1vNRFSd2.eszJ2B0a;
                        hicDZW3.fk0tr((androidx.mediarouter.media.RFQ3AA8) n1vNRFSd2.aXYSYCVY);
                        if (W7Cnq5.eLbhX59K) {
                            hicDZW3.toString();
                        }
                        this.qLLw0g.aXYSYCVY(257, hicDZW3);
                    }
                    for (wodoxfe.N1vNRFSd n1vNRFSd3 : arrayList2) {
                        HicDZW hicDZW4 = (HicDZW) n1vNRFSd3.eszJ2B0a;
                        if (aNB31q(hicDZW4, (androidx.mediarouter.media.RFQ3AA8) n1vNRFSd3.aXYSYCVY) != 0 && hicDZW4 == this.rtsRj) {
                            z10 = true;
                        }
                    }
                }
                for (int size = gU39Hcg.aXYSYCVY.size() - 1; size >= i10; size--) {
                    HicDZW hicDZW5 = (HicDZW) gU39Hcg.aXYSYCVY.get(size);
                    hicDZW5.fk0tr(null);
                    this.ivfTYNl.remove(hicDZW5);
                }
                fIz14cTt(z10);
                for (int size2 = gU39Hcg.aXYSYCVY.size() - 1; size2 >= i10; size2--) {
                    HicDZW hicDZW6 = (HicDZW) gU39Hcg.aXYSYCVY.remove(size2);
                    if (W7Cnq5.eLbhX59K) {
                        Objects.toString(hicDZW6);
                    }
                    this.qLLw0g.aXYSYCVY(258, hicDZW6);
                }
                if (W7Cnq5.eLbhX59K) {
                    gU39Hcg.toString();
                }
                this.qLLw0g.aXYSYCVY(515, gU39Hcg);
            }
        }

        public HicDZW uTIfLNK0() {
            HicDZW hicDZW = this.rJCQt16;
            if (hicDZW != null) {
                return hicDZW;
            }
            throw new IllegalStateException("There is no default route.  The media router has not yet been fully initialized.");
        }

        public HicDZW.MY3jR uYRSwDm(HicDZW hicDZW) {
            return this.rtsRj.oZ7qYn(hicDZW);
        }

        public void wtGiK9b(HicDZW hicDZW) {
            if (!(this.oyaOvpOs instanceof androidx.mediarouter.media.LNd998w.AAnYcst)) {
                throw new IllegalStateException("There is no currently selected dynamic group route.");
            }
            HicDZW.MY3jR mY3jRUYRSwDm = uYRSwDm(hicDZW);
            if (!this.rtsRj.q1ORKN().contains(hicDZW) || mY3jRUYRSwDm == null || !mY3jRUYRSwDm.zDWsfFRp()) {
                Objects.toString(hicDZW);
            } else {
                if (this.rtsRj.q1ORKN().size() <= 1) {
                    return;
                }
                ((androidx.mediarouter.media.LNd998w.AAnYcst) this.oyaOvpOs).yxejkub(hicDZW.ivfTYNl());
            }
        }

        public void ydGaB1bU(androidx.mediarouter.media.LNd998w lNd998w, androidx.mediarouter.media.N1vNRFSd n1vNRFSd) {
            GU39Hcg gU39HcgRjljd6i = rjljd6i(lNd998w);
            if (gU39HcgRjljd6i != null) {
                sgXstV(gU39HcgRjljd6i, n1vNRFSd);
            }
        }

        public MediaSessionCompat.Token yxejkub() {
            return null;
        }

        public void z3luKc(HicDZW hicDZW, int i10) {
            if (W7Cnq5.zDWsfFRp == null || (this.jAM6dcNA != null && hicDZW.bsO5Vo())) {
                StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
                StringBuilder sb2 = new StringBuilder();
                for (int i11 = 3; i11 < stackTrace.length; i11++) {
                    StackTraceElement stackTraceElement = stackTrace[i11];
                    sb2.append(stackTraceElement.getClassName());
                    sb2.append(".");
                    sb2.append(stackTraceElement.getMethodName());
                    sb2.append(p497q7.SFMiYa.COLON);
                    sb2.append(stackTraceElement.getLineNumber());
                    sb2.append("  ");
                }
                if (W7Cnq5.zDWsfFRp == null) {
                    this.eszJ2B0a.getPackageName();
                } else {
                    this.eszJ2B0a.getPackageName();
                }
            }
            if (this.rtsRj == hicDZW) {
                return;
            }
            if (this.n84TFkA9 != null) {
                this.n84TFkA9 = null;
                androidx.mediarouter.media.LNd998w.N1vNRFSd n1vNRFSd = this.bsO5Vo;
                if (n1vNRFSd != null) {
                    n1vNRFSd.rjljd6i(3);
                    this.bsO5Vo.ivfTYNl();
                    this.bsO5Vo = null;
                }
            }
            if (bsO5Vo() && hicDZW.rJCQt16().dUI84()) {
                androidx.mediarouter.media.LNd998w.AAnYcst aAnYcstJAM6dcNA = hicDZW.jAM6dcNA().jAM6dcNA(hicDZW.aXYSYCVY);
                if (aAnYcstJAM6dcNA != null) {
                    aAnYcstJAM6dcNA.rJCQt16(fc6oya3h.RFQ3AA8.rjljd6i(this.eszJ2B0a), this.fk0tr);
                    this.n84TFkA9 = hicDZW;
                    this.bsO5Vo = aAnYcstJAM6dcNA;
                    aAnYcstJAM6dcNA.osx7Pl0E();
                    return;
                }
                hicDZW.toString();
            }
            androidx.mediarouter.media.LNd998w.N1vNRFSd n1vNRFSdRtsRj = hicDZW.jAM6dcNA().rtsRj(hicDZW.aXYSYCVY);
            if (n1vNRFSdRtsRj != null) {
                n1vNRFSdRtsRj.osx7Pl0E();
            }
            if (W7Cnq5.eLbhX59K) {
                hicDZW.toString();
            }
            if (this.rtsRj != null) {
                nyeBEo(this, hicDZW, n1vNRFSdRtsRj, i10, null, null);
                return;
            }
            this.rtsRj = hicDZW;
            this.oyaOvpOs = n1vNRFSdRtsRj;
            this.qLLw0g.eLbhX59K(262, new wodoxfe.N1vNRFSd(null, hicDZW), i10);
        }

        @Override // androidx.mediarouter.media.VVpVRy.RFQ3AA8
        public void zDWsfFRp(Bv3FS bv3FS, androidx.mediarouter.media.LNd998w.N1vNRFSd n1vNRFSd) {
            if (this.oyaOvpOs == n1vNRFSd) {
                fk0tr(oZ7qYn(), 2);
            }
        }

        public final int zPJpxWz(String str) {
            int size = this.ivfTYNl.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (((HicDZW) this.ivfTYNl.get(i10)).eLbhX59K.equals(str)) {
                    return i10;
                }
            }
            return -1;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public final AAnYcst aXYSYCVY;
        public androidx.mediarouter.media.XbU7b eLbhX59K = androidx.mediarouter.media.XbU7b.eLbhX59K;
        public final W7Cnq5 eszJ2B0a;
        public int zDWsfFRp;

        public RFQ3AA8(W7Cnq5 w7Cnq5, AAnYcst aAnYcst) {
            this.eszJ2B0a = w7Cnq5;
            this.aXYSYCVY = aAnYcst;
        }

        public boolean eszJ2B0a(HicDZW hicDZW, int i10, HicDZW hicDZW2, int i11) {
            if ((this.zDWsfFRp & 2) != 0 || hicDZW.gA0EO(this.eLbhX59K)) {
                return true;
            }
            if (W7Cnq5.yxejkub() && hicDZW.sMxPLer() && i10 == 262 && i11 == 3 && hicDZW2 != null) {
                return !hicDZW2.sMxPLer();
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.mediarouter.media.W7Cnq5$W7Cnq5, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0633W7Cnq5 {
        public final int aXYSYCVY;
        public final WeakReference dUI84;
        public final HicDZW eLbhX59K;
        public final androidx.mediarouter.media.LNd998w.N1vNRFSd eszJ2B0a;
        public final HicDZW ivfTYNl;
        public final List osx7Pl0E;
        public final HicDZW zDWsfFRp;
        public kh5243.N1vNRFSd oZ7qYn = null;
        public boolean rjljd6i = false;
        public boolean zPJpxWz = false;

        public C0633W7Cnq5(N1vNRFSd n1vNRFSd, HicDZW hicDZW, androidx.mediarouter.media.LNd998w.N1vNRFSd n1vNRFSd2, int i10, HicDZW hicDZW2, Collection collection) {
            this.dUI84 = new WeakReference(n1vNRFSd);
            this.zDWsfFRp = hicDZW;
            this.eszJ2B0a = n1vNRFSd2;
            this.aXYSYCVY = i10;
            this.eLbhX59K = n1vNRFSd.rtsRj;
            this.ivfTYNl = hicDZW2;
            this.osx7Pl0E = collection != null ? new ArrayList(collection) : null;
            n1vNRFSd.qLLw0g.postDelayed(new Runnable() { // from class: jjxrs.FjjWA4N
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.eLbhX59K();
                }
            }, 15000L);
        }

        public void aXYSYCVY() {
            if (this.rjljd6i || this.zPJpxWz) {
                return;
            }
            this.zPJpxWz = true;
            androidx.mediarouter.media.LNd998w.N1vNRFSd n1vNRFSd = this.eszJ2B0a;
            if (n1vNRFSd != null) {
                n1vNRFSd.rjljd6i(0);
                this.eszJ2B0a.ivfTYNl();
            }
        }

        public void eLbhX59K() {
            kh5243.N1vNRFSd n1vNRFSd;
            W7Cnq5.zDWsfFRp();
            if (this.rjljd6i || this.zPJpxWz) {
                return;
            }
            N1vNRFSd n1vNRFSd2 = (N1vNRFSd) this.dUI84.get();
            if (n1vNRFSd2 == null || n1vNRFSd2.nyeBEo != this || ((n1vNRFSd = this.oZ7qYn) != null && n1vNRFSd.isCancelled())) {
                aXYSYCVY();
                return;
            }
            this.rjljd6i = true;
            n1vNRFSd2.nyeBEo = null;
            osx7Pl0E();
            zDWsfFRp();
        }

        public void ivfTYNl(kh5243.N1vNRFSd n1vNRFSd) {
            N1vNRFSd n1vNRFSd2 = (N1vNRFSd) this.dUI84.get();
            if (n1vNRFSd2 == null || n1vNRFSd2.nyeBEo != this) {
                aXYSYCVY();
                return;
            }
            if (this.oZ7qYn != null) {
                throw new IllegalStateException("future is already set");
            }
            this.oZ7qYn = n1vNRFSd;
            Runnable runnable = new Runnable() { // from class: jjxrs.Ctz0A
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.eLbhX59K();
                }
            };
            final N1vNRFSd.RFQ3AA8 rfq3aa8 = n1vNRFSd2.qLLw0g;
            Objects.requireNonNull(rfq3aa8);
            n1vNRFSd.yxejkub(runnable, new Executor() { // from class: jjxrs.OhhnIqrf
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable2) {
                    rfq3aa8.post(runnable2);
                }
            });
        }

        public final void osx7Pl0E() {
            N1vNRFSd n1vNRFSd = (N1vNRFSd) this.dUI84.get();
            if (n1vNRFSd != null) {
                HicDZW hicDZW = n1vNRFSd.rtsRj;
                HicDZW hicDZW2 = this.eLbhX59K;
                if (hicDZW != hicDZW2) {
                    return;
                }
                n1vNRFSd.qLLw0g.eLbhX59K(263, hicDZW2, this.aXYSYCVY);
                androidx.mediarouter.media.LNd998w.N1vNRFSd n1vNRFSd2 = n1vNRFSd.oyaOvpOs;
                if (n1vNRFSd2 != null) {
                    n1vNRFSd2.rjljd6i(this.aXYSYCVY);
                    n1vNRFSd.oyaOvpOs.ivfTYNl();
                }
                if (!n1vNRFSd.sMxPLer.isEmpty()) {
                    for (androidx.mediarouter.media.LNd998w.N1vNRFSd n1vNRFSd3 : n1vNRFSd.sMxPLer.values()) {
                        n1vNRFSd3.rjljd6i(this.aXYSYCVY);
                        n1vNRFSd3.ivfTYNl();
                    }
                    n1vNRFSd.sMxPLer.clear();
                }
                n1vNRFSd.oyaOvpOs = null;
            }
        }

        public final void zDWsfFRp() {
            N1vNRFSd n1vNRFSd = (N1vNRFSd) this.dUI84.get();
            if (n1vNRFSd == null) {
                return;
            }
            HicDZW hicDZW = this.zDWsfFRp;
            n1vNRFSd.rtsRj = hicDZW;
            n1vNRFSd.oyaOvpOs = this.eszJ2B0a;
            HicDZW hicDZW2 = this.ivfTYNl;
            if (hicDZW2 == null) {
                n1vNRFSd.qLLw0g.eLbhX59K(262, new wodoxfe.N1vNRFSd(this.eLbhX59K, hicDZW), this.aXYSYCVY);
            } else {
                n1vNRFSd.qLLw0g.eLbhX59K(264, new wodoxfe.N1vNRFSd(hicDZW2, hicDZW), this.aXYSYCVY);
            }
            n1vNRFSd.sMxPLer.clear();
            n1vNRFSd.eTQUrp();
            n1vNRFSd.myMyVU();
            List list = this.osx7Pl0E;
            if (list != null) {
                n1vNRFSd.rtsRj.myMyVU(list);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface XbU7b {
        kh5243.N1vNRFSd eszJ2B0a(HicDZW hicDZW, HicDZW hicDZW2);
    }

    public W7Cnq5(Context context) {
        this.eszJ2B0a = context;
    }

    public static int dUI84() {
        N1vNRFSd n1vNRFSd = zDWsfFRp;
        if (n1vNRFSd == null) {
            return 0;
        }
        return n1vNRFSd.q1ORKN();
    }

    public static W7Cnq5 oZ7qYn(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("context must not be null");
        }
        zDWsfFRp();
        if (zDWsfFRp == null) {
            N1vNRFSd n1vNRFSd = new N1vNRFSd(context.getApplicationContext());
            zDWsfFRp = n1vNRFSd;
            n1vNRFSd.egsKh();
        }
        return zDWsfFRp.rJCQt16(context);
    }

    public static boolean uTIfLNK0() {
        N1vNRFSd n1vNRFSd = zDWsfFRp;
        if (n1vNRFSd == null) {
            return false;
        }
        return n1vNRFSd.bsO5Vo();
    }

    public static boolean yxejkub() {
        N1vNRFSd n1vNRFSd = zDWsfFRp;
        if (n1vNRFSd == null) {
            return false;
        }
        return n1vNRFSd.mK94T();
    }

    public static void zDWsfFRp() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalStateException("The media router service must only be accessed on the application's main thread.");
        }
    }

    public void aXYSYCVY(androidx.mediarouter.media.XbU7b xbU7b, AAnYcst aAnYcst, int i10) {
        RFQ3AA8 rfq3aa8;
        boolean z10;
        if (xbU7b == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        if (aAnYcst == null) {
            throw new IllegalArgumentException("callback must not be null");
        }
        zDWsfFRp();
        if (eLbhX59K) {
            xbU7b.toString();
            aAnYcst.toString();
            Integer.toHexString(i10);
        }
        int iIvfTYNl = ivfTYNl(aAnYcst);
        if (iIvfTYNl < 0) {
            rfq3aa8 = new RFQ3AA8(this, aAnYcst);
            this.aXYSYCVY.add(rfq3aa8);
        } else {
            rfq3aa8 = (RFQ3AA8) this.aXYSYCVY.get(iIvfTYNl);
        }
        boolean z11 = true;
        if (i10 != rfq3aa8.zDWsfFRp) {
            rfq3aa8.zDWsfFRp = i10;
            z10 = true;
        } else {
            z10 = false;
        }
        if (rfq3aa8.eLbhX59K.aXYSYCVY(xbU7b)) {
            z11 = z10;
        } else {
            rfq3aa8.eLbhX59K = new androidx.mediarouter.media.XbU7b.MY3jR(rfq3aa8.eLbhX59K).eLbhX59K(xbU7b).zDWsfFRp();
        }
        if (z11) {
            zDWsfFRp.d3penA();
        }
    }

    public void eLbhX59K(HicDZW hicDZW) {
        zDWsfFRp();
        zDWsfFRp.osx7Pl0E(hicDZW);
    }

    public void eszJ2B0a(androidx.mediarouter.media.XbU7b xbU7b, AAnYcst aAnYcst) {
        aXYSYCVY(xbU7b, aAnYcst, 0);
    }

    public final int ivfTYNl(AAnYcst aAnYcst) {
        int size = this.aXYSYCVY.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((RFQ3AA8) this.aXYSYCVY.get(i10)).aXYSYCVY == aAnYcst) {
                return i10;
            }
        }
        return -1;
    }

    public void jAM6dcNA(HicDZW hicDZW) {
        if (hicDZW == null) {
            throw new IllegalArgumentException("route must not be null");
        }
        zDWsfFRp();
        if (eLbhX59K) {
            hicDZW.toString();
        }
        zDWsfFRp.fk0tr(hicDZW, 3);
    }

    public void mTWLV(AAnYcst aAnYcst) {
        if (aAnYcst == null) {
            throw new IllegalArgumentException("callback must not be null");
        }
        zDWsfFRp();
        if (eLbhX59K) {
            aAnYcst.toString();
        }
        int iIvfTYNl = ivfTYNl(aAnYcst);
        if (iIvfTYNl >= 0) {
            this.aXYSYCVY.remove(iIvfTYNl);
            zDWsfFRp.d3penA();
        }
    }

    public HicDZW osx7Pl0E() {
        zDWsfFRp();
        return zDWsfFRp.uTIfLNK0();
    }

    public void oyaOvpOs(int i10) {
        if (i10 < 0 || i10 > 3) {
            throw new IllegalArgumentException("Unsupported reason to unselect route");
        }
        zDWsfFRp();
        HicDZW hicDZWOZ7qYn = zDWsfFRp.oZ7qYn();
        if (zDWsfFRp.oyaOvpOs() != hicDZWOZ7qYn) {
            zDWsfFRp.fk0tr(hicDZWOZ7qYn, i10);
        }
    }

    public HicDZW q1ORKN() {
        zDWsfFRp();
        return zDWsfFRp.oyaOvpOs();
    }

    public List qLLw0g() {
        zDWsfFRp();
        return zDWsfFRp.rtsRj();
    }

    public void rJCQt16(HicDZW hicDZW) {
        zDWsfFRp();
        zDWsfFRp.wtGiK9b(hicDZW);
    }

    public MediaSessionCompat.Token rjljd6i() {
        return zDWsfFRp.yxejkub();
    }

    public void rtsRj(HicDZW hicDZW) {
        zDWsfFRp();
        zDWsfFRp.ceTXybVl(hicDZW);
    }

    public boolean uYRSwDm(androidx.mediarouter.media.XbU7b xbU7b, int i10) {
        if (xbU7b == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        zDWsfFRp();
        return zDWsfFRp.sMxPLer(xbU7b, i10);
    }

    public UhFXwfhx zPJpxWz() {
        zDWsfFRp();
        return zDWsfFRp.jAM6dcNA();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AAnYcst {
        public void q1ORKN(W7Cnq5 w7Cnq5, HicDZW hicDZW, int i10) {
            qLLw0g(w7Cnq5, hicDZW);
        }

        public void rjljd6i(W7Cnq5 w7Cnq5, HicDZW hicDZW, int i10) {
            oZ7qYn(w7Cnq5, hicDZW);
        }

        public void zPJpxWz(W7Cnq5 w7Cnq5, HicDZW hicDZW, int i10, HicDZW hicDZW2) {
            rjljd6i(w7Cnq5, hicDZW, i10);
        }

        public void aXYSYCVY(W7Cnq5 w7Cnq5, GU39Hcg gU39Hcg) {
        }

        public void dUI84(W7Cnq5 w7Cnq5, HicDZW hicDZW) {
        }

        public void eLbhX59K(W7Cnq5 w7Cnq5, GU39Hcg gU39Hcg) {
        }

        public void eszJ2B0a(W7Cnq5 w7Cnq5, GU39Hcg gU39Hcg) {
        }

        public void ivfTYNl(W7Cnq5 w7Cnq5, HicDZW hicDZW) {
        }

        public void oZ7qYn(W7Cnq5 w7Cnq5, HicDZW hicDZW) {
        }

        public void osx7Pl0E(W7Cnq5 w7Cnq5, HicDZW hicDZW) {
        }

        public void qLLw0g(W7Cnq5 w7Cnq5, HicDZW hicDZW) {
        }

        public void uTIfLNK0(W7Cnq5 w7Cnq5, HicDZW hicDZW) {
        }

        public void zDWsfFRp(W7Cnq5 w7Cnq5, HicDZW hicDZW) {
        }
    }
}
