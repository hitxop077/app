package f5zilcb;

import android.accounts.Account;
import android.view.View;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w {
    public final Set aXYSYCVY;
    public final String dUI84;
    public final Set eLbhX59K;
    public final Account eszJ2B0a;
    public final int ivfTYNl;
    public final String oZ7qYn;
    public final View osx7Pl0E;
    public final g0f7s.MY3jR rjljd6i;
    public final Map zDWsfFRp;
    public Integer zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public androidx.collection.AAnYcst aXYSYCVY;
        public String eLbhX59K;
        public Account eszJ2B0a;
        public final g0f7s.MY3jR ivfTYNl = g0f7s.MY3jR.i2VlO;
        public String zDWsfFRp;

        public MY3jR aXYSYCVY(String str) {
            this.eLbhX59K = str;
            return this;
        }

        public final MY3jR eLbhX59K(Collection collection) {
            if (this.aXYSYCVY == null) {
                this.aXYSYCVY = new androidx.collection.AAnYcst();
            }
            this.aXYSYCVY.addAll(collection);
            return this;
        }

        public LNd998w eszJ2B0a() {
            return new LNd998w(this.eszJ2B0a, this.aXYSYCVY, null, 0, null, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, false);
        }

        public final MY3jR ivfTYNl(String str) {
            this.zDWsfFRp = str;
            return this;
        }

        public final MY3jR zDWsfFRp(Account account) {
            this.eszJ2B0a = account;
            return this;
        }
    }

    public LNd998w(Account account, Set set, Map map, int i10, View view, String str, String str2, g0f7s.MY3jR mY3jR, boolean z10) {
        this.eszJ2B0a = account;
        Set setUnmodifiableSet = set == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(set);
        this.aXYSYCVY = setUnmodifiableSet;
        map = map == null ? Collections.EMPTY_MAP : map;
        this.zDWsfFRp = map;
        this.osx7Pl0E = view;
        this.ivfTYNl = i10;
        this.dUI84 = str;
        this.oZ7qYn = str2;
        this.rjljd6i = mY3jR == null ? g0f7s.MY3jR.i2VlO : mY3jR;
        HashSet hashSet = new HashSet(setUnmodifiableSet);
        Iterator it2 = map.values().iterator();
        if (it2.hasNext()) {
            android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
            throw null;
        }
        this.eLbhX59K = Collections.unmodifiableSet(hashSet);
    }

    public String aXYSYCVY() {
        Account account = this.eszJ2B0a;
        if (account != null) {
            return account.name;
        }
        return null;
    }

    public Set dUI84() {
        return this.aXYSYCVY;
    }

    public Account eLbhX59K() {
        Account account = this.eszJ2B0a;
        return account != null ? account : new Account("<<default account>>", p497q7.SFMiYa.PKG_NAME_GOGGLE);
    }

    public Account eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public Set ivfTYNl(com.google.android.gms.common.api.MY3jR mY3jR) {
        android.support.v4.media.MY3jR.eszJ2B0a(this.zDWsfFRp.get(mY3jR));
        return this.aXYSYCVY;
    }

    public final g0f7s.MY3jR oZ7qYn() {
        return this.rjljd6i;
    }

    public String osx7Pl0E() {
        return this.dUI84;
    }

    public final void q1ORKN(Integer num) {
        this.zPJpxWz = num;
    }

    public final Map qLLw0g() {
        return this.zDWsfFRp;
    }

    public final Integer rjljd6i() {
        return this.zPJpxWz;
    }

    public Set zDWsfFRp() {
        return this.eLbhX59K;
    }

    public final String zPJpxWz() {
        return this.oZ7qYn;
    }
}
