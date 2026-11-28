package ypmo8tp;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GMtmhHQ implements Iterable {
    public final ArrayList njNibPNp = new ArrayList();
    public final Context vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public interface MY3jR {
        Intent getSupportParentActivityIntent();
    }

    public GMtmhHQ(Context context) {
        this.vo5p9AUA = context;
    }

    public static GMtmhHQ dUI84(Context context) {
        return new GMtmhHQ(context);
    }

    public GMtmhHQ aXYSYCVY(Intent intent) {
        this.njNibPNp.add(intent);
        return this;
    }

    public void c1pvtY(Bundle bundle) {
        if (this.njNibPNp.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        Intent[] intentArr = (Intent[]) this.njNibPNp.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        if (fc6oya3h.RFQ3AA8.mTWLV(this.vo5p9AUA, intentArr, bundle)) {
            return;
        }
        Intent intent = new Intent(intentArr[intentArr.length - 1]);
        intent.addFlags(268435456);
        this.vo5p9AUA.startActivity(intent);
    }

    public GMtmhHQ eLbhX59K(Intent intent) {
        ComponentName component = intent.getComponent();
        if (component == null) {
            component = intent.resolveActivity(this.vo5p9AUA.getPackageManager());
        }
        if (component != null) {
            ivfTYNl(component);
        }
        aXYSYCVY(intent);
        return this;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.njNibPNp.iterator();
    }

    public GMtmhHQ ivfTYNl(ComponentName componentName) {
        int size = this.njNibPNp.size();
        try {
            Intent intentAXYSYCVY = Gyx10a.aXYSYCVY(this.vo5p9AUA, componentName);
            while (intentAXYSYCVY != null) {
                this.njNibPNp.add(size, intentAXYSYCVY);
                intentAXYSYCVY = Gyx10a.aXYSYCVY(this.vo5p9AUA, intentAXYSYCVY.getComponent());
            }
            return this;
        } catch (PackageManager.NameNotFoundException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public PendingIntent mTWLV(int i10, int i11, Bundle bundle) {
        if (this.njNibPNp.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot getPendingIntent");
        }
        Intent[] intentArr = (Intent[]) this.njNibPNp.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        return PendingIntent.getActivities(this.vo5p9AUA, i10, intentArr, i11, bundle);
    }

    public int q1ORKN() {
        return this.njNibPNp.size();
    }

    public Intent qLLw0g(int i10) {
        return (Intent) this.njNibPNp.get(i10);
    }

    public void sMxPLer() {
        c1pvtY(null);
    }

    public PendingIntent yxejkub(int i10, int i11) {
        return mTWLV(i10, i11, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GMtmhHQ zDWsfFRp(Activity activity) {
        Intent supportParentActivityIntent = activity instanceof MY3jR ? ((MY3jR) activity).getSupportParentActivityIntent() : null;
        if (supportParentActivityIntent == null) {
            supportParentActivityIntent = Gyx10a.eszJ2B0a(activity);
        }
        if (supportParentActivityIntent != null) {
            ComponentName component = supportParentActivityIntent.getComponent();
            if (component == null) {
                component = supportParentActivityIntent.resolveActivity(this.vo5p9AUA.getPackageManager());
            }
            ivfTYNl(component);
            aXYSYCVY(supportParentActivityIntent);
        }
        return this;
    }
}
