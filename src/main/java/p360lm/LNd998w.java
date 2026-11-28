package p360lm;

import Ml.JQAVH;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.DownloadManager;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.google.gson.JsonObject;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.io.File;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryAction;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryActionURLParams;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.locale.storage.LocaleDBContract;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.recharge.Gyx10a;
import net.one97.paytm.recharge.common.utils.EY5bX;
import net.one97.paytm.recharge.common.utils.ZQB7k;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.recharge.model.CJROSActionItemV2;
import net.one97.paytm.recharge.model.CJROSActionResponseV2;
import net.one97.storefront.modal.sfcommon.Item;
import p298jm.GU39Hcg;
import p298jm.U080F;
import p497q7.BgOcqi;
import p497q7.SFMiYa;
import p497q7.VVpVRy;
import p497q7.VX4rr;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class LNd998w implements JQAVH, U080F {
    public static final MY3jR xnFvJEz = new MY3jR(null);
    public boolean bBHqyf;
    public long ca3iT;
    public RFQ3AA8 dNE3s;
    public final String fdmP9GD;
    public final InterfaceC1549LNd998w gmzPK;
    public Bundle i2VlO;
    public final Context njNibPNp;
    public String pz7TsV;
    public final N1vNRFSd vo5p9AUA;
    public String vskcqLTQ;
    public final boolean xINpNt2d;
    public final p298jm.W7Cnq5 zYD7SXW6;
    public String zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends BroadcastReceiver {
        public final long eszJ2B0a;

        public AAnYcst(long j10) {
            this.eszJ2B0a = j10;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Long lValueOf;
            InterfaceC1549LNd998w interfaceC1549LNd998wRJCQt16;
            if (intent != null) {
                try {
                    lValueOf = Long.valueOf(intent.getLongExtra("extra_download_id", -1L));
                } catch (Exception unused) {
                    InterfaceC1549LNd998w interfaceC1549LNd998wRJCQt17 = LNd998w.this.rJCQt16();
                    if (interfaceC1549LNd998wRJCQt17 != null) {
                        interfaceC1549LNd998wRJCQt17.nhkrxQ();
                        return;
                    }
                    return;
                }
            } else {
                lValueOf = null;
            }
            Bundle extras = intent != null ? intent.getExtras() : null;
            DownloadManager.Query query = new DownloadManager.Query();
            Intrinsics.checkNotNull(extras);
            query.setFilterById(extras.getLong("extra_download_id"));
            Object systemService = context != null ? context.getSystemService(Item.CTA_URL_TYPE_DOWNLOAD) : null;
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.DownloadManager");
            Cursor cursorQuery = ((DownloadManager) systemService).query(query);
            try {
                if (cursorQuery.moveToFirst()) {
                    int i10 = cursorQuery.getInt(cursorQuery.getColumnIndex("status"));
                    if (i10 == 8) {
                        long j10 = cursorQuery.getInt(0);
                        if (lValueOf != null && lValueOf.longValue() == j10 && lValueOf.longValue() == this.eszJ2B0a) {
                            Uri uri = Uri.parse(cursorQuery.getString(cursorQuery.getColumnIndex("local_uri")));
                            if (uri != null) {
                                File file = new File(LNd998w.this.mTWLV().getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS), uri.getLastPathSegment());
                                InterfaceC1549LNd998w interfaceC1549LNd998wRJCQt18 = LNd998w.this.rJCQt16();
                                if (interfaceC1549LNd998wRJCQt18 != null) {
                                    interfaceC1549LNd998wRJCQt18.hykDcAq(file);
                                }
                            } else {
                                InterfaceC1549LNd998w interfaceC1549LNd998wRJCQt19 = LNd998w.this.rJCQt16();
                                if (interfaceC1549LNd998wRJCQt19 != null) {
                                    interfaceC1549LNd998wRJCQt19.nhkrxQ();
                                }
                            }
                        }
                    } else if (i10 == 16) {
                        long j11 = cursorQuery.getInt(0);
                        if (lValueOf != null && lValueOf.longValue() == j11 && lValueOf.longValue() == this.eszJ2B0a && (interfaceC1549LNd998wRJCQt16 = LNd998w.this.rJCQt16()) != null) {
                            interfaceC1549LNd998wRJCQt16.nhkrxQ();
                        }
                    }
                }
            } finally {
                cursorQuery.close();
            }
        }
    }

    /* JADX INFO: renamed from: lm.LNd998w$LNd998w, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC1549LNd998w {
        void hykDcAq(File file);

        void nhkrxQ();

        void xDFeab8G();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ LNd998w ivfTYNl(MY3jR mY3jR, Context context, N1vNRFSd n1vNRFSd, InterfaceC1549LNd998w interfaceC1549LNd998w, p298jm.W7Cnq5 w7Cnq5, boolean z10, String str, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                n1vNRFSd = null;
            }
            if ((i10 & 4) != 0) {
                interfaceC1549LNd998w = null;
            }
            if ((i10 & 8) != 0) {
                w7Cnq5 = null;
            }
            return mY3jR.eLbhX59K(context, n1vNRFSd, interfaceC1549LNd998w, w7Cnq5, z10, str);
        }

        public final LNd998w aXYSYCVY(Context context, InterfaceC1549LNd998w interfaceC1549LNd998w, p298jm.W7Cnq5 w7Cnq5, String screenName) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(screenName, "screenName");
            return eLbhX59K(context, null, interfaceC1549LNd998w, w7Cnq5, true, screenName);
        }

        public final LNd998w eLbhX59K(Context context, N1vNRFSd n1vNRFSd, InterfaceC1549LNd998w interfaceC1549LNd998w, p298jm.W7Cnq5 w7Cnq5, boolean z10, String screenName) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(screenName, "screenName");
            return new LNd998w(context, n1vNRFSd, interfaceC1549LNd998w, w7Cnq5, z10, screenName, null);
        }

        public final LNd998w eszJ2B0a(Context context, String screenName) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(screenName, "screenName");
            return eLbhX59K(context, null, null, null, true, screenName);
        }

        public final LNd998w zDWsfFRp(Context context, boolean z10, String screenName) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(screenName, "screenName");
            return eLbhX59K(context, null, null, null, z10, screenName);
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface N1vNRFSd {
        void aXYSYCVY(CJROSActionResponseV2 cJROSActionResponseV2, Bundle bundle);

        void eszJ2B0a(NetworkCustomError networkCustomError, Bundle bundle);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class XbU7b extends com.paytm.utility.permission.JQAVH {
        public XbU7b() {
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onCancelled() {
            InterfaceC1549LNd998w interfaceC1549LNd998wRJCQt16 = LNd998w.this.rJCQt16();
            if (interfaceC1549LNd998wRJCQt16 != null) {
                interfaceC1549LNd998wRJCQt16.nhkrxQ();
            }
            super.onCancelled();
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onDenied(Context context, ArrayList arrayList) {
            InterfaceC1549LNd998w interfaceC1549LNd998wRJCQt16 = LNd998w.this.rJCQt16();
            if (interfaceC1549LNd998wRJCQt16 != null) {
                interfaceC1549LNd998wRJCQt16.nhkrxQ();
            }
            super.onDenied(context, arrayList);
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onGranted(Context context, ArrayList arrayList) {
            RFQ3AA8 rfq3aa8;
            if (LNd998w.this.pz7TsV == null || (rfq3aa8 = LNd998w.this.dNE3s) == null) {
                return;
            }
            String str = LNd998w.this.pz7TsV;
            Intrinsics.checkNotNull(str);
            rfq3aa8.ivfTYNl(str);
        }
    }

    public /* synthetic */ LNd998w(Context context, N1vNRFSd n1vNRFSd, InterfaceC1549LNd998w interfaceC1549LNd998w, p298jm.W7Cnq5 w7Cnq5, boolean z10, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, n1vNRFSd, interfaceC1549LNd998w, w7Cnq5, z10, str);
    }

    public final String jAM6dcNA() {
        return this.fdmP9GD;
    }

    @Override // p298jm.U080F
    public boolean jeZdGEk(IJRPaytmDataModel iJRPaytmDataModel) {
        CJROrderedCart cJROrderedCart;
        if (iJRPaytmDataModel instanceof CJROrderSummary) {
            ArrayList<CJROrderedCart> orderedCartList = ((CJROrderSummary) iJRPaytmDataModel).getOrderedCartList();
            if (((orderedCartList == null || (cJROrderedCart = orderedCartList.get(0)) == null) ? null : cJROrderedCart.getTapAction()) != null) {
                return true;
            }
        }
        return false;
    }

    public final Context mTWLV() {
        return this.njNibPNp;
    }

    public final void oZ7qYn(String tag, String httpMethod, String url, String str, JQAVH responseListener, IJRPaytmDataModel responseModel, Object obj) {
        String str2;
        p451om.LNd998w lNd998wRjljd6i;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(httpMethod, "httpMethod");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(responseListener, "responseListener");
        Intrinsics.checkNotNullParameter(responseModel, "responseModel");
        String strReplace$default = StringsKt.replace$default(url, " ", "%20", false, 4, (Object) null);
        if (!TextUtils.isEmpty(this.zigsCJW)) {
            if (Uri.parse(strReplace$default).getQuery() != null) {
                strReplace$default = strReplace$default + "&" + this.zigsCJW;
            } else {
                strReplace$default = strReplace$default + "?" + this.zigsCJW;
            }
        }
        int iOsx7Pl0E = BgOcqi.osx7Pl0E(this.njNibPNp, BgOcqi.aXYSYCVY());
        Uri uri = Uri.parse(strReplace$default);
        if (uri != null) {
            Uri.Builder builderBuildUpon = uri.buildUpon();
            builderBuildUpon.appendQueryParameter(LocaleDBContract.TABLE_LOCALE_DB_REFRESH.LANG_ID, String.valueOf(iOsx7Pl0E));
            String strZPJpxWz = p497q7.LNd998w.zPJpxWz(this.njNibPNp);
            if (TextUtils.isEmpty(strZPJpxWz)) {
                strZPJpxWz = SDKConstants.GA_LABEL_ENG_LANG;
            }
            builderBuildUpon.appendQueryParameter("locale", strZPJpxWz);
            strReplace$default = builderBuildUpon.build().toString();
        }
        HashMap map = new HashMap();
        map.put("sso_token", VVpVRy.zDWsfFRp(this.njNibPNp));
        if (!StringsKt.equals("POST", httpMethod, true)) {
            String str3 = strReplace$default;
            if (StringsKt.equals("GET", httpMethod, true)) {
                Nl.LNd998w.zDWsfFRp(this.njNibPNp).eszJ2B0a(new Nl.AAnYcst(tag, str3, responseListener, responseModel, map, obj));
                return;
            }
            return;
        }
        map.put("Content-Type", "application/json");
        if (!(obj instanceof p451om.AAnYcst) || (lNd998wRjljd6i = ((p451om.AAnYcst) obj).rjljd6i()) == null) {
            str2 = str;
        } else {
            str2 = str;
            lNd998wRjljd6i.mTWLV(str2);
        }
        Nl.LNd998w.zDWsfFRp(this.njNibPNp).eszJ2B0a(new Nl.RFQ3AA8(tag, strReplace$default, responseListener, responseModel, null, map, str2, obj));
    }

    public final void oyaOvpOs(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setFlags(335544320);
            Context context = this.njNibPNp;
            intent.setDataAndType(FileProvider.oZ7qYn(context, context.getApplicationContext().getPackageName() + ".provider", file), "application/pdf");
            intent.setFlags(1);
            try {
                this.njNibPNp.startActivity(intent);
            } catch (ActivityNotFoundException unused) {
                Context context2 = this.njNibPNp;
                Toast.makeText(context2, context2.getResources().getString(Gyx10a.no_pdf_view_msg), 0).show();
            }
        } catch (Exception e10) {
            CJRRechargeUtilities.INSTANCE.debugLogExceptions(e10);
        }
    }

    @Override // Ml.JQAVH
    public void pz7TsV(String tag, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (this.vo5p9AUA == null && this.gmzPK == null) {
            Toast.makeText(this.njNibPNp, networkCustomError != null ? networkCustomError.getMessage() : null, 1).show();
            return;
        }
        InterfaceC1549LNd998w interfaceC1549LNd998w = this.gmzPK;
        if (interfaceC1549LNd998w != null) {
            interfaceC1549LNd998w.nhkrxQ();
        }
        N1vNRFSd n1vNRFSd = this.vo5p9AUA;
        if (n1vNRFSd != null) {
            n1vNRFSd.eszJ2B0a(networkCustomError, this.i2VlO);
        }
    }

    public final void q1ORKN(String tag, CJROrderSummaryAction action, Object obj, Bundle bundle) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(action, "action");
        uTIfLNK0(tag, action, obj, bundle, this);
    }

    public final void qLLw0g(String tag, CJROrderSummaryAction action, Object obj, JQAVH responseListener, IJRPaytmDataModel responseModel) {
        JsonObject body;
        String string;
        String url;
        String method;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(responseListener, "responseListener");
        Intrinsics.checkNotNullParameter(responseModel, "responseModel");
        this.vskcqLTQ = action.getLabel();
        CJROrderSummaryActionURLParams urlParams = action.getUrlParams();
        String str = (urlParams == null || (method = urlParams.getMethod()) == null) ? "" : method;
        CJROrderSummaryActionURLParams urlParams2 = action.getUrlParams();
        String str2 = (urlParams2 == null || (url = urlParams2.getUrl()) == null) ? "" : url;
        CJROrderSummaryActionURLParams urlParams3 = action.getUrlParams();
        oZ7qYn(tag, str, str2, (urlParams3 == null || (body = urlParams3.getBody()) == null || (string = body.toString()) == null) ? "" : string, responseListener, responseModel, obj);
    }

    public final InterfaceC1549LNd998w rJCQt16() {
        return this.gmzPK;
    }

    public final void rjljd6i(String tag, CJROrderSummaryAction action, Object obj) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(action, "action");
        zPJpxWz(tag, action, obj, this);
    }

    public final LNd998w rtsRj(String extraParams) {
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        this.zigsCJW = extraParams;
        return this;
    }

    @Override // Ml.JQAVH
    public void sisiEl(String tag, IJRPaytmDataModel iJRPaytmDataModel, Object obj) {
        String title;
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (!(iJRPaytmDataModel instanceof CJROSActionResponseV2)) {
            if (this.vo5p9AUA == null && this.gmzPK == null) {
                return;
            }
            InterfaceC1549LNd998w interfaceC1549LNd998w = this.gmzPK;
            if (interfaceC1549LNd998w != null) {
                interfaceC1549LNd998w.nhkrxQ();
            }
            N1vNRFSd n1vNRFSd = this.vo5p9AUA;
            if (n1vNRFSd != null) {
                n1vNRFSd.eszJ2B0a(new NetworkCustomError(LNd998w.class.getSimpleName() + " Invalid response"), this.i2VlO);
                return;
            }
            return;
        }
        N1vNRFSd n1vNRFSd2 = this.vo5p9AUA;
        if (n1vNRFSd2 != null) {
            n1vNRFSd2.aXYSYCVY((CJROSActionResponseV2) iJRPaytmDataModel, this.i2VlO);
        }
        CJROSActionResponseV2 cJROSActionResponseV2 = (CJROSActionResponseV2) iJRPaytmDataModel;
        if (cJROSActionResponseV2.getActions() != null) {
            List<CJROSActionItemV2> actions = cJROSActionResponseV2.getActions();
            if ((actions != null ? actions.size() : 0) > 0) {
                Intrinsics.checkNotNull(actions);
                CJROSActionItemV2 cJROSActionItemV2 = actions.get(0);
                if (StringsKt.equals(cJROSActionItemV2.getUiControl(), SFMiYa.ORDER_SUMMARY_TYPE_BROWSER, true) && cJROSActionItemV2.getUrlParams() != null && !TextUtils.isEmpty(cJROSActionItemV2.getUrlParams().getUrl())) {
                    RFQ3AA8 rfq3aa8 = new RFQ3AA8();
                    this.dNE3s = rfq3aa8;
                    String url = cJROSActionItemV2.getUrlParams().getUrl();
                    if (TextUtils.isEmpty(cJROSActionResponseV2.getTitle())) {
                        title = this.vskcqLTQ;
                        if (title == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mLabel");
                            title = null;
                        }
                    } else {
                        title = cJROSActionResponseV2.getTitle();
                    }
                    rfq3aa8.execute(url, title);
                    return;
                }
            }
        }
        InterfaceC1549LNd998w interfaceC1549LNd998w2 = this.gmzPK;
        if (interfaceC1549LNd998w2 != null) {
            interfaceC1549LNd998w2.nhkrxQ();
        }
    }

    public final void uTIfLNK0(String tag, CJROrderSummaryAction action, Object obj, Bundle bundle, JQAVH responseListener) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(responseListener, "responseListener");
        this.i2VlO = bundle;
        zPJpxWz(tag, action, obj, responseListener);
    }

    public final void uYRSwDm(String tag, CJROrderedCart orderedCart, JQAVH responseListener, GU39Hcg limitExceedListener, Object obj) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(orderedCart, "orderedCart");
        Intrinsics.checkNotNullParameter(responseListener, "responseListener");
        Intrinsics.checkNotNullParameter(limitExceedListener, "limitExceedListener");
        if (orderedCart.getTapAction() != null) {
            CJROrderSummaryAction tapAction = orderedCart.getTapAction();
            Intrinsics.checkNotNullExpressionValue(tapAction, "getTapAction(...)");
            zPJpxWz(tag, tapAction, obj, responseListener);
        } else {
            if (!this.xINpNt2d) {
                limitExceedListener.jac3rpKK(null);
                return;
            }
            try {
                EY5bX.zDWsfFRp(tag, this.njNibPNp, "Payment", orderedCart.getOrderId(), new W7Cnq5(responseListener), this, limitExceedListener, new Handler(Looper.getMainLooper()), 0, obj);
            } catch (IllegalStateException e10) {
                String message = e10.getMessage();
                responseListener.pz7TsV(tag, 0, null, new NetworkCustomError(message != null ? message : "Exception"), obj);
                e10.getMessage();
            } catch (NullPointerException e11) {
                String message2 = e11.getMessage();
                responseListener.pz7TsV(tag, 0, null, new NetworkCustomError(message2 != null ? message2 : "Exception"), obj);
                e11.getMessage();
            }
        }
    }

    public final p298jm.W7Cnq5 yxejkub() {
        return this.zYD7SXW6;
    }

    public final void zPJpxWz(String tag, CJROrderSummaryAction action, Object obj, JQAVH responseListener) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(responseListener, "responseListener");
        qLLw0g(tag, action, obj, responseListener, new CJROSActionResponseV2());
    }

    public LNd998w(Context context, N1vNRFSd n1vNRFSd, InterfaceC1549LNd998w interfaceC1549LNd998w, p298jm.W7Cnq5 w7Cnq5, boolean z10, String str) {
        this.njNibPNp = context;
        this.vo5p9AUA = n1vNRFSd;
        this.gmzPK = interfaceC1549LNd998w;
        this.zYD7SXW6 = w7Cnq5;
        this.xINpNt2d = z10;
        this.fdmP9GD = str;
        this.zigsCJW = "";
        this.ca3iT = -2L;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 extends AsyncTask {
        public String aXYSYCVY;
        public String eszJ2B0a;

        public RFQ3AA8() {
        }

        public static final void qLLw0g(boolean z10, LNd998w lNd998w, DialogInterface dialogInterface, int i10) {
            if (!z10) {
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:com.android.providers.downloads"));
                    lNd998w.mTWLV().startActivity(intent);
                    return;
                } catch (ActivityNotFoundException e10) {
                    e10.getMessage();
                    lNd998w.mTWLV().startActivity(new Intent("android.settings.MANAGE_APPLICATIONS_SETTINGS"));
                    return;
                }
            }
            VX4rr.rjljd6i(lNd998w.mTWLV());
            if (lNd998w.rJCQt16() instanceof Fragment) {
                Object objRJCQt16 = lNd998w.rJCQt16();
                Intrinsics.checkNotNull(objRJCQt16, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
                FragmentActivity activity = ((Fragment) objRJCQt16).getActivity();
                if (activity != null) {
                    activity.finish();
                    return;
                }
                return;
            }
            if (lNd998w.rJCQt16() instanceof Activity) {
                Object objRJCQt17 = lNd998w.rJCQt16();
                Intrinsics.checkNotNull(objRJCQt17, "null cannot be cast to non-null type android.app.Activity");
                ((Activity) objRJCQt17).finish();
            } else if (lNd998w.mTWLV() instanceof Activity) {
                Context contextMTWLV = lNd998w.mTWLV();
                Intrinsics.checkNotNull(contextMTWLV, "null cannot be cast to non-null type android.app.Activity");
                ((Activity) contextMTWLV).finish();
            }
        }

        public final boolean dUI84() {
            int applicationEnabledSetting = LNd998w.this.mTWLV().getPackageManager().getApplicationEnabledSetting("com.android.providers.downloads");
            if (applicationEnabledSetting != 2 && applicationEnabledSetting != 3 && applicationEnabledSetting != 4) {
                return true;
            }
            zPJpxWz(false);
            return false;
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public String doInBackground(String... params) {
            Intrinsics.checkNotNullParameter(params, "params");
            try {
                String str = params[1];
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                this.eszJ2B0a = str;
                String str3 = params[0];
                if (str3 != null) {
                    str2 = str3;
                }
                this.aXYSYCVY = str2;
                String str4 = this.aXYSYCVY;
                if (str4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("downloadUrl");
                    str4 = null;
                }
                return ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str4).openConnection())).getContentType();
            } catch (Exception e10) {
                e10.getMessage();
                return null;
            }
        }

        public final void ivfTYNl(String downloadUrl) {
            InterfaceC1549LNd998w interfaceC1549LNd998wRJCQt16;
            Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
            Uri uri = Uri.parse(downloadUrl);
            Intrinsics.checkNotNull(uri);
            long jZDWsfFRp = zDWsfFRp(uri);
            if (jZDWsfFRp <= 0) {
                if (jZDWsfFRp == LNd998w.this.ca3iT || (interfaceC1549LNd998wRJCQt16 = LNd998w.this.rJCQt16()) == null) {
                    return;
                }
                interfaceC1549LNd998wRJCQt16.nhkrxQ();
                return;
            }
            LNd998w.this.mTWLV().registerReceiver(LNd998w.this.new AAnYcst(jZDWsfFRp), new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"));
            InterfaceC1549LNd998w interfaceC1549LNd998wRJCQt17 = LNd998w.this.rJCQt16();
            if (interfaceC1549LNd998wRJCQt17 != null) {
                interfaceC1549LNd998wRJCQt17.xDFeab8G();
            }
        }

        public final boolean oZ7qYn() {
            return Intrinsics.areEqual("mounted", Environment.getExternalStorageState());
        }

        public final void osx7Pl0E(String downloadUrl) {
            Activity activity;
            Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
            if (LNd998w.this.rJCQt16() instanceof Fragment) {
                Object objRJCQt16 = LNd998w.this.rJCQt16();
                Intrinsics.checkNotNull(objRJCQt16, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
                activity = ((Fragment) objRJCQt16).getActivity();
            } else if (LNd998w.this.rJCQt16() instanceof Activity) {
                Object objRJCQt17 = LNd998w.this.rJCQt16();
                Intrinsics.checkNotNull(objRJCQt17, "null cannot be cast to non-null type android.app.Activity");
                activity = (Activity) objRJCQt17;
            } else if (LNd998w.this.mTWLV() instanceof Activity) {
                Context contextMTWLV = LNd998w.this.mTWLV();
                Intrinsics.checkNotNull(contextMTWLV, "null cannot be cast to non-null type android.app.Activity");
                activity = (Activity) contextMTWLV;
            } else {
                activity = null;
            }
            Activity activity2 = activity;
            if (activity2 == null) {
                InterfaceC1549LNd998w interfaceC1549LNd998wRJCQt16 = LNd998w.this.rJCQt16();
                if (interfaceC1549LNd998wRJCQt16 != null) {
                    interfaceC1549LNd998wRJCQt16.nhkrxQ();
                    return;
                }
                return;
            }
            if (!VX4rr.dUI84() || VX4rr.osx7Pl0E(activity2)) {
                ivfTYNl(downloadUrl);
                return;
            }
            LNd998w.this.pz7TsV = downloadUrl;
            if (!(LNd998w.this.rJCQt16() instanceof Fragment)) {
                com.paytm.utility.permission.VVpVRy.osx7Pl0E(activity2, "android.permission.WRITE_EXTERNAL_STORAGE", com.paytm.utility.permission.VVpVRy.MY3jR.FILE, p451om.XbU7b.RECHARGES.getValue(), LNd998w.this.jAM6dcNA(), "", LNd998w.this.new XbU7b());
                return;
            }
            Object objRJCQt18 = LNd998w.this.rJCQt16();
            Intrinsics.checkNotNull(objRJCQt18, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
            com.paytm.utility.permission.VVpVRy.osx7Pl0E(((Fragment) objRJCQt18).requireContext(), "android.permission.WRITE_EXTERNAL_STORAGE", com.paytm.utility.permission.VVpVRy.MY3jR.FILE, p451om.XbU7b.RECHARGES.getValue(), LNd998w.this.jAM6dcNA(), "", LNd998w.this.new XbU7b());
        }

        /* JADX WARN: Code duplicated, block: B:29:0x0072 A[Catch: Exception -> 0x0017, TryCatch #0 {Exception -> 0x0017, blocks: (B:4:0x0007, B:6:0x000f, B:8:0x0013, B:12:0x001c, B:15:0x0022, B:17:0x002a, B:19:0x0041, B:20:0x0045, B:23:0x004e, B:25:0x0053, B:27:0x0065, B:28:0x0068, B:29:0x0072, B:31:0x007a), top: B:41:0x0007 }] */
        /* JADX WARN: Code duplicated, block: B:31:0x007a A[Catch: Exception -> 0x0017, TRY_LEAVE, TryCatch #0 {Exception -> 0x0017, blocks: (B:4:0x0007, B:6:0x000f, B:8:0x0013, B:12:0x001c, B:15:0x0022, B:17:0x002a, B:19:0x0041, B:20:0x0045, B:23:0x004e, B:25:0x0053, B:27:0x0065, B:28:0x0068, B:29:0x0072, B:31:0x007a), top: B:41:0x0007 }] */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(String str) {
            String str2 = null;
            if (str != null) {
                try {
                    if (StringsKt.equals(str, "application/pdf", true)) {
                        String str3 = this.aXYSYCVY;
                        if (str3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("downloadUrl");
                        } else {
                            str2 = str3;
                        }
                        osx7Pl0E(str2);
                        return;
                    }
                    if (str == null && !StringsKt.equals(str, "application/xml", true)) {
                        Intent intent = new Intent(LNd998w.this.mTWLV(), (Class<?>) Ql.MY3jR.eszJ2B0a.osx7Pl0E());
                        String str4 = this.aXYSYCVY;
                        if (str4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("downloadUrl");
                            str4 = null;
                        }
                        intent.putExtra("url", str4);
                        String str5 = this.eszJ2B0a;
                        if (str5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("title");
                        } else {
                            str2 = str5;
                        }
                        intent.putExtra("title", str2);
                        intent.putExtra("From", "Order_summary");
                        Bundle bundle = LNd998w.this.i2VlO;
                        if (bundle != null) {
                            intent.putExtras(bundle);
                        }
                        LNd998w.this.mTWLV().startActivity(intent);
                    } else if (!LNd998w.this.bBHqyf) {
                        ZQB7k.eszJ2B0a.z3luKc(LNd998w.this.mTWLV(), p451om.N1vNRFSd.UNDEFINED, p451om.MY3jR.OS_DOWNLOAD, LNd998w.this.mTWLV().getString(Gyx10a.try_again), LNd998w.this.mTWLV().getString(Gyx10a.error_action_not_performed));
                        LNd998w.this.bBHqyf = false;
                    }
                } catch (Exception e10) {
                    CJRRechargeUtilities.INSTANCE.debugLogExceptions(e10);
                }
            } else if (str == null) {
                if (!LNd998w.this.bBHqyf) {
                    ZQB7k.eszJ2B0a.z3luKc(LNd998w.this.mTWLV(), p451om.N1vNRFSd.UNDEFINED, p451om.MY3jR.OS_DOWNLOAD, LNd998w.this.mTWLV().getString(Gyx10a.try_again), LNd998w.this.mTWLV().getString(Gyx10a.error_action_not_performed));
                    LNd998w.this.bBHqyf = false;
                }
            } else if (!LNd998w.this.bBHqyf) {
                ZQB7k.eszJ2B0a.z3luKc(LNd998w.this.mTWLV(), p451om.N1vNRFSd.UNDEFINED, p451om.MY3jR.OS_DOWNLOAD, LNd998w.this.mTWLV().getString(Gyx10a.try_again), LNd998w.this.mTWLV().getString(Gyx10a.error_action_not_performed));
                LNd998w.this.bBHqyf = false;
            }
            if (LNd998w.this.bBHqyf) {
                return;
            }
            InterfaceC1549LNd998w interfaceC1549LNd998wRJCQt16 = LNd998w.this.rJCQt16();
            if (interfaceC1549LNd998wRJCQt16 != null) {
                interfaceC1549LNd998wRJCQt16.nhkrxQ();
            }
            LNd998w.this.bBHqyf = false;
        }

        public final long zDWsfFRp(Uri uri) {
            ArrayList<CJROrderedCart> orderedCartList;
            CJROrderedCart cJROrderedCart;
            CJROrderSummaryProductDetail productDetail;
            try {
                if (!dUI84() || !oZ7qYn() || LNd998w.this.yxejkub() == null) {
                    return 0L;
                }
                Object systemService = LNd998w.this.mTWLV().getSystemService(Item.CTA_URL_TYPE_DOWNLOAD);
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.DownloadManager");
                DownloadManager downloadManager = (DownloadManager) systemService;
                DownloadManager.Request request = new DownloadManager.Request(uri);
                p298jm.W7Cnq5 w7Cnq5Yxejkub = LNd998w.this.yxejkub();
                CJROrderSummary cJROrderSummaryPLwVUFgf = w7Cnq5Yxejkub != null ? w7Cnq5Yxejkub.pLwVUFgf() : null;
                String str = SFMiYa.INVOICE_TEXT + (cJROrderSummaryPLwVUFgf != null ? cJROrderSummaryPLwVUFgf.getId() : null);
                if (StringsKt.equals("Bus Ticket", (cJROrderSummaryPLwVUFgf == null || (orderedCartList = cJROrderSummaryPLwVUFgf.getOrderedCartList()) == null || (cJROrderedCart = orderedCartList.get(0)) == null || (productDetail = cJROrderedCart.getProductDetail()) == null) ? null : productDetail.getName(), true)) {
                    str = "Ticket_" + (cJROrderSummaryPLwVUFgf != null ? cJROrderSummaryPLwVUFgf.getId() : null);
                }
                File file = new File(LNd998w.this.mTWLV().getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS), str + ".pdf");
                if (file.exists()) {
                    InterfaceC1549LNd998w interfaceC1549LNd998wRJCQt16 = LNd998w.this.rJCQt16();
                    if (interfaceC1549LNd998wRJCQt16 != null) {
                        interfaceC1549LNd998wRJCQt16.hykDcAq(file);
                    }
                    LNd998w.this.bBHqyf = true;
                    return LNd998w.this.ca3iT;
                }
                LNd998w.this.bBHqyf = false;
                request.setTitle(str);
                request.setDescription("Downloading...");
                request.setDestinationInExternalFilesDir(LNd998w.this.mTWLV(), Environment.DIRECTORY_DOWNLOADS, str + ".pdf");
                request.setNotificationVisibility(1);
                return downloadManager.enqueue(request);
            } catch (Exception unused) {
                return 0L;
            }
        }

        public final void zPJpxWz(final boolean z10) {
            try {
                AlertDialog.Builder builder = new AlertDialog.Builder(LNd998w.this.mTWLV());
                if (z10) {
                    builder.setMessage(LNd998w.this.mTWLV().getResources().getString(Gyx10a.write_to_sdcard_permission_alert_msg));
                } else {
                    builder.setMessage(LNd998w.this.mTWLV().getResources().getString(Gyx10a.enable_download_manager_permission_alert_msg));
                }
                String string = LNd998w.this.mTWLV().getResources().getString(Gyx10a.action_settings);
                final LNd998w lNd998w = LNd998w.this;
                builder.setPositiveButton(string, new DialogInterface.OnClickListener() { // from class: lm.N1vNRFSd
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i10) {
                        LNd998w.RFQ3AA8.qLLw0g(z10, lNd998w, dialogInterface, i10);
                    }
                });
                builder.setNegativeButton(LNd998w.this.mTWLV().getResources().getString(Gyx10a.cancel), new DialogInterface.OnClickListener() { // from class: lm.XbU7b
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i10) {
                        LNd998w.RFQ3AA8.q1ORKN(dialogInterface, i10);
                    }
                });
                builder.show();
            } catch (Exception e10) {
                e10.getMessage();
            }
        }

        public static final void q1ORKN(DialogInterface dialogInterface, int i10) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements JQAVH {
        public final /* synthetic */ JQAVH vo5p9AUA;

        public W7Cnq5(JQAVH jqavh) {
            this.vo5p9AUA = jqavh;
        }

        @Override // Ml.JQAVH
        public void sisiEl(String tag, IJRPaytmDataModel iJRPaytmDataModel, Object obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            if (iJRPaytmDataModel instanceof CJROrderSummary) {
                LNd998w lNd998w = LNd998w.this;
                CJROrderSummaryAction tapAction = ((CJROrderSummary) iJRPaytmDataModel).getOrderedCartList().get(0).getTapAction();
                Intrinsics.checkNotNullExpressionValue(tapAction, "getTapAction(...)");
                lNd998w.zPJpxWz(tag, tapAction, obj, this.vo5p9AUA);
            }
        }

        @Override // Ml.JQAVH
        public void pz7TsV(String str, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
        }
    }
}
