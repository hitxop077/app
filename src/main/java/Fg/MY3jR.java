package Fg;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import fc6oya3h.RFQ3AA8;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.R;
import net.one97.paytm.packageScanner.RemoteAppDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class MY3jR extends RecyclerView.GU39Hcg {
    public final Context njNibPNp;
    public final ArrayList vo5p9AUA;

    /* JADX INFO: renamed from: Fg.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public final class C0044MY3jR extends RecyclerView.GMtmhHQ {
        public final /* synthetic */ MY3jR gmzPK;
        public TextView njNibPNp;
        public ImageView vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0044MY3jR(MY3jR mY3jR, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.gmzPK = mY3jR;
            View viewFindViewById = itemView.findViewById(R.id.app_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.njNibPNp = (TextView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R.id.app_icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.vo5p9AUA = (ImageView) viewFindViewById2;
        }

        public final void n84TFkA9(RemoteAppDataModel appDataModel) {
            Intrinsics.checkNotNullParameter(appDataModel, "appDataModel");
            TextView textView = this.njNibPNp;
            String appName = this.gmzPK.getAppName(appDataModel.getPckg_name());
            if (appName == null) {
                appName = appDataModel.getPckg_name();
            }
            textView.setText(appName);
            this.vo5p9AUA.setImageDrawable(this.gmzPK.qLLw0g(appDataModel.getPckg_name()));
        }
    }

    public MY3jR(Context context, ArrayList arrayList) {
        this.njNibPNp = context;
        this.vo5p9AUA = arrayList;
    }

    public final String getAppName(String str) {
        CharSequence applicationLabel;
        PackageManager packageManager;
        PackageManager packageManager2;
        try {
            Context context = this.njNibPNp;
            ApplicationInfo applicationInfo = (context == null || (packageManager2 = context.getPackageManager()) == null) ? null : packageManager2.getApplicationInfo(str, 0);
            Context context2 = this.njNibPNp;
            if (context2 == null || (packageManager = context2.getPackageManager()) == null) {
                applicationLabel = null;
            } else {
                Intrinsics.checkNotNull(applicationInfo);
                applicationLabel = packageManager.getApplicationLabel(applicationInfo);
            }
            return String.valueOf(applicationLabel);
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        ArrayList arrayList = this.vo5p9AUA;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(C0044MY3jR holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ArrayList arrayList = this.vo5p9AUA;
        RemoteAppDataModel remoteAppDataModel = arrayList != null ? (RemoteAppDataModel) arrayList.get(i10) : null;
        if (remoteAppDataModel == null || this.njNibPNp == null) {
            return;
        }
        holder.n84TFkA9(remoteAppDataModel);
    }

    public final Drawable qLLw0g(String str) {
        PackageManager packageManager;
        try {
            Context context = this.njNibPNp;
            if (context == null || (packageManager = context.getPackageManager()) == null) {
                return null;
            }
            return packageManager.getApplicationIcon(str);
        } catch (Exception e10) {
            e10.getMessage();
            Context context2 = this.njNibPNp;
            if (context2 != null) {
                return RFQ3AA8.osx7Pl0E(context2, R.drawable.placeholder_quick_default);
            }
            return null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public C0044MY3jR onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.remote_app_layout, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new C0044MY3jR(this, viewInflate);
    }

    public final void updateList(ArrayList arrayList) {
        if (arrayList != null) {
            ArrayList arrayList2 = this.vo5p9AUA;
            if (arrayList2 != null) {
                arrayList2.clear();
            }
            ArrayList arrayList3 = this.vo5p9AUA;
            if (arrayList3 != null) {
                arrayList3.addAll(arrayList);
            }
            notifyDataSetChanged();
        }
    }
}
