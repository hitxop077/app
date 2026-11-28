package ypmo8tp;

import android.app.Activity;
import android.content.ClipData;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.net.Uri;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AliKj1I {

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public final Intent aXYSYCVY;
        public ArrayList dUI84;
        public CharSequence eLbhX59K;
        public final Context eszJ2B0a;
        public ArrayList ivfTYNl;
        public ArrayList osx7Pl0E;
        public ArrayList zDWsfFRp;

        public MY3jR(Context context) {
            Activity activity;
            this.eszJ2B0a = (Context) wodoxfe.HicDZW.dUI84(context);
            Intent action = new Intent().setAction("android.intent.action.SEND");
            this.aXYSYCVY = action;
            action.putExtra("androidx.core.app.EXTRA_CALLING_PACKAGE", context.getPackageName());
            action.putExtra("android.support.v4.app.EXTRA_CALLING_PACKAGE", context.getPackageName());
            action.addFlags(524288);
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    activity = null;
                    break;
                } else {
                    if (context instanceof Activity) {
                        activity = (Activity) context;
                        break;
                    }
                    context = ((ContextWrapper) context).getBaseContext();
                }
            }
            if (activity != null) {
                ComponentName componentName = activity.getComponentName();
                this.aXYSYCVY.putExtra("androidx.core.app.EXTRA_CALLING_ACTIVITY", componentName);
                this.aXYSYCVY.putExtra("android.support.v4.app.EXTRA_CALLING_ACTIVITY", componentName);
            }
        }

        public static MY3jR zDWsfFRp(Activity activity) {
            return new MY3jR(activity);
        }

        public final void aXYSYCVY(String str, ArrayList arrayList) {
            String[] stringArrayExtra = this.aXYSYCVY.getStringArrayExtra(str);
            int length = stringArrayExtra != null ? stringArrayExtra.length : 0;
            String[] strArr = new String[arrayList.size() + length];
            arrayList.toArray(strArr);
            if (stringArrayExtra != null) {
                System.arraycopy(stringArrayExtra, 0, strArr, arrayList.size(), length);
            }
            this.aXYSYCVY.putExtra(str, strArr);
        }

        public MY3jR dUI84(Uri uri) {
            this.dUI84 = null;
            if (uri != null) {
                eszJ2B0a(uri);
            }
            return this;
        }

        public Intent eLbhX59K() {
            return Intent.createChooser(ivfTYNl(), this.eLbhX59K);
        }

        public MY3jR eszJ2B0a(Uri uri) {
            if (this.dUI84 == null) {
                this.dUI84 = new ArrayList();
            }
            this.dUI84.add(uri);
            return this;
        }

        public Intent ivfTYNl() {
            ArrayList arrayList = this.zDWsfFRp;
            if (arrayList != null) {
                aXYSYCVY("android.intent.extra.EMAIL", arrayList);
                this.zDWsfFRp = null;
            }
            ArrayList arrayList2 = this.ivfTYNl;
            if (arrayList2 != null) {
                aXYSYCVY("android.intent.extra.CC", arrayList2);
                this.ivfTYNl = null;
            }
            ArrayList arrayList3 = this.osx7Pl0E;
            if (arrayList3 != null) {
                aXYSYCVY("android.intent.extra.BCC", arrayList3);
                this.osx7Pl0E = null;
            }
            ArrayList arrayList4 = this.dUI84;
            if (arrayList4 == null || arrayList4.size() <= 1) {
                this.aXYSYCVY.setAction("android.intent.action.SEND");
                ArrayList arrayList5 = this.dUI84;
                if (arrayList5 == null || arrayList5.isEmpty()) {
                    this.aXYSYCVY.removeExtra("android.intent.extra.STREAM");
                    this.aXYSYCVY.setClipData(null);
                    Intent intent = this.aXYSYCVY;
                    intent.setFlags(intent.getFlags() & (-2));
                } else {
                    this.aXYSYCVY.putExtra("android.intent.extra.STREAM", (Parcelable) this.dUI84.get(0));
                    AliKj1I.eszJ2B0a(this.aXYSYCVY, this.dUI84);
                }
            } else {
                this.aXYSYCVY.setAction("android.intent.action.SEND_MULTIPLE");
                this.aXYSYCVY.putParcelableArrayListExtra("android.intent.extra.STREAM", this.dUI84);
                AliKj1I.eszJ2B0a(this.aXYSYCVY, this.dUI84);
            }
            return this.aXYSYCVY;
        }

        public MY3jR oZ7qYn(String str) {
            this.aXYSYCVY.putExtra("android.intent.extra.SUBJECT", str);
            return this;
        }

        public MY3jR osx7Pl0E(CharSequence charSequence) {
            this.eLbhX59K = charSequence;
            return this;
        }

        public MY3jR rjljd6i(CharSequence charSequence) {
            this.aXYSYCVY.putExtra("android.intent.extra.TEXT", charSequence);
            return this;
        }

        public MY3jR zPJpxWz(String str) {
            this.aXYSYCVY.setType(str);
            return this;
        }
    }

    public static void eszJ2B0a(Intent intent, ArrayList arrayList) {
        ClipData clipData = new ClipData(null, new String[]{intent.getType()}, new ClipData.Item(intent.getCharSequenceExtra("android.intent.extra.TEXT"), intent.getStringExtra("android.intent.extra.HTML_TEXT"), null, (Uri) arrayList.get(0)));
        int size = arrayList.size();
        for (int i10 = 1; i10 < size; i10++) {
            clipData.addItem(new ClipData.Item((Uri) arrayList.get(i10)));
        }
        intent.setClipData(clipData);
        intent.addFlags(1);
    }
}
