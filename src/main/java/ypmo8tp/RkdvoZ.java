package ypmo8tp;

import android.app.Person;
import android.os.Bundle;
import android.os.PersistableBundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.Objects;
import net.one97.storefront.utils.ItemViewHolderFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class RkdvoZ {
    public IconCompat aXYSYCVY;
    public String eLbhX59K;
    public CharSequence eszJ2B0a;
    public boolean ivfTYNl;
    public boolean osx7Pl0E;
    public String zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public static Person eszJ2B0a(RkdvoZ rkdvoZ) {
            return new Person.Builder().setName(rkdvoZ.eLbhX59K()).setIcon(rkdvoZ.eszJ2B0a() != null ? rkdvoZ.eszJ2B0a().bsO5Vo() : null).setUri(rkdvoZ.zDWsfFRp()).setKey(rkdvoZ.aXYSYCVY()).setBot(rkdvoZ.ivfTYNl()).setImportant(rkdvoZ.osx7Pl0E()).build();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static PersistableBundle eszJ2B0a(RkdvoZ rkdvoZ) {
            PersistableBundle persistableBundle = new PersistableBundle();
            CharSequence charSequence = rkdvoZ.eszJ2B0a;
            persistableBundle.putString("name", charSequence != null ? charSequence.toString() : null);
            persistableBundle.putString("uri", rkdvoZ.eLbhX59K);
            persistableBundle.putString("key", rkdvoZ.zDWsfFRp);
            persistableBundle.putBoolean("isBot", rkdvoZ.ivfTYNl);
            persistableBundle.putBoolean("isImportant", rkdvoZ.osx7Pl0E);
            return persistableBundle;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 {
        public IconCompat aXYSYCVY;
        public String eLbhX59K;
        public CharSequence eszJ2B0a;
        public boolean ivfTYNl;
        public boolean osx7Pl0E;
        public String zDWsfFRp;

        public RFQ3AA8 aXYSYCVY(IconCompat iconCompat) {
            this.aXYSYCVY = iconCompat;
            return this;
        }

        public RFQ3AA8 eLbhX59K(CharSequence charSequence) {
            this.eszJ2B0a = charSequence;
            return this;
        }

        public RkdvoZ eszJ2B0a() {
            return new RkdvoZ(this);
        }
    }

    public RkdvoZ(RFQ3AA8 rfq3aa8) {
        this.eszJ2B0a = rfq3aa8.eszJ2B0a;
        this.aXYSYCVY = rfq3aa8.aXYSYCVY;
        this.eLbhX59K = rfq3aa8.eLbhX59K;
        this.zDWsfFRp = rfq3aa8.zDWsfFRp;
        this.ivfTYNl = rfq3aa8.ivfTYNl;
        this.osx7Pl0E = rfq3aa8.osx7Pl0E;
    }

    public String aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public String dUI84() {
        String str = this.eLbhX59K;
        if (str != null) {
            return str;
        }
        if (this.eszJ2B0a == null) {
            return "";
        }
        return "name:" + ((Object) this.eszJ2B0a);
    }

    public CharSequence eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof RkdvoZ)) {
            return false;
        }
        RkdvoZ rkdvoZ = (RkdvoZ) obj;
        String strAXYSYCVY = aXYSYCVY();
        String strAXYSYCVY2 = rkdvoZ.aXYSYCVY();
        if (strAXYSYCVY == null && strAXYSYCVY2 == null) {
            return Objects.equals(Objects.toString(eLbhX59K()), Objects.toString(rkdvoZ.eLbhX59K())) && Objects.equals(zDWsfFRp(), rkdvoZ.zDWsfFRp()) && Boolean.valueOf(ivfTYNl()).equals(Boolean.valueOf(rkdvoZ.ivfTYNl())) && Boolean.valueOf(osx7Pl0E()).equals(Boolean.valueOf(rkdvoZ.osx7Pl0E()));
        }
        return Objects.equals(strAXYSYCVY, strAXYSYCVY2);
    }

    public IconCompat eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        String strAXYSYCVY = aXYSYCVY();
        return strAXYSYCVY != null ? strAXYSYCVY.hashCode() : Objects.hash(eLbhX59K(), zDWsfFRp(), Boolean.valueOf(ivfTYNl()), Boolean.valueOf(osx7Pl0E()));
    }

    public boolean ivfTYNl() {
        return this.ivfTYNl;
    }

    public Person oZ7qYn() {
        return AAnYcst.eszJ2B0a(this);
    }

    public boolean osx7Pl0E() {
        return this.osx7Pl0E;
    }

    public Bundle rjljd6i() {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("name", this.eszJ2B0a);
        IconCompat iconCompat = this.aXYSYCVY;
        bundle.putBundle(ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON, iconCompat != null ? iconCompat.n84TFkA9() : null);
        bundle.putString("uri", this.eLbhX59K);
        bundle.putString("key", this.zDWsfFRp);
        bundle.putBoolean("isBot", this.ivfTYNl);
        bundle.putBoolean("isImportant", this.osx7Pl0E);
        return bundle;
    }

    public String zDWsfFRp() {
        return this.eLbhX59K;
    }

    public PersistableBundle zPJpxWz() {
        return MY3jR.eszJ2B0a(this);
    }
}
