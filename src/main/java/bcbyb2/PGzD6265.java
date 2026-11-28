package bcbyb2;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.accounts.AuthenticatorException;
import android.accounts.OperationCanceledException;
import android.content.Context;
import java.io.IOException;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import net.one97.storefront.view.customviews.bonusextension.BonusExtensionDefaults;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class PGzD6265 extends IoNC2g6m {
    public long dUI84;
    public long eLbhX59K;
    public AccountManager ivfTYNl;
    public Boolean osx7Pl0E;
    public String zDWsfFRp;

    public PGzD6265(RwTuuqnz rwTuuqnz) {
        super(rwTuuqnz);
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ LNd998w aXYSYCVY() {
        return super.aXYSYCVY();
    }

    public final void bsO5Vo() {
        q1ORKN();
        this.osx7Pl0E = null;
        this.dUI84 = 0L;
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ O4dWSEah dUI84() {
        return super.dUI84();
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ GU39Hcg eLbhX59K() {
        return super.eLbhX59K();
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ Xz7dCg ivfTYNl() {
        return super.ivfTYNl();
    }

    @Override // bcbyb2.IoNC2g6m
    public final boolean jAM6dcNA() {
        Calendar calendar = Calendar.getInstance();
        this.eLbhX59K = TimeUnit.MINUTES.convert(calendar.get(15) + calendar.get(16), TimeUnit.MILLISECONDS);
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        Locale locale2 = Locale.ENGLISH;
        this.zDWsfFRp = language.toLowerCase(locale2) + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + locale.getCountry().toLowerCase(locale2);
        return false;
    }

    public final String n84TFkA9() {
        uYRSwDm();
        return this.zDWsfFRp;
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ UmEcNy oZ7qYn() {
        return super.oZ7qYn();
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ JWMyM osx7Pl0E() {
        return super.osx7Pl0E();
    }

    public final long oyaOvpOs() {
        uYRSwDm();
        return this.eLbhX59K;
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ void q1ORKN() {
        super.q1ORKN();
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ DbVfpSJ qLLw0g() {
        return super.qLLw0g();
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ void rjljd6i() {
        super.rjljd6i();
    }

    public final long rtsRj() {
        q1ORKN();
        return this.dUI84;
    }

    public final boolean sMxPLer() {
        q1ORKN();
        long jCurrentTimeMillis = zzb().currentTimeMillis();
        if (jCurrentTimeMillis - this.dUI84 > BonusExtensionDefaults.MILLIS_PER_DAY) {
            this.osx7Pl0E = null;
        }
        Boolean bool = this.osx7Pl0E;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (fc6oya3h.RFQ3AA8.eszJ2B0a(zza(), "android.permission.GET_ACCOUNTS") != 0) {
            dUI84().myMyVU().eszJ2B0a("Permission error checking for dasher/unicorn accounts");
            this.dUI84 = jCurrentTimeMillis;
            this.osx7Pl0E = Boolean.FALSE;
            return false;
        }
        if (this.ivfTYNl == null) {
            this.ivfTYNl = AccountManager.get(zza());
        }
        try {
            Account[] result = this.ivfTYNl.getAccountsByTypeAndFeatures(p497q7.SFMiYa.PKG_NAME_GOGGLE, new String[]{"service_HOSTED"}, null, null).getResult();
            if (result != null && result.length > 0) {
                this.osx7Pl0E = Boolean.TRUE;
                this.dUI84 = jCurrentTimeMillis;
                return true;
            }
            Account[] result2 = this.ivfTYNl.getAccountsByTypeAndFeatures(p497q7.SFMiYa.PKG_NAME_GOGGLE, new String[]{"service_uca"}, null, null).getResult();
            if (result2 != null && result2.length > 0) {
                this.osx7Pl0E = Boolean.TRUE;
                this.dUI84 = jCurrentTimeMillis;
                return true;
            }
            this.dUI84 = jCurrentTimeMillis;
            this.osx7Pl0E = Boolean.FALSE;
            return false;
        } catch (AuthenticatorException e10) {
            e = e10;
            dUI84().z3luKc().aXYSYCVY("Exception checking account types", e);
        } catch (OperationCanceledException e11) {
            e = e11;
            dUI84().z3luKc().aXYSYCVY("Exception checking account types", e);
        } catch (IOException e12) {
            e = e12;
            dUI84().z3luKc().aXYSYCVY("Exception checking account types", e);
        }
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ PGzD6265 zDWsfFRp() {
        return super.zDWsfFRp();
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ void zPJpxWz() {
        super.zPJpxWz();
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ Context zza() {
        return super.zza();
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ an89d.XbU7b zzb() {
        return super.zzb();
    }
}
