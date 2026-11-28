package p005a1;

import S0.AXWzg4r;
import S0.O5Z56VT6;
import android.app.ListActivity;
import android.content.Context;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 extends AsyncTask {
    public static final String[] aXYSYCVY = {"com.google.android.apps."};
    public static final String[] eLbhX59K = {"com.android.", "android", "com.google.android.", "com.htc"};
    public final ListActivity eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends ArrayAdapter {
        public final /* synthetic */ List njNibPNp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Context context, int i10, int i11, List list, List list2) {
            super(context, i10, i11, list);
            this.njNibPNp = list2;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            View view2 = super.getView(i10, view, viewGroup);
            Drawable drawableOsx7Pl0E = ((p005a1.MY3jR) this.njNibPNp.get(i10)).osx7Pl0E();
            if (drawableOsx7Pl0E != null) {
                ((ImageView) view2.findViewById(O5Z56VT6.app_picker_list_item_icon)).setImageDrawable(drawableOsx7Pl0E);
            }
            return view2;
        }
    }

    public RFQ3AA8(ListActivity listActivity) {
        this.eszJ2B0a = listActivity;
    }

    public static boolean aXYSYCVY(String str) {
        if (str == null) {
            return true;
        }
        for (String str2 : aXYSYCVY) {
            if (str.startsWith(str2)) {
                return false;
            }
        }
        for (String str3 : eLbhX59K) {
            if (str.startsWith(str3)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(List list) {
        this.eszJ2B0a.setListAdapter(new MY3jR(this.eszJ2B0a, AXWzg4r.app_picker_list_item, O5Z56VT6.app_picker_list_item_label, list, list));
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public List doInBackground(Object... objArr) {
        ArrayList arrayList = new ArrayList();
        PackageManager packageManager = this.eszJ2B0a.getPackageManager();
        for (PackageItemInfo packageItemInfo : packageManager.getInstalledApplications(0)) {
            String str = packageItemInfo.packageName;
            if (!aXYSYCVY(str)) {
                CharSequence charSequenceLoadLabel = packageItemInfo.loadLabel(packageManager);
                Drawable drawableLoadIcon = packageItemInfo.loadIcon(packageManager);
                if (charSequenceLoadLabel != null) {
                    arrayList.add(new p005a1.MY3jR(str, charSequenceLoadLabel.toString(), drawableLoadIcon));
                }
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }
}
