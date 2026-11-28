package com.paytmbank.walletnew;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.passbook.toll_kotlin.imported.PassageHistoryDetail;
import easypay.manager.Constants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MPwmFsf implements HQRREN, SKLHgO6 {
    public static final MY3jR pz7TsV = new MY3jR(null);
    public int fdmP9GD;
    public final List gmzPK;
    public final HIlq5 njNibPNp;
    public final Pajtr vo5p9AUA;
    public final Activity vskcqLTQ;
    public boolean xINpNt2d;
    public boolean zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public MPwmFsf(HIlq5 model, Pajtr view, Activity activity) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.njNibPNp = model;
        this.vo5p9AUA = view;
        this.gmzPK = new ArrayList();
        this.vskcqLTQ = activity;
    }

    public final Bitmap aXYSYCVY() {
        return this.njNibPNp.eszJ2B0a();
    }

    public final int dUI84() {
        List list = this.gmzPK;
        Intrinsics.checkNotNull(list);
        return list.size();
    }

    public final String eLbhX59K(String str) {
        return !TextUtils.isEmpty(str) ? this.njNibPNp.osx7Pl0E(str) : this.njNibPNp.osx7Pl0E(q1ORKN());
    }

    public final int eszJ2B0a(int i10) {
        int i11 = this.fdmP9GD;
        if (i11 != 0) {
            return i11;
        }
        DisplayMetrics displayMetrics = this.njNibPNp.ivfTYNl().getResources().getDisplayMetrics();
        Intrinsics.checkNotNullExpressionValue(displayMetrics, "getDisplayMetrics(...)");
        int iRound = Math.round(i10 * (displayMetrics.xdpi / Constants.ACTION_NB_PREVIOUS_BTN_CLICKED));
        this.fdmP9GD = iRound;
        return iRound;
    }

    @Override // com.paytmbank.walletnew.HQRREN
    /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
    public void onResponse(PBNetworkDataModel pBNetworkDataModel) {
        this.vo5p9AUA.b();
        if (pBNetworkDataModel == null || !(pBNetworkDataModel instanceof CkkwHOY)) {
            return;
        }
        CkkwHOY ckkwHOY = (CkkwHOY) pBNetworkDataModel;
        if (TextUtils.isEmpty(ckkwHOY.getStatus())) {
            return;
        }
        if (!StringsKt.equals(ckkwHOY.getStatus(), "SUCCESS", true)) {
            this.vo5p9AUA.xtDvlagA(this.njNibPNp.oZ7qYn(), ckkwHOY.getStatusMessage());
            return;
        }
        List entryModelList = ckkwHOY.getEntryModelList();
        osx7Pl0E(entryModelList);
        Intrinsics.checkNotNull(entryModelList);
        if (entryModelList.size() < 20) {
            this.zYD7SXW6 = false;
        } else {
            this.zYD7SXW6 = true;
        }
    }

    public final boolean jAM6dcNA() {
        List list = this.gmzPK;
        Intrinsics.checkNotNull(list);
        return list.isEmpty();
    }

    public final boolean mTWLV() {
        return this.zYD7SXW6;
    }

    public final String oZ7qYn(int i10) {
        List list;
        if (i10 < 0 || (list = this.gmzPK) == null || list.size() <= 0) {
            return "";
        }
        String strMK94T = p497q7.Lx1jI.mK94T(qLLw0g(i10).getTxnDateTime(), "yyyy-MM-dd'T'HH:mm:ss", "MMMM yyyy");
        Intrinsics.checkNotNullExpressionValue(strMK94T, "formatDate(...)");
        this.vo5p9AUA.f(strMK94T);
        return strMK94T;
    }

    @Override // com.paytmbank.walletnew.SKLHgO6
    public void onErrorResponse(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
        this.vo5p9AUA.b();
        this.vo5p9AUA.yFlnvGrD(pBNetworkCustomError);
    }

    public final void osx7Pl0E(List list) {
        if (list != null) {
            List list2 = this.gmzPK;
            Intrinsics.checkNotNull(list2);
            int size = list2.size();
            this.gmzPK.addAll(list);
            this.vo5p9AUA.htsFy(size, this.gmzPK.size());
        }
    }

    public final String q1ORKN() {
        return this.njNibPNp.rjljd6i();
    }

    public final HpuKe qLLw0g(int i10) {
        List list = this.gmzPK;
        Intrinsics.checkNotNull(list);
        return (HpuKe) list.get(i10);
    }

    public final void rJCQt16() {
        String bankSSOToken = PassbookHelper.getImplListener().getBankSSOToken();
        if ((bankSSOToken != null ? com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken) : null) == null) {
            return;
        }
        MwFCYRl mwFCYRlAXYSYCVY = this.njNibPNp.aXYSYCVY(20, dUI84(), this, this);
        if (!p497q7.Lx1jI.eGN7m5(this.vskcqLTQ.getApplicationContext())) {
            this.vo5p9AUA.b();
            this.vo5p9AUA.x2wCHV(mwFCYRlAXYSYCVY);
        } else {
            this.vo5p9AUA.a();
            if (mwFCYRlAXYSYCVY != null) {
                HTkVBZ3.eszJ2B0a(this.vskcqLTQ.getApplicationContext()).aXYSYCVY(mwFCYRlAXYSYCVY);
            }
            this.xINpNt2d = true;
        }
    }

    public final String rjljd6i(String str) {
        return this.njNibPNp.zPJpxWz(str);
    }

    public final void rtsRj() {
        this.vo5p9AUA.qOG2riO();
    }

    public final String uTIfLNK0() {
        return this.njNibPNp.rjljd6i();
    }

    public final String uYRSwDm(String str) {
        return this.njNibPNp.eLbhX59K(str);
    }

    public final void yxejkub(int i10) {
        Intent intent = new Intent(this.njNibPNp.ivfTYNl(), (Class<?>) PassageHistoryDetail.class);
        List list = this.gmzPK;
        Intrinsics.checkNotNull(list);
        intent.putExtra("passageHistoryModel", (Serializable) list.get(i10));
        this.njNibPNp.ivfTYNl().startActivity(intent);
    }

    public final String zDWsfFRp(String str, String str2) {
        return this.njNibPNp.zDWsfFRp(str, str2);
    }

    public final int zPJpxWz(String str) {
        return this.njNibPNp.dUI84(str);
    }
}
