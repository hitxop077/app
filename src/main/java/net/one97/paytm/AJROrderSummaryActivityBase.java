package net.one97.paytm;

import Oa.zP.COsHXoE;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DownloadManager;
import android.app.ProgressDialog;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.SystemClock;
import android.provider.CalendarContract;
import android.text.Html;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import android.text.style.URLSpan;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import android.webkit.URLUtil;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.navigation.internal.BX.meAnPBps;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.appsflyer.AFInAppEventType;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.CJRStatusError;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.sprint.sdk.SprintConfig;
import com.paytm.utility.RoboTextView;
import com.paytmbank.walletnew.provider.AddMoneyDeepLinkConstant;
import com.paytmbank.walletnew.provider.AddMoneySdkHelper;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.lang.ref.WeakReference;
import java.net.URL;
import java.net.URLConnection;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import net.one97.paytm.InAppPushNotification.CJRInAppNotificationGenerator;
import net.one97.paytm.auth.activity.AJRAuthActivity;
import net.one97.paytm.common.entity.CJRActionUrlRequest;
import net.one97.paytm.common.entity.CJRButton;
import net.one97.paytm.common.entity.CJRContingency;
import net.one97.paytm.common.entity.CJRItem;
import net.one97.paytm.common.entity.CJRModalActionUrlRequest;
import net.one97.paytm.common.entity.CJRModalButton;
import net.one97.paytm.common.entity.CJRPGTokenList;
import net.one97.paytm.common.entity.CJRRechargeCart;
import net.one97.paytm.common.entity.CJRStatus;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.SellerRating.CJROrderSummaryRatingModel;
import net.one97.paytm.common.entity.SellerRating.CJROrderSummarySellarRating;
import net.one97.paytm.common.entity.busticket.CJRBusOrderSummaryMetaDataResponse;
import net.one97.paytm.common.entity.cst.CJRCSTRaiseIssueList;
import net.one97.paytm.common.entity.flightticket.CJRFlightOffer;
import net.one97.paytm.common.entity.flightticket.CJROffers;
import net.one97.paytm.common.entity.flightticket.CJROffersDetails;
import net.one97.paytm.common.entity.hotels.CJRCarouselData;
import net.one97.paytm.common.entity.hotels.CJRHotelCarouselModel;
import net.one97.paytm.common.entity.recharge.CJRNpsTrackingResponse;
import net.one97.paytm.common.entity.recharge.CJRRechargePayment;
import net.one97.paytm.common.entity.replacement.CJRReplacementReason;
import net.one97.paytm.common.entity.replacement.CJRReplacementResponse;
import net.one97.paytm.common.entity.shopping.CJRActionResponse;
import net.one97.paytm.common.entity.shopping.CJRAddress;
import net.one97.paytm.common.entity.shopping.CJRCatalogItem;
import net.one97.paytm.common.entity.shopping.CJRCategoryMap;
import net.one97.paytm.common.entity.shopping.CJRFullFillmentObject;
import net.one97.paytm.common.entity.shopping.CJRHomePageDetailV2;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.common.entity.shopping.CJRHomePageLayout;
import net.one97.paytm.common.entity.shopping.CJRHomePageV2;
import net.one97.paytm.common.entity.shopping.CJROrderList;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryAction;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryActionList;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryMetadataResponse;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryPayment;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryRefundToBank;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryStatusFlow;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryStatusFlowHistory;
import net.one97.paytm.common.entity.shopping.CJROrderSummarySubscription;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryTransaction;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.common.entity.shopping.CJROrdersummaryFooter;
import net.one97.paytm.common.entity.shopping.CJROtherTaxes;
import net.one97.paytm.common.entity.shopping.CJRParcelTrackingInfo;
import net.one97.paytm.common.entity.shopping.CJRSellerRatingList;
import net.one97.paytm.common.entity.shopping.CJRSellerRatingProp;
import net.one97.paytm.common.entity.shopping.CJRSellerRatings;
import net.one97.paytm.common.entity.shopping.CJRTrackingInfo;
import net.one97.paytm.common.entity.trainticket.CJROfferItems;
import net.one97.paytm.common.entity.trainticket.CJRStoreFrontBanners;
import net.one97.paytm.common.entity.trainticket.CJRStoreFrontItem;
import net.one97.paytm.common.entity.trainticket.CJRTrainBannerDetails;
import net.one97.paytm.common.entity.wallet.CJRLedger;
import net.one97.paytm.common.entity.wallet.CJRLedgerResponse;
import net.one97.paytm.common.widgets.CJRHorizontalListView;
import net.one97.paytm.common.widgets.CustomAutoCompleteTextView;
import net.one97.paytm.common.widgets.ExpandableHeightListView;
import net.one97.paytm.common.widgets.RoboButton;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.landingpage.activity.AJRMainActivity;
import net.one97.paytm.landingpage.activity.HomeBaseActivity;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.provider.zRw.YiyAhAFssd;
import net.one97.paytm.phoenix.viewmodel.pHS.gVZkz;
import net.one97.paytm.recharge.automatic.activity.AJRAutomaticPaymentFAQs;
import net.one97.paytm.recharge.common.utils.CJRRecentsLazyLoader;
import net.one97.paytm.recharge.model.automatic.CJRAutomaticSubscriptionCheckModel;
import net.one97.paytm.widget.OrderSummaryWebView;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFInterface;
import net.one97.storefront.view.viewmodel.HomeResponse;
import org.json.JSONException;
import org.json.JSONObject;
import r0kc3.RR.HKdYpEQOaC;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class AJROrderSummaryActivityBase extends CJROrderBaseActivity implements AdapterView.OnItemClickListener, net.one97.paytm.widget.VI3TfJlk.AAnYcst, net.one97.paytm.DrXCNOo9.RFQ3AA8, Cg.MY3jR.InterfaceC0020MY3jR, View.OnClickListener, Ml.XbU7b, DuA2vx {
    public String awwDYus;
    public boolean b1ifR025;
    public String bHQIPFRl;
    public String bPMWP;
    public boolean baCZg;
    public boolean cHqesYC;
    public String cVesuPTl;
    public String cYUiV;
    public LinearLayout cb8NZGY;
    public RelativeLayout d2pAT;
    public ArrayList dJso1;
    public boolean dq5uT66;
    public boolean dtqdTx;
    public Cg.MY3jR dxmdhl6;
    public CJROrderedCart eKMa02P;
    public CJRStoreFrontBanners eYV4OT;
    public ViewGroup eeNMl;
    public String ekiPo;
    public boolean f6F84m;
    public boolean fUgw8K;
    public String fhuc3;
    public String fuOP47Cb;
    public int gPR8wSDL;
    public boolean gTWZq6s;
    public Dialog gYrer6;
    public String h8vFiYqL;
    public RelativeLayout hbAvDA5;
    public Dialog i1TWm;
    public CJRStatus idA9qq;
    public boolean jHUNSAOY;
    public String jbJcSKo;
    public RecyclerView jpIDt;
    public int kNsovV;
    public Button l67YuttP;
    public Button loUCr;
    public LinearLayout mC2esWGU;
    public net.one97.paytm.DrXCNOo9 mOqPmzTu;
    public RelativeLayout mWpOmnr5;
    public String n9X1Hwmn;
    public Dialog nQhc4EwB;
    public CJRAutomaticSubscriptionCheckModel nZA6mbkU;
    public CJRItem nZssKt;
    public String ncaY0ovd;
    public RelativeLayout oTNo2;
    public CJRParcelTrackingInfo oXeC8;
    public long oXxpXY;
    public String pJRO5;
    public Dialog pShAnnp;
    public boolean pWVfDNv;
    public int pnM8H;
    public LinearLayout qH1ZRC;
    public LayoutInflater qOG2riO;
    public boolean qg4zObi;
    public boolean r3XKhbvb;
    public boolean rezJjFJo;
    public int rmtav5sj;
    public net.one97.paytm.recharge.ordersummary.widget.Gyx10a rpQQ1bZ;
    public ProgressBar s7zrvy2V;
    public Context sKXAQ1t;
    public JSONObject sxFvHXY;
    public CJROrderSummary t6vEnjR;
    public Map tGEOvI2;
    public ImageView ut8kMkOs;
    public boolean uvpAZ;
    public Mxizm49z v89owQ;
    public ArrayList v8p4FNN;
    public RecyclerView verQq;
    public CJRRechargeCart vjNfR5j;
    public boolean vuQglJb;
    public DownloadManager wPmIc;
    public ArrayList xcLzV;
    public String xdu68;
    public Handler yTL1Gt;
    public FrameLayout yfybksym;
    public String ymaVJO;
    public HUwff yuVF0a;
    public RelativeLayout z8FYmQ;
    public boolean zmu1x;
    public final long w8CBmK = p497q7.SFMiYa.ANIM_VIEWPAGER_DELAY;
    public Boolean gCEutX = Boolean.FALSE;
    public TimerTask j22Ow9vN = new MY3jR();
    public TimerTask e6J7pX = new Bv3FS();
    public TimerTask iSYsk6K = new XR9Xco();
    public boolean p6iT88D = false;
    public boolean wF4dOnYr = false;
    public boolean mMP995 = false;
    public boolean v5dmPkk = false;
    public boolean jLPNJQ = false;
    public boolean x1WJE9FH = false;
    public boolean vdTItb1 = false;
    public boolean cVvgdo = false;
    public CJRHomePageV2 kZTVc = new CJRHomePageV2();
    public boolean jMJwZ = false;
    public boolean lCjgB6Qn = false;
    public boolean fl0uGCpi = false;
    public boolean aYNvW = false;
    public boolean jm5yZfKh = false;
    public HashMap zJbzlQN = new HashMap();
    public boolean a3NdtE = false;
    public HashMap ngYtJ1cC = new HashMap();
    public String rnrPz2FW = "";
    public Timer catQJwg = null;
    public int fNlKEW8 = 0;
    public int k1LND7E1 = 4;
    public boolean mEx3H = false;
    public CJROrderedCart lF33E = null;
    public boolean oBgel = false;
    public String zECWbFJ = null;
    public String zQo6G = null;
    public String yhZm6 = null;
    public String kizXFy = null;
    public boolean y2LsG = false;
    public boolean rVUZ0kT = false;
    public ArrayList k5jtefQd = null;
    public boolean aDAs2Wj = false;
    public boolean zHXKq7 = true;
    public boolean wfoNLtWI = false;
    public String iQdQxA = "AJROrderSummary Page";
    public String ii763sXT = "Education";
    public String ujRx4Hw0 = "recharge_number_3";
    public String egPsQi = "bus_summary";
    public String eLTtT = AddMoneyDeepLinkConstant.QUERY_PARAMETER_TARGET_MOBILE;
    public String xUx1Ru = "</font>";
    public String b2Rm3GCi = p497q7.SFMiYa.KEY_PINCODE;
    public String bbm3Ae8Q = "<font color= '#494949' size='3'>";
    public String nixfT0 = "<font color= '#494949' size='0.1'>";
    public final BroadcastReceiver zqnm7T = new YcaGN();
    public boolean aIDER = false;
    public long hKDYFgjB = 0;
    public boolean o5jRF = false;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements AdapterView.OnItemClickListener {
        public AAnYcst() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
            if (AJROrderSummaryActivityBase.this.nQhc4EwB.isShowing()) {
                AJROrderSummaryActivityBase.this.pnM8H = i10;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class AXWzg4r implements View.OnClickListener {
        public AXWzg4r() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AJROrderSummaryActivityBase.this.m8HD8Uh();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class AfGFIA implements View.OnClickListener {
        public final /* synthetic */ TextView fdmP9GD;
        public final /* synthetic */ TextView gmzPK;
        public final /* synthetic */ ArrayList njNibPNp;
        public final /* synthetic */ LzHtV pz7TsV;
        public final /* synthetic */ TextView vo5p9AUA;
        public final /* synthetic */ CJROrderedCart vskcqLTQ;
        public final /* synthetic */ TextView xINpNt2d;
        public final /* synthetic */ TextView zYD7SXW6;

        public AfGFIA(ArrayList arrayList, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, CJROrderedCart cJROrderedCart, LzHtV lzHtV) {
            this.njNibPNp = arrayList;
            this.vo5p9AUA = textView;
            this.gmzPK = textView2;
            this.zYD7SXW6 = textView3;
            this.xINpNt2d = textView4;
            this.fdmP9GD = textView5;
            this.vskcqLTQ = cJROrderedCart;
            this.pz7TsV = lzHtV;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AJROrderSummaryActivityBase.this.gqSXcI(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD, this.vskcqLTQ);
            AJROrderSummaryActivityBase aJROrderSummaryActivityBase = AJROrderSummaryActivityBase.this;
            LzHtV lzHtV = this.pz7TsV;
            aJROrderSummaryActivityBase.lyH8ExB8(lzHtV.gGesuy64, lzHtV.oG3PNj, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class AliKj1I implements View.OnClickListener {
        public final /* synthetic */ TextView fdmP9GD;
        public final /* synthetic */ TextView gmzPK;
        public final /* synthetic */ ArrayList njNibPNp;
        public final /* synthetic */ LzHtV pz7TsV;
        public final /* synthetic */ TextView vo5p9AUA;
        public final /* synthetic */ CJROrderedCart vskcqLTQ;
        public final /* synthetic */ TextView xINpNt2d;
        public final /* synthetic */ TextView zYD7SXW6;

        public AliKj1I(ArrayList arrayList, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, CJROrderedCart cJROrderedCart, LzHtV lzHtV) {
            this.njNibPNp = arrayList;
            this.vo5p9AUA = textView;
            this.gmzPK = textView2;
            this.zYD7SXW6 = textView3;
            this.xINpNt2d = textView4;
            this.fdmP9GD = textView5;
            this.vskcqLTQ = cJROrderedCart;
            this.pz7TsV = lzHtV;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AJROrderSummaryActivityBase.this.gqSXcI(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD, this.vskcqLTQ);
            AJROrderSummaryActivityBase aJROrderSummaryActivityBase = AJROrderSummaryActivityBase.this;
            LzHtV lzHtV = this.pz7TsV;
            aJROrderSummaryActivityBase.lyH8ExB8(lzHtV.asrpyB, lzHtV.k1RnCK1W, lzHtV.pIeOLUO0);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class B7egvu implements View.OnClickListener {
        public final /* synthetic */ Context gmzPK;
        public final /* synthetic */ CJROrderSummaryProductDetail njNibPNp;
        public final /* synthetic */ CJROrderedCart vo5p9AUA;

        public B7egvu(CJROrderSummaryProductDetail cJROrderSummaryProductDetail, CJROrderedCart cJROrderedCart, Context context) {
            this.njNibPNp = cJROrderSummaryProductDetail;
            this.vo5p9AUA = cJROrderedCart;
            this.gmzPK = context;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AJROrderSummaryActivityBase aJROrderSummaryActivityBase = AJROrderSummaryActivityBase.this;
            aJROrderSummaryActivityBase.showProgressDialog(aJROrderSummaryActivityBase, aJROrderSummaryActivityBase.getResources().getString(R.string.please_wait_progress_msg));
            if (p497q7.LNd998w.dhljW(AJROrderSummaryActivityBase.this)) {
                AJROrderSummaryActivityBase.this.dbW47();
            }
            if (this.njNibPNp.getVertical().equalsIgnoreCase(p497q7.SFMiYa.FS_NAME_TICKETS)) {
                AJROrderSummaryActivityBase aJROrderSummaryActivityBase2 = AJROrderSummaryActivityBase.this;
                aJROrderSummaryActivityBase2.z8FYmQ(this.vo5p9AUA, aJROrderSummaryActivityBase2.t6vEnjR);
                return;
            }
            if (this.njNibPNp.getVertical().equalsIgnoreCase(p497q7.SFMiYa.FS_NAME_HOTELS)) {
                AJROrderSummaryActivityBase.this.cVesuPTl();
                return;
            }
            if (this.njNibPNp.getVertical().equalsIgnoreCase("Wallet")) {
                if (this.vo5p9AUA != null) {
                    AJROrderSummaryActivityBase.this.removeProgressDialog();
                    AJROrderSummaryActivityBase.this.zrwc2M8();
                    if (!String.valueOf(this.njNibPNp.getId()).equalsIgnoreCase(GTMLoader.pGHyP().r1Qlf())) {
                        AJROrderSummaryActivityBase.this.nQhc4EwB(Double.toString(this.vo5p9AUA.getPrice()));
                        return;
                    }
                    Intent gvOrAddMoneyIntent = AddMoneySdkHelper.getGvOrAddMoneyIntent(this.gmzPK, AddMoneyDeepLinkConstant.INSTANCE.getGV_TAB());
                    Map<String, String> rechargeConfiguration = this.vo5p9AUA.getRechargeConfiguration();
                    if (rechargeConfiguration != null) {
                        gvOrAddMoneyIntent.putExtra("amount", rechargeConfiguration.get("price"));
                        gvOrAddMoneyIntent.putExtra(AddMoneyConstants.EXTRA_ADD_MONEY_GV_RECIEVER_NAME, rechargeConfiguration.get("name"));
                        gvOrAddMoneyIntent.putExtra(AddMoneyConstants.EXTRA_ADD_MONEY_GV_RECIEVER_MOBILE, rechargeConfiguration.get(AJROrderSummaryActivityBase.this.eLTtT));
                    }
                    AJROrderSummaryActivityBase.this.startActivity(gvOrAddMoneyIntent);
                    AJROrderSummaryActivityBase.this.finish();
                    return;
                }
                return;
            }
            if (this.njNibPNp.getVertical().equalsIgnoreCase("Recharge")) {
                AJROrderSummaryActivityBase.this.pWVfDNv(this.vo5p9AUA);
                return;
            }
            if (this.njNibPNp.getVertical().equalsIgnoreCase(p497q7.SFMiYa.FS_NAME_MOVIES)) {
                AJROrderSummaryActivityBase.this.aYNvW();
                return;
            }
            if (this.njNibPNp.getVertical().equalsIgnoreCase(p497q7.SFMiYa.FS_NAME_EVENT)) {
                AJROrderSummaryActivityBase.this.lCjgB6Qn();
                return;
            }
            if (this.njNibPNp.getVertical().equalsIgnoreCase("Flights")) {
                AJROrderSummaryActivityBase aJROrderSummaryActivityBase3 = AJROrderSummaryActivityBase.this;
                aJROrderSummaryActivityBase3.fl0uGCpi(this.vo5p9AUA, aJROrderSummaryActivityBase3.t6vEnjR);
            } else if (net.one97.paytm.utils.PGzD6265.zDWsfFRp(this.njNibPNp.getVertical(), this.gmzPK)) {
                AJROrderSummaryActivityBase.this.pWVfDNv(this.vo5p9AUA);
            } else if (this.njNibPNp.getVertical().equalsIgnoreCase(p497q7.SFMiYa.FS_ADD_MONEY_TO_PPB) || this.njNibPNp.getVertical().equalsIgnoreCase("Paytm Payments Bank")) {
                AJROrderSummaryActivityBase.this.jbJcSKo(this.vo5p9AUA);
            } else {
                AJROrderSummaryActivityBase.this.idA9qq(this.vo5p9AUA);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class BcXKTU implements View.OnClickListener {
        public BcXKTU() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AJROrderSummaryActivityBase.this.fHcjTPEy();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class BgOcqi implements View.OnClickListener {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ String zYD7SXW6;

        public BgOcqi(String str, String str2, String str3, String str4) {
            this.njNibPNp = str;
            this.vo5p9AUA = str2;
            this.gmzPK = str3;
            this.zYD7SXW6 = str4;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                AJROrderSummaryActivityBase.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.ENGLISH, "geo:%1s,%1s?q=%1s,%1s", this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6))));
            } catch (ActivityNotFoundException unused) {
                AJROrderSummaryActivityBase aJROrderSummaryActivityBase = AJROrderSummaryActivityBase.this;
                Toast.makeText(aJROrderSummaryActivityBase, aJROrderSummaryActivityBase.getResources().getString(R.string.no_application_to_view_maps_toast_msg), 0).show();
            } catch (Exception unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Bv3FS extends TimerTask {

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Runnable {
            public MY3jR() {
            }

            @Override // java.lang.Runnable
            public void run() {
                AJROrderSummaryActivityBase aJROrderSummaryActivityBase = AJROrderSummaryActivityBase.this;
                aJROrderSummaryActivityBase.uIJsixdt(aJROrderSummaryActivityBase.cYUiV);
            }
        }

        public Bv3FS() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            AJROrderSummaryActivityBase.this.yTL1Gt.post(new MY3jR());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class CPitRVD implements Runnable {
        public CPitRVD() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AJROrderSummaryActivityBase.this.findViewById(R.id.summary_progress_bar).setVisibility(8);
            if (AJROrderSummaryActivityBase.this.t6vEnjR == null) {
                AJROrderSummaryActivityBase.this.findViewById(R.id.scroll_view).setVisibility(8);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class CWlPQz9u implements B7.RFQ3AA8 {
        public final /* synthetic */ LzHtV eszJ2B0a;

        public CWlPQz9u(LzHtV lzHtV) {
            this.eszJ2B0a = lzHtV;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Bitmap bitmap, B7.LNd998w lNd998w) {
            if (bitmap != null) {
                this.eszJ2B0a.jAMNa31d.setImageBitmap(bitmap);
                this.eszJ2B0a.sVizei.setVisibility(8);
            }
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            AJROrderSummaryActivityBase.this.nyKK2WYF(this.eszJ2B0a);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Ctz0A extends BaseAdapter {
        public LayoutInflater njNibPNp;

        public Ctz0A(Context context) {
            AJROrderSummaryActivityBase.this.sKXAQ1t = context;
            this.njNibPNp = (LayoutInflater) AJROrderSummaryActivityBase.this.sKXAQ1t.getSystemService("layout_inflater");
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return AJROrderSummaryActivityBase.this.v8p4FNN.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i10) {
            return Integer.valueOf(i10);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            View viewInflate;
            MCUSO mcuso;
            if (view == null) {
                mcuso = AJROrderSummaryActivityBase.this.new MCUSO();
                viewInflate = this.njNibPNp.inflate(R.layout.contact_all_reason_single_item, (ViewGroup) null);
                mcuso.eszJ2B0a = (CheckedTextView) viewInflate.findViewById(R.id.singleItem);
                viewInflate.setTag(mcuso);
            } else {
                viewInflate = view;
                mcuso = (MCUSO) view.getTag();
            }
            if (!TextUtils.isEmpty((CharSequence) AJROrderSummaryActivityBase.this.v8p4FNN.get(i10))) {
                mcuso.eszJ2B0a.setText(((String) AJROrderSummaryActivityBase.this.v8p4FNN.get(i10)).trim());
            }
            return viewInflate;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class CuakH3s9 implements Ml.JQAVH {
        public CuakH3s9() {
        }

        @Override // Ml.JQAVH
        public void pz7TsV(String str, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
            AJROrderSummaryActivityBase.this.handleErrorCode(i10, iJRPaytmDataModel, networkCustomError);
        }

        @Override // Ml.JQAVH
        public void sisiEl(String str, IJRPaytmDataModel iJRPaytmDataModel, Object obj) {
            AJROrderSummaryActivityBase.this.onApiSuccess(iJRPaytmDataModel);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class D4KLUvX implements PaytmCommonApiListener {
        public D4KLUvX() {
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            AJROrderSummaryActivityBase.this.mfomz4e();
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            if ((iJRPaytmDataModel instanceof CJRHomePageV2) && new CJRHomePageV2().getErrorMsg() == null) {
                AJROrderSummaryActivityBase.this.kZTVc = (CJRHomePageV2) iJRPaytmDataModel;
                AJROrderSummaryActivityBase.this.qg4zObi = true;
                if (AJROrderSummaryActivityBase.this.t6vEnjR != null) {
                    AJROrderSummaryActivityBase.this.qkT1Yev();
                }
                AJROrderSummaryActivityBase.this.xK57Pq();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Db8eU7XV implements View.OnClickListener {
        public final /* synthetic */ CJROrderedCart fdmP9GD;
        public final /* synthetic */ TextView gmzPK;
        public final /* synthetic */ TextView njNibPNp;
        public final /* synthetic */ TextView vo5p9AUA;
        public final /* synthetic */ SpannableStringBuilder xINpNt2d;
        public final /* synthetic */ TextView zYD7SXW6;

        public Db8eU7XV(TextView textView, TextView textView2, TextView textView3, TextView textView4, SpannableStringBuilder spannableStringBuilder, CJROrderedCart cJROrderedCart) {
            this.njNibPNp = textView;
            this.vo5p9AUA = textView2;
            this.gmzPK = textView3;
            this.zYD7SXW6 = textView4;
            this.xINpNt2d = spannableStringBuilder;
            this.fdmP9GD = cJROrderedCart;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.njNibPNp.setVisibility(4);
            this.vo5p9AUA.setVisibility(0);
            this.gmzPK.setVisibility(8);
            this.zYD7SXW6.setText(this.xINpNt2d);
            AJROrderSummaryActivityBase.this.fqMRXWn(this.xINpNt2d.toString(), this.zYD7SXW6, this.fdmP9GD);
            this.zYD7SXW6.setVisibility(0);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class DrXCNOo9 implements View.OnClickListener {
        public DrXCNOo9() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AJROrderSummaryActivityBase.this.odQfI1();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class ECK8f implements View.OnClickListener {
        public final /* synthetic */ TextView njNibPNp;

        public ECK8f(TextView textView) {
            this.njNibPNp = textView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AJROrderSummaryActivityBase.this.zf8FpS1(this.njNibPNp);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class EY5bX implements View.OnClickListener {
        public final /* synthetic */ TextView fdmP9GD;
        public final /* synthetic */ TextView gmzPK;
        public final /* synthetic */ ArrayList njNibPNp;
        public final /* synthetic */ LzHtV pz7TsV;
        public final /* synthetic */ TextView vo5p9AUA;
        public final /* synthetic */ CJROrderedCart vskcqLTQ;
        public final /* synthetic */ TextView xINpNt2d;
        public final /* synthetic */ TextView zYD7SXW6;

        public EY5bX(ArrayList arrayList, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, CJROrderedCart cJROrderedCart, LzHtV lzHtV) {
            this.njNibPNp = arrayList;
            this.vo5p9AUA = textView;
            this.gmzPK = textView2;
            this.zYD7SXW6 = textView3;
            this.xINpNt2d = textView4;
            this.fdmP9GD = textView5;
            this.vskcqLTQ = cJROrderedCart;
            this.pz7TsV = lzHtV;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AJROrderSummaryActivityBase.this.gqSXcI(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD, this.vskcqLTQ);
            AJROrderSummaryActivityBase aJROrderSummaryActivityBase = AJROrderSummaryActivityBase.this;
            LzHtV lzHtV = this.pz7TsV;
            aJROrderSummaryActivityBase.lyH8ExB8(lzHtV.gGesuy64, lzHtV.jwHWK, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class ExpandedProfileURLSpanNoUnderline extends URLSpan {
        public ExpandedProfileURLSpanNoUnderline(String str) {
            super(str);
        }

        @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
        public void onClick(View view) throws JSONException {
            net.one97.paytm.recharge.common.utils.ZQB7k.n84TFkA9(AJROrderSummaryActivityBase.this, "");
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setUnderlineText(false);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class ExpandedURLSpanNoUnderline extends URLSpan {
        public CJROrderedCart njNibPNp;

        public ExpandedURLSpanNoUnderline(String str, CJROrderedCart cJROrderedCart) {
            super(str);
            this.njNibPNp = cJROrderedCart;
        }

        @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
        public void onClick(View view) {
            String url = getURL();
            if (TextUtils.isEmpty(url)) {
                AJROrderSummaryActivityBase.this.onMailAtPaytmClicked(null);
                return;
            }
            if (!url.equalsIgnoreCase(AJROrderSummaryActivityBase.this.getResources().getString(R.string.order_summary_what_is_paytm_wallet) + "?")) {
                if (url.equalsIgnoreCase(AJROrderSummaryActivityBase.this.getResources().getString(R.string.order_summary_contact_us))) {
                    AJROrderSummaryActivityBase.this.bdisc7a(this.njNibPNp);
                }
            } else if (GTMLoader.pGHyP().fJF5ikJ() != null) {
                Intent intent = new Intent(AJROrderSummaryActivityBase.this, (Class<?>) AJRWebViewActivity.class);
                String strIvfTYNl = p497q7.Bv3FS.ivfTYNl(GTMLoader.pGHyP().fJF5ikJ(), AJROrderSummaryActivityBase.this.getBaseContext());
                if (TextUtils.isEmpty(GTMLoader.pGHyP().fJF5ikJ())) {
                    intent.putExtra("url", p497q7.SFMiYa.PAYTM_CASH_FAQ);
                } else {
                    intent.putExtra("url", strIvfTYNl);
                }
                intent.putExtra("title", AJROrderSummaryActivityBase.this.getResources().getString(R.string.paytm_wallet));
                AJROrderSummaryActivityBase.this.startActivity(intent);
            }
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setUnderlineText(false);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class FjjWA4N {
        public RelativeLayout eszJ2B0a;

        public FjjWA4N() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class FsJiNjAN implements View.OnClickListener {
        public final /* synthetic */ CJROrderSummaryRatingModel njNibPNp;
        public final /* synthetic */ CJROrderedCart vo5p9AUA;

        public FsJiNjAN(CJROrderSummaryRatingModel cJROrderSummaryRatingModel, CJROrderedCart cJROrderedCart) {
            this.njNibPNp = cJROrderSummaryRatingModel;
            this.vo5p9AUA = cJROrderedCart;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AJROrderSummaryActivityBase.this.zDYgPsj(this.njNibPNp, this.vo5p9AUA, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class FtRxP0tp implements Runnable {
        public final /* synthetic */ Nb.RFQ3AA8 njNibPNp;

        public FtRxP0tp(Nb.RFQ3AA8 rfq3aa8) {
            this.njNibPNp = rfq3aa8;
        }

        @Override // java.lang.Runnable
        public void run() {
            AJROrderSummaryActivityBase.this.jpIDt.setAdapter(this.njNibPNp);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class GMtmhHQ implements View.OnClickListener {
        public final /* synthetic */ TextView fdmP9GD;
        public final /* synthetic */ TextView gmzPK;
        public final /* synthetic */ ArrayList njNibPNp;
        public final /* synthetic */ LzHtV pz7TsV;
        public final /* synthetic */ TextView vo5p9AUA;
        public final /* synthetic */ CJROrderedCart vskcqLTQ;
        public final /* synthetic */ TextView xINpNt2d;
        public final /* synthetic */ TextView zYD7SXW6;

        public GMtmhHQ(ArrayList arrayList, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, CJROrderedCart cJROrderedCart, LzHtV lzHtV) {
            this.njNibPNp = arrayList;
            this.vo5p9AUA = textView;
            this.gmzPK = textView2;
            this.zYD7SXW6 = textView3;
            this.xINpNt2d = textView4;
            this.fdmP9GD = textView5;
            this.vskcqLTQ = cJROrderedCart;
            this.pz7TsV = lzHtV;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AJROrderSummaryActivityBase.this.gqSXcI(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD, this.vskcqLTQ);
            AJROrderSummaryActivityBase aJROrderSummaryActivityBase = AJROrderSummaryActivityBase.this;
            LzHtV lzHtV = this.pz7TsV;
            aJROrderSummaryActivityBase.lyH8ExB8(lzHtV.asrpyB, lzHtV.ax4dV, lzHtV.pIeOLUO0);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class GU39Hcg implements AdapterView.OnItemClickListener {
        public final /* synthetic */ CJROffersDetails njNibPNp;

        public GU39Hcg(CJROffersDetails cJROffersDetails) {
            this.njNibPNp = cJROffersDetails;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
            String uRLType = this.njNibPNp.getmOfferItems().get(i10).getURLType();
            if ((!TextUtils.isEmpty(AJROrderSummaryActivityBase.this.xdu68) && uRLType.equalsIgnoreCase(AJROrderSummaryActivityBase.this.xdu68)) || uRLType.equalsIgnoreCase(p497q7.SFMiYa.NATIVE) || uRLType.equalsIgnoreCase(p497q7.SFMiYa.URL_TYPE_FLIGHTTICKET)) {
                AJROrderSummaryActivityBase.this.bRXGY6SL(i10, this.njNibPNp);
            } else if (uRLType.equalsIgnoreCase("referral")) {
                AJROrderSummaryActivityBase.this.wt5kWWR();
            } else {
                AJROrderSummaryActivityBase.this.mMVNn(this.njNibPNp.getmOfferItems().get(i10));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class H8UuVVi implements View.OnClickListener {
        public final /* synthetic */ ArrayList njNibPNp;
        public final /* synthetic */ RadioButton[] vo5p9AUA;

        public H8UuVVi(ArrayList arrayList, RadioButton[] radioButtonArr) {
            this.njNibPNp = arrayList;
            this.vo5p9AUA = radioButtonArr;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CJROrderSummaryAction cJROrderSummaryAction;
            try {
                int size = this.njNibPNp.size();
                int i10 = 0;
                while (true) {
                    if (i10 >= size) {
                        cJROrderSummaryAction = null;
                        break;
                    } else {
                        if (this.vo5p9AUA[i10].isChecked()) {
                            cJROrderSummaryAction = (CJROrderSummaryAction) this.njNibPNp.get(i10);
                            break;
                        }
                        i10++;
                    }
                }
                if (cJROrderSummaryAction == null || cJROrderSummaryAction.getUrlParams() == null || cJROrderSummaryAction.getUrlParams().getMethod() == null || !cJROrderSummaryAction.getUrlParams().getMethod().equalsIgnoreCase("POST")) {
                    AJROrderSummaryActivityBase.this.vxViW(cJROrderSummaryAction.getUrlParams().getUrl(), false);
                } else {
                    AJROrderSummaryActivityBase.this.h0P4LE(cJROrderSummaryAction.getUrlParams().getUrl(), cJROrderSummaryAction.getUrlParams().getBody() != null ? cJROrderSummaryAction.getUrlParams().getBody().toString() : null, false);
                }
            } catch (Exception e10) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class HUwff extends TimerTask {

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Runnable {
            public MY3jR() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (AJROrderSummaryActivityBase.this.isFinishing()) {
                    return;
                }
                net.one97.paytm.widget.LksRT6.qLLw0g(AJROrderSummaryActivityBase.this);
            }
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            AJROrderSummaryActivityBase.this.qxaeMne0();
            AJROrderSummaryActivityBase.this.runOnUiThread(new MY3jR());
        }

        public HUwff() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class I1KGSb0S implements View.OnClickListener {
        public final /* synthetic */ CJROrderSummaryProductDetail njNibPNp;
        public final /* synthetic */ CJROrderSummaryProductDetail vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR extends HashMap {
            public MY3jR() {
                put("cart_item_url", I1KGSb0S.this.njNibPNp.getURL());
                put("extra_home_data", AJROrderSummaryActivityBase.this.dNJwzjp3(String.valueOf(I1KGSb0S.this.vo5p9AUA.getId()), I1KGSb0S.this.vo5p9AUA));
                put("origin", "summary");
            }
        }

        public I1KGSb0S(CJROrderSummaryProductDetail cJROrderSummaryProductDetail, CJROrderSummaryProductDetail cJROrderSummaryProductDetail2) {
            this.njNibPNp = cJROrderSummaryProductDetail;
            this.vo5p9AUA = cJROrderSummaryProductDetail2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CJROrderSummaryProductDetail cJROrderSummaryProductDetail;
            if (AJROrderSummaryActivityBase.this.lKnpM7O() || AJROrderSummaryActivityBase.this.aRmHkhV(this.njNibPNp.getId()) || (cJROrderSummaryProductDetail = this.vo5p9AUA) == null || cJROrderSummaryProductDetail.getProductType() == null || TextUtils.isEmpty(this.vo5p9AUA.getProductType()) || this.vo5p9AUA.getProductType().equalsIgnoreCase("Recharge") || !AJROrderSummaryActivityBase.this.o4gzeD() || AJROrderSummaryActivityBase.this.oLd0jsRV(this.njNibPNp) || AJROrderSummaryActivityBase.this.gkH7cc5() || AJROrderSummaryActivityBase.this.zMO5wV() || AJROrderSummaryActivityBase.this.uVuh9VFA(this.vo5p9AUA) || AJROrderSummaryActivityBase.this.fmcFfo9() || AJROrderSummaryActivityBase.this.ddYrw()) {
                return;
            }
            CJROrderSummaryProductDetail cJROrderSummaryProductDetail2 = this.njNibPNp;
            if (cJROrderSummaryProductDetail2 != null) {
                cJROrderSummaryProductDetail2.getURL();
            }
            p594te.MY3jR.bsO5Vo(AJROrderSummaryActivityBase.this.getApplicationContext(), "product", new MY3jR());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class IJQvNt implements View.OnClickListener {
        public final /* synthetic */ CJROrderSummaryAction njNibPNp;

        public IJQvNt(CJROrderSummaryAction cJROrderSummaryAction) {
            this.njNibPNp = cJROrderSummaryAction;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int id2 = view.getId();
            if (id2 == R.id.dialog_ic_cancel) {
                AJROrderSummaryActivityBase.this.pShAnnp.dismiss();
            } else {
                if (id2 != R.id.dialog_ic_ok) {
                    return;
                }
                AJROrderSummaryActivityBase.this.bglEEIR(this.njNibPNp);
                AJROrderSummaryActivityBase.this.pShAnnp.dismiss();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class IMpOqqn implements View.OnClickListener {
        public final /* synthetic */ CJROrderedCart njNibPNp;

        public IMpOqqn(CJROrderedCart cJROrderedCart) {
            this.njNibPNp = cJROrderedCart;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AJROrderSummaryActivityBase aJROrderSummaryActivityBase = AJROrderSummaryActivityBase.this;
            CJROrderedCart cJROrderedCart = this.njNibPNp;
            aJROrderSummaryActivityBase.frcMSIWS(cJROrderedCart, cJROrderedCart.getOtherTaxes());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class ItX6BnZf implements View.OnClickListener {
        public final /* synthetic */ TextView fdmP9GD;
        public final /* synthetic */ TextView gmzPK;
        public final /* synthetic */ ArrayList njNibPNp;
        public final /* synthetic */ LzHtV pz7TsV;
        public final /* synthetic */ TextView vo5p9AUA;
        public final /* synthetic */ CJROrderedCart vskcqLTQ;
        public final /* synthetic */ TextView xINpNt2d;
        public final /* synthetic */ TextView zYD7SXW6;

        public ItX6BnZf(ArrayList arrayList, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, CJROrderedCart cJROrderedCart, LzHtV lzHtV) {
            this.njNibPNp = arrayList;
            this.vo5p9AUA = textView;
            this.gmzPK = textView2;
            this.zYD7SXW6 = textView3;
            this.xINpNt2d = textView4;
            this.fdmP9GD = textView5;
            this.vskcqLTQ = cJROrderedCart;
            this.pz7TsV = lzHtV;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AJROrderSummaryActivityBase.this.gqSXcI(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD, this.vskcqLTQ);
            AJROrderSummaryActivityBase aJROrderSummaryActivityBase = AJROrderSummaryActivityBase.this;
            LzHtV lzHtV = this.pz7TsV;
            aJROrderSummaryActivityBase.lyH8ExB8(lzHtV.ax4dV, lzHtV.k1RnCK1W, lzHtV.pIeOLUO0);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class JQAVH implements View.OnClickListener {
        public JQAVH() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                if (view.getTag() != null) {
                    CJRHomePageItem cJRHomePageItem = (CJRHomePageItem) view.getTag();
                    String url = cJRHomePageItem.getURL();
                    if (!TextUtils.isEmpty(url) && url.startsWith("paytmmp://")) {
                        AJROrderSummaryActivityBase.this.tEbMphw(cJRHomePageItem.getURLType(), cJRHomePageItem, null, 0, null, false, "");
                        return;
                    }
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
            Qd.MY3jR.eszJ2B0a(AJROrderSummaryActivityBase.this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Jg4Z0Io9 implements RadioGroup.OnCheckedChangeListener {
        public final /* synthetic */ LzHtV njNibPNp;

        public Jg4Z0Io9(LzHtV lzHtV) {
            this.njNibPNp = lzHtV;
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i10) {
            this.njNibPNp.nyeBEo.setEnabled(true);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class KpPYc30 implements View.OnClickListener {
        public KpPYc30() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AJROrderSummaryActivityBase.this.odQfI1();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Kuh1mAB7 implements View.OnClickListener {
        public final /* synthetic */ CJROrderedCart njNibPNp;

        public Kuh1mAB7(CJROrderedCart cJROrderedCart) {
            this.njNibPNp = cJROrderedCart;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AJROrderSummaryActivityBase.this.jMJwZ = true;
            Intent intent = new Intent(AJROrderSummaryActivityBase.this, (Class<?>) AJRSellarRating.class);
            intent.putExtra("item_id", this.njNibPNp.getId());
            intent.putExtra("merchant_id", this.njNibPNp.getMerchantId());
            AJROrderSummaryActivityBase.this.startActivity(intent);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LksRT6 implements RadioGroup.OnCheckedChangeListener {
        public final /* synthetic */ LzHtV njNibPNp;

        public LksRT6(LzHtV lzHtV) {
            this.njNibPNp = lzHtV;
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i10) {
            this.njNibPNp.eTQUrp.setEnabled(true);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Lx1jI implements Runnable {
        public Lx1jI() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AJROrderSummaryActivityBase.this.fHcjTPEy();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LzHtV {
        public TextView aB0u11;
        public RelativeLayout aJzbOa5L;
        public ProgressBar aNB31q;
        public ImageView aXYSYCVY;
        public TextView aaT6EaG;
        public TextView ahxwvx7;
        public LinearLayout ajI4U;
        public ImageView akPTh9t;
        public TextView asrpyB;
        public TextView ax4dV;
        public RelativeLayout bJd1xA;
        public ImageView bYzRfh;
        public RelativeLayout baBvqf;
        public TextView bbHLTg0;
        public RelativeLayout bsO5Vo;
        public TextView bzHsCEa;
        public RelativeLayout c1pvtY;
        public TextView cNOKsX;
        public TextView cS1hSU;
        public RelativeLayout cSo0B;
        public TextView ceTXybVl;
        public TextView cn2fu;
        public LinearLayout d3penA;
        public TextView dQccS3;
        public ImageView dSqtT;
        public TextView dUI84;
        public RelativeLayout dhljW;
        public Button e0iijGfH;
        public LinearLayout e13FQ6;
        public TextView eGN7m5;
        public RelativeLayout eImdmIyv;
        public TextView eLbhX59K;
        public TextView eS7gMnr;
        public Button eTQUrp;
        public TextView eeGvX4e;
        public TextView egsKh;
        public RelativeLayout elpzZmY;
        public RelativeLayout eszJ2B0a;
        public LinearLayout f4bPf;
        public Button fDw2PHn;
        public ProgressBar fIz14cTt;
        public TextView fJF5ikJ;
        public TextView fk0tr;
        public TextView fxjjp3L;
        public ImageView g6RGH0;
        public TextView gA0EO;
        public TextView gGesuy64;
        public TextView gOqrBax;
        public TextView gUh8W;
        public ImageView gbFHS2;
        public TextView h50zL1N;
        public RelativeLayout hFmLjv;
        public TextView hOK23P5;
        public TextView hOufK;
        public LinearLayout hdY4U1I;
        public Button hk3cm;
        public RelativeLayout htsFy;
        public LinearLayout hykDcAq;
        public LinearLayout i8UtiT;
        public ImageView iH2Sq1o7;
        public TextView iQJlO;
        public ImageView iQPti;
        public LinearLayout iqeJCB;
        public LinearLayout ivfTYNl;
        public RelativeLayout ixFdeR;
        public RelativeLayout j7Fl83;
        public RelativeLayout jAM6dcNA;
        public ImageView jAMNa31d;
        public TextView jNLC3lHE;
        public TextView jQ1un5PA;
        public TextView jcL6PiUV;
        public RadioGroup jdF33N;
        public TextView jwHWK;
        public TextView k1RnCK1W;
        public TextView k3b39g5;
        public TextView k85yoboL;
        public TextView kHUok5hr;
        public TextView kOOHmYh;
        public TextView kYt7w;
        public LinearLayout ksKCnVS;
        public TextView kuaYnerb;
        public TextView kwniG;
        public TextView lAA5v0F;
        public TextView lJEvO;
        public TextView lLajV96G;
        public TextView lRish;
        public TextView leZeY;
        public TextView lfkSI;
        public ProgressBar m7KrVcu;
        public TextView m8rcW6;
        public RelativeLayout mK94T;
        public TextView mO2eijT;
        public LinearLayout mTWLV;
        public RelativeLayout mbqfW;
        public LinearLayout mdZSo;
        public TextView mnnFu;
        public RelativeLayout mpAwBV;
        public RelativeLayout mtvoSHYx;
        public ProgressBar myMyVU;
        public LinearLayout n40GqHTQ;
        public RelativeLayout n84TFkA9;
        public RelativeLayout nCkWf;
        public TextView nTsRtF9;
        public ImageView nZaGFW;
        public TextView nuVNgEgU;
        public Button nyeBEo;
        public TextView o2Yc6s8;
        public TextView o8XBpFs;
        public RelativeLayout oFBLnx7;
        public TextView oG3PNj;
        public TextView oZ7qYn;
        public RelativeLayout oZuW0;
        public ImageView oqgjooY;
        public TextView osx7Pl0E;
        public TextView ouycaSm;
        public ImageView owktvLvb;
        public RelativeLayout oyaOvpOs;
        public TextView p5ixf7A;
        public RelativeLayout pCNha;
        public ImageView pGHyP;
        public TextView pIeOLUO0;
        public LinearLayout pRC4y;
        public RelativeLayout pXVfQS;
        public TextView pYrsb;
        public LinearLayout pe41HzYS;
        public TextView pfHToxF;
        public ImageView pjLCAo;
        public ImageView pv6OM;
        public LinearLayout pwNLHN6;
        public TextView q1ORKN;
        public LinearLayout q621agW;
        public TextView qCP0O;
        public TextView qLLw0g;
        public TextView qTUhfZ;
        public TextView r1Qlf;
        public TextView r5PETn;
        public ImageView rCZ0V;
        public LinearLayout rD35B;
        public ImageView rE2D9ww;
        public RelativeLayout rFPiQv6;
        public TextView rGuJugJ;
        public LinearLayout rJCQt16;
        public TextView rJZoEBN;
        public TextView rOicYIrx;
        public TextView rjljd6i;
        public TextView rrOpSI;
        public RelativeLayout rtsRj;
        public RelativeLayout rxiMtKDl;
        public RelativeLayout sMxPLer;
        public ProgressBar sVizei;
        public TextView sgCXktTD;
        public ProgressBar sgXstV;
        public ImageView supclA;
        public RelativeLayout sxIF4R1;
        public TextView t6NhO2;
        public LinearLayout tF6en9aP;
        public RatingBar tLvuDX9;
        public TextView tV9jQB5;
        public TextView u4hrVG5i;
        public TextView uGNMI;
        public TextView uTIfLNK0;
        public TextView uYRSwDm;
        public LinearLayout ueK9oLv;
        public LinearLayout vBYu1;
        public LinearLayout vY04b;
        public LinearLayout vZ7b2;
        public TextView vtWRdB6;
        public TextView wZvYQ;
        public LinearLayout wsnPLH;
        public RadioGroup wtGiK9b;
        public ImageView wzitIAJ8;
        public TextView xAepMXB;
        public TextView xaBTL6e;
        public TextView xh7Miikf;
        public TextView xtDvlagA;
        public RelativeLayout xtQACAHT;
        public LinearLayout yRR2N;
        public LinearLayout yRhi0ouT;
        public ProgressBar ydGaB1bU;
        public RelativeLayout yeAakhkZ;
        public RelativeLayout ygu2r;
        public TextView yiLiUsMh;
        public RelativeLayout ytuWpJ;
        public RelativeLayout ywA25jds;
        public LinearLayout yxejkub;
        public TextView z3luKc;
        public View zDWsfFRp;
        public TextView zPJpxWz;
        public TextView zY0gbzI;
        public ImageView zgyCN88q;
        public LinearLayout zlPyDfl;
        public TextView znIff;
        public TextView zqwV0;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MCUSO {
        public CheckedTextView eszJ2B0a;

        public MCUSO() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends TimerTask {

        /* JADX INFO: renamed from: net.one97.paytm.AJROrderSummaryActivityBase$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class RunnableC1576MY3jR implements Runnable {
            public RunnableC1576MY3jR() {
            }

            @Override // java.lang.Runnable
            public void run() {
                AJROrderSummaryActivityBase aJROrderSummaryActivityBase = AJROrderSummaryActivityBase.this;
                aJROrderSummaryActivityBase.uIJsixdt(aJROrderSummaryActivityBase.cYUiV);
            }
        }

        public MY3jR() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            AJROrderSummaryActivityBase.this.yTL1Gt.post(new RunnableC1576MY3jR());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements View.OnClickListener {
        public N1vNRFSd() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AJROrderSummaryActivityBase.this.yCg4C59z();
            CJRHomePageItem cJRHomePageItem = new CJRHomePageItem();
            cJRHomePageItem.setDeeplink("paytmmp://gold-sip");
            cJRHomePageItem.setUrlType(p497q7.SFMiYa.URL_TYPE_DIGITAL_GOLD_SIP);
            Bundle bundle = new Bundle();
            bundle.putString("url_type", p497q7.SFMiYa.URL_TYPE_DIGITAL_GOLD_SIP);
            bundle.putSerializable(p497q7.SFMiYa.EXTRA_INTENT_LOAD_PAGE_DATAMODEL, cJRHomePageItem);
            AJROrderSummaryActivityBase.this.yNamUCt(bundle, true);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class NUIvmoc implements View.OnClickListener {
        public final /* synthetic */ long njNibPNp;

        public NUIvmoc(long j10) {
            this.njNibPNp = j10;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AJROrderSummaryActivityBase.this.kJtkA(this.njNibPNp);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class O0DWnU implements View.OnClickListener {
        public final /* synthetic */ CJROrderedCart njNibPNp;

        public O0DWnU(CJROrderedCart cJROrderedCart) {
            this.njNibPNp = cJROrderedCart;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AJROrderSummaryActivityBase.this.bdisc7a(this.njNibPNp);
            AJROrderSummaryActivityBase.this.o9Sy5U("Contact Customer Care");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class O5Z56VT6 implements Runnable {
        public final /* synthetic */ NetworkCustomError njNibPNp;

        public O5Z56VT6(NetworkCustomError networkCustomError) {
            this.njNibPNp = networkCustomError;
        }

        /* JADX WARN: Code duplicated, block: B:31:0x00df  */
        @Override // java.lang.Runnable
        public void run() {
            AJROrderSummaryActivityBase.this.findViewById(R.id.summary_progress_bar).setVisibility(8);
            if (AJROrderSummaryActivityBase.this.t6vEnjR == null) {
                AJROrderSummaryActivityBase.this.findViewById(R.id.scroll_view).setVisibility(8);
            }
            NetworkCustomError networkCustomError = this.njNibPNp;
            if (networkCustomError != null) {
                if (!TextUtils.isEmpty(networkCustomError.getMessage()) && (this.njNibPNp.getMessage().equalsIgnoreCase("410") || this.njNibPNp.getMessage().equalsIgnoreCase("401"))) {
                    net.one97.paytm.utils.PGzD6265.jAM6dcNA(AJROrderSummaryActivityBase.this, this.njNibPNp, AJRMainActivity.class.getName(), null, false);
                } else if (this.njNibPNp.getMessage() != null) {
                    AJROrderSummaryActivityBase aJROrderSummaryActivityBase = AJROrderSummaryActivityBase.this;
                    if (aJROrderSummaryActivityBase.jHUNSAOY || net.one97.paytm.utils.UvR31Td.ivfTYNl(aJROrderSummaryActivityBase, this.njNibPNp)) {
                        if (this.njNibPNp.getMessage() != null && this.njNibPNp.getMessage().equalsIgnoreCase(String.valueOf(412))) {
                            AJROrderSummaryActivityBase.this.te3k8(this.njNibPNp);
                        }
                    } else if (this.njNibPNp.getMessage() != null && this.njNibPNp.getMessage().equalsIgnoreCase("parsing_error")) {
                        p497q7.Lx1jI.dalcauvV(AJROrderSummaryActivityBase.this, this.njNibPNp.getUrl(), String.valueOf(this.njNibPNp.getStatusCode()));
                    } else if (this.njNibPNp.getMessage() == null || !this.njNibPNp.getMessage().equalsIgnoreCase(String.valueOf(412))) {
                        String string = AJROrderSummaryActivityBase.this.getResources().getString(R.string.network_error_message);
                        AJROrderSummaryActivityBase aJROrderSummaryActivityBase2 = AJROrderSummaryActivityBase.this;
                        p497q7.Lx1jI.iu8f9oI(aJROrderSummaryActivityBase2, aJROrderSummaryActivityBase2.getResources().getString(R.string.network_error_heading), string);
                    } else {
                        AJROrderSummaryActivityBase.this.te3k8(this.njNibPNp);
                    }
                } else if (this.njNibPNp.getMessage() != null) {
                    AJROrderSummaryActivityBase.this.te3k8(this.njNibPNp);
                }
                AJROrderSummaryActivityBase aJROrderSummaryActivityBase3 = AJROrderSummaryActivityBase.this;
                if (aJROrderSummaryActivityBase3.jHUNSAOY) {
                    aJROrderSummaryActivityBase3.jHUNSAOY = false;
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class OhhnIqrf extends AsyncTask {
        public String aXYSYCVY;
        public final WeakReference eLbhX59K;
        public String eszJ2B0a;

        /* JADX INFO: compiled from: Obfuscated */
        public interface AAnYcst {
            void eszJ2B0a(AJROrderSummaryActivityBase aJROrderSummaryActivityBase);
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Runnable {
            public final /* synthetic */ AAnYcst njNibPNp;
            public final /* synthetic */ AJROrderSummaryActivityBase vo5p9AUA;

            public MY3jR(AAnYcst aAnYcst, AJROrderSummaryActivityBase aJROrderSummaryActivityBase) {
                this.njNibPNp = aAnYcst;
                this.vo5p9AUA = aJROrderSummaryActivityBase;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.njNibPNp.eszJ2B0a(this.vo5p9AUA);
            }
        }

        public OhhnIqrf(String str, String str2, AJROrderSummaryActivityBase aJROrderSummaryActivityBase) {
            this.aXYSYCVY = str2;
            this.eszJ2B0a = str;
            this.eLbhX59K = new WeakReference(aJROrderSummaryActivityBase);
        }

        public static /* synthetic */ void eLbhX59K(AJROrderSummaryActivityBase aJROrderSummaryActivityBase) {
            ProgressDialog progressDialog = aJROrderSummaryActivityBase.zigsCJW;
            if (progressDialog != null) {
                progressDialog.setCancelable(true);
            }
        }

        public void dUI84(AAnYcst aAnYcst) {
            AJROrderSummaryActivityBase aJROrderSummaryActivityBase = (AJROrderSummaryActivityBase) this.eLbhX59K.get();
            if (aJROrderSummaryActivityBase == null || aAnYcst == null) {
                return;
            }
            aJROrderSummaryActivityBase.runOnUiThread(new MY3jR(aAnYcst, aJROrderSummaryActivityBase));
        }

        public final /* synthetic */ void ivfTYNl(String str, String str2, AJROrderSummaryActivityBase aJROrderSummaryActivityBase) {
            if (str != null && str.equalsIgnoreCase("application/pdf")) {
                aJROrderSummaryActivityBase.downloadInvoice();
                return;
            }
            if (str == null || str.equalsIgnoreCase("application/xml")) {
                aJROrderSummaryActivityBase.removeProgressDialog();
                aJROrderSummaryActivityBase.zrwc2M8();
                p497q7.Lx1jI.iu8f9oI(aJROrderSummaryActivityBase, aJROrderSummaryActivityBase.getString(R.string.error), aJROrderSummaryActivityBase.getString(R.string.invoice_dwnld_error));
                return;
            }
            aJROrderSummaryActivityBase.removeProgressDialog();
            aJROrderSummaryActivityBase.jMJwZ = true;
            Intent intent = new Intent(aJROrderSummaryActivityBase, (Class<?>) AJRWebViewActivity.class);
            intent.putExtra("url", str2);
            if (TextUtils.isEmpty(this.aXYSYCVY)) {
                intent.putExtra("title", aJROrderSummaryActivityBase.n9X1Hwmn);
            } else {
                intent.putExtra("title", this.aXYSYCVY);
            }
            intent.putExtra("From", "Order_summary");
            aJROrderSummaryActivityBase.startActivity(intent);
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(final String str) {
            try {
                final String str2 = this.eszJ2B0a;
                dUI84(new AAnYcst() { // from class: net.one97.paytm.LksRT6
                    @Override // net.one97.paytm.AJROrderSummaryActivityBase.OhhnIqrf.AAnYcst
                    public final void eszJ2B0a(AJROrderSummaryActivityBase aJROrderSummaryActivityBase) {
                        aJROrderSummaryActivityBase.bHQIPFRl = str2;
                    }
                });
                dUI84(new AAnYcst() { // from class: net.one97.paytm.RkdvoZ
                    @Override // net.one97.paytm.AJROrderSummaryActivityBase.OhhnIqrf.AAnYcst
                    public final void eszJ2B0a(AJROrderSummaryActivityBase aJROrderSummaryActivityBase) {
                        this.eszJ2B0a.ivfTYNl(str, str2, aJROrderSummaryActivityBase);
                    }
                });
            } catch (Exception unused) {
            }
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public String doInBackground(Void... voidArr) {
            try {
                dUI84(new AAnYcst() { // from class: net.one97.paytm.H8UuVVi
                    @Override // net.one97.paytm.AJROrderSummaryActivityBase.OhhnIqrf.AAnYcst
                    public final void eszJ2B0a(AJROrderSummaryActivityBase aJROrderSummaryActivityBase) {
                        AJROrderSummaryActivityBase.OhhnIqrf.eLbhX59K(aJROrderSummaryActivityBase);
                    }
                });
                String str = this.eszJ2B0a;
                if (URLUtil.isHttpUrl(str)) {
                    return null;
                }
                return ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection())).getContentType();
            } catch (Exception e10) {
                if (!p497q7.Lx1jI.jAM6dcNA) {
                    return null;
                }
                e10.getMessage();
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class PGzD6265 implements View.OnClickListener {
        public final /* synthetic */ CJROrderedCart njNibPNp;

        public PGzD6265(CJROrderedCart cJROrderedCart) {
            this.njNibPNp = cJROrderedCart;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AJROrderSummaryActivityBase.this.yxYvjLW(this.njNibPNp);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class PNhZ1c implements View.OnClickListener {
        public PNhZ1c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (AJROrderSummaryActivityBase.this.t6vEnjR != null) {
                ArrayList<CJRCategoryMap> categoryMap = AJROrderSummaryActivityBase.this.t6vEnjR.getOrderedCartList().get(0).getProductDetail().getCategoryMap();
                if (categoryMap == null || categoryMap.size() <= 1) {
                    CJROrderedCart cJROrderedCart = AJROrderSummaryActivityBase.this.t6vEnjR.getOrderedCartList().get(0);
                    HashMap map = new HashMap();
                    map.put(Ac.RFQ3AA8.GA_KEY_AUTOMATIC_PAYMENT_VERTICAL, cJROrderedCart.getProductDetail().getVertical());
                    map.put(Ac.RFQ3AA8.GA_KEY_AUTOMATIC_PAYMENT_OPERATOR, cJROrderedCart.getProductDetail().getBrandName());
                    map.put(Ac.RFQ3AA8.GA_KEY_AUTOMATIC_PAYMENT_AMOUNT, Double.valueOf(cJROrderedCart.getTotalPrice()));
                    map.put("user_id", p497q7.LNd998w.gOqrBax(view.getContext()));
                    map.put(Ac.RFQ3AA8.GTM_EVENT_RECHARGE_UTILITY_SERVICE_TYPE, cJROrderedCart.getProductDetail().getAttributes().getService());
                    map.put("service_type", map.get(Ac.RFQ3AA8.GTM_EVENT_RECHARGE_UTILITY_SERVICE_TYPE));
                    AJROrderSummaryActivityBase.this.jEEShM(Ac.RFQ3AA8.GTM_EVENT_AUTOMATIC_PAYMENT_SUMMARY_SCREEN_AUTOMATIC_CLICKED, map);
                } else {
                    CJRCategoryMap cJRCategoryMap = categoryMap.get(1);
                    new HashMap();
                    if (p497q7.SFMiYa.URL_TYPE_GAS.equalsIgnoreCase(cJRCategoryMap.getName().toLowerCase())) {
                        new p360lm.GU39Hcg(AJROrderSummaryActivityBase.this).gA0EO("book_cylinder", "make_it_automatic_clicked", "", "", "cylinder_booking", "", "");
                    }
                }
            }
            net.one97.paytm.recharge.common.utils.ZQB7k zQB7k = net.one97.paytm.recharge.common.utils.ZQB7k.eszJ2B0a;
            if (net.one97.paytm.recharge.common.utils.ZQB7k.rJCQt16(AJROrderSummaryActivityBase.this)) {
                AJROrderSummaryActivityBase aJROrderSummaryActivityBase = AJROrderSummaryActivityBase.this;
                net.one97.paytm.recharge.common.utils.ZQB7k.sMxPLer(aJROrderSummaryActivityBase, aJROrderSummaryActivityBase.kizXFy, String.valueOf(AJROrderSummaryActivityBase.this.t6vEnjR.getOrderedCartList().get(0).getProductDetail().getId()), AJROrderSummaryActivityBase.this.t6vEnjR.getOrderedCartList().get(0).getProductDetail().getAttributes().getOperatorDisplayLabel(), AJROrderSummaryActivityBase.this.t6vEnjR.getOrderedCartList().get(0).getProductDetail().getImageUrl());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Q5YIo implements DialogInterface.OnClickListener {
        public Q5YIo() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.cancel();
            AJROrderSummaryActivityBase.this.b1ifR025 = false;
            AJROrderSummaryActivityBase aJROrderSummaryActivityBase = AJROrderSummaryActivityBase.this;
            aJROrderSummaryActivityBase.uIJsixdt(aJROrderSummaryActivityBase.cYUiV);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class QChIE25g implements View.OnClickListener {
        public final /* synthetic */ LzHtV njNibPNp;

        public QChIE25g(LzHtV lzHtV) {
            this.njNibPNp = lzHtV;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AJROrderSummaryActivityBase.this.ycA86(this.njNibPNp.eszJ2B0a);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class QLaNltKD implements View.OnClickListener {
        public final /* synthetic */ CJROrderSummaryActionList njNibPNp;
        public final /* synthetic */ int vo5p9AUA;

        public QLaNltKD(CJROrderSummaryActionList cJROrderSummaryActionList, int i10) {
            this.njNibPNp = cJROrderSummaryActionList;
            this.vo5p9AUA = i10;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.njNibPNp.getAction() == null || this.njNibPNp.getAction().size() <= 0) {
                return;
            }
            AJROrderSummaryActivityBase.this.rTaR0(this.njNibPNp.getAction().get(this.vo5p9AUA));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Qq2TyU2J implements View.OnClickListener {
        public final /* synthetic */ TextView fdmP9GD;
        public final /* synthetic */ TextView gmzPK;
        public final /* synthetic */ ArrayList njNibPNp;
        public final /* synthetic */ LzHtV pz7TsV;
        public final /* synthetic */ TextView vo5p9AUA;
        public final /* synthetic */ CJROrderedCart vskcqLTQ;
        public final /* synthetic */ TextView xINpNt2d;
        public final /* synthetic */ TextView zYD7SXW6;

        public Qq2TyU2J(ArrayList arrayList, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, CJROrderedCart cJROrderedCart, LzHtV lzHtV) {
            this.njNibPNp = arrayList;
            this.vo5p9AUA = textView;
            this.gmzPK = textView2;
            this.zYD7SXW6 = textView3;
            this.xINpNt2d = textView4;
            this.fdmP9GD = textView5;
            this.vskcqLTQ = cJROrderedCart;
            this.pz7TsV = lzHtV;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AJROrderSummaryActivityBase.this.gqSXcI(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD, this.vskcqLTQ);
            AJROrderSummaryActivityBase aJROrderSummaryActivityBase = AJROrderSummaryActivityBase.this;
            LzHtV lzHtV = this.pz7TsV;
            aJROrderSummaryActivityBase.lyH8ExB8(lzHtV.jwHWK, lzHtV.oG3PNj, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RNKsLmd implements View.OnClickListener {
        public final /* synthetic */ CJROrderSummaryProductDetail njNibPNp;
        public final /* synthetic */ CJROrderSummaryProductDetail vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR extends HashMap {
            public MY3jR() {
                put("cart_item_url", RNKsLmd.this.vo5p9AUA.getURL());
                put("extra_home_data", AJROrderSummaryActivityBase.this.dNJwzjp3(String.valueOf(RNKsLmd.this.njNibPNp.getId()), RNKsLmd.this.njNibPNp));
                put("origin", "summary");
            }
        }

        public RNKsLmd(CJROrderSummaryProductDetail cJROrderSummaryProductDetail, CJROrderSummaryProductDetail cJROrderSummaryProductDetail2) {
            this.njNibPNp = cJROrderSummaryProductDetail;
            this.vo5p9AUA = cJROrderSummaryProductDetail2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CJROrderSummaryProductDetail cJROrderSummaryProductDetail;
            if (AJROrderSummaryActivityBase.this.lKnpM7O() || (cJROrderSummaryProductDetail = this.njNibPNp) == null || cJROrderSummaryProductDetail.getProductType() == null || TextUtils.isEmpty(this.njNibPNp.getProductType()) || this.njNibPNp.getProductType().equalsIgnoreCase("Recharge") || !AJROrderSummaryActivityBase.this.o4gzeD() || AJROrderSummaryActivityBase.this.gkH7cc5() || AJROrderSummaryActivityBase.this.zMO5wV() || AJROrderSummaryActivityBase.this.uVuh9VFA(this.njNibPNp) || AJROrderSummaryActivityBase.this.oLd0jsRV(this.vo5p9AUA) || AJROrderSummaryActivityBase.this.fmcFfo9() || AJROrderSummaryActivityBase.this.ddYrw()) {
                return;
            }
            CJROrderSummaryProductDetail cJROrderSummaryProductDetail2 = this.vo5p9AUA;
            if (cJROrderSummaryProductDetail2 != null) {
                cJROrderSummaryProductDetail2.getURL();
            }
            long j10 = p480pl.MY3jR.mTWLV() ? 1200167411L : 224826563L;
            if (this.vo5p9AUA == null || this.njNibPNp.getId() != j10) {
                p594te.MY3jR.bsO5Vo(AJROrderSummaryActivityBase.this, "product", new MY3jR());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RkdvoZ implements View.OnClickListener {
        public final /* synthetic */ ArrayList njNibPNp;
        public final /* synthetic */ RadioButton[] vo5p9AUA;

        public RkdvoZ(ArrayList arrayList, RadioButton[] radioButtonArr) {
            this.njNibPNp = arrayList;
            this.vo5p9AUA = radioButtonArr;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CJROrderSummaryAction cJROrderSummaryAction;
            try {
                int size = this.njNibPNp.size();
                int i10 = 0;
                while (true) {
                    if (i10 >= size) {
                        cJROrderSummaryAction = null;
                        break;
                    } else {
                        if (this.vo5p9AUA[i10].isChecked()) {
                            cJROrderSummaryAction = (CJROrderSummaryAction) this.njNibPNp.get(i10);
                            break;
                        }
                        i10++;
                    }
                }
                if (cJROrderSummaryAction == null || cJROrderSummaryAction.getUrlParams() == null || cJROrderSummaryAction.getUrlParams().getMethod() == null || !cJROrderSummaryAction.getUrlParams().getMethod().equalsIgnoreCase("POST")) {
                    AJROrderSummaryActivityBase.this.vxViW(cJROrderSummaryAction.getUrlParams().getUrl(), false);
                } else {
                    AJROrderSummaryActivityBase.this.h0P4LE(cJROrderSummaryAction.getUrlParams().getUrl(), cJROrderSummaryAction.getUrlParams().getBody() != null ? cJROrderSummaryAction.getUrlParams().getBody().toString() : null, false);
                }
            } catch (Exception e10) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class SFMiYa implements View.OnClickListener {
        public final /* synthetic */ CJRLedger njNibPNp;
        public final /* synthetic */ int vo5p9AUA;

        public SFMiYa(CJRLedger cJRLedger, int i10) {
            this.njNibPNp = cJRLedger;
            this.vo5p9AUA = i10;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AJROrderSummaryActivityBase.this.v0f69u99(this.njNibPNp, this.vo5p9AUA);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class TPlO3 implements View.OnClickListener {
        public final /* synthetic */ TextView gmzPK;
        public final /* synthetic */ TextView njNibPNp;
        public final /* synthetic */ TextView vo5p9AUA;
        public final /* synthetic */ TextView zYD7SXW6;

        public TPlO3(TextView textView, TextView textView2, TextView textView3, TextView textView4) {
            this.njNibPNp = textView;
            this.vo5p9AUA = textView2;
            this.gmzPK = textView3;
            this.zYD7SXW6 = textView4;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.njNibPNp.setVisibility(4);
            this.vo5p9AUA.setVisibility(0);
            this.gmzPK.setVisibility(0);
            this.zYD7SXW6.setVisibility(8);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class U080F implements View.OnClickListener {
        public final /* synthetic */ CJRModalButton njNibPNp;
        public final /* synthetic */ Dialog vo5p9AUA;

        public U080F(CJRModalButton cJRModalButton, Dialog dialog) {
            this.njNibPNp = cJRModalButton;
            this.vo5p9AUA = dialog;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String modalActionUrl = this.njNibPNp.getModalActionUrl();
            this.njNibPNp.getModalActionPage();
            if (modalActionUrl != null) {
                AJROrderSummaryActivityBase.this.jq5Vp9(modalActionUrl, AJROrderSummaryActivityBase.this.aNX6Tlo(this.njNibPNp.getModalActionUrlRequest()));
            }
            this.njNibPNp.getModalRespAction();
            this.vo5p9AUA.dismiss();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class UjGBKKw implements View.OnClickListener {
        public final /* synthetic */ CJROrderedCart njNibPNp;

        public UjGBKKw(CJROrderedCart cJROrderedCart) {
            this.njNibPNp = cJROrderedCart;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AJROrderSummaryActivityBase.this.zDYgPsj(null, this.njNibPNp, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class UvR31Td implements View.OnClickListener {
        public UvR31Td() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AJROrderSummaryActivityBase aJROrderSummaryActivityBase = AJROrderSummaryActivityBase.this;
            aJROrderSummaryActivityBase.frcMSIWS(null, aJROrderSummaryActivityBase.t6vEnjR.getOtherTaxes());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class VI3TfJlk implements DialogInterface.OnClickListener {
        public final /* synthetic */ boolean njNibPNp;

        public VI3TfJlk(boolean z10) {
            this.njNibPNp = z10;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            if (this.njNibPNp) {
                p497q7.VX4rr.rjljd6i(AJROrderSummaryActivityBase.this);
                AJROrderSummaryActivityBase.this.finish();
                return;
            }
            try {
                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent.setData(Uri.parse("package:com.android.providers.downloads"));
                AJROrderSummaryActivityBase.this.startActivity(intent);
            } catch (ActivityNotFoundException e10) {
                e10.getMessage();
                AJROrderSummaryActivityBase.this.startActivity(new Intent("android.settings.MANAGE_APPLICATIONS_SETTINGS"));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class VVpVRy implements Runnable {
        public VVpVRy() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AJROrderSummaryActivityBase.this.jpIDt.smoothScrollToPosition(0);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class VX4rr implements DialogInterface.OnShowListener {
        public final /* synthetic */ CustomAutoCompleteTextView aXYSYCVY;
        public final /* synthetic */ String eLbhX59K;
        public final /* synthetic */ AlertDialog eszJ2B0a;
        public final /* synthetic */ CJROrderedCart zDWsfFRp;

        /* JADX INFO: compiled from: Obfuscated */
        public class AAnYcst implements View.OnClickListener {
            public AAnYcst() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                VX4rr.this.eszJ2B0a.dismiss();
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements View.OnClickListener {
            public MY3jR() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String string = VX4rr.this.aXYSYCVY.getText().toString();
                if (string == null || string.trim().length() <= 0) {
                    AJROrderSummaryActivityBase aJROrderSummaryActivityBase = AJROrderSummaryActivityBase.this;
                    p497q7.Lx1jI.iu8f9oI(aJROrderSummaryActivityBase, aJROrderSummaryActivityBase.getResources().getString(R.string.fav_name_empty_alert_header), AJROrderSummaryActivityBase.this.getResources().getString(R.string.fav_name_empty_alert));
                } else {
                    VX4rr vX4rr = VX4rr.this;
                    AJROrderSummaryActivityBase.this.pl75G(vX4rr.eLbhX59K, vX4rr.zDWsfFRp, string);
                    VX4rr.this.eszJ2B0a.dismiss();
                }
            }
        }

        public VX4rr(AlertDialog alertDialog, CustomAutoCompleteTextView customAutoCompleteTextView, String str, CJROrderedCart cJROrderedCart) {
            this.eszJ2B0a = alertDialog;
            this.aXYSYCVY = customAutoCompleteTextView;
            this.eLbhX59K = str;
            this.zDWsfFRp = cJROrderedCart;
        }

        @Override // android.content.DialogInterface.OnShowListener
        public void onShow(DialogInterface dialogInterface) {
            this.eszJ2B0a.getButton(-1).setOnClickListener(new MY3jR());
            this.eszJ2B0a.getButton(-2).setOnClickListener(new AAnYcst());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class VaiTyLF implements PaytmCommonApiListener {
        public final /* synthetic */ String njNibPNp;

        public VaiTyLF(String str) {
            this.njNibPNp = str;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            int statusCode;
            AJROrderSummaryActivityBase.this.removeProgressDialog();
            if (networkCustomError != null) {
                try {
                    if (TextUtils.isEmpty(String.valueOf(networkCustomError.getStatusCode())) || (statusCode = networkCustomError.getStatusCode()) <= 200 || statusCode >= 300) {
                        return;
                    }
                    AJROrderSummaryActivityBase.this.uwVTjyq(this.njNibPNp);
                } catch (Exception e10) {
                    Ac.HicDZW.zDWsfFRp(e10);
                }
            }
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            if (iJRPaytmDataModel instanceof CJRCSTRaiseIssueList) {
                AJROrderSummaryActivityBase.this.wH5JEJI((CJRCSTRaiseIssueList) iJRPaytmDataModel);
                AJROrderSummaryActivityBase.this.removeProgressDialog();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class W7Cnq5 implements View.OnClickListener {
        public final /* synthetic */ CJROrderedCart njNibPNp;
        public final /* synthetic */ CJRSellerRatings vo5p9AUA;

        public W7Cnq5(CJROrderedCart cJROrderedCart, CJRSellerRatings cJRSellerRatings) {
            this.njNibPNp = cJROrderedCart;
            this.vo5p9AUA = cJRSellerRatings;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AJROrderSummaryActivityBase.this.zDYgPsj(null, this.njNibPNp, this.vo5p9AUA);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Wg91SLQ implements DialogInterface.OnClickListener {
        public Wg91SLQ() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            AJROrderSummaryActivityBase.this.finish();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XR9Xco extends TimerTask {

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Runnable {
            public MY3jR() {
            }

            @Override // java.lang.Runnable
            public void run() {
                AJROrderSummaryActivityBase aJROrderSummaryActivityBase = AJROrderSummaryActivityBase.this;
                aJROrderSummaryActivityBase.uIJsixdt(aJROrderSummaryActivityBase.cYUiV);
                AJROrderSummaryActivityBase.this.vuQglJb = false;
            }
        }

        public XR9Xco() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            AJROrderSummaryActivityBase.this.yTL1Gt.post(new MY3jR());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b implements View.OnClickListener {
        public XbU7b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AJROrderSummaryActivityBase.this.onMailAtPaytmClicked(view);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class YcaGN extends BroadcastReceiver {
        public YcaGN() {
        }

        public final /* synthetic */ void aXYSYCVY(String str) {
            AJROrderSummaryActivityBase.this.q8NbyM(str);
            AJROrderSummaryActivityBase.this.removeProgressDialog();
            AJROrderSummaryActivityBase.this.zrwc2M8();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("android.intent.action.DOWNLOAD_COMPLETE")) {
                long longExtra = intent.getLongExtra("extra_download_id", -1L);
                Bundle extras = intent.getExtras();
                DownloadManager.Query query = new DownloadManager.Query();
                query.setFilterById(extras.getLong("extra_download_id"));
                Cursor cursorQuery = AJROrderSummaryActivityBase.this.wPmIc.query(query);
                if (cursorQuery.moveToFirst()) {
                    int i10 = cursorQuery.getInt(cursorQuery.getColumnIndex("status"));
                    if (i10 == 8) {
                        if (longExtra == cursorQuery.getInt(0) && longExtra == AJROrderSummaryActivityBase.this.oXxpXY) {
                            final String string = cursorQuery.getString(cursorQuery.getColumnIndex("local_uri"));
                            new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.XR9Xco
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.njNibPNp.aXYSYCVY(string);
                                }
                            }, 10000L);
                        }
                    } else if (i10 == 16 && longExtra == cursorQuery.getInt(0) && longExtra == AJROrderSummaryActivityBase.this.oXxpXY) {
                        AJROrderSummaryActivityBase.this.removeProgressDialog();
                        AJROrderSummaryActivityBase.this.zrwc2M8();
                    }
                }
                AJROrderSummaryActivityBase.this.mCGnzV2j(cursorQuery);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class ZIAa4n extends WebViewClient {
        public ZIAa4n() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            ProgressBar progressBar = (ProgressBar) AJROrderSummaryActivityBase.this.findViewById(R.id.adworks_progress_bar);
            if (progressBar != null) {
                progressBar.setVisibility(8);
            }
            super.onPageFinished(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            ProgressBar progressBar = (ProgressBar) AJROrderSummaryActivityBase.this.findViewById(R.id.adworks_progress_bar);
            if (progressBar != null) {
                progressBar.setVisibility(0);
            }
            super.onPageStarted(webView, str, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (str == null) {
                return true;
            }
            Intent intent = new Intent(AJROrderSummaryActivityBase.this, (Class<?>) AJREmbedWebView.class);
            intent.putExtra("url", str);
            intent.putExtra("text", p497q7.SFMiYa.ADWORKS_WEBVIEW_NAME);
            AJROrderSummaryActivityBase.this.startActivity(intent);
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class ZKBAd implements View.OnClickListener {
        public final /* synthetic */ TextView fdmP9GD;
        public final /* synthetic */ TextView gmzPK;
        public final /* synthetic */ ArrayList njNibPNp;
        public final /* synthetic */ LzHtV pz7TsV;
        public final /* synthetic */ TextView vo5p9AUA;
        public final /* synthetic */ CJROrderedCart vskcqLTQ;
        public final /* synthetic */ TextView xINpNt2d;
        public final /* synthetic */ TextView zYD7SXW6;

        public ZKBAd(ArrayList arrayList, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, CJROrderedCart cJROrderedCart, LzHtV lzHtV) {
            this.njNibPNp = arrayList;
            this.vo5p9AUA = textView;
            this.gmzPK = textView2;
            this.zYD7SXW6 = textView3;
            this.xINpNt2d = textView4;
            this.fdmP9GD = textView5;
            this.vskcqLTQ = cJROrderedCart;
            this.pz7TsV = lzHtV;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AJROrderSummaryActivityBase.this.gqSXcI(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD, this.vskcqLTQ);
            AJROrderSummaryActivityBase aJROrderSummaryActivityBase = AJROrderSummaryActivityBase.this;
            LzHtV lzHtV = this.pz7TsV;
            aJROrderSummaryActivityBase.lyH8ExB8(lzHtV.asrpyB, lzHtV.k1RnCK1W, lzHtV.ax4dV);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class ZQB7k implements View.OnClickListener {
        public ZQB7k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Intent intent = new Intent(AJROrderSummaryActivityBase.this, (Class<?>) AJRWebViewActivity.class);
            intent.putExtra("url", GTMLoader.pGHyP().qLLw0g());
            intent.putExtra("title", AJROrderSummaryActivityBase.this.getResources().getString(R.string.paytm_automatic));
            intent.putExtra("hide_webview_zoom", true);
            AJROrderSummaryActivityBase.this.startActivity(intent);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class ZnYtB8l implements View.OnClickListener {
        public final /* synthetic */ LzHtV njNibPNp;
        public final /* synthetic */ TextView vo5p9AUA;

        public ZnYtB8l(LzHtV lzHtV, TextView textView) {
            this.njNibPNp = lzHtV;
            this.vo5p9AUA = textView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.njNibPNp.c1pvtY.getVisibility() == 0) {
                this.vo5p9AUA.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.arrow_down, 0);
                this.njNibPNp.c1pvtY.setVisibility(8);
            } else {
                this.vo5p9AUA.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.arrow_up, 0);
                this.njNibPNp.c1pvtY.setVisibility(0);
            }
        }
    }

    private Bundle aDOYv(int i10) {
        Bundle bundle = new Bundle();
        CJROrderedCart cJROrderedCart = this.t6vEnjR.getOrderedCartList().get(i10);
        cJROrderedCart.setOrderId(this.t6vEnjR.getId());
        cJROrderedCart.setCreatedAt(this.t6vEnjR.getCreatedAt());
        bundle.putSerializable("intent_extra_cst_order_item", cJROrderedCart);
        CJRReplacementReason cJRReplacementReason = new CJRReplacementReason();
        cJRReplacementReason.setParentIssueId(p497q7.SFMiYa.CST_RECENT_ORDERS);
        bundle.putSerializable("intent_extra_cst_order_reasons", cJRReplacementReason);
        return bundle;
    }

    public static int eQ6LSz5a(ListView listView) {
        return listView.getCheckedItemCount();
    }

    private void initializeViews() {
        this.jpIDt = (RecyclerView) findViewById(R.id.order_summary_listview);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(1);
        this.jpIDt.setLayoutManager(linearLayoutManager);
        this.mWpOmnr5 = (RelativeLayout) findViewById(R.id.order_summary_header_view);
        this.hbAvDA5 = (RelativeLayout) findViewById(R.id.order_summary_footer_lyt);
        this.qH1ZRC = (LinearLayout) findViewById(R.id.ordered_item_list);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.need_help_header_layout);
        this.oTNo2 = relativeLayout;
        relativeLayout.setOnClickListener(this);
        this.verQq = (RecyclerView) findViewById(R.id.cst_issues_recycler_view);
        izL1tQ93();
        this.dxmdhl6 = new Cg.MY3jR(this, findViewById(R.id.nps_capture_lyt));
        this.l67YuttP = (Button) findViewById(R.id.txt_sip_click_button);
        findViewById(R.id.wifi_dashboard_layout).setVisibility(8);
        findViewById(R.id.btn_go_to_wifi_dashboard).setVisibility(8);
    }

    private void mr1fTNK() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(getResources().getString(R.string.error));
        builder.setMessage(getResources().getString(R.string.msg_invalid_url)).setCancelable(false).setPositiveButton(getResources().getString(R.string.f3883ok), new Wg91SLQ());
        builder.create().show();
    }

    private String qYChtxHu(String str) {
        try {
            Calendar calendar = Calendar.getInstance();
            calendar.add(5, Integer.parseInt(str.split("\\s")[0]));
            return new SimpleDateFormat(p497q7.SFMiYa.ORDER_SUMMARY_STATUS_FLOW_DATE_FORMAT).format(calendar.getTime());
        } catch (Exception e10) {
            if (!p497q7.Lx1jI.jAM6dcNA) {
                return "";
            }
            e10.getMessage();
            return "";
        }
    }

    private void wvlgD(boolean z10) {
        try {
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            if (z10) {
                builder.setMessage(getResources().getString(R.string.write_to_sdcard_permission_alert_msg));
            } else {
                builder.setMessage(getResources().getString(R.string.enable_download_manager_permission_alert_msg));
            }
            builder.setPositiveButton(getResources().getString(R.string.action_settings), new VI3TfJlk(z10));
            builder.setNegativeButton(getResources().getString(R.string.cancel), new Gyx10a());
            builder.show();
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void yNamUCt(Bundle bundle, boolean z10) {
        new CJRHomePageItem().setUrl(net.one97.paytm.utils.CPitRVD.aXYSYCVY(getApplicationContext()).bsO5Vo("home_url", "", true));
        Intent intentELbhX59K = net.one97.paytm.utils.YcaGN.eszJ2B0a.eLbhX59K(this);
        if (bundle != null) {
            intentELbhX59K.putExtra(p497q7.SFMiYa.EXTRA_INTENT_LOAD_BANNER_FROM_ORDERSUMMARY, bundle);
        }
        intentELbhX59K.addFlags(67108864);
        intentELbhX59K.addFlags(268435456);
        intentELbhX59K.setFlags(536870912);
        intentELbhX59K.putExtra(p497q7.SFMiYa.CLEAR_MOBILE_DATA, true);
        intentELbhX59K.putExtra("resultant fragment type", net.one97.paytm.utils.AfGFIA.eszJ2B0a());
        if (!TextUtils.isEmpty(this.fuOP47Cb) && this.fuOP47Cb.equalsIgnoreCase("Payment")) {
            intentELbhX59K.putExtra(p497q7.SFMiYa.INTENT_EXTRA_RESET_FF, true);
        }
        intentELbhX59K.putExtra(p497q7.SFMiYa.EXTRA_INTENT_IS_FROM_MESSAGE_TO_HOME, true);
        startActivity(intentELbhX59K);
        if (z10) {
            finish();
        }
    }

    public final void aCxWR() {
        String strEHqOrL0f = eHqOrL0f();
        if (TextUtils.isEmpty(strEHqOrL0f)) {
            return;
        }
        if (strEHqOrL0f.equalsIgnoreCase("SUCCESS") || strEHqOrL0f.equalsIgnoreCase("FAILED")) {
            this.vuQglJb = false;
        } else {
            f9mKYivh();
        }
    }

    public final void aHNr8zNe(String str) {
        Intent intent = new Intent(this, (Class<?>) AJRAuthActivity.class);
        intent.putExtra("resultant activity", AJROrderSummaryActivityBase.class.getName());
        Bundle bundle = new Bundle();
        CJRHomePageItem cJRHomePageItem = new CJRHomePageItem();
        cJRHomePageItem.setUrlType("order_summary");
        cJRHomePageItem.setUrl(str);
        bundle.putSerializable("extra_home_data", cJRHomePageItem);
        bundle.putString("origin", "deeplinking");
        intent.putExtra("resultant activity_bundle", bundle);
        startActivity(intent);
        finish();
    }

    public final void aI4k8(CJRButton cJRButton, String str) {
        if (cJRButton.getAction().equalsIgnoreCase(p497q7.SFMiYa.ORDER_SUMMARY_MODAL)) {
            tcmO9O8A(cJRButton, str);
        } else {
            jq5Vp9(cJRButton.getActionUrl(), cAStK(cJRButton.getActionUrlRequest()));
        }
    }

    public final JSONObject aNX6Tlo(CJRModalActionUrlRequest cJRModalActionUrlRequest) {
        if (cJRModalActionUrlRequest == null) {
            return null;
        }
        HashMap<Object, Object> request = cJRModalActionUrlRequest.getRequest();
        JSONObject jSONObject = new JSONObject();
        if (request != null) {
            try {
                jSONObject.put("request", new JSONObject(request));
            } catch (JSONException e10) {
                boolean z10 = p497q7.Lx1jI.jAM6dcNA;
                if (z10 && z10) {
                    e10.getMessage();
                }
                return jSONObject;
            }
        }
        jSONObject.put("ipAddress", cJRModalActionUrlRequest.getIpAddress());
        jSONObject.put("platformName", cJRModalActionUrlRequest.getPlatformName());
        jSONObject.put("operationType", cJRModalActionUrlRequest.getOperationType());
        jSONObject.put("metadata", cJRModalActionUrlRequest.getMetadata());
        return jSONObject;
    }

    public final boolean aRmHkhV(long j10) {
        return (p480pl.MY3jR.mTWLV() ? 1200167411L : 224826563L) == j10;
    }

    public final void aWpVMptR(String str) {
        if (this.cVvgdo) {
            return;
        }
        if (str != null && str.equalsIgnoreCase("SUCCESS")) {
            this.cVvgdo = true;
        }
        if (!this.cVvgdo || isFinishing()) {
            return;
        }
        wly6k();
    }

    public final void aZBFIJk(String str) {
        String strRxiMtKDl = GTMLoader.pGHyP().rxiMtKDl();
        String strBsO5Vo = net.one97.paytm.utils.CPitRVD.aXYSYCVY(getApplicationContext()).bsO5Vo(p497q7.SFMiYa.CUSTOMER_ID_SMS, "", true);
        if ((getApplicationContext() == null || net.one97.paytm.recharge.common.utils.EY5bX.ivfTYNl(getApplicationContext())) && !TextUtils.isEmpty(strBsO5Vo)) {
            String str2 = (strRxiMtKDl + "?cust_id=" + strBsO5Vo) + "&rech_num=" + str;
            if (URLUtil.isValidUrl(str2)) {
                HashMap mapAXYSYCVY = p497q7.LNd998w.aXYSYCVY(new HashMap(), this);
                String strEszJ2B0a = p497q7.LNd998w.eszJ2B0a(this, str2);
                if (p497q7.LNd998w.dhljW(this)) {
                    showProgressDialog(this, getResources().getString(R.string.please_wait_progress_msg));
                    p601tl.LNd998w.aXYSYCVY(this, strEszJ2B0a, this, mapAXYSYCVY, null, CJRCommonNetworkCall.MethodType.GET, null, new CJRAutomaticSubscriptionCheckModel(), CJRCommonNetworkCall.VerticalId.HOME, CJRCommonNetworkCall.UserFacing.SILENT).performNetworkRequest();
                }
            }
        }
    }

    public final void aZjgV67(LzHtV lzHtV, CJROrderedCart cJROrderedCart) {
        Map<String, String> rechargeConfiguration = cJROrderedCart.getRechargeConfiguration();
        if (rechargeConfiguration != null) {
            try {
                if (rechargeConfiguration.containsKey(p497q7.SFMiYa.TRAIN_SUMMARY_PASSENGER_NAME)) {
                    lzHtV.lfkSI.setText(rechargeConfiguration.get(p497q7.SFMiYa.TRAIN_SUMMARY_PASSENGER_NAME));
                } else {
                    lzHtV.lfkSI.setVisibility(8);
                }
            } catch (Exception e10) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                }
            }
        }
    }

    public final void ag50RLn1() {
        View viewFindViewById = findViewById(R.id.gold_sip_layout);
        if (!this.r3XKhbvb) {
            viewFindViewById.setVisibility(8);
            return;
        }
        findViewById(R.id.sep_1).setVisibility(8);
        findViewById(R.id.sep_2).setVisibility(8);
        viewFindViewById.setVisibility(0);
        this.l67YuttP.setOnClickListener(new N1vNRFSd());
    }

    public final void ahcAgsxX(LzHtV lzHtV, CJROrderedCart cJROrderedCart, String str) {
        if (cJROrderedCart != null && str != null) {
            try {
                if (str.equalsIgnoreCase(p497q7.SFMiYa.ORDER_SUMMARY_IS_FROM_API) && cJROrderedCart.getSellerRatingFromCache() != null && cJROrderedCart.getIsSellerRatingUpdatedFromCache()) {
                    return;
                }
            } catch (Exception e10) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                    return;
                }
                return;
            }
        }
        lzHtV.iqeJCB.setVisibility(0);
        lzHtV.pCNha.setVisibility(8);
        if (cJROrderedCart.getProductDetail() == null || cJROrderedCart.getProductDetail().getMerchantName() == null) {
            return;
        }
        lzHtV.leZeY.setText(getResources().getString(R.string.order_summary_rate_seller_txt) + " " + cJROrderedCart.getProductDetail().getMerchantName());
        lzHtV.leZeY.setOnClickListener(new Kuh1mAB7(cJROrderedCart));
    }

    public void b4SuACK(CJROrderedCart cJROrderedCart) {
        showProgressDialog(this, getResources().getString(R.string.please_wait_progress_msg));
        String strReplace = xDJjduz(cJROrderedCart.getTapAction().getUrlParams().getUrl()).replace(" ", "%20");
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        p601tl.LNd998w.aXYSYCVY(this, strReplace, this, map, null, CJRCommonNetworkCall.MethodType.POST, cJROrderedCart.getTapAction().getUrlParams().getBody() != null ? cJROrderedCart.getTapAction().getUrlParams().getBody().toString() : null, cJROrderedCart, CJRCommonNetworkCall.VerticalId.HOME, CJRCommonNetworkCall.UserFacing.SILENT).performNetworkRequest();
    }

    public final boolean b4iD7lts() {
        CJROrderSummary cJROrderSummary = this.t6vEnjR;
        return (cJROrderSummary == null || cJROrderSummary.getOrderedCartList() == null || this.t6vEnjR.getOrderedCartList().size() <= 0 || this.t6vEnjR.getOrderedCartList().get(0) == null || this.t6vEnjR.getOrderedCartList().get(0).getRechargeConfiguration() == null || TextUtils.isEmpty(this.t6vEnjR.getOrderedCartList().get(0).getRechargeConfiguration().get(this.ujRx4Hw0)) || this.t6vEnjR.getOrderedCartList().get(0).getProductDetail().getVerticalId() != ((long) p497q7.SFMiYa.WIFI_VERTICAL_ID.intValue())) ? false : true;
    }

    public final void bAWPvA() {
        int iMyMyVU = p497q7.LNd998w.myMyVU(this);
        int i10 = (int) (((double) iMyMyVU) * 1.5d);
        findViewById(R.id.payment_status_heading).setPadding(iMyMyVU, i10, iMyMyVU, 0);
        findViewById(R.id.text_no_of_cart_items).setPadding(iMyMyVU, i10, iMyMyVU, 0);
        findViewById(R.id.lyt_address_details).setPadding(iMyMyVU, i10, iMyMyVU, i10);
        findViewById(R.id.you_money_safe_with_us).setPadding(iMyMyVU, 0, iMyMyVU, iMyMyVU);
        int i11 = iMyMyVU / 2;
        findViewById(R.id.you_money_safe_with_us_header).setPadding(iMyMyVU, i10, iMyMyVU, i11);
        findViewById(R.id.lyt_sub_payment_amount).setPadding(iMyMyVU, 0, iMyMyVU, 0);
        findViewById(R.id.transaction_details).setPadding(iMyMyVU, i10, iMyMyVU, iMyMyVU);
        findViewById(R.id.lyt_continue_shopping_btn).setPadding(iMyMyVU, iMyMyVU, iMyMyVU, iMyMyVU);
        findViewById(R.id.continue_shopping_btn).getLayoutParams().height = iMyMyVU * 4;
        findViewById(R.id.lyt_bank_payment).setPadding(iMyMyVU, 0, iMyMyVU, i10);
        findViewById(R.id.lyt_paytm_payment).setPadding(iMyMyVU, 0, iMyMyVU, i10);
        findViewById(R.id.lyt_bank_payment_transaction).setPadding(iMyMyVU, 0, iMyMyVU, i10);
        findViewById(R.id.lyt_paytm_payment_transaction).setPadding(iMyMyVU, 0, iMyMyVU, i10);
        findViewById(R.id.payment_status_reason_msg).setPadding(iMyMyVU, i11, iMyMyVU, 0);
        findViewById(R.id.new_order_details_lyt).setPadding(iMyMyVU, i10, iMyMyVU, iMyMyVU);
        findViewById(R.id.queries_clarifications).setPadding(iMyMyVU, i10, iMyMyVU, 0);
        findViewById(R.id.sep_above_total).setPadding(iMyMyVU, 0, iMyMyVU, 0);
        findViewById(R.id.lyt_address_confirmation).setPadding(iMyMyVU, i10, iMyMyVU, i10);
        findViewById(R.id.sep_above_paytm_promise).setPadding(iMyMyVU, 0, iMyMyVU, 0);
        findViewById(R.id.sep_1).setPadding(iMyMyVU, 0, iMyMyVU, 0);
        findViewById(R.id.sep_2).setPadding(iMyMyVU, 0, iMyMyVU, 0);
        findViewById(R.id.sep_3).setPadding(iMyMyVU, 0, iMyMyVU, 0);
        findViewById(R.id.sep_delivery).setPadding(iMyMyVU, 0, iMyMyVU, 0);
        findViewById(R.id.sep_5).setPadding(iMyMyVU, 0, iMyMyVU, 0);
        findViewById(R.id.sep_home_lyt_container).setPadding(iMyMyVU, 0, iMyMyVU, 0);
        findViewById(R.id.home_lyt_container).setPadding(0, 0, 0, 0);
        findViewById(R.id.refund_header).setPadding(0, iMyMyVU, 0, 0);
        findViewById(R.id.lyt_refund_to_bank).setPadding(iMyMyVU, 0, iMyMyVU, 0);
        findViewById(R.id.refund_text).setPadding(0, iMyMyVU, 0, iMyMyVU);
        findViewById(R.id.sep_transaction).setPadding(iMyMyVU, 0, iMyMyVU, 0);
        findViewById(R.id.rtb_buttons).setPadding(0, 0, 0, iMyMyVU);
        findViewById(R.id.rtb_btn_lyt).setPadding(iMyMyVU, 0, 0, 0);
        findViewById(R.id.txt_order_total_summary).setPadding(0, 0, 0, iMyMyVU);
        findViewById(R.id.sep_6).setPadding(iMyMyVU, 0, iMyMyVU, 0);
        findViewById(R.id.automatic_succes_lyt).setPadding(iMyMyVU, iMyMyVU, iMyMyVU, iMyMyVU);
        findViewById(R.id.auto_recharge_landing_card_desc).setPadding(iMyMyVU, iMyMyVU, iMyMyVU, 0);
        ((RelativeLayout.LayoutParams) findViewById(R.id.automatic_grey_lyt).getLayoutParams()).setMargins(0, iMyMyVU, 0, 0);
        findViewById(R.id.bus_hotel_banner_lyt).setPadding(0, iMyMyVU, 0, iMyMyVU);
        findViewById(R.id.carousal_list).setPadding(iMyMyVU, iMyMyVU, iMyMyVU, 0);
        findViewById(R.id.sep_carousel).setPadding(iMyMyVU, 0, iMyMyVU, 0);
        findViewById(R.id.sep_above_order_details_txt).setPadding(iMyMyVU, 0, iMyMyVU, 0);
        findViewById(R.id.sep_above_contact_us_txt).setPadding(iMyMyVU, 0, iMyMyVU, 0);
        findViewById(R.id.carousel_horizontal_list).setPadding(iMyMyVU, 0, iMyMyVU, 0);
    }

    public final void bJbjytx9(LzHtV lzHtV, View view) {
        try {
            int iMyMyVU = p497q7.LNd998w.myMyVU(this);
            view.findViewById(R.id.main_view_1).setPadding(iMyMyVU, 0, 0, 0);
            view.findViewById(R.id.lyt_detailed_view).setPadding(iMyMyVU, 0, 0, 0);
            lzHtV.rrOpSI = (TextView) view.findViewById(R.id.repeat_retry);
            lzHtV.hOK23P5 = (TextView) view.findViewById(R.id.recharge_repeat_retry);
            TextView textView = (TextView) view.findViewById(R.id.quantity);
            lzHtV.osx7Pl0E = textView;
            textView.setPadding(0, iMyMyVU, 0, iMyMyVU);
            lzHtV.rJCQt16 = (LinearLayout) view.findViewById(R.id.size_layout);
            TextView textView2 = (TextView) view.findViewById(R.id.size_value);
            lzHtV.uYRSwDm = textView2;
            textView2.setPadding(0, iMyMyVU, 0, iMyMyVU);
            lzHtV.ceTXybVl = (TextView) view.findViewById(R.id.marketPlace_price);
            TextView textView3 = (TextView) view.findViewById(R.id.promo_text);
            lzHtV.rjljd6i = textView3;
            textView3.setPadding(iMyMyVU, 0, 0, 0);
            lzHtV.zPJpxWz = (TextView) view.findViewById(R.id.promo_code_badge_text);
            lzHtV.qLLw0g = (TextView) view.findViewById(R.id.offer_text);
            lzHtV.dUI84 = (TextView) view.findViewById(R.id.price);
            lzHtV.oZ7qYn = (TextView) view.findViewById(R.id.brand_name);
            LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.lyt_price_quantity);
            lzHtV.f4bPf = linearLayout;
            linearLayout.setPadding(0, iMyMyVU, iMyMyVU, 0);
            RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(R.id.offer_lyt);
            lzHtV.jAM6dcNA = relativeLayout;
            relativeLayout.setPadding(0, iMyMyVU, iMyMyVU, iMyMyVU);
            RelativeLayout relativeLayout2 = (RelativeLayout) view.findViewById(R.id.promo_lyt);
            lzHtV.rtsRj = relativeLayout2;
            relativeLayout2.setPadding(0, iMyMyVU, iMyMyVU, iMyMyVU);
            TextView textView4 = (TextView) view.findViewById(R.id.detailed_description);
            lzHtV.q1ORKN = textView4;
            textView4.setPadding(0, iMyMyVU, 0, 0);
            lzHtV.uTIfLNK0 = (TextView) view.findViewById(R.id.details);
            lzHtV.yxejkub = (LinearLayout) view.findViewById(R.id.action_btn_lyt);
            RelativeLayout relativeLayout3 = (RelativeLayout) view.findViewById(R.id.action_radio_lyt);
            lzHtV.oyaOvpOs = relativeLayout3;
            relativeLayout3.setPadding(0, iMyMyVU, 0, iMyMyVU);
            Button button = (Button) view.findViewById(R.id.action_proceed_btn);
            lzHtV.eTQUrp = button;
            int i10 = iMyMyVU * 4;
            button.getLayoutParams().height = i10;
            lzHtV.wtGiK9b = (RadioGroup) view.findViewById(R.id.action_grp_radio);
            TextView textView5 = (TextView) view.findViewById(R.id.action_description);
            lzHtV.gA0EO = textView5;
            textView5.setPadding(0, 0, iMyMyVU, 0);
            lzHtV.mTWLV = (LinearLayout) view.findViewById(R.id.tap_action_btn_lyt);
            RelativeLayout relativeLayout4 = (RelativeLayout) view.findViewById(R.id.tap_action_radio_lyt);
            lzHtV.sMxPLer = relativeLayout4;
            relativeLayout4.setPadding(0, iMyMyVU, iMyMyVU, iMyMyVU);
            Button button2 = (Button) view.findViewById(R.id.tap_action_proceed_btn);
            lzHtV.nyeBEo = button2;
            button2.getLayoutParams().height = i10;
            lzHtV.jdF33N = (RadioGroup) view.findViewById(R.id.tap_action_grp_radio);
            TextView textView6 = (TextView) view.findViewById(R.id.tap_action_radio_description);
            lzHtV.fk0tr = textView6;
            textView6.setPadding(0, 0, 0, 0);
            RelativeLayout relativeLayout5 = (RelativeLayout) view.findViewById(R.id.action);
            lzHtV.n84TFkA9 = relativeLayout5;
            relativeLayout5.setPadding(0, 0, 0, 0);
            lzHtV.bsO5Vo = (RelativeLayout) view.findViewById(R.id.lyt_tap_action);
            lzHtV.mK94T = (RelativeLayout) view.findViewById(R.id.actions_lyt);
            lzHtV.c1pvtY = (RelativeLayout) view.findViewById(R.id.lyt_detailed_view);
            TextView textView7 = (TextView) view.findViewById(R.id.merchant_name);
            lzHtV.z3luKc = textView7;
            textView7.setPadding(0, 0, iMyMyVU, 0);
            lzHtV.d3penA = (LinearLayout) view.findViewById(R.id.lyt_price_quantity);
            lzHtV.dhljW = (RelativeLayout) view.findViewById(R.id.lyt_status_details_recharge);
            lzHtV.wZvYQ = (TextView) view.findViewById(R.id.details_recharge);
            TextView textView8 = (TextView) view.findViewById(R.id.order_status_recharge);
            lzHtV.egsKh = textView8;
            textView8.setPadding(0, iMyMyVU, iMyMyVU, 0);
            lzHtV.ceTXybVl.setPadding(0, iMyMyVU, 0, iMyMyVU);
            lzHtV.myMyVU = (ProgressBar) view.findViewById(R.id.recharge_refress_loader);
            lzHtV.akPTh9t = (ImageView) view.findViewById(R.id.content_thumbnail_recharge);
            lzHtV.oqgjooY = (ImageView) view.findViewById(R.id.content_thumbnail_marketplace);
            lzHtV.ivfTYNl = (LinearLayout) view.findViewById(R.id.gvSentDetailLl);
            lzHtV.ydGaB1bU = (ProgressBar) view.findViewById(R.id.new_marketplace_loading);
            lzHtV.aNB31q = (ProgressBar) view.findViewById(R.id.loading_recharge);
            p497q7.Lx1jI.eeLOeo0r(this, lzHtV.rrOpSI, 1);
            p497q7.Lx1jI.ziEMq(this, lzHtV.hOK23P5, 0);
            lzHtV.bzHsCEa = (TextView) view.findViewById(R.id.desc_marketplace);
            lzHtV.kOOHmYh = (TextView) view.findViewById(R.id.desc_recharge);
            TextView textView9 = (TextView) view.findViewById(R.id.total_price);
            lzHtV.yiLiUsMh = textView9;
            textView9.setPadding(iMyMyVU, iMyMyVU, 0, 0);
            lzHtV.gOqrBax = (TextView) view.findViewById(R.id.order_status_marketplace);
            lzHtV.oFBLnx7 = (RelativeLayout) view.findViewById(R.id.lyt_status_details_marketplace);
            lzHtV.sgXstV = (ProgressBar) view.findViewById(R.id.marketplace_refress_loader);
            lzHtV.jNLC3lHE = (TextView) view.findViewById(R.id.order_accepted_date_marketplace);
            lzHtV.htsFy = (RelativeLayout) view.findViewById(R.id.order_summary_recharge_lyt);
            lzHtV.pXVfQS = (RelativeLayout) view.findViewById(R.id.lyt_above_fav);
            lzHtV.baBvqf = (RelativeLayout) view.findViewById(R.id.recharge_description);
            lzHtV.zlPyDfl = (LinearLayout) view.findViewById(R.id.order_summary_shopping_lyt);
            lzHtV.htsFy.setPadding(0, iMyMyVU, iMyMyVU, 0);
            LinearLayout linearLayout2 = (LinearLayout) view.findViewById(R.id.flow_date_lyt);
            lzHtV.e13FQ6 = linearLayout2;
            linearLayout2.setPadding(0, iMyMyVU, iMyMyVU, 0);
            LinearLayout linearLayout3 = (LinearLayout) view.findViewById(R.id.flow_icon_lyt);
            lzHtV.ajI4U = linearLayout3;
            linearLayout3.setPadding(0, 0, iMyMyVU, 0);
            LinearLayout linearLayout4 = (LinearLayout) view.findViewById(R.id.shipping_procedure_lyt);
            lzHtV.yRhi0ouT = linearLayout4;
            linearLayout4.setPadding(0, 0, iMyMyVU, 0);
            lzHtV.ax4dV = (TextView) view.findViewById(R.id.order_accepted_label);
            lzHtV.asrpyB = (TextView) view.findViewById(R.id.order_shipped_label);
            lzHtV.k1RnCK1W = (TextView) view.findViewById(R.id.order_delivered_label);
            lzHtV.pIeOLUO0 = (TextView) view.findViewById(R.id.order_refunded_label);
            lzHtV.cNOKsX = (TextView) view.findViewById(R.id.order_accepted_date);
            lzHtV.u4hrVG5i = (TextView) view.findViewById(R.id.order_shipped_date);
            lzHtV.aB0u11 = (TextView) view.findViewById(R.id.order_delivered_date);
            lzHtV.sgCXktTD = (TextView) view.findViewById(R.id.order_refunded_date);
            lzHtV.iQPti = (ImageView) view.findViewById(R.id.order_accepted_icon);
            lzHtV.rCZ0V = (ImageView) view.findViewById(R.id.order_shipped_icon);
            lzHtV.pGHyP = (ImageView) view.findViewById(R.id.order_delivered_icon);
            lzHtV.zgyCN88q = (ImageView) view.findViewById(R.id.order_refunded_icon);
            lzHtV.supclA = (ImageView) view.findViewById(R.id.order_delivered_seperator);
            lzHtV.bzHsCEa.setPadding(0, iMyMyVU, iMyMyVU, iMyMyVU);
            ImageView imageView = (ImageView) view.findViewById(R.id.list_sep);
            lzHtV.gbFHS2 = imageView;
            imageView.setPadding(iMyMyVU, 0, iMyMyVU, 0);
            lzHtV.cn2fu = (TextView) view.findViewById(R.id.order_status_recharge_badge);
            lzHtV.qCP0O = (TextView) view.findViewById(R.id.order_status_marketplace_badge);
            RelativeLayout relativeLayout6 = (RelativeLayout) view.findViewById(R.id.marketplace_detail);
            lzHtV.elpzZmY = relativeLayout6;
            relativeLayout6.setPadding(0, 0, iMyMyVU, 0);
            RelativeLayout relativeLayout7 = (RelativeLayout) view.findViewById(R.id.flow_date_without_cancel_lyt);
            lzHtV.cSo0B = relativeLayout7;
            relativeLayout7.setPadding(0, 0, iMyMyVU, 0);
            RelativeLayout relativeLayout8 = (RelativeLayout) view.findViewById(R.id.flow_icon_without_cancel_lyt);
            lzHtV.bJd1xA = relativeLayout8;
            relativeLayout8.setPadding(0, 0, iMyMyVU, 0);
            RelativeLayout relativeLayout9 = (RelativeLayout) view.findViewById(R.id.shipping_procedure_without_cancel_lyt);
            lzHtV.oZuW0 = relativeLayout9;
            relativeLayout9.setPadding(0, 0, iMyMyVU, 0);
            lzHtV.oG3PNj = (TextView) view.findViewById(R.id.order_accepted_without_cancel_label);
            lzHtV.gGesuy64 = (TextView) view.findViewById(R.id.order_shipped_without_cancel_label);
            lzHtV.jwHWK = (TextView) view.findViewById(R.id.order_delivered_without_cancel_label);
            lzHtV.r5PETn = (TextView) view.findViewById(R.id.order_accepted_without_cancel_date);
            lzHtV.pfHToxF = (TextView) view.findViewById(R.id.order_shipped_without_cancel_date);
            lzHtV.o2Yc6s8 = (TextView) view.findViewById(R.id.order_delivered_without_cancel_date);
            lzHtV.pv6OM = (ImageView) view.findViewById(R.id.order_accepted_without_cancel_icon);
            lzHtV.nZaGFW = (ImageView) view.findViewById(R.id.order_shipped_without_cancel_icon);
            lzHtV.rE2D9ww = (ImageView) view.findViewById(R.id.order_delivered_without_cancel_icon);
            lzHtV.pwNLHN6 = (LinearLayout) view.findViewById(R.id.status_flow_without_cancel);
            LinearLayout linearLayout5 = (LinearLayout) view.findViewById(R.id.status_flow_with_cancel);
            lzHtV.rD35B = linearLayout5;
            linearLayout5.setPadding(0, iMyMyVU, 0, 0);
            lzHtV.pwNLHN6.setPadding(0, iMyMyVU, 0, 0);
            lzHtV.h50zL1N = (TextView) view.findViewById(R.id.expand_marketplace_status);
            lzHtV.xAepMXB = (TextView) view.findViewById(R.id.collapse_marketplace_status);
            lzHtV.tV9jQB5 = (TextView) view.findViewById(R.id.order_status_marketplace_more);
            lzHtV.sxIF4R1 = (RelativeLayout) view.findViewById(R.id.content_thumbnail_layout_recharge);
            lzHtV.hFmLjv = (RelativeLayout) view.findViewById(R.id.content_thumbnail_layout_marketplace);
            lzHtV.rxiMtKDl = (RelativeLayout) view.findViewById(R.id.favourite_lyt);
            lzHtV.jQ1un5PA = (TextView) view.findViewById(R.id.set_favourite_name);
            lzHtV.pjLCAo = (ImageView) view.findViewById(R.id.favourite_icon);
            lzHtV.k85yoboL = (TextView) view.findViewById(R.id.fav_whats_this);
            RelativeLayout relativeLayout10 = (RelativeLayout) view.findViewById(R.id.retry_and_actions);
            lzHtV.eImdmIyv = relativeLayout10;
            relativeLayout10.setPadding(iMyMyVU, iMyMyVU, iMyMyVU, 0);
            RelativeLayout relativeLayout11 = (RelativeLayout) view.findViewById(R.id.paytm_automatic);
            lzHtV.ixFdeR = relativeLayout11;
            relativeLayout11.setPadding(iMyMyVU, iMyMyVU, iMyMyVU, 0);
            ImageView imageView2 = (ImageView) view.findViewById(R.id.sep_above_paytm_automatic);
            lzHtV.wzitIAJ8 = imageView2;
            imageView2.setPadding(iMyMyVU, 0, iMyMyVU, 0);
            lzHtV.yeAakhkZ = (RelativeLayout) view.findViewById(R.id.automatic_duration_lyt);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) lzHtV.ixFdeR.getLayoutParams();
            layoutParams.setMargins(0, iMyMyVU, 0, iMyMyVU);
            lzHtV.ixFdeR.setLayoutParams(layoutParams);
            lzHtV.e0iijGfH = (Button) view.findViewById(R.id.confirm_btn);
            lzHtV.fDw2PHn = (Button) view.findViewById(R.id.how_does_it_work);
            lzHtV.fJF5ikJ = (TextView) view.findViewById(R.id.select_auto_duration);
            lzHtV.nCkWf = (RelativeLayout) view.findViewById(R.id.fav_name_icon_lyt);
            lzHtV.xtDvlagA = (TextView) view.findViewById(R.id.auto_recharge_label);
            lzHtV.kuaYnerb = (TextView) view.findViewById(R.id.auto_recharge_content);
            lzHtV.k3b39g5 = (TextView) view.findViewById(R.id.auto_duration_label);
            LinearLayout linearLayout6 = (LinearLayout) view.findViewById(R.id.sellar_rate_lyt);
            lzHtV.pe41HzYS = linearLayout6;
            linearLayout6.setPadding(iMyMyVU, 0, iMyMyVU, iMyMyVU);
            lzHtV.iqeJCB = (LinearLayout) view.findViewById(R.id.pre_sellar_rate_lyt);
            lzHtV.pCNha = (RelativeLayout) view.findViewById(R.id.post_sellar_rate_lyt);
            int i11 = (int) (((double) iMyMyVU) * 1.5d);
            TextView textView10 = (TextView) view.findViewById(R.id.pre_rate_sellar_txt);
            lzHtV.leZeY = textView10;
            textView10.setPadding(0, i11, 0, 0);
            TextView textView11 = (TextView) view.findViewById(R.id.post_rate_sellar_txt);
            lzHtV.qTUhfZ = textView11;
            textView11.setPadding(0, i11, 0, 0);
            ImageView imageView3 = (ImageView) view.findViewById(R.id.promo_offer_sep);
            lzHtV.g6RGH0 = imageView3;
            imageView3.setPadding(iMyMyVU, 0, iMyMyVU, 0);
            RatingBar ratingBar = (RatingBar) view.findViewById(R.id.merchant_rating_bar);
            lzHtV.tLvuDX9 = ratingBar;
            ratingBar.setPadding(0, i11, 0, 0);
            LayerDrawable layerDrawable = (LayerDrawable) lzHtV.tLvuDX9.getProgressDrawable();
            Drawable drawable = layerDrawable.getDrawable(2);
            int color = getResources().getColor(R.color.orange_promo_msg);
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
            drawable.setColorFilter(color, mode);
            layerDrawable.getDrawable(1).setColorFilter(getResources().getColor(R.color.gray), mode);
            layerDrawable.getDrawable(0).setColorFilter(getResources().getColor(R.color.gray), mode);
            lzHtV.dSqtT = (ImageView) view.findViewById(R.id.sep_below_rate);
            LinearLayout linearLayout7 = (LinearLayout) view.findViewById(R.id.sellar_rate_padding_lyt);
            lzHtV.yRR2N = linearLayout7;
            linearLayout7.setPadding(0, 0, 0, iMyMyVU);
            TextView textView12 = (TextView) view.findViewById(R.id.seller_info_txt);
            lzHtV.r1Qlf = textView12;
            textView12.setPadding(0, i11, 0, 0);
            LinearLayout linearLayout8 = (LinearLayout) view.findViewById(R.id.hotel_seller_info_lyt);
            lzHtV.tF6en9aP = linearLayout8;
            linearLayout8.setPadding(i11, i11, i11, 0);
            TextView textView13 = (TextView) view.findViewById(R.id.hotel_seller_info_txt);
            lzHtV.iQJlO = textView13;
            textView13.setPadding(0, i11, 0, 0);
            lzHtV.bYzRfh = (ImageView) view.findViewById(R.id.sep_above_hotel_seller_info);
            TextView textView14 = (TextView) view.findViewById(R.id.est_delivery_date);
            lzHtV.eS7gMnr = textView14;
            textView14.setPadding(0, i11 + (i11 / 2), 0, 0);
            lzHtV.eszJ2B0a = (RelativeLayout) view.findViewById(R.id.pfa_layout);
            lzHtV.aXYSYCVY = (ImageView) view.findViewById(R.id.iv_pfa_image);
            lzHtV.eLbhX59K = (TextView) view.findViewById(R.id.pfa_delivery_date_layout);
            lzHtV.zDWsfFRp = view.findViewById(R.id.pfa_seperator);
            oM3JvmC(lzHtV, view);
            uaWRkESX(lzHtV, view, iMyMyVU);
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public final void bSWlk2Z(TextView textView, CJROrderedCart cJROrderedCart, String str) {
        if (TextUtils.isEmpty(str)) {
            textView.setText(cJROrderedCart.getStatus());
        } else {
            textView.setText(str);
        }
        net.one97.paytm.recharge.ordersummary.widget.Gyx10a.MY3jR mY3jR = net.one97.paytm.recharge.ordersummary.widget.Gyx10a.pz7TsV;
        if (mY3jR.aXYSYCVY(this.t6vEnjR) && mY3jR.eszJ2B0a(this.t6vEnjR)) {
            textView.setText(getResources().getString(R.string.imps_os__cancelled));
        }
        if (eg2JS(cJROrderedCart) || "Successful".equalsIgnoreCase(cJROrderedCart.getStatus()) || p497q7.SFMiYa.STATUS_BOOKED.equalsIgnoreCase(cJROrderedCart.getStatus())) {
            textView.setBackgroundResource(R.drawable.successful_order_background);
            if (b4iD7lts()) {
                RoboButton roboButton = (RoboButton) findViewById(R.id.btn_go_to_wifi_dashboard);
                roboButton.setEnabled(true);
                roboButton.setClickable(true);
                return;
            }
            return;
        }
        if (mbWjAV(this.t6vEnjR) || mQ7QZuNA(cJROrderedCart)) {
            textView.setBackgroundResource(R.drawable.failed_order_background);
            return;
        }
        long verticalId = this.t6vEnjR.getOrderedCartList().get(0).getProductDetail().getVerticalId();
        long verticalId2 = (this.t6vEnjR.getOrderedCartList().size() <= 1 || this.t6vEnjR.getOrderedCartList().get(1).getProductDetail() == null) ? 0L : this.t6vEnjR.getOrderedCartList().get(1).getProductDetail().getVerticalId();
        if ((verticalId == 131 || verticalId2 == 131) && cJROrderedCart.getStatus().equalsIgnoreCase("DELIVERED AND GRATIFIED")) {
            textView.setTextSize(p497q7.Lx1jI.bsO5Vo(3));
        }
        textView.setBackgroundResource(R.drawable.inprogress_order_background);
    }

    public final void bU6Itg(int i10) {
        if (p497q7.LNd998w.dhljW(this)) {
            new net.one97.paytm.recharge.EY5bX().getUpdatedCstOrderIssueIntent(this, aDOYv(i10), this);
        } else {
            p497q7.Lx1jI.iu8f9oI(this, getString(R.string.no_connection), getString(R.string.no_internet_message));
        }
    }

    public final void bdisc7a(CJROrderedCart cJROrderedCart) {
        if (cJROrderedCart == null) {
            onMailAtPaytmClicked(null);
            return;
        }
        CJROrderSummary cJROrderSummary = this.t6vEnjR;
        if (cJROrderSummary != null) {
            cJROrderedCart.setOrderId(cJROrderSummary.getId());
            Bundle bundle = new Bundle();
            bundle.putSerializable("intent_extra_cst_order_item", cJROrderedCart);
            net.one97.paytm.deeplink.AAnYcst.eLbhX59K(getApplicationContext(), bundle);
        }
    }

    public final boolean beUusN9Z() {
        ArrayList<CJROrderedCart> orderedCartList;
        CJROrderSummary cJROrderSummary = this.t6vEnjR;
        if (cJROrderSummary == null || (orderedCartList = cJROrderSummary.getOrderedCartList()) == null || orderedCartList.size() < 1) {
            return false;
        }
        return emls58(orderedCartList.get(0));
    }

    public final void bglEEIR(CJROrderSummaryAction cJROrderSummaryAction) {
        if (!TextUtils.isEmpty(cJROrderSummaryAction.getLabel()) && cJROrderSummaryAction.getLabel().equalsIgnoreCase("Cancel") && j7OSme1y(cJROrderSummaryAction)) {
            return;
        }
        try {
            dbW47();
            boolean zV7YrX3 = v7YrX3(cJROrderSummaryAction);
            if (cJROrderSummaryAction.getUrlParams() == null || cJROrderSummaryAction.getUrlParams().getMethod() == null || !cJROrderSummaryAction.getUrlParams().getMethod().equalsIgnoreCase("POST")) {
                this.n9X1Hwmn = cJROrderSummaryAction.getLabel();
                vxViW(cJROrderSummaryAction.getUrlParams().getUrl(), zV7YrX3);
            } else {
                String string = cJROrderSummaryAction.getUrlParams().getBody() != null ? cJROrderSummaryAction.getUrlParams().getBody().toString() : null;
                this.n9X1Hwmn = cJROrderSummaryAction.getLabel();
                h0P4LE(cJROrderSummaryAction.getUrlParams().getUrl(), string, zV7YrX3);
            }
        } catch (Exception e10) {
            zrwc2M8();
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public void buZWv2l(String str, JSONObject jSONObject) {
        this.awwDYus = str;
        this.sxFvHXY = jSONObject;
        this.cHqesYC = true;
        eHSR2Y6h();
    }

    public final void bzTbT(LzHtV lzHtV, CJROrderedCart cJROrderedCart) {
        if (cJROrderedCart.getIsPFA() == 0) {
            lzHtV.eszJ2B0a.setVisibility(8);
            return;
        }
        lzHtV.eszJ2B0a.setVisibility(0);
        if (!TextUtils.isEmpty(this.t6vEnjR.getPpLogoUrl())) {
            ndr3tYv(lzHtV.aXYSYCVY, this.t6vEnjR.getPpLogoUrl());
        }
        lzHtV.eLbhX59K.setVisibility(8);
        lzHtV.zDWsfFRp.setVisibility(8);
        lzHtV.eszJ2B0a.setOnClickListener(new QChIE25g(lzHtV));
    }

    public final CJRFlightOffer c6hwpH() {
        try {
            CJRStoreFrontBanners cJRStoreFrontBanners = this.eYV4OT;
            if (cJRStoreFrontBanners == null || cJRStoreFrontBanners.getPage() == null || this.eYV4OT.getPage().size() <= 0) {
                return null;
            }
            CJRFlightOffer cJRFlightOffer = new CJRFlightOffer();
            try {
                cJRFlightOffer.setmOffers(new CJROffers());
                List<CJROffersDetails> list = cJRFlightOffer.getmOffers().getmOfferDetails();
                if (list == null) {
                    cJRFlightOffer.getmOffers().setmOfferDetails(new ArrayList());
                    list = cJRFlightOffer.getmOffers().getmOfferDetails();
                }
                Iterator<CJRStoreFrontItem> it2 = this.eYV4OT.getPage().iterator();
                while (it2.hasNext()) {
                    for (CJRTrainBannerDetails cJRTrainBannerDetails : it2.next().getmBannerDetails()) {
                        CJROffersDetails cJROffersDetails = new CJROffersDetails();
                        cJROffersDetails.setmOfferItems(cJRTrainBannerDetails.getmBannerItems());
                        list.add(cJROffersDetails);
                    }
                }
                this.eYV4OT.getPage().get(0).getmBannerDetails();
                return cJRFlightOffer;
            } catch (Exception unused) {
                return cJRFlightOffer;
            }
        } catch (Exception unused2) {
            return null;
        }
    }

    public final JSONObject cAStK(CJRActionUrlRequest cJRActionUrlRequest) {
        if (cJRActionUrlRequest == null) {
            return null;
        }
        HashMap<Object, Object> request = cJRActionUrlRequest.getRequest();
        JSONObject jSONObject = new JSONObject();
        if (request != null) {
            try {
                jSONObject.put("request", new JSONObject(request));
            } catch (JSONException e10) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                }
                return jSONObject;
            }
        }
        jSONObject.put("ipAddress", cJRActionUrlRequest.getIpAddress());
        jSONObject.put("platformName", cJRActionUrlRequest.getPlatformName());
        jSONObject.put("operationType", cJRActionUrlRequest.getOperationType());
        jSONObject.put("metadata", cJRActionUrlRequest.getMetadata());
        return jSONObject;
    }

    public boolean cSdI7(CJROrderedCart cJROrderedCart) {
        return false;
    }

    public final void ciOei64V(String str, ViewGroup viewGroup) {
        if (TextUtils.isEmpty(this.fuOP47Cb) || !this.fuOP47Cb.equalsIgnoreCase("Payment")) {
            return;
        }
        p411nc.Gyx10a gyx10aEszJ2B0a = net.one97.paytm.deeplink.RFQ3AA8.ivfTYNl() ? p411nc.JQAVH.eszJ2B0a() : null;
        if (gyx10aEszJ2B0a == null || !gyx10aEszJ2B0a.rpQQ1bZ(p514qp.MY3jR.BUS_TICKETS.getId(), 0)) {
            return;
        }
        viewGroup.setVisibility(0);
        viewGroup.removeAllViews();
        gyx10aEszJ2B0a.unpHX(this);
        gyx10aEszJ2B0a.unpHX(this);
        nc.O5Z56VT6.MY3jR mY3jR = new nc.O5Z56VT6.MY3jR();
        mY3jR.zDWsfFRp(str);
        gyx10aEszJ2B0a.k85yoboL(mY3jR.eszJ2B0a(), null);
    }

    public final void cmX42grb() {
        ((TextView) findViewById(R.id.order_no)).setText(Html.fromHtml(this.t6vEnjR.getId() + ""));
        ((TextView) findViewById(R.id.timestamp)).setText(pjQhqb(this.t6vEnjR.getCreatedAt(), "paymentDetails"));
        findViewById(R.id.lyt_bank_payment).setVisibility(8);
        findViewById(R.id.lyt_bank_payment_transaction).setVisibility(8);
        findViewById(R.id.lyt_paytm_payment).setVisibility(8);
        findViewById(R.id.lyt_paytm_payment_transaction).setVisibility(8);
        if (this.t6vEnjR.getTransactionDetails() == null || this.t6vEnjR.getTransactionDetails().size() <= 0) {
            findViewById(R.id.transaction_all_details).setVisibility(8);
            findViewById(R.id.transaction_details).setVisibility(8);
            findViewById(R.id.sep_3).setVisibility(8);
        } else {
            ubdQqMyP(this.t6vEnjR.getTransactionDetails());
        }
        long jZYSqZs0r = zYSqZs0r();
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.replacement_parent_layout);
        if (jZYSqZs0r <= 0) {
            linearLayout.setVisibility(8);
            return;
        }
        linearLayout.setVisibility(0);
        ((TextView) findViewById(R.id.replacement_order_no)).setText(Html.fromHtml(jZYSqZs0r + ""));
        ((TextView) findViewById(R.id.view_old_order)).setOnClickListener(new NUIvmoc(jZYSqZs0r));
    }

    public final void d10oaU30(ArrayList arrayList) {
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            if (((CJROrderedCart) arrayList.get(i10)).getProductDetail() != null && ((CJROrderedCart) arrayList.get(i10)).getProductDetail().getGAkey() != null) {
                HashMap map = new HashMap();
                map.put(Ac.RFQ3AA8.GTM_KEY_CART_FNL_GA_KEY, ((CJROrderedCart) arrayList.get(i10)).getProductDetail().getGAkey());
                map.put(Ac.RFQ3AA8.GTM_KEY_CART_FNL_VERTICAL, ((CJROrderedCart) arrayList.get(i10)).getProductDetail().getVertical());
                net.one97.paytm.gtm.LNd998w.jwHWK(Ac.RFQ3AA8.GTM_EVENT_ORDER_SUMMARY_LOADED, map, this);
            }
        }
    }

    public final CJRHomePageItem dNJwzjp3(String str, CJROrderSummaryProductDetail cJROrderSummaryProductDetail) {
        CJRTrackingInfo cJRTrackingInfo;
        CJRHomePageItem cJRHomePageItem = new CJRHomePageItem();
        if (str != null) {
            try {
                CJRParcelTrackingInfo cJRParcelTrackingInfo = this.oXeC8;
                if (cJRParcelTrackingInfo != null && (cJRTrackingInfo = (CJRTrackingInfo) net.one97.paytm.gtm.LNd998w.pIeOLUO0(cJRParcelTrackingInfo).get(str)) != null) {
                    cJRHomePageItem.setListPosition(cJRTrackingInfo.getListPosition());
                    cJRHomePageItem.setListName(cJRTrackingInfo.getListName());
                    cJRHomePageItem.setSearchType(cJRTrackingInfo.getSearchType());
                    cJRHomePageItem.setSearchCategory(cJRTrackingInfo.getSearchCategory());
                    cJRHomePageItem.setSearchResultType(cJRTrackingInfo.getSearchResultType());
                    cJRHomePageItem.setSearchTerm(cJRTrackingInfo.getSearchTerm());
                    cJRHomePageItem.setmContainerInstanceID(cJRTrackingInfo.getContainerID());
                    cJRHomePageItem.setListId(cJRTrackingInfo.getListId());
                    net.one97.paytm.gtm.LNd998w.hk3cm(getApplicationContext(), cJRHomePageItem, cJRTrackingInfo.getListName(), cJROrderSummaryProductDetail);
                    return cJRHomePageItem;
                }
            } catch (Exception e10) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                }
            }
        }
        return cJRHomePageItem;
    }

    public final void dOa1Vk(RecyclerView recyclerView) {
        if (recyclerView.getVisibility() == 0) {
            oc8Tbfa(recyclerView);
        } else {
            vxfwH(recyclerView);
        }
    }

    public final void dTBoa() {
        new Handler().post(new VVpVRy());
    }

    public void dbW47() {
        RelativeLayout relativeLayout = this.z8FYmQ;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
    }

    public final boolean ddYrw() {
        ArrayList<CJROrderedCart> orderedCartList;
        CJROrderSummaryProductDetail productDetail;
        CJROrderSummary cJROrderSummary = this.t6vEnjR;
        return (cJROrderSummary == null || (orderedCartList = cJROrderSummary.getOrderedCartList()) == null || orderedCartList.size() < 1 || (productDetail = orderedCartList.get(0).getProductDetail()) == null || TextUtils.isEmpty(productDetail.getProductType()) || TextUtils.isEmpty(productDetail.getVertical()) || !productDetail.getProductType().equalsIgnoreCase(p497q7.SFMiYa.MARKETPLACE) || !productDetail.getVertical().equalsIgnoreCase(p497q7.SFMiYa.FS_NAME_MOVIES)) ? false : true;
    }

    @Override // net.one97.paytm.DuA2vx
    public void dismiss() {
        RelativeLayout relativeLayout = this.z8FYmQ;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0257  */
    /* JADX WARN: Code duplicated, block: B:218:0x05cf  */
    /* JADX WARN: Code duplicated, block: B:300:0x07b7  */
    /* JADX WARN: Code duplicated, block: B:318:0x07f9  */
    /* JADX WARN: Code duplicated, block: B:325:0x081f  */
    /* JADX WARN: Code duplicated, block: B:327:0x0825  */
    /* JADX WARN: Code duplicated, block: B:329:0x0839  */
    /* JADX WARN: Code duplicated, block: B:332:0x0840  */
    /* JADX WARN: Code duplicated, block: B:334:0x0850  */
    /* JADX WARN: Code duplicated, block: B:337:0x085b  */
    /* JADX WARN: Code duplicated, block: B:418:0x0ab0  */
    /* JADX WARN: Code duplicated, block: B:419:0x0ab3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:420:0x0ab5  */
    /* JADX WARN: Code duplicated, block: B:478:0x0d22  */
    /* JADX WARN: Code duplicated, block: B:487:0x0d4c A[Catch: Exception -> 0x0d4a, TryCatch #4 {Exception -> 0x0d4a, blocks: (B:480:0x0d31, B:482:0x0d37, B:484:0x0d41, B:487:0x0d4c, B:488:0x0d51, B:490:0x0d6a, B:492:0x0d6f, B:498:0x0d7d), top: B:734:0x0d31 }] */
    /* JADX WARN: Code duplicated, block: B:488:0x0d51 A[Catch: Exception -> 0x0d4a, TryCatch #4 {Exception -> 0x0d4a, blocks: (B:480:0x0d31, B:482:0x0d37, B:484:0x0d41, B:487:0x0d4c, B:488:0x0d51, B:490:0x0d6a, B:492:0x0d6f, B:498:0x0d7d), top: B:734:0x0d31 }] */
    /* JADX WARN: Code duplicated, block: B:490:0x0d6a A[Catch: Exception -> 0x0d4a, TryCatch #4 {Exception -> 0x0d4a, blocks: (B:480:0x0d31, B:482:0x0d37, B:484:0x0d41, B:487:0x0d4c, B:488:0x0d51, B:490:0x0d6a, B:492:0x0d6f, B:498:0x0d7d), top: B:734:0x0d31 }] */
    /* JADX WARN: Code duplicated, block: B:492:0x0d6f A[Catch: Exception -> 0x0d4a, TryCatch #4 {Exception -> 0x0d4a, blocks: (B:480:0x0d31, B:482:0x0d37, B:484:0x0d41, B:487:0x0d4c, B:488:0x0d51, B:490:0x0d6a, B:492:0x0d6f, B:498:0x0d7d), top: B:734:0x0d31 }] */
    /* JADX WARN: Code duplicated, block: B:493:0x0d74  */
    /* JADX WARN: Code duplicated, block: B:495:0x0d77  */
    /* JADX WARN: Code duplicated, block: B:504:0x0d8a  */
    /* JADX WARN: Code duplicated, block: B:706:0x12ae  */
    /* JADX WARN: Code duplicated, block: B:709:0x12c0  */
    /* JADX WARN: Code duplicated, block: B:710:0x12c6  */
    /* JADX WARN: Code duplicated, block: B:713:0x12ea  */
    /* JADX WARN: Code duplicated, block: B:726:0x131e  */
    /* JADX WARN: Code duplicated, block: B:734:0x0d31 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:738:0x07ba A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:763:0x0853 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v220, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v52, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r22v0 */
    /* JADX WARN: Type inference failed for: r22v1 */
    /* JADX WARN: Type inference failed for: r22v14 */
    /* JADX WARN: Type inference failed for: r22v15 */
    /* JADX WARN: Type inference failed for: r22v16 */
    /* JADX WARN: Type inference failed for: r22v17 */
    /* JADX WARN: Type inference failed for: r22v18 */
    /* JADX WARN: Type inference failed for: r22v19 */
    /* JADX WARN: Type inference failed for: r22v20 */
    /* JADX WARN: Type inference failed for: r22v21 */
    /* JADX WARN: Type inference failed for: r22v22 */
    /* JADX WARN: Type inference failed for: r22v23 */
    /* JADX WARN: Type inference failed for: r22v27 */
    /* JADX WARN: Type inference failed for: r22v28 */
    /* JADX WARN: Type inference failed for: r22v29 */
    /* JADX WARN: Type inference failed for: r22v30 */
    /* JADX WARN: Type inference failed for: r22v31 */
    /* JADX WARN: Type inference failed for: r2v134, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v171 */
    /* JADX WARN: Type inference failed for: r2v172 */
    /* JADX WARN: Type inference failed for: r2v173 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.String] */
    public final View dmQvF(CJROrderedCart cJROrderedCart, int i10) {
        CJROrderedCart cJROrderedCart2;
        ?? r22;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        ?? r10;
        ?? r11;
        int i17;
        TextView textView;
        TextView textView2;
        String statusText;
        TextView textView3;
        CJROrderSummarySubscription subscription;
        String str;
        int i18;
        String str2;
        String str3;
        int i19;
        int i20;
        CJROrderSummaryStatusFlow cJROrderSummaryStatusFlow;
        CJROrderSummaryStatusFlow cJROrderSummaryStatusFlow2;
        ArrayList<CJROrderSummaryStatusFlowHistory> arrayList;
        CJROrderSummaryStatusFlow cJROrderSummaryStatusFlow3;
        CJROrderSummaryStatusFlow cJROrderSummaryStatusFlow4;
        ArrayList<CJROrderSummaryStatusFlowHistory> arrayList2;
        String productType;
        TextView textView4;
        boolean z10;
        int i21;
        int size;
        int size2;
        int i22;
        int i23;
        String str4;
        int i24;
        int i25;
        int i26;
        int i27;
        AJROrderSummaryActivityBase aJROrderSummaryActivityBase = this;
        CJROrderedCart cJROrderedCart3 = cJROrderedCart;
        ArrayList arrayList3 = new ArrayList();
        CJROrderSummaryActionList cJROrderSummaryActionList = new CJROrderSummaryActionList();
        View viewInflate = ((LayoutInflater) aJROrderSummaryActivityBase.getSystemService("layout_inflater")).inflate(R.layout.order_summary_new_inner_layout, (ViewGroup) null);
        LzHtV lzHtV = new LzHtV();
        aJROrderSummaryActivityBase.bJbjytx9(lzHtV, viewInflate);
        viewInflate.setTag(lzHtV);
        int iF4bPf = p497q7.LNd998w.f4bPf(aJROrderSummaryActivityBase);
        int i28 = iF4bPf / 2;
        int iYdGaB1bU = p497q7.LNd998w.ydGaB1bU(aJROrderSummaryActivityBase) - (((i28 * 2) + (iF4bPf * 2)) + i28);
        LzHtV lzHtV2 = (LzHtV) viewInflate.getTag();
        if (cJROrderedCart3 != null) {
            if (aJROrderSummaryActivityBase.beUusN9Z()) {
                aJROrderSummaryActivityBase.findViewById(R.id.paytm_automatic_lyt).setVisibility(8);
            }
            CJROrderSummaryProductDetail productDetail = cJROrderedCart3.getProductDetail();
            ?? r12 = "Recharge";
            if (productDetail != null) {
                if (productDetail.getProductType() == null || productDetail.getProductType() == null || TextUtils.isEmpty(productDetail.getProductType())) {
                    i11 = iYdGaB1bU;
                } else {
                    if (productDetail.getProductType().equalsIgnoreCase("Recharge")) {
                        lzHtV2.zlPyDfl.setVisibility(8);
                        r12 = 28;
                        r12 = 28;
                        if (cJROrderedCart3.getMerchantId() != 28) {
                            lzHtV2.htsFy.setVisibility(0);
                        }
                        lzHtV2.mbqfW.setVisibility(8);
                    } else if (productDetail.getProductType().equalsIgnoreCase(p497q7.SFMiYa.MARKETPLACE) && aJROrderSummaryActivityBase.hjl7J(productDetail)) {
                        lzHtV2.htsFy.setVisibility(8);
                        lzHtV2.zlPyDfl.setVisibility(8);
                        lzHtV2.mbqfW.setVisibility(0);
                    } else if (productDetail.getProductType().equalsIgnoreCase(p497q7.SFMiYa.MARKETPLACE) && aJROrderSummaryActivityBase.gVPJ4(productDetail)) {
                        lzHtV2.htsFy.setVisibility(8);
                        lzHtV2.zlPyDfl.setVisibility(8);
                        lzHtV2.mbqfW.setVisibility(8);
                        lzHtV2.rFPiQv6.setVisibility(0);
                    } else {
                        lzHtV2.htsFy.setVisibility(8);
                        lzHtV2.zlPyDfl.setVisibility(0);
                        lzHtV2.mbqfW.setVisibility(8);
                        ArrayList<CJROrderSummaryStatusFlow> statusFlow = cJROrderedCart3.getStatusFlow();
                        if (statusFlow != null && statusFlow.size() > 0) {
                            i11 = iYdGaB1bU;
                            if (statusFlow.size() == 3 && !statusFlow.get(2).getDisabled().booleanValue() && statusFlow.get(2).getLabel() != null && statusFlow.get(2).getLabel().equalsIgnoreCase("Delivered")) {
                                aJROrderSummaryActivityBase.iexOGLAG(cJROrderedCart3.getMerchantId());
                            }
                        }
                    }
                    i11 = iYdGaB1bU;
                }
                if (productDetail.getAttributes() != null && productDetail.getAttributes().getBbpsLogoUrl() != null) {
                    aJROrderSummaryActivityBase.hYBrF(productDetail.getAttributes().getBbpsLogoUrl(), lzHtV2.baBvqf);
                }
                if (aJROrderSummaryActivityBase.ddYrw()) {
                    aJROrderSummaryActivityBase.sIewS(lzHtV2, cJROrderedCart3);
                }
                if (aJROrderSummaryActivityBase.o1ATe()) {
                    aJROrderSummaryActivityBase.z7TeL(lzHtV2, cJROrderedCart3);
                }
                if (!TextUtils.isEmpty(aJROrderSummaryActivityBase.fuOP47Cb) && aJROrderSummaryActivityBase.fuOP47Cb.equalsIgnoreCase("Payment")) {
                    boolean zVZ7b2 = GTMLoader.pGHyP().vZ7b2();
                    aJROrderSummaryActivityBase.uvpAZ = zVZ7b2;
                    if (zVZ7b2) {
                        aJROrderSummaryActivityBase.cb8NZGY.setVisibility(8);
                        aJROrderSummaryActivityBase.findViewById(R.id.sep_home_lyt_container).setVisibility(8);
                    } else {
                        aJROrderSummaryActivityBase.findViewById(R.id.sep_home_lyt_container).setVisibility(8);
                        aJROrderSummaryActivityBase.cb8NZGY.setVisibility(8);
                    }
                }
                if (productDetail.getProductType() == null || TextUtils.isEmpty(productDetail.getProductType()) || productDetail.getProductType().equalsIgnoreCase("Recharge")) {
                    r12 = "Recharge";
                    lzHtV2.oZ7qYn.setVisibility(8);
                } else if (productDetail.getBrandName() == null || TextUtils.isEmpty(productDetail.getBrandName())) {
                    r12 = "Recharge";
                    lzHtV2.z3luKc.setVisibility(8);
                } else {
                    lzHtV2.z3luKc.setText(productDetail.getBrandName().toUpperCase());
                    lzHtV2.z3luKc.setVisibility(0);
                    try {
                        if (eg2JS(cJROrderedCart)) {
                            ArrayList<CJROrderSummaryStatusFlow> statusFlow2 = cJROrderedCart3.getStatusFlow();
                            try {
                                if (statusFlow2 == null || statusFlow2.size() <= 0 || statusFlow2.size() != 3) {
                                    lzHtV2.pe41HzYS.setVisibility(8);
                                } else if (statusFlow2.get(2).getDisabled().booleanValue() || statusFlow2.get(2).getLabel() == null || !statusFlow2.get(2).getLabel().equalsIgnoreCase("Delivered")) {
                                    r12 = "Recharge";
                                } else {
                                    aJROrderSummaryActivityBase.m4NIP(cJROrderedCart3.getId(), cJROrderedCart3.getMerchantId());
                                }
                            } catch (IndexOutOfBoundsException e10) {
                                e = e10;
                                r12 = r12;
                                if (p497q7.Lx1jI.jAM6dcNA) {
                                    e.getMessage();
                                }
                            } catch (Exception e11) {
                                e = e11;
                                r12 = r12;
                                if (p497q7.Lx1jI.jAM6dcNA) {
                                    e.getMessage();
                                }
                            }
                        } else {
                            r12 = "Recharge";
                        }
                    } catch (IndexOutOfBoundsException e12) {
                        e = e12;
                        r12 = "Recharge";
                    } catch (Exception e13) {
                        e = e13;
                        r12 = "Recharge";
                    }
                }
                if (aJROrderSummaryActivityBase.fmcFfo9() && cSdI7(cJROrderedCart)) {
                    aJROrderSummaryActivityBase.sBDQw(lzHtV2, cJROrderedCart3);
                }
                ShapeDrawable shapeDrawable = new ShapeDrawable();
                Paint paint = shapeDrawable.getPaint();
                paint.setColor(aJROrderSummaryActivityBase.getResources().getColor(R.color.gray));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(1.0f);
                lzHtV2.sxIF4R1.setBackground(shapeDrawable);
                lzHtV2.hFmLjv.setBackground(shapeDrawable);
                lzHtV2.mtvoSHYx.setBackground(shapeDrawable);
                if (!TextUtils.isEmpty(productDetail.getThumbnail()) && productDetail.getProductType() != null && !TextUtils.isEmpty(productDetail.getProductType())) {
                    LinearLayout linearLayout = lzHtV2.ivfTYNl;
                    if (linearLayout != null) {
                        linearLayout.setVisibility(8);
                        if (oOerG9Fl(cJROrderedCart) && cJROrderedCart3.getRechargeConfiguration() != null && cJROrderedCart3.getRechargeConfiguration().containsKey(aJROrderSummaryActivityBase.eLTtT)) {
                            lzHtV2.ivfTYNl.setVisibility(0);
                            if (!cJROrderedCart3.getRechargeConfiguration().containsKey("name") || p497q7.IJQvNt.aXYSYCVY(cJROrderedCart3.getRechargeConfiguration().get("name"))) {
                                lzHtV2.ivfTYNl.findViewById(R.id.gvSentToNameTv).setVisibility(8);
                            } else {
                                lzHtV2.ivfTYNl.findViewById(R.id.gvSentToNameTv).setVisibility(0);
                                ((TextView) lzHtV2.ivfTYNl.findViewById(R.id.gvSentToNameTv)).setText(cJROrderedCart3.getRechargeConfiguration().get("name"));
                            }
                            ((TextView) lzHtV2.ivfTYNl.findViewById(R.id.gvSentToMobileNoTv)).setText(cJROrderedCart3.getRechargeConfiguration().get(aJROrderSummaryActivityBase.eLTtT) + "");
                        }
                    }
                    if (i10 == 0) {
                        aJROrderSummaryActivityBase.ncaY0ovd = productDetail.getThumbnail().replace(" ", "%20");
                    }
                    Context context = aJROrderSummaryActivityBase.sKXAQ1t;
                    if (context == null) {
                        context = lzHtV2.oqgjooY.getContext();
                    }
                    com.paytm.utility.imagelib.VVpVRy.zPJpxWz(context).pIeOLUO0(cJROrderedCart3.getProductDetail().getThumbnail().replace(" ", "%20")).aXYSYCVY().gbFHS2(null, aJROrderSummaryActivityBase.new JmXmcSi(productDetail, lzHtV2));
                }
                i12 = 8;
                r22 = r12;
            } else {
                r22 = "Recharge";
                i11 = iYdGaB1bU;
                i12 = 8;
                lzHtV2.htsFy.setVisibility(8);
                lzHtV2.zlPyDfl.setVisibility(8);
            }
            aJROrderSummaryActivityBase.mEx3H = true;
            lzHtV2.bsO5Vo.setVisibility(i12);
            ArrayList<CJROrderSummaryAction> tapActions = cJROrderedCart3.getTapActions();
            if (tapActions != null) {
                lzHtV2.bsO5Vo.setVisibility(0);
                lzHtV2.mTWLV.setVisibility(i12);
                lzHtV2.sMxPLer.setVisibility(i12);
                if (TextUtils.isEmpty(cJROrderedCart3.getTapActionMessage())) {
                    i26 = 0;
                    lzHtV2.fk0tr.setVisibility(i12);
                } else {
                    lzHtV2.fk0tr.setText(cJROrderedCart3.getTapActionMessage());
                    i26 = 0;
                    lzHtV2.fk0tr.setVisibility(0);
                }
                int size3 = tapActions.size();
                if (size3 > 0) {
                    if (tapActions.get(i26) == null || tapActions.get(i26).getUiControl() == null) {
                        i27 = i26;
                    } else if (tapActions.get(i26).getUiControl().equalsIgnoreCase("radio")) {
                        lzHtV2.sMxPLer.setVisibility(0);
                        RadioButton[] radioButtonArr = new RadioButton[size3];
                        productDetail = productDetail;
                        lzHtV2.nyeBEo.setVisibility(0);
                        lzHtV2.nyeBEo.setEnabled(false);
                        lzHtV2.jdF33N.setVisibility(0);
                        int i29 = 0;
                        while (i29 < size3) {
                            CJROrderSummaryAction cJROrderSummaryAction = tapActions.get(i29);
                            int i30 = i29;
                            radioButtonArr[i30] = new RadioButton(aJROrderSummaryActivityBase);
                            if (cJROrderSummaryAction.getMessage() != null) {
                                radioButtonArr[i30].setText(Html.fromHtml(cJROrderSummaryAction.getMessage()));
                            }
                            if (!TextUtils.isEmpty(cJROrderSummaryAction.getLabel())) {
                                radioButtonArr[i30].append(Html.fromHtml("<br/><font color='#999999' size='2'>" + cJROrderSummaryAction.getLabel() + aJROrderSummaryActivityBase.xUx1Ru));
                            }
                            radioButtonArr[i30].setTextSize(14.0f);
                            p497q7.Lx1jI.ziEMq(aJROrderSummaryActivityBase, radioButtonArr[i30], 0);
                            lzHtV2.jdF33N.addView(radioButtonArr[i30]);
                            i29 = i30 + 1;
                            size3 = size3;
                        }
                        lzHtV2.jdF33N.setOnCheckedChangeListener(aJROrderSummaryActivityBase.new Jg4Z0Io9(lzHtV2));
                        lzHtV2.nyeBEo.setOnClickListener(aJROrderSummaryActivityBase.new H8UuVVi(tapActions, radioButtonArr));
                    } else {
                        i27 = 0;
                    }
                    if (tapActions.get(i27) != null && tapActions.get(i27).getUiControl() != null && tapActions.get(i27).getUiControl().equalsIgnoreCase("button")) {
                        int size4 = tapActions.size();
                        for (int i31 = 0; i31 < size4; i31++) {
                            arrayList3.add(tapActions.get(i31).getLabel());
                            cJROrderSummaryActionList.setAction(tapActions);
                        }
                    }
                } else {
                    productDetail = productDetail;
                }
            } else {
                productDetail = productDetail;
                if (TextUtils.isEmpty(cJROrderedCart3.getTapActionMessage())) {
                    lzHtV2.bsO5Vo.setVisibility(8);
                    CJROrderSummaryAction tapAction = cJROrderedCart3.getTapAction();
                    if (tapAction != null && tapAction.getUrlParams() != null) {
                        String str5 = aJROrderSummaryActivityBase.fuOP47Cb;
                        if (str5 == null || !((str5.equalsIgnoreCase("Order_history") || aJROrderSummaryActivityBase.fuOP47Cb.equalsIgnoreCase(p497q7.SFMiYa.ORDER_SUMMARY_DEEP_LINKING) || (aJROrderSummaryActivityBase.fuOP47Cb.equalsIgnoreCase("Payment") && !aJROrderSummaryActivityBase.vuQglJb)) && emls58(cJROrderedCart) && tapAction.getLabel() != null)) {
                            aJROrderSummaryActivityBase.mEx3H = false;
                            if (tapAction.getUrlParams() == null && tapAction.getUrlParams().getMethod() != null && tapAction.getUrlParams().getMethod().equalsIgnoreCase("POST")) {
                                b4SuACK(cJROrderedCart);
                            } else {
                                mJ8rD82V(cJROrderedCart);
                            }
                        } else {
                            int i32 = aJROrderSummaryActivityBase.fNlKEW8;
                            if (i32 < 1) {
                                int i33 = i32 + 1;
                                aJROrderSummaryActivityBase.fNlKEW8 = i33;
                                cJROrderedCart3.setVersion(i33);
                                cJROrderedCart3.setTapActionLabel(tapAction.getLabel());
                                aJROrderSummaryActivityBase.mEx3H = false;
                                if (tapAction.getUrlParams() == null) {
                                    mJ8rD82V(cJROrderedCart);
                                } else {
                                    mJ8rD82V(cJROrderedCart);
                                }
                            }
                        }
                    }
                } else {
                    lzHtV2.bsO5Vo.setVisibility(0);
                    lzHtV2.mTWLV.setVisibility(8);
                    lzHtV2.sMxPLer.setVisibility(0);
                    lzHtV2.fk0tr.setText(cJROrderedCart3.getTapActionMessage());
                    lzHtV2.fk0tr.setVisibility(0);
                    lzHtV2.nyeBEo.setVisibility(8);
                    lzHtV2.jdF33N.setVisibility(8);
                }
            }
            if (cJROrderedCart3.getIsRepeat() || cJROrderedCart3.getIsRetry()) {
                lzHtV2.n84TFkA9.setVisibility(0);
            } else {
                lzHtV2.n84TFkA9.setVisibility(8);
            }
            ArrayList<CJROrderSummaryAction> action = aJROrderSummaryActivityBase.o1ATe() ? null : cJROrderedCart3.getAction();
            String str6 = p497q7.SFMiYa.ORDER_SUMMARY_TYPE_INVOICE;
            if (action != null) {
                try {
                    int size5 = action.size();
                    if (size5 > 0) {
                        int i34 = 0;
                        while (i34 < size5) {
                            if (action.get(i34) == null || TextUtils.isEmpty(action.get(i34).getUiControl()) || TextUtils.isEmpty(action.get(i34).getActionName()) || !action.get(i34).getUiControl().equalsIgnoreCase("button")) {
                                i13 = size5;
                            } else {
                                if (action.get(i34).getActionName().equalsIgnoreCase(p497q7.SFMiYa.ORDER_SUMMARY_TYPE_INVOICE)) {
                                    i13 = size5;
                                } else {
                                    i13 = size5;
                                    if (action.get(i34).getActionName().equalsIgnoreCase(p497q7.SFMiYa.FS_NAME_TICKETS)) {
                                    }
                                }
                                Collections.swap(action, i34, i13 - 1);
                            }
                            i34++;
                            size5 = i13;
                        }
                    }
                } catch (IndexOutOfBoundsException e14) {
                    if (p497q7.Lx1jI.jAM6dcNA) {
                        e14.getMessage();
                    }
                }
            }
            if (TextUtils.isEmpty(cJROrderedCart3.getMessage())) {
                i14 = 0;
                i15 = 8;
                lzHtV2.gA0EO.setVisibility(8);
            } else {
                i14 = 0;
                lzHtV2.gA0EO.setVisibility(0);
                lzHtV2.gA0EO.setText(cJROrderedCart3.getMessage());
                i15 = 8;
            }
            if (action != null) {
                lzHtV2.n84TFkA9.setVisibility(i14);
                if (cJROrderedCart3.getIsRepeat() || cJROrderedCart3.getIsRetry()) {
                    lzHtV2.yxejkub.setVisibility(i14);
                } else {
                    lzHtV2.yxejkub.setVisibility(i15);
                }
                lzHtV2.oyaOvpOs.setVisibility(i15);
                int size6 = action.size();
                if (size6 > 0) {
                    if (action.get(i14) == null || TextUtils.isEmpty(action.get(i14).getUiControl())) {
                        if (action.get(i14) != null && !TextUtils.isEmpty(action.get(i14).getUiControl()) && action.get(i14).getUiControl().equalsIgnoreCase("button")) {
                            size = action.size();
                            if (size > 0) {
                                for (i25 = 0; i25 < size; i25++) {
                                    try {
                                        if (action.get(i25) == null && action.get(i25).getUiControl().equalsIgnoreCase("button") && action.get(i25).getActionName().equalsIgnoreCase(p497q7.SFMiYa.ORDER_SUMMARY_TYPE_INVOICE)) {
                                            Collections.swap(action, i25, size - 1);
                                        }
                                    } catch (IndexOutOfBoundsException e15) {
                                        if (p497q7.Lx1jI.jAM6dcNA) {
                                            e15.getMessage();
                                        }
                                    }
                                }
                            }
                            size2 = arrayList3.size();
                            i22 = 0;
                            while (i22 < size) {
                                String label = action.get(i22).getLabel();
                                if (aJROrderSummaryActivityBase.gkH7cc5() || TextUtils.isEmpty(label) || !label.equalsIgnoreCase(str6)) {
                                    if (aJROrderSummaryActivityBase.gkH7cc5()) {
                                        i23 = size2;
                                        if (action.get(i22).getLabel().equals("Download Tickets")) {
                                            i24 = 0;
                                            while (i24 < arrayList3.size()) {
                                                String str7 = str6;
                                                if (((String) arrayList3.get(i24)).equals("Download Ticket")) {
                                                    arrayList3.remove(i24);
                                                }
                                                i24++;
                                                str6 = str7;
                                            }
                                        }
                                    } else {
                                        i23 = size2;
                                    }
                                    str4 = str6;
                                    arrayList3.add(action.get(i22).getLabel());
                                } else {
                                    arrayList3.add("Download Ticket");
                                    i23 = size2;
                                    str4 = str6;
                                }
                                cJROrderSummaryActionList.setAction(action.get(i22), i23 + i22);
                                i22++;
                                size2 = i23;
                                str6 = str4;
                            }
                        }
                    } else if (action.get(i14).getUiControl().equalsIgnoreCase("radio")) {
                        lzHtV2.oyaOvpOs.setVisibility(0);
                        RadioButton[] radioButtonArr2 = new RadioButton[size6];
                        lzHtV2.eTQUrp.setVisibility(0);
                        lzHtV2.eTQUrp.setEnabled(false);
                        int i35 = 0;
                        while (i35 < size6) {
                            CJROrderSummaryAction cJROrderSummaryAction2 = action.get(i35);
                            radioButtonArr2[i35] = new RadioButton(aJROrderSummaryActivityBase);
                            if (cJROrderSummaryAction2.getMessage() != null) {
                                radioButtonArr2[i35].setText(Html.fromHtml(cJROrderSummaryAction2.getMessage()));
                            }
                            if (!TextUtils.isEmpty(cJROrderSummaryAction2.getLabel())) {
                                radioButtonArr2[i35].append(Html.fromHtml("<br/><font color='#999999' size='2'>" + cJROrderSummaryAction2.getLabel() + aJROrderSummaryActivityBase.xUx1Ru));
                            }
                            radioButtonArr2[i35].setTextSize(14.0f);
                            p497q7.Lx1jI.ziEMq(aJROrderSummaryActivityBase, radioButtonArr2[i35], 0);
                            lzHtV2.wtGiK9b.addView(radioButtonArr2[i35]);
                            i35++;
                            size6 = size6;
                        }
                        lzHtV2.wtGiK9b.setOnCheckedChangeListener(aJROrderSummaryActivityBase.new LksRT6(lzHtV2));
                        lzHtV2.eTQUrp.setOnClickListener(aJROrderSummaryActivityBase.new RkdvoZ(action, radioButtonArr2));
                    } else {
                        i14 = 0;
                        if (action.get(i14) != null) {
                            size = action.size();
                            if (size > 0) {
                                while (i25 < size) {
                                    if (action.get(i25) == null) {
                                    }
                                }
                            }
                            size2 = arrayList3.size();
                            i22 = 0;
                            while (i22 < size) {
                                String label2 = action.get(i22).getLabel();
                                if (aJROrderSummaryActivityBase.gkH7cc5()) {
                                    if (aJROrderSummaryActivityBase.gkH7cc5()) {
                                        i23 = size2;
                                        if (action.get(i22).getLabel().equals("Download Tickets")) {
                                            i24 = 0;
                                            while (i24 < arrayList3.size()) {
                                                String str8 = str6;
                                                if (((String) arrayList3.get(i24)).equals("Download Ticket")) {
                                                    arrayList3.remove(i24);
                                                }
                                                i24++;
                                                str6 = str8;
                                            }
                                        }
                                    } else {
                                        i23 = size2;
                                    }
                                    str4 = str6;
                                    arrayList3.add(action.get(i22).getLabel());
                                } else {
                                    if (aJROrderSummaryActivityBase.gkH7cc5()) {
                                        i23 = size2;
                                        if (action.get(i22).getLabel().equals("Download Tickets")) {
                                            i24 = 0;
                                            while (i24 < arrayList3.size()) {
                                                String str9 = str6;
                                                if (((String) arrayList3.get(i24)).equals("Download Ticket")) {
                                                    arrayList3.remove(i24);
                                                }
                                                i24++;
                                                str6 = str9;
                                            }
                                        }
                                    } else {
                                        i23 = size2;
                                    }
                                    str4 = str6;
                                    arrayList3.add(action.get(i22).getLabel());
                                }
                                cJROrderSummaryActionList.setAction(action.get(i22), i23 + i22);
                                i22++;
                                size2 = i23;
                                str6 = str4;
                            }
                        }
                    }
                }
            } else {
                if (cJROrderedCart3.getIsRepeat() || cJROrderedCart3.getIsRetry()) {
                    i16 = 8;
                    lzHtV2.yxejkub.setVisibility(0);
                    lzHtV2.n84TFkA9.setVisibility(0);
                } else {
                    i16 = 8;
                    lzHtV2.yxejkub.setVisibility(8);
                    lzHtV2.n84TFkA9.setVisibility(8);
                }
                lzHtV2.oyaOvpOs.setVisibility(i16);
            }
            if (TextUtils.isEmpty(cJROrderedCart3.getName()) || productDetail.getProductType() == null || TextUtils.isEmpty(productDetail.getProductType())) {
                r10 = r22;
            } else {
                ?? r13 = r22;
                boolean zEqualsIgnoreCase = productDetail.getProductType().equalsIgnoreCase(r13);
                r10 = r13;
                if (zEqualsIgnoreCase) {
                    lzHtV2.kOOHmYh.setText(cJROrderedCart3.getName().trim());
                    r11 = r13;
                }
                CJROrderSummaryProductDetail productDetail2 = cJROrderedCart3.getProductDetail();
                if (productDetail != null || productDetail.getProductType() == null || TextUtils.isEmpty(productDetail.getProductType()) || !productDetail.getProductType().equalsIgnoreCase(p497q7.SFMiYa.MARKETPLACE)) {
                    if (productDetail != null || productDetail.getProductType() == null || TextUtils.isEmpty(productDetail.getProductType()) || !productDetail.getProductType().equalsIgnoreCase(r11)) {
                        textView3 = null;
                        textView = null;
                        textView2 = null;
                        statusText = "";
                    } else {
                        lzHtV2.d3penA.setVisibility(8);
                        double d10 = Double.parseDouble(String.valueOf(cJROrderedCart3.getTotalPrice()));
                        double d11 = Double.parseDouble(cJROrderedCart3.getConvFee());
                        if (d11 > 0.0d) {
                            lzHtV2.dUI84.setCompoundDrawablesWithIntrinsicBounds(0, 0, 2131233730, 0);
                            d10 += d11;
                            lzHtV2.dUI84.setOnClickListener(aJROrderSummaryActivityBase.new PGzD6265(cJROrderedCart3));
                        } else {
                            lzHtV2.dUI84.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                        }
                        lzHtV2.dUI84.setText(Html.fromHtml(aJROrderSummaryActivityBase.getResources().getString(R.string.f3885rs) + " " + p497q7.Lx1jI.gA0EO(String.valueOf(d10))));
                        if (TextUtils.isEmpty(cJROrderedCart3.getStatusText())) {
                            i17 = 8;
                            lzHtV2.egsKh.setVisibility(8);
                        } else {
                            net.one97.paytm.recharge.ordersummary.widget.Gyx10a.MY3jR mY3jR = net.one97.paytm.recharge.ordersummary.widget.Gyx10a.pz7TsV;
                            if (mY3jR.aXYSYCVY(aJROrderSummaryActivityBase.t6vEnjR) && mY3jR.eszJ2B0a(aJROrderSummaryActivityBase.t6vEnjR)) {
                                lzHtV2.egsKh.setText(aJROrderSummaryActivityBase.getResources().getString(R.string.imps_os__cancelled_desp));
                            } else {
                                lzHtV2.egsKh.setText(cJROrderedCart3.getStatusText());
                            }
                            aJROrderSummaryActivityBase.fqMRXWn(cJROrderedCart3.getStatusText(), lzHtV2.egsKh, cJROrderedCart3);
                            i17 = 8;
                        }
                        TextView textView5 = lzHtV2.cn2fu;
                        TextView textView6 = lzHtV2.wZvYQ;
                        textView = lzHtV2.hOK23P5;
                        textView6.setVisibility(i17);
                        lzHtV2.dhljW.setVisibility(0);
                        lzHtV2.oFBLnx7.setVisibility(i17);
                        if (aJROrderSummaryActivityBase.vuQglJb) {
                            lzHtV2.myMyVU.setVisibility(0);
                        } else {
                            lzHtV2.myMyVU.setVisibility(i17);
                        }
                        Map<String, String> rechargeConfiguration = cJROrderedCart3.getRechargeConfiguration();
                        if (rechargeConfiguration != null) {
                            for (String str10 : rechargeConfiguration.keySet()) {
                                TextView textView7 = textView5;
                                if (str10.equalsIgnoreCase("recharge_number") && !TextUtils.isEmpty(rechargeConfiguration.get("recharge_number"))) {
                                    aJROrderSummaryActivityBase.eKMa02P = cJROrderedCart3;
                                    aJROrderSummaryActivityBase.kizXFy = String.valueOf(rechargeConfiguration.get("recharge_number"));
                                }
                                if (str10.equalsIgnoreCase("price") && !TextUtils.isEmpty(rechargeConfiguration.get("price"))) {
                                    rechargeConfiguration.get("price");
                                }
                                textView5 = textView7;
                            }
                        }
                        cJROrderedCart3.setFavouriteLabelId(null);
                        lzHtV2.rxiMtKDl.setVisibility(8);
                        textView2 = textView6;
                        statusText = "";
                        textView3 = textView5;
                    }
                } else if (cJROrderedCart3.getQuantity() > 0) {
                    aJROrderSummaryActivityBase.fXuqcNo(lzHtV2, cJROrderedCart3);
                    aJROrderSummaryActivityBase.bzTbT(lzHtV2, cJROrderedCart3);
                    aJROrderSummaryActivityBase.qD9SsQx(lzHtV2, cJROrderedCart3);
                    lzHtV2.d3penA.setVisibility(0);
                    if (cJROrderedCart3.getAggregateItemPrice() != null) {
                        lzHtV2.ceTXybVl.setText(Html.fromHtml(aJROrderSummaryActivityBase.getResources().getString(R.string.f3885rs) + " " + p497q7.Lx1jI.gA0EO(String.valueOf(cJROrderedCart3.getAggregateItemPrice()))));
                    }
                    lzHtV2.osx7Pl0E.setText(Html.fromHtml("" + cJROrderedCart3.getQuantity()));
                    if (cJROrderedCart3.getAttributes() == null || TextUtils.isEmpty(cJROrderedCart3.getAttributes().getSize())) {
                        lzHtV2.rJCQt16.setVisibility(8);
                    } else {
                        lzHtV2.rJCQt16.setVisibility(0);
                        lzHtV2.uYRSwDm.setText(cJROrderedCart3.getAttributes().getSize());
                    }
                    aJROrderSummaryActivityBase.k3ZBqHt3(cJROrderedCart3, lzHtV2);
                    lzHtV2.yiLiUsMh.setOnClickListener(aJROrderSummaryActivityBase.new IMpOqqn(cJROrderedCart3));
                    if (TextUtils.isEmpty(cJROrderedCart3.getStatusText())) {
                        lzHtV2.gOqrBax.setVisibility(8);
                    } else {
                        ArrayList<CJROrderSummaryStatusFlow> statusFlow3 = cJROrderedCart3.getStatusFlow();
                        if (TextUtils.isEmpty(cJROrderedCart3.getStatusText()) || statusFlow3 == null || oOerG9Fl(cJROrderedCart)) {
                            lzHtV2.oFBLnx7.setVisibility(8);
                        } else {
                            String strOfGNXQ6U = ofGNXQ6U(cJROrderedCart);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            spannableStringBuilder.append((CharSequence) strOfGNXQ6U);
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(1.0f), spannableStringBuilder.length() - strOfGNXQ6U.length(), spannableStringBuilder.length(), 0);
                            lzHtV2.gOqrBax.setText(spannableStringBuilder);
                        }
                    }
                    TextView textView8 = lzHtV2.uTIfLNK0;
                    TextView textView9 = lzHtV2.rrOpSI;
                    TextView textView10 = lzHtV2.qCP0O;
                    statusText = (!cJROrderedCart3.hasReplacement() || TextUtils.isEmpty(cJROrderedCart3.getStatusText())) ? "" : cJROrderedCart3.getStatusText();
                    lzHtV2.dhljW.setVisibility(8);
                    if (oOerG9Fl(cJROrderedCart)) {
                        i21 = 0;
                    } else {
                        i21 = 0;
                        lzHtV2.oFBLnx7.setVisibility(0);
                    }
                    if (aJROrderSummaryActivityBase.vuQglJb) {
                        lzHtV2.sgXstV.setVisibility(i21);
                        lzHtV2.m7KrVcu.setVisibility(i21);
                    } else {
                        lzHtV2.sgXstV.setVisibility(8);
                        lzHtV2.m7KrVcu.setVisibility(8);
                    }
                    if (cJROrderedCart3.hasReplacement() && cJROrderedCart3.getChildOrderId() > 0) {
                        if (arrayList3.size() > 0) {
                            arrayList3.set(0, p497q7.SFMiYa.REPLACEMENT_BUTTON_TEXT);
                        } else {
                            arrayList3.add(p497q7.SFMiYa.REPLACEMENT_BUTTON_TEXT);
                        }
                        CJROrderSummaryAction cJROrderSummaryAction3 = new CJROrderSummaryAction();
                        cJROrderSummaryAction3.setActionName(p497q7.SFMiYa.REPLACEMENT_ORDER_BUTTON);
                        cJROrderSummaryAction3.setLabel(p497q7.SFMiYa.REPLACEMENT_ORDER_BUTTON);
                        if (cJROrderSummaryActionList.getAction() == null || cJROrderSummaryActionList.getAction().size() <= 0) {
                            cJROrderSummaryActionList.setAction(cJROrderSummaryAction3, 0);
                        } else {
                            cJROrderSummaryActionList.getAction().set(0, cJROrderSummaryAction3);
                        }
                    }
                    textView2 = textView8;
                    textView = textView9;
                    textView3 = textView10;
                } else {
                    textView3 = null;
                    textView = null;
                    textView2 = null;
                    statusText = "";
                }
                subscription = cJROrderedCart3.getSubscription();
                if (subscription != null || !subscription.getIsAvailable()) {
                    str = statusText;
                    i18 = 0;
                    str2 = "Payment";
                    str3 = p497q7.SFMiYa.MARKETPLACE;
                } else if (productDetail.getVertical() != null) {
                    if (productDetail.getVertical().equalsIgnoreCase(aJROrderSummaryActivityBase.getResources().getString(R.string.fs_name_recharge))) {
                        lzHtV2.ixFdeR.setVisibility(0);
                        lzHtV2.wzitIAJ8.setVisibility(8);
                        lzHtV2.xtDvlagA.setText(getResources().getString(R.string.auto_recharge_label_recharge));
                        lzHtV2.kuaYnerb.setText(getResources().getString(R.string.auto_recharge_content_recharge));
                        lzHtV2.k3b39g5.setText(getResources().getString(R.string.auto_recharge_duration_label_recharge));
                        z10 = true;
                    } else {
                        if (productDetail.getVertical().equalsIgnoreCase(getResources().getString(R.string.fs_name_wallet))) {
                            lzHtV2.ixFdeR.setVisibility(0);
                            lzHtV2.wzitIAJ8.setVisibility(8);
                            lzHtV2.xtDvlagA.setText(getResources().getString(R.string.auto_recharge_label_wallet));
                            lzHtV2.kuaYnerb.setText(getResources().getString(R.string.auto_recharge_content_wallet));
                            lzHtV2.k3b39g5.setText(getResources().getString(R.string.auto_recharge_duration_label_wallet));
                        }
                        z10 = false;
                    }
                    RelativeLayout relativeLayout = lzHtV2.ixFdeR;
                    String str11 = statusText;
                    ImageView imageView = lzHtV2.wzitIAJ8;
                    Button button = lzHtV2.e0iijGfH;
                    Button button2 = lzHtV2.fDw2PHn;
                    TextView textView11 = lzHtV2.fJF5ikJ;
                    str2 = "Payment";
                    str3 = p497q7.SFMiYa.MARKETPLACE;
                    str = str11;
                    i18 = 0;
                    aJROrderSummaryActivityBase = this;
                    aJROrderSummaryActivityBase.rQM0RBQ1(cJROrderedCart, relativeLayout, imageView, button, button2, textView11, z10);
                    cJROrderedCart3 = cJROrderedCart;
                } else {
                    str = statusText;
                    i18 = 0;
                    str2 = "Payment";
                    str3 = p497q7.SFMiYa.MARKETPLACE;
                    lzHtV2.ixFdeR.setVisibility(8);
                    lzHtV2.wzitIAJ8.setVisibility(8);
                }
                if (textView3 != null) {
                    try {
                        if (cJROrderedCart3.getStatus() != null || TextUtils.isEmpty(cJROrderedCart3.getStatus())) {
                            textView3.setVisibility(8);
                        } else {
                            textView3.setVisibility(i18);
                            aJROrderSummaryActivityBase.bSWlk2Z(textView3, cJROrderedCart3, str);
                        }
                        aJROrderSummaryActivityBase.fJY40(textView3.getText().toString(), lzHtV2.dUI84.getText().toString(), lzHtV2.kOOHmYh);
                        if (textView2 != null) {
                            aJROrderSummaryActivityBase.p5haE(lzHtV2, cJROrderedCart3, textView2);
                        }
                        if (productDetail != null) {
                            productType = productDetail.getProductType();
                        } else {
                            productType = "";
                        }
                        if (productType != null && (textView4 = textView) != null && textView2 != null) {
                            aJROrderSummaryActivityBase.ydGOtm8(textView2, textView4, productType, cJROrderedCart3);
                        }
                    } catch (Exception e16) {
                        if (p497q7.Lx1jI.jAM6dcNA) {
                            e16.getMessage();
                        }
                    }
                } else {
                    aJROrderSummaryActivityBase.fJY40(textView3.getText().toString(), lzHtV2.dUI84.getText().toString(), lzHtV2.kOOHmYh);
                    if (textView2 != null) {
                        aJROrderSummaryActivityBase.p5haE(lzHtV2, cJROrderedCart3, textView2);
                    }
                    if (productDetail != null) {
                        productType = productDetail.getProductType();
                    } else {
                        productType = "";
                    }
                    if (productType != null) {
                        aJROrderSummaryActivityBase.ydGOtm8(textView2, textView4, productType, cJROrderedCart3);
                    }
                }
                if (productDetail != null) {
                    if (productDetail.getProductType() != null || TextUtils.isEmpty(productDetail.getProductType()) || !productDetail.getProductType().equalsIgnoreCase(str3) || aJROrderSummaryActivityBase.fuOP47Cb.equalsIgnoreCase(str2)) {
                        lzHtV2 = lzHtV2;
                        i19 = 8;
                        cJROrderedCart2 = cJROrderedCart3;
                        lzHtV2.rD35B.setVisibility(8);
                        lzHtV2.pwNLHN6.setVisibility(8);
                    } else {
                        ArrayList<CJROrderSummaryStatusFlow> statusFlow4 = cJROrderedCart3.getStatusFlow();
                        if (statusFlow4 == null || statusFlow4.size() <= 0) {
                            lzHtV2 = lzHtV2;
                            cJROrderedCart2 = cJROrderedCart3;
                            i19 = 8;
                            lzHtV2.rD35B.setVisibility(8);
                            lzHtV2.pwNLHN6.setVisibility(8);
                        } else {
                            int i36 = 1;
                            while (true) {
                                if (i36 >= statusFlow4.size()) {
                                    i20 = -1;
                                    break;
                                }
                                if (statusFlow4.get(i36).getDisabled() != null && statusFlow4.get(i36).getDisabled().booleanValue()) {
                                    i20 = i36 - 1;
                                    break;
                                }
                                i36++;
                            }
                            int i37 = i20;
                            TextView textView12 = lzHtV2.h50zL1N;
                            TextView textView13 = lzHtV2.xAepMXB;
                            if (statusFlow4.size() > 3) {
                                lzHtV2.rD35B.setVisibility(i18);
                                lzHtV2.pwNLHN6.setVisibility(8);
                                TextView textView14 = lzHtV2.gOqrBax;
                                TextView textView15 = lzHtV2.tV9jQB5;
                                if (statusFlow4.size() > 0) {
                                    CJROrderSummaryStatusFlow cJROrderSummaryStatusFlow5 = statusFlow4.get(i18);
                                    ArrayList<CJROrderSummaryStatusFlowHistory> history = cJROrderSummaryStatusFlow5.getHistory();
                                    TextView textView16 = lzHtV2.ax4dV;
                                    if (TextUtils.isEmpty(cJROrderSummaryStatusFlow5.getdate()) || !cJROrderSummaryStatusFlow5.getDisabled().booleanValue()) {
                                        cJROrderSummaryStatusFlow4 = cJROrderSummaryStatusFlow5;
                                    } else {
                                        cJROrderSummaryStatusFlow4 = cJROrderSummaryStatusFlow5;
                                        aJROrderSummaryActivityBase.t8XH8(lzHtV2.cNOKsX, cJROrderSummaryStatusFlow4.getdate());
                                    }
                                    if (!TextUtils.isEmpty(cJROrderSummaryStatusFlow4.getLabel())) {
                                        aJROrderSummaryActivityBase.qkdRjZYW(lzHtV2.ax4dV, cJROrderSummaryStatusFlow4.getLabel(), "");
                                    }
                                    if (cJROrderSummaryStatusFlow4.getDisabled() != null) {
                                        ImageView imageView2 = lzHtV2.iQPti;
                                        if (i37 == 0) {
                                            arrayList2 = history;
                                            aJROrderSummaryActivityBase.pRUK4fGj(imageView2, cJROrderSummaryStatusFlow4.getColor(), cJROrderSummaryStatusFlow4.getDisabled(), Boolean.TRUE);
                                            textView14 = textView14;
                                            aJROrderSummaryActivityBase.gqSXcI(arrayList2, textView14, textView12, textView13, textView16, textView15, cJROrderedCart3);
                                        } else {
                                            arrayList2 = history;
                                            aJROrderSummaryActivityBase.pRUK4fGj(imageView2, cJROrderSummaryStatusFlow4.getColor(), cJROrderSummaryStatusFlow4.getDisabled(), Boolean.FALSE);
                                        }
                                    } else {
                                        arrayList2 = history;
                                    }
                                    if (cJROrderSummaryStatusFlow4.getDisabled() != null && !cJROrderSummaryStatusFlow4.getDisabled().booleanValue()) {
                                        lzHtV2.iQPti.setOnClickListener(aJROrderSummaryActivityBase.new AliKj1I(arrayList2, textView14, textView12, textView13, textView16, textView15, cJROrderedCart, lzHtV2));
                                    }
                                }
                                if (statusFlow4.size() > 1) {
                                    CJROrderSummaryStatusFlow cJROrderSummaryStatusFlow6 = statusFlow4.get(1);
                                    ArrayList<CJROrderSummaryStatusFlowHistory> history2 = cJROrderSummaryStatusFlow6.getHistory();
                                    TextView textView17 = lzHtV2.asrpyB;
                                    if (!TextUtils.isEmpty(cJROrderSummaryStatusFlow6.getdate()) && cJROrderSummaryStatusFlow6.getDisabled().booleanValue()) {
                                        aJROrderSummaryActivityBase.t8XH8(lzHtV2.u4hrVG5i, cJROrderSummaryStatusFlow6.getdate());
                                    }
                                    if (!TextUtils.isEmpty(cJROrderSummaryStatusFlow6.getLabel())) {
                                        TextView textView18 = lzHtV2.asrpyB;
                                        if (TextUtils.isEmpty(cJROrderSummaryStatusFlow6.getColor()) || !cJROrderSummaryStatusFlow6.getColor().equalsIgnoreCase(p497q7.SFMiYa.ORDER_SUMMARY_STATUS_COLOR_RED)) {
                                            aJROrderSummaryActivityBase.qkdRjZYW(textView18, cJROrderSummaryStatusFlow6.getLabel(), "");
                                        } else {
                                            aJROrderSummaryActivityBase.qkdRjZYW(textView18, cJROrderSummaryStatusFlow6.getLabel(), p497q7.SFMiYa.ORDER_SUMMARY_STATUS_COLOR_RED);
                                        }
                                    }
                                    if (cJROrderSummaryStatusFlow6.getDisabled() != null) {
                                        ImageView imageView3 = lzHtV2.rCZ0V;
                                        if (i37 == 1) {
                                            cJROrderSummaryStatusFlow3 = cJROrderSummaryStatusFlow6;
                                            aJROrderSummaryActivityBase.pRUK4fGj(imageView3, cJROrderSummaryStatusFlow6.getColor(), cJROrderSummaryStatusFlow3.getDisabled(), Boolean.TRUE);
                                            aJROrderSummaryActivityBase.gqSXcI(history2, textView14, textView12, textView13, textView17, textView15, cJROrderedCart);
                                        } else {
                                            cJROrderSummaryStatusFlow3 = cJROrderSummaryStatusFlow6;
                                            aJROrderSummaryActivityBase.pRUK4fGj(imageView3, cJROrderSummaryStatusFlow3.getColor(), cJROrderSummaryStatusFlow3.getDisabled(), Boolean.FALSE);
                                        }
                                    } else {
                                        cJROrderSummaryStatusFlow3 = cJROrderSummaryStatusFlow6;
                                    }
                                    if (cJROrderSummaryStatusFlow3.getDisabled() != null && !cJROrderSummaryStatusFlow3.getDisabled().booleanValue()) {
                                        lzHtV2.rCZ0V.setOnClickListener(aJROrderSummaryActivityBase.new ItX6BnZf(history2, textView14, textView12, textView13, textView17, textView15, cJROrderedCart, lzHtV2));
                                    }
                                }
                                if (statusFlow4.size() > 2) {
                                    CJROrderSummaryStatusFlow cJROrderSummaryStatusFlow7 = statusFlow4.get(2);
                                    ArrayList<CJROrderSummaryStatusFlowHistory> history3 = cJROrderSummaryStatusFlow7.getHistory();
                                    TextView textView19 = lzHtV2.k1RnCK1W;
                                    if (!TextUtils.isEmpty(cJROrderSummaryStatusFlow7.getdate()) && cJROrderSummaryStatusFlow7.getDisabled().booleanValue()) {
                                        aJROrderSummaryActivityBase.t8XH8(lzHtV2.aB0u11, cJROrderSummaryStatusFlow7.getdate());
                                    }
                                    if (!TextUtils.isEmpty(cJROrderSummaryStatusFlow7.getLabel())) {
                                        aJROrderSummaryActivityBase.qkdRjZYW(lzHtV2.k1RnCK1W, cJROrderSummaryStatusFlow7.getLabel(), "");
                                    }
                                    if (cJROrderSummaryStatusFlow7.getDisabled() != null) {
                                        ImageView imageView4 = lzHtV2.pGHyP;
                                        if (statusFlow4.size() == 3 && !cJROrderSummaryStatusFlow7.getDisabled().booleanValue()) {
                                            aJROrderSummaryActivityBase.pRUK4fGj(imageView4, cJROrderSummaryStatusFlow7.getColor(), cJROrderSummaryStatusFlow7.getDisabled(), Boolean.TRUE);
                                            aJROrderSummaryActivityBase.gqSXcI(history3, textView14, textView12, textView13, textView19, textView15, cJROrderedCart);
                                        } else if (i37 == 2) {
                                            aJROrderSummaryActivityBase.pRUK4fGj(imageView4, cJROrderSummaryStatusFlow7.getColor(), cJROrderSummaryStatusFlow7.getDisabled(), Boolean.TRUE);
                                            aJROrderSummaryActivityBase.gqSXcI(history3, textView14, textView12, textView13, textView19, textView15, cJROrderedCart);
                                        } else {
                                            aJROrderSummaryActivityBase.pRUK4fGj(imageView4, cJROrderSummaryStatusFlow7.getColor(), cJROrderSummaryStatusFlow7.getDisabled(), Boolean.FALSE);
                                        }
                                    }
                                    if (cJROrderSummaryStatusFlow7.getDisabled() != null && !cJROrderSummaryStatusFlow7.getDisabled().booleanValue()) {
                                        lzHtV2.pGHyP.setOnClickListener(aJROrderSummaryActivityBase.new GMtmhHQ(history3, textView14, textView12, textView13, textView19, textView15, cJROrderedCart, lzHtV2));
                                    }
                                }
                                if (statusFlow4.size() > 3) {
                                    CJROrderSummaryStatusFlow cJROrderSummaryStatusFlow8 = statusFlow4.get(3);
                                    ArrayList<CJROrderSummaryStatusFlowHistory> history4 = cJROrderSummaryStatusFlow8.getHistory();
                                    TextView textView20 = lzHtV2.pIeOLUO0;
                                    if (!TextUtils.isEmpty(cJROrderSummaryStatusFlow8.getdate()) && cJROrderSummaryStatusFlow8.getDisabled().booleanValue()) {
                                        aJROrderSummaryActivityBase.t8XH8(lzHtV2.sgCXktTD, cJROrderSummaryStatusFlow8.getdate());
                                    }
                                    if (!TextUtils.isEmpty(cJROrderSummaryStatusFlow8.getLabel())) {
                                        aJROrderSummaryActivityBase.qkdRjZYW(lzHtV2.pIeOLUO0, cJROrderSummaryStatusFlow8.getLabel(), "");
                                    }
                                    if (cJROrderSummaryStatusFlow8.getDisabled() != null) {
                                        ImageView imageView5 = lzHtV2.zgyCN88q;
                                        if (statusFlow4.size() != 4 || cJROrderSummaryStatusFlow8.getDisabled().booleanValue()) {
                                            aJROrderSummaryActivityBase.pRUK4fGj(imageView5, cJROrderSummaryStatusFlow8.getColor(), cJROrderSummaryStatusFlow8.getDisabled(), Boolean.FALSE);
                                        } else {
                                            aJROrderSummaryActivityBase.pRUK4fGj(imageView5, cJROrderSummaryStatusFlow8.getColor(), cJROrderSummaryStatusFlow8.getDisabled(), Boolean.TRUE);
                                            aJROrderSummaryActivityBase.gqSXcI(history4, textView14, textView12, textView13, textView20, textView15, cJROrderedCart);
                                        }
                                    }
                                    if (cJROrderSummaryStatusFlow8.getDisabled() != null && !cJROrderSummaryStatusFlow8.getDisabled().booleanValue()) {
                                        lzHtV2.zgyCN88q.setOnClickListener(aJROrderSummaryActivityBase.new ZKBAd(history4, textView14, textView12, textView13, textView20, textView15, cJROrderedCart, lzHtV2));
                                    }
                                }
                            } else {
                                lzHtV2.rD35B.setVisibility(8);
                                lzHtV2.pwNLHN6.setVisibility(0);
                                TextView textView21 = lzHtV2.gOqrBax;
                                TextView textView22 = lzHtV2.tV9jQB5;
                                if (statusFlow4.size() > 0) {
                                    CJROrderSummaryStatusFlow cJROrderSummaryStatusFlow9 = statusFlow4.get(0);
                                    ArrayList<CJROrderSummaryStatusFlowHistory> history5 = cJROrderSummaryStatusFlow9.getHistory();
                                    TextView textView23 = lzHtV2.oG3PNj;
                                    if (!TextUtils.isEmpty(cJROrderSummaryStatusFlow9.getdate()) && cJROrderSummaryStatusFlow9.getDisabled().booleanValue()) {
                                        aJROrderSummaryActivityBase.t8XH8(lzHtV2.r5PETn, cJROrderSummaryStatusFlow9.getdate());
                                    }
                                    if (!TextUtils.isEmpty(cJROrderSummaryStatusFlow9.getLabel())) {
                                        aJROrderSummaryActivityBase.qkdRjZYW(lzHtV2.oG3PNj, cJROrderSummaryStatusFlow9.getLabel(), "");
                                    }
                                    if (cJROrderSummaryStatusFlow9.getDisabled() != null) {
                                        ImageView imageView6 = lzHtV2.pv6OM;
                                        if (i37 == 0) {
                                            cJROrderSummaryStatusFlow2 = cJROrderSummaryStatusFlow9;
                                            arrayList = history5;
                                            aJROrderSummaryActivityBase.pRUK4fGj(imageView6, cJROrderSummaryStatusFlow2.getColor(), cJROrderSummaryStatusFlow2.getDisabled(), Boolean.TRUE);
                                            aJROrderSummaryActivityBase.gqSXcI(arrayList, textView21, textView12, textView13, textView23, textView22, cJROrderedCart);
                                        } else {
                                            cJROrderSummaryStatusFlow2 = cJROrderSummaryStatusFlow9;
                                            arrayList = history5;
                                            aJROrderSummaryActivityBase.pRUK4fGj(imageView6, cJROrderSummaryStatusFlow2.getColor(), cJROrderSummaryStatusFlow2.getDisabled(), Boolean.FALSE);
                                        }
                                    } else {
                                        cJROrderSummaryStatusFlow2 = cJROrderSummaryStatusFlow9;
                                        arrayList = history5;
                                    }
                                    if (cJROrderSummaryStatusFlow2.getDisabled() != null && !cJROrderSummaryStatusFlow2.getDisabled().booleanValue()) {
                                        lzHtV2.pv6OM.setOnClickListener(aJROrderSummaryActivityBase.new EY5bX(arrayList, textView21, textView12, textView13, textView23, textView22, cJROrderedCart, lzHtV2));
                                    }
                                }
                                if (statusFlow4.size() > 1) {
                                    CJROrderSummaryStatusFlow cJROrderSummaryStatusFlow10 = statusFlow4.get(1);
                                    ArrayList<CJROrderSummaryStatusFlowHistory> history6 = cJROrderSummaryStatusFlow10.getHistory();
                                    TextView textView24 = lzHtV2.gGesuy64;
                                    if (!TextUtils.isEmpty(cJROrderSummaryStatusFlow10.getdate()) && cJROrderSummaryStatusFlow10.getDisabled().booleanValue()) {
                                        aJROrderSummaryActivityBase.t8XH8(lzHtV2.pfHToxF, cJROrderSummaryStatusFlow10.getdate());
                                    }
                                    if (!TextUtils.isEmpty(cJROrderSummaryStatusFlow10.getLabel())) {
                                        TextView textView25 = lzHtV2.gGesuy64;
                                        if (TextUtils.isEmpty(cJROrderSummaryStatusFlow10.getColor()) || !cJROrderSummaryStatusFlow10.getColor().equalsIgnoreCase(p497q7.SFMiYa.ORDER_SUMMARY_STATUS_COLOR_RED)) {
                                            aJROrderSummaryActivityBase.qkdRjZYW(textView25, cJROrderSummaryStatusFlow10.getLabel(), "");
                                        } else {
                                            aJROrderSummaryActivityBase.qkdRjZYW(textView25, cJROrderSummaryStatusFlow10.getLabel(), p497q7.SFMiYa.ORDER_SUMMARY_STATUS_COLOR_RED);
                                        }
                                    }
                                    if (cJROrderSummaryStatusFlow10.getDisabled() != null) {
                                        ImageView imageView7 = lzHtV2.nZaGFW;
                                        if (i37 == 1) {
                                            cJROrderSummaryStatusFlow = cJROrderSummaryStatusFlow10;
                                            aJROrderSummaryActivityBase.pRUK4fGj(imageView7, cJROrderSummaryStatusFlow10.getColor(), cJROrderSummaryStatusFlow.getDisabled(), Boolean.TRUE);
                                            aJROrderSummaryActivityBase.gqSXcI(history6, textView21, textView12, textView13, textView24, textView22, cJROrderedCart);
                                        } else {
                                            cJROrderSummaryStatusFlow = cJROrderSummaryStatusFlow10;
                                            aJROrderSummaryActivityBase.pRUK4fGj(imageView7, cJROrderSummaryStatusFlow.getColor(), cJROrderSummaryStatusFlow.getDisabled(), Boolean.FALSE);
                                        }
                                    } else {
                                        cJROrderSummaryStatusFlow = cJROrderSummaryStatusFlow10;
                                    }
                                    if (cJROrderSummaryStatusFlow.getDisabled() != null && !cJROrderSummaryStatusFlow.getDisabled().booleanValue()) {
                                        lzHtV2.nZaGFW.setOnClickListener(aJROrderSummaryActivityBase.new Qq2TyU2J(history6, textView21, textView12, textView13, textView24, textView22, cJROrderedCart, lzHtV2));
                                    }
                                }
                                if (statusFlow4.size() > 2) {
                                    CJROrderSummaryStatusFlow cJROrderSummaryStatusFlow11 = statusFlow4.get(2);
                                    ArrayList<CJROrderSummaryStatusFlowHistory> history7 = cJROrderSummaryStatusFlow11.getHistory();
                                    TextView textView26 = lzHtV2.jwHWK;
                                    if (!TextUtils.isEmpty(cJROrderSummaryStatusFlow11.getdate()) && cJROrderSummaryStatusFlow11.getDisabled().booleanValue()) {
                                        aJROrderSummaryActivityBase.t8XH8(lzHtV2.o2Yc6s8, cJROrderSummaryStatusFlow11.getdate());
                                    }
                                    if (!TextUtils.isEmpty(cJROrderSummaryStatusFlow11.getLabel())) {
                                        aJROrderSummaryActivityBase.qkdRjZYW(lzHtV2.jwHWK, cJROrderSummaryStatusFlow11.getLabel(), "");
                                    }
                                    if (cJROrderSummaryStatusFlow11.getDisabled() != null) {
                                        ImageView imageView8 = lzHtV2.rE2D9ww;
                                        if (statusFlow4.size() == 3 && !cJROrderSummaryStatusFlow11.getDisabled().booleanValue()) {
                                            aJROrderSummaryActivityBase.pRUK4fGj(imageView8, cJROrderSummaryStatusFlow11.getColor(), cJROrderSummaryStatusFlow11.getDisabled(), Boolean.TRUE);
                                            aJROrderSummaryActivityBase.gqSXcI(history7, textView21, textView12, textView13, textView26, textView22, cJROrderedCart);
                                        } else if (i37 == 2) {
                                            aJROrderSummaryActivityBase.pRUK4fGj(imageView8, cJROrderSummaryStatusFlow11.getColor(), cJROrderSummaryStatusFlow11.getDisabled(), Boolean.TRUE);
                                            aJROrderSummaryActivityBase.gqSXcI(history7, textView21, textView12, textView13, textView26, textView22, cJROrderedCart);
                                        } else {
                                            aJROrderSummaryActivityBase.pRUK4fGj(imageView8, cJROrderSummaryStatusFlow11.getColor(), cJROrderSummaryStatusFlow11.getDisabled(), Boolean.FALSE);
                                        }
                                    }
                                    if (cJROrderSummaryStatusFlow11.getDisabled() != null && !cJROrderSummaryStatusFlow11.getDisabled().booleanValue()) {
                                        ImageView imageView9 = lzHtV2.rE2D9ww;
                                        AfGFIA afGFIA = aJROrderSummaryActivityBase.new AfGFIA(history7, textView21, textView12, textView13, textView26, textView22, cJROrderedCart, lzHtV2);
                                        cJROrderedCart2 = cJROrderedCart;
                                        imageView9.setOnClickListener(afGFIA);
                                    }
                                }
                                i19 = 8;
                            }
                            cJROrderedCart2 = cJROrderedCart;
                            i19 = 8;
                        }
                    }
                    if (aJROrderSummaryActivityBase.zmu1x) {
                        lzHtV2.gbFHS2.setVisibility(i19);
                    }
                } else {
                    lzHtV2 = lzHtV2;
                    cJROrderedCart2 = cJROrderedCart3;
                }
                CJROrderSummaryProductDetail cJROrderSummaryProductDetail = productDetail;
                lzHtV2.oqgjooY.setOnClickListener(aJROrderSummaryActivityBase.new RNKsLmd(cJROrderSummaryProductDetail, productDetail2));
                lzHtV2.bzHsCEa.setOnClickListener(aJROrderSummaryActivityBase.new I1KGSb0S(productDetail2, cJROrderSummaryProductDetail));
                lzHtV2.c1pvtY.setVisibility(0);
                if (arrayList3.size() > 0) {
                    lzHtV2.yxejkub.setVisibility(0);
                    lzHtV2.n84TFkA9.setVisibility(0);
                    try {
                        new net.one97.paytm.widget.VI3TfJlk(aJROrderSummaryActivityBase, this, arrayList3, lzHtV2.yxejkub, i11, i10, cJROrderSummaryActionList, p497q7.SFMiYa.ORDER_SUMMARY_TYPE_INVOICE);
                    } catch (IndexOutOfBoundsException e17) {
                        if (p497q7.Lx1jI.jAM6dcNA) {
                            e17.getMessage();
                        }
                    } catch (Exception e18) {
                        if (p497q7.Lx1jI.jAM6dcNA) {
                            e18.getMessage();
                        }
                    }
                } else if (!cJROrderedCart2.getIsRepeat() && !cJROrderedCart2.getIsRetry()) {
                    lzHtV2.yxejkub.setVisibility(8);
                    lzHtV2.n84TFkA9.setVisibility(8);
                }
            }
            lzHtV2.bzHsCEa.setText(cJROrderedCart3.getName());
            r11 = r10;
            CJROrderSummaryProductDetail productDetail3 = cJROrderedCart3.getProductDetail();
            if (productDetail != null) {
                if (productDetail != null) {
                    textView3 = null;
                    textView = null;
                    textView2 = null;
                    statusText = "";
                } else {
                    textView3 = null;
                    textView = null;
                    textView2 = null;
                    statusText = "";
                }
            } else if (productDetail != null) {
                textView3 = null;
                textView = null;
                textView2 = null;
                statusText = "";
            } else {
                textView3 = null;
                textView = null;
                textView2 = null;
                statusText = "";
            }
            subscription = cJROrderedCart3.getSubscription();
            if (subscription != null) {
                str = statusText;
                i18 = 0;
                str2 = "Payment";
                str3 = p497q7.SFMiYa.MARKETPLACE;
            } else {
                str = statusText;
                i18 = 0;
                str2 = "Payment";
                str3 = p497q7.SFMiYa.MARKETPLACE;
            }
            if (textView3 != null) {
                if (cJROrderedCart3.getStatus() != null) {
                    textView3.setVisibility(8);
                } else {
                    textView3.setVisibility(8);
                }
                aJROrderSummaryActivityBase.fJY40(textView3.getText().toString(), lzHtV2.dUI84.getText().toString(), lzHtV2.kOOHmYh);
                if (textView2 != null) {
                    aJROrderSummaryActivityBase.p5haE(lzHtV2, cJROrderedCart3, textView2);
                }
                if (productDetail != null) {
                    productType = productDetail.getProductType();
                } else {
                    productType = "";
                }
                if (productType != null) {
                    aJROrderSummaryActivityBase.ydGOtm8(textView2, textView4, productType, cJROrderedCart3);
                }
            } else {
                aJROrderSummaryActivityBase.fJY40(textView3.getText().toString(), lzHtV2.dUI84.getText().toString(), lzHtV2.kOOHmYh);
                if (textView2 != null) {
                    aJROrderSummaryActivityBase.p5haE(lzHtV2, cJROrderedCart3, textView2);
                }
                if (productDetail != null) {
                    productType = productDetail.getProductType();
                } else {
                    productType = "";
                }
                if (productType != null) {
                    aJROrderSummaryActivityBase.ydGOtm8(textView2, textView4, productType, cJROrderedCart3);
                }
            }
            if (productDetail != null) {
                if (productDetail.getProductType() != null) {
                    lzHtV2 = lzHtV2;
                    i19 = 8;
                    cJROrderedCart2 = cJROrderedCart3;
                    lzHtV2.rD35B.setVisibility(8);
                    lzHtV2.pwNLHN6.setVisibility(8);
                } else {
                    lzHtV2 = lzHtV2;
                    i19 = 8;
                    cJROrderedCart2 = cJROrderedCart3;
                    lzHtV2.rD35B.setVisibility(8);
                    lzHtV2.pwNLHN6.setVisibility(8);
                }
                if (aJROrderSummaryActivityBase.zmu1x) {
                    lzHtV2.gbFHS2.setVisibility(i19);
                }
            } else {
                lzHtV2 = lzHtV2;
                cJROrderedCart2 = cJROrderedCart3;
            }
            CJROrderSummaryProductDetail cJROrderSummaryProductDetail2 = productDetail;
            lzHtV2.oqgjooY.setOnClickListener(aJROrderSummaryActivityBase.new RNKsLmd(cJROrderSummaryProductDetail2, productDetail3));
            lzHtV2.bzHsCEa.setOnClickListener(aJROrderSummaryActivityBase.new I1KGSb0S(productDetail3, cJROrderSummaryProductDetail2));
            lzHtV2.c1pvtY.setVisibility(0);
            if (arrayList3.size() > 0) {
                lzHtV2.yxejkub.setVisibility(0);
                lzHtV2.n84TFkA9.setVisibility(0);
                new net.one97.paytm.widget.VI3TfJlk(aJROrderSummaryActivityBase, this, arrayList3, lzHtV2.yxejkub, i11, i10, cJROrderSummaryActionList, p497q7.SFMiYa.ORDER_SUMMARY_TYPE_INVOICE);
            } else if (!cJROrderedCart2.getIsRepeat()) {
                lzHtV2.yxejkub.setVisibility(8);
                lzHtV2.n84TFkA9.setVisibility(8);
            }
        } else {
            cJROrderedCart2 = cJROrderedCart3;
        }
        viewInflate.setTag(cJROrderedCart2);
        return viewInflate;
    }

    public void downloadInvoice() {
        if (p497q7.VX4rr.dUI84() && !p497q7.VX4rr.osx7Pl0E(this)) {
            p497q7.VX4rr.zPJpxWz(this);
        } else if (this.bHQIPFRl != null) {
            ybuvckV();
        }
    }

    public final void dsbDt() {
        net.one97.paytm.gtm.LNd998w.xAepMXB(Ac.RFQ3AA8.GTM_EVENT_BUS_PAYMENT_SUCCESS, "/summary", this);
        String strEHqOrL0f = eHqOrL0f();
        if (TextUtils.isEmpty(strEHqOrL0f) || !strEHqOrL0f.equalsIgnoreCase("SUCCESS")) {
            return;
        }
        net.one97.paytm.gtm.LNd998w.xAepMXB(Ac.RFQ3AA8.GTM_EVENT_BUS_BOOKING_SUCCESS, "/summary", this);
    }

    public final void duWev1h(Object obj, CJROrderSummaryMetadataResponse cJROrderSummaryMetadataResponse, LzHtV lzHtV, CJROrderedCart cJROrderedCart) {
        if (cJROrderSummaryMetadataResponse != null && lzHtV != null) {
            ixjriGg(lzHtV, obj, cJROrderSummaryMetadataResponse);
            if (this.t6vEnjR != null) {
                lzHtV.aJzbOa5L.setVisibility(0);
                lzHtV.rOicYIrx.setText(getResources().getString(R.string.rs_symbol) + " " + this.t6vEnjR.getGrandTotal());
            } else {
                lzHtV.aJzbOa5L.setVisibility(8);
            }
            try {
                if (cJROrderSummaryMetadataResponse.getTotalTicketPrice() != 0.0d && cJROrderSummaryMetadataResponse.getTicketCount() != 0) {
                    int ticketCount = cJROrderSummaryMetadataResponse.getTicketCount();
                    if (ticketCount > 0) {
                        lzHtV.n40GqHTQ.setVisibility(0);
                        lzHtV.xaBTL6e.setText(ticketCount + "X" + getResources().getString(R.string.tickets));
                        lzHtV.vtWRdB6.setText(getResources().getString(R.string.rs_symbol) + " " + cJROrderSummaryMetadataResponse.getTotalTicketPrice());
                    } else {
                        lzHtV.n40GqHTQ.setVisibility(8);
                    }
                }
            } catch (Exception e10) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                }
            }
            if (this.t6vEnjR.getId() == null || TextUtils.isEmpty(this.t6vEnjR.getId())) {
                lzHtV.rGuJugJ.setVisibility(8);
            } else {
                lzHtV.rGuJugJ.setVisibility(0);
                lzHtV.rGuJugJ.setText(getResources().getString(R.string.app_name) + " " + getResources().getString(R.string.bookin_id) + " : " + this.t6vEnjR.getId());
            }
        }
        if (TextUtils.isEmpty(cJROrderedCart.getPromoText()) || TextUtils.isEmpty(cJROrderedCart.getPromoText().trim()) || cJROrderedCart.getPromoCode() == null || TextUtils.isEmpty(cJROrderedCart.getPromoCode())) {
            lzHtV.j7Fl83.setVisibility(8);
            return;
        }
        lzHtV.ouycaSm.setText(cJROrderedCart.getPromoCode());
        lzHtV.zqwV0.setText(cJROrderedCart.getPromoText());
        lzHtV.j7Fl83.setVisibility(0);
    }

    public final void e5gPaDTm(LzHtV lzHtV, CJROrderedCart cJROrderedCart) {
        if (cJROrderedCart != null) {
            ArrayList<CJROrderSummaryAction> action = cJROrderedCart.getAction();
            CJROrderSummaryActionList cJROrderSummaryActionList = new CJROrderSummaryActionList();
            if (action == null || action.size() <= 0) {
                return;
            }
            for (int i10 = 0; i10 < action.size(); i10++) {
                if (action.get(i10) != null && action.get(i10).getUiControl() != null && action.get(i10).getUiControl().equalsIgnoreCase("button") && action.get(i10).getActionName() != null && action.get(i10).getActionName().equalsIgnoreCase(p497q7.SFMiYa.ORDER_SUMMARY_TYPE_INVOICE)) {
                    cJROrderSummaryActionList.setAction(action);
                    lzHtV.o8XBpFs.setVisibility(0);
                    lzHtV.o8XBpFs.setOnClickListener(new QLaNltKD(cJROrderSummaryActionList, i10));
                }
            }
        }
    }

    public final String eHqOrL0f() {
        if (this.t6vEnjR == null) {
            return null;
        }
        try {
            if (!TextUtils.isEmpty(this.fuOP47Cb) && this.fuOP47Cb.equalsIgnoreCase("Payment")) {
                m6vg7Z2j(this.t6vEnjR);
                ArrayList<CJROrderedCart> orderedCartList = this.t6vEnjR.getOrderedCartList();
                if (orderedCartList != null && orderedCartList.size() >= 1) {
                    CJROrderedCart cJROrderedCart = orderedCartList.get(0);
                    if (pZi0n(this.t6vEnjR) && eg2JS(cJROrderedCart)) {
                        return "SUCCESS";
                    }
                    if (!mbWjAV(this.t6vEnjR) && !mQ7QZuNA(cJROrderedCart)) {
                        if (!iONTfh(this.t6vEnjR) && !s8FtmDOZ(cJROrderedCart)) {
                            return cJROrderedCart.getStatus();
                        }
                        return "PENDING";
                    }
                    return "FAILED";
                }
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
        return null;
    }

    public final void eQJA4mG(FjjWA4N fjjWA4N, CJROffersDetails cJROffersDetails) {
        CJRHorizontalListView cJRHorizontalListView = (CJRHorizontalListView) findViewById(R.id.carousel_horizontal_list);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.bus_hotel_banner_lyt);
        findViewById(R.id.sep_carousel).setVisibility(8);
        findViewById(R.id.carousal_list).setVisibility(8);
        linearLayout.setVisibility(0);
        cJRHorizontalListView.setVisibility(0);
        cJRHorizontalListView.setAdapter((ListAdapter) new Nb.AAnYcst(this, cJROffersDetails));
        cJRHorizontalListView.setOnItemClickListener(new GU39Hcg(cJROffersDetails));
    }

    public boolean eg2JS(CJROrderedCart cJROrderedCart) {
        if ("SUCCESS".equalsIgnoreCase(cJROrderedCart.getStatus())) {
            return true;
        }
        String itemStatus = cJROrderedCart.getItemStatus();
        itemStatus.getClass();
        return itemStatus.equals("7");
    }

    public final boolean emls58(CJROrderedCart cJROrderedCart) {
        CJROrderSummaryProductDetail productDetail;
        return (cJROrderedCart == null || cJROrderedCart.getProductDetail() == null || (productDetail = cJROrderedCart.getProductDetail()) == null || TextUtils.isEmpty(productDetail.getProductType()) || !productDetail.getProductType().equalsIgnoreCase("Recharge")) ? false : true;
    }

    public final void f1iP4(TextView textView, TextView textView2, CJROrderSummaryTransaction cJROrderSummaryTransaction) {
        textView.setText(cJROrderSummaryTransaction.getTitle());
        if (TextUtils.isEmpty(cJROrderSummaryTransaction.getType()) || !cJROrderSummaryTransaction.getType().equalsIgnoreCase("amount")) {
            textView2.setText(cJROrderSummaryTransaction.getValue());
            return;
        }
        textView2.setText(getResources().getString(R.string.f3885rs) + " " + p497q7.Lx1jI.gA0EO(cJROrderSummaryTransaction.getValue()));
    }

    public final void f5ULtAb() {
        this.dtqdTx = true;
        showProgressDialog(this, "Please wait...");
        String id2 = this.t6vEnjR.getId();
        if (!odvXYK9(this.t6vEnjR.getOrderedCartList().get(0).getProductDetail().getVerticalId()) && !uwfLmJn(String.valueOf(p497q7.SFMiYa.CST_RECENT_ORDERS))) {
            uwVTjyq(id2);
            return;
        }
        String strZDWsfFRp = p497q7.Lx1jI.zDWsfFRp(this, GTMLoader.pGHyP().aNB31q() + "?node=0");
        if (!TextUtils.isEmpty(id2)) {
            strZDWsfFRp = strZDWsfFRp + "&orderId=" + id2;
        }
        if (this.t6vEnjR.getOrderedCartList().get(0).getId() != 0) {
            strZDWsfFRp = strZDWsfFRp + gVZkz.JvesilhFCSqtyBA + this.t6vEnjR.getOrderedCartList().get(0).getId();
        }
        HashMap map = new HashMap();
        map.put("Authorization", "Bearer " + p497q7.LNd998w.d3penA(this));
        p601tl.LNd998w.aXYSYCVY(this, strZDWsfFRp, new VaiTyLF(id2), map, null, CJRCommonNetworkCall.MethodType.GET, null, new CJRCSTRaiseIssueList(), CJRCommonNetworkCall.VerticalId.CST, CJRCommonNetworkCall.UserFacing.SILENT).performNetworkRequest();
    }

    public final void f9mKYivh() {
        if (TextUtils.isEmpty(this.fuOP47Cb) || !this.fuOP47Cb.equalsIgnoreCase("Payment")) {
            return;
        }
        if (!this.wF4dOnYr) {
            this.yTL1Gt = new Handler();
            this.wF4dOnYr = true;
            this.vuQglJb = true;
            this.catQJwg = new Timer();
            this.catQJwg.schedule(this.j22Ow9vN, fmcFfo9() ? 20000L : 10000L);
            return;
        }
        if (!this.mMP995) {
            this.mMP995 = true;
            this.vuQglJb = true;
            this.catQJwg = new Timer();
            this.catQJwg.schedule(this.e6J7pX, fmcFfo9() ? 30000L : SprintConfig.DEFAULT_CACHE_TIMEOUT);
            return;
        }
        if (this.v5dmPkk) {
            this.vuQglJb = false;
            return;
        }
        this.v5dmPkk = true;
        this.vuQglJb = true;
        this.catQJwg = new Timer();
        this.catQJwg.schedule(this.iSYsk6K, fmcFfo9() ? 45000L : 10000L);
    }

    public final /* synthetic */ void fEcEORqe(View view) {
        pgvA2PRh();
    }

    public final void fHcjTPEy() {
        this.yfybksym.startAnimation(AnimationUtils.loadAnimation(this, R.anim.fade_out));
        this.yfybksym.setVisibility(8);
    }

    public void fJY40(String str, String str2, TextView textView) {
        if (str.isEmpty() || str2.isEmpty()) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        if (str2.length() > str.length()) {
            layoutParams.addRule(0, R.id.price);
            textView.setLayoutParams(layoutParams);
        }
    }

    public final void fXhhr6w(CJROrderSummary cJROrderSummary) {
        findViewById(R.id.wifi_dashboard_layout).setVisibility(8);
        findViewById(R.id.btn_go_to_wifi_dashboard).setVisibility(8);
        if (cJROrderSummary == null || cJROrderSummary.getOrderedCartList() == null || cJROrderSummary.getOrderedCartList().size() <= 0 || cJROrderSummary.getOrderedCartList().get(0) == null || cJROrderSummary.getOrderedCartList().get(0).getRechargeConfiguration() == null) {
            return;
        }
        Map<String, String> rechargeConfiguration = cJROrderSummary.getOrderedCartList().get(0).getRechargeConfiguration();
        if (TextUtils.isEmpty(rechargeConfiguration.get(this.ujRx4Hw0)) || cJROrderSummary.getOrderedCartList().get(0).getProductDetail().getVerticalId() != p497q7.SFMiYa.WIFI_VERTICAL_ID.intValue()) {
            return;
        }
        rechargeConfiguration.get(this.ujRx4Hw0);
        this.o5jRF = true;
        RoboButton roboButton = (RoboButton) findViewById(R.id.btn_go_to_wifi_dashboard);
        findViewById(R.id.wifi_dashboard_layout).setVisibility(0);
        roboButton.setVisibility(0);
        if (TextUtils.isEmpty(this.fuOP47Cb) || !(this.fuOP47Cb.equalsIgnoreCase("Payment") || this.fuOP47Cb.equalsIgnoreCase(p497q7.SFMiYa.PAYTM_AUTOMATIC))) {
            roboButton.setText(R.string.wifi_home);
        } else {
            roboButton.setText(R.string.wifi_dashboard);
        }
        if (findViewById(R.id.promo_lyt) != null) {
            findViewById(R.id.promo_lyt).setVisibility(8);
        }
        findViewById(R.id.replacement_parent_layout).setVisibility(8);
        findViewById(R.id.lyt_address_confirmation).setVisibility(8);
        findViewById(R.id.lyt_container_active_tickets).setVisibility(8);
        findViewById(R.id.sep_2).setVisibility(8);
        findViewById(R.id.nps_capture_lyt).setVisibility(8);
        findViewById(R.id.lyt_extra_discount).setVisibility(8);
        findViewById(R.id.lyt_sub_payment_amount).setVisibility(8);
        if (findViewById(R.id.price) != null) {
            findViewById(R.id.price).setVisibility(8);
        }
    }

    public final void fXuqcNo(LzHtV lzHtV, CJROrderedCart cJROrderedCart) {
        if (cJROrderedCart == null || cJROrderedCart.getmEstimatedDelivery() == null || TextUtils.isEmpty(cJROrderedCart.getmEstimatedDelivery())) {
            lzHtV.eS7gMnr.setVisibility(8);
        } else {
            lzHtV.eS7gMnr.setText(String.format(getResources().getString(R.string.cart_est_delivery), cJROrderedCart.getmEstimatedDelivery()));
            lzHtV.eS7gMnr.setVisibility(0);
        }
    }

    public final void fgYey(LzHtV lzHtV, CJROrderedCart cJROrderedCart, String str) {
        if (cJROrderedCart.getMetaDataResponse() != null) {
            Object metaDataResponse = cJROrderedCart.getMetaDataResponse();
            Gson gson = new Gson();
            CJROrderSummaryMetadataResponse cJROrderSummaryMetadataResponse = (CJROrderSummaryMetadataResponse) gson.fromJson(gson.toJson(metaDataResponse), CJROrderSummaryMetadataResponse.class);
            if (cJROrderSummaryMetadataResponse != null) {
                if (str != null && !str.equalsIgnoreCase("FAILED")) {
                    duWev1h(metaDataResponse, cJROrderSummaryMetadataResponse, lzHtV, cJROrderedCart);
                }
                nQsEPV5B(lzHtV, cJROrderSummaryMetadataResponse);
                zq6V6ss(lzHtV, cJROrderSummaryMetadataResponse, cJROrderedCart);
            }
        }
        if (cJROrderedCart.getStatus() != null) {
            lzHtV.bbHLTg0.setVisibility(0);
            lzHtV.bbHLTg0.setText(p497q7.Lx1jI.dPwO8aR(cJROrderedCart.getStatus()));
            if (cJROrderedCart.getStatus().equalsIgnoreCase("FAILED")) {
                lzHtV.dQccS3.setBackground(getResources().getDrawable(R.drawable.movie_order_failed));
            } else {
                lzHtV.dQccS3.setBackground(getResources().getDrawable(R.drawable.movie_order_pending));
            }
        }
        if (TextUtils.isEmpty(cJROrderedCart.getPromoText()) || TextUtils.isEmpty(cJROrderedCart.getPromoText().trim()) || cJROrderedCart.getPromoCode() == null || TextUtils.isEmpty(cJROrderedCart.getPromoCode())) {
            lzHtV.j7Fl83.setVisibility(8);
            return;
        }
        lzHtV.ouycaSm.setText(cJROrderedCart.getPromoCode());
        lzHtV.zqwV0.setText(cJROrderedCart.getPromoText());
        lzHtV.j7Fl83.setVisibility(0);
    }

    public final boolean fmcFfo9() {
        ArrayList<CJROrderedCart> orderedCartList;
        CJROrderSummaryProductDetail productDetail;
        CJROrderSummary cJROrderSummary = this.t6vEnjR;
        return (cJROrderSummary == null || (orderedCartList = cJROrderSummary.getOrderedCartList()) == null || orderedCartList.size() < 1 || (productDetail = orderedCartList.get(0).getProductDetail()) == null || TextUtils.isEmpty(productDetail.getProductType()) || TextUtils.isEmpty(productDetail.getVertical()) || !productDetail.getProductType().equalsIgnoreCase(p497q7.SFMiYa.MARKETPLACE) || !productDetail.getVertical().equalsIgnoreCase("Flights")) ? false : true;
    }

    public final void fqMRXWn(String str, TextView textView, CJROrderedCart cJROrderedCart) {
        String string = getResources().getString(R.string.order_summary_contact_us);
        int iIndexOf = str.indexOf(string);
        try {
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            Spannable spannable = (Spannable) textView.getText();
            spannable.setSpan(new ExpandedURLSpanNoUnderline(string, cJROrderedCart), iIndexOf, string.length() + iIndexOf, 33);
            spannable.setSpan(new ForegroundColorSpan(getResources().getColor(R.color.paytm_blue)), iIndexOf, string.length() + iIndexOf, 33);
        } catch (Exception unused) {
        }
    }

    public final void frcMSIWS(CJROrderedCart cJROrderedCart, ArrayList arrayList) {
        int quantity;
        try {
            AlertDialog alertDialogCreate = new AlertDialog.Builder(this).create();
            View viewInflate = getLayoutInflater().inflate(R.layout.tax_breakdown_layout, (ViewGroup) null);
            LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.price_break_up_container);
            TextView textView = (TextView) viewInflate.findViewById(R.id.container_header);
            if (cJROrderedCart != null) {
                textView.setText(getResources().getString(R.string.price_breakup));
            } else {
                textView.setText(getResources().getString(R.string.tax_breakup));
            }
            if (cJROrderedCart != null) {
                quantity = cJROrderedCart.getQuantity();
                linearLayout.addView(gN3IwJ(String.valueOf(cJROrderedCart.getAggregateItemPrice()), getResources().getString(R.string.item_price)));
                if (!uGqEAGg(cJROrderedCart)) {
                    String shippingCharge = cJROrderedCart.getShippingCharge();
                    if (shippingCharge != null && !TextUtils.isEmpty(shippingCharge) && !shippingCharge.equalsIgnoreCase(p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL)) {
                        linearLayout.addView(gN3IwJ(shippingCharge, getResources().getString(R.string.shipping_charge)));
                    }
                    String convFee = cJROrderedCart.getConvFee();
                    if (convFee != null && !TextUtils.isEmpty(convFee) && !convFee.equalsIgnoreCase(p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL)) {
                        linearLayout.addView(gN3IwJ(String.valueOf(Double.parseDouble(cJROrderedCart.getConvFee()) * ((double) quantity)), getResources().getString(R.string.convenience_fee)));
                    }
                } else if (cJROrderedCart.getShippingCharge() != null && !TextUtils.isEmpty(cJROrderedCart.getShippingCharge()) && !cJROrderedCart.getShippingCharge().equalsIgnoreCase(p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL)) {
                    linearLayout.addView(gN3IwJ(cJROrderedCart.getShippingCharge(), getResources().getString(R.string.convenience_fee)));
                } else if (cJROrderedCart.getConvFee() != null && !cJROrderedCart.getConvFee().equalsIgnoreCase(p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL) && !cJROrderedCart.getConvFee().equalsIgnoreCase("0")) {
                    linearLayout.addView(gN3IwJ(String.valueOf(Double.parseDouble(cJROrderedCart.getConvFee()) * ((double) quantity)), getResources().getString(R.string.convenience_fee)));
                }
                if (cJROrderedCart.getDiscountAmount() > 0.0d) {
                    linearLayout.addView(gN3IwJ(String.valueOf(cJROrderedCart.getDiscountAmount()), getResources().getString(R.string.discount)));
                }
            } else {
                quantity = 1;
            }
            if (arrayList != null && arrayList.size() > 0) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    CJROtherTaxes cJROtherTaxes = (CJROtherTaxes) it2.next();
                    String value = cJROtherTaxes.getValue();
                    String label = cJROtherTaxes.getLabel();
                    if (label != null && !TextUtils.isEmpty(label) && !label.equalsIgnoreCase(p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL) && value != null && !TextUtils.isEmpty(value) && !value.equalsIgnoreCase(p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL)) {
                        linearLayout.addView(gN3IwJ(String.valueOf(Double.parseDouble(value) * ((double) quantity)), label));
                    }
                }
            }
            alertDialogCreate.setView(viewInflate);
            alertDialogCreate.setCancelable(true);
            alertDialogCreate.setCanceledOnTouchOutside(true);
            alertDialogCreate.show();
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void fwqBfA(ArrayList arrayList, String str) {
        try {
            LinearLayout linearLayout = (LinearLayout) findViewById(R.id.ordered_item_list);
            if (linearLayout == null || linearLayout.getChildCount() <= 0) {
                return;
            }
            int i10 = 0;
            while (i10 < linearLayout.getChildCount()) {
                int i11 = i10 + 1;
                glytO0(linearLayout.getChildAt(i10), arrayList, str, i11 == linearLayout.getChildCount());
                i10 = i11;
            }
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public final void g4wJm(LzHtV lzHtV, CJROrderedCart cJROrderedCart, CJROrderSummaryRatingModel cJROrderSummaryRatingModel, String str) {
        try {
            if (cJROrderSummaryRatingModel == null) {
                lzHtV.tLvuDX9.setVisibility(8);
                return;
            }
            lzHtV.iqeJCB.setVisibility(8);
            lzHtV.pCNha.setVisibility(0);
            lzHtV.pCNha.setOnClickListener(new FsJiNjAN(cJROrderSummaryRatingModel, cJROrderedCart));
            if (cJROrderedCart == null || cJROrderedCart.getProductDetail() == null || cJROrderedCart.getProductDetail().getMerchantName() == null) {
                lzHtV.qTUhfZ.setVisibility(8);
            } else {
                if (str != null && str.equalsIgnoreCase(p497q7.SFMiYa.ORDER_SUMMARY_IS_FROM_API)) {
                    this.mOqPmzTu.aXYSYCVY("item_id= " + cJROrderedCart.getId() + "_merchant_id= " + cJROrderedCart.getMerchantId());
                    cJROrderedCart.setIsSellerRatingUpdatedFromCache(false);
                    cJROrderedCart.setSellerRatingFromCache(null);
                }
                lzHtV.qTUhfZ.setVisibility(0);
                lzHtV.qTUhfZ.setText(getString(R.string.order_summary_you_rated_txt, cJROrderedCart.getProductDetail().getMerchantName()));
            }
            lzHtV.tLvuDX9.setVisibility(0);
            float fRqdlQdup = rqdlQdup(cJROrderSummaryRatingModel.getProductDescRating(), cJROrderSummaryRatingModel.getProductPackagingRating(), cJROrderSummaryRatingModel.getProductDeliveryRating());
            if (str != null && str.equalsIgnoreCase(p497q7.SFMiYa.ORDER_SUMMARY_IS_FROM_CACHE)) {
                cJROrderedCart.setIsSellerRatingUpdatedFromCache(true);
                cJROrderedCart.setSellerRatingFromCache(String.valueOf(fRqdlQdup));
            }
            lzHtV.tLvuDX9.setRating(fRqdlQdup);
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public void gKMtu() {
        if (getIntent().hasExtra("extra_home_data")) {
            CJRItem cJRItem = (CJRItem) getIntent().getExtras().getSerializable("extra_home_data");
            this.nZssKt = cJRItem;
            waq9tYt(cJRItem);
            String url = this.nZssKt.getURL();
            this.pJRO5 = url;
            this.fuOP47Cb = p497q7.SFMiYa.ORDER_SUMMARY_DEEP_LINKING;
            if (TextUtils.isEmpty(url)) {
                return;
            }
            rDW7xvU(this.pJRO5);
            return;
        }
        if (getIntent() == null || getIntent().getData() == null || TextUtils.isEmpty(getIntent().getData().getQueryParameter("url"))) {
            uIJsixdt(this.cYUiV);
            return;
        }
        String queryParameter = getIntent().getData().getQueryParameter("url");
        this.pJRO5 = queryParameter;
        this.fuOP47Cb = p497q7.SFMiYa.ORDER_SUMMARY_DEEP_LINKING;
        rDW7xvU(queryParameter);
    }

    public final View gN3IwJ(String str, String str2) {
        RelativeLayout relativeLayout = (RelativeLayout) getLayoutInflater().inflate(R.layout.cart_price_break_up_field, (ViewGroup) null);
        ((TextView) relativeLayout.findViewById(R.id.break_up_field_label)).setText(str2);
        TextView textView = (TextView) relativeLayout.findViewById(R.id.break_up_field);
        if (!str2.equalsIgnoreCase(getResources().getString(R.string.discount))) {
            textView.setText(getResources().getString(R.string.f3885rs) + " " + p497q7.Lx1jI.gA0EO(str));
            return relativeLayout;
        }
        textView.setText("- " + getResources().getString(R.string.f3885rs) + " " + p497q7.Lx1jI.gA0EO(str));
        return relativeLayout;
    }

    public final View gQPRgpV(CJROrderSummaryRatingModel cJROrderSummaryRatingModel, CJROrderedCart cJROrderedCart, CJRSellerRatings cJRSellerRatings) {
        ViewGroup viewGroup = null;
        try {
            ScrollView scrollView = new ScrollView(this);
            scrollView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
            LinearLayout linearLayout = new LinearLayout(this);
            linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            linearLayout.setOrientation(1);
            LinearLayout linearLayout2 = new LinearLayout(this);
            linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            linearLayout2.setOrientation(1);
            View view = (RelativeLayout) getLayoutInflater().inflate(R.layout.seller_rating_name_layout, (ViewGroup) null);
            TextView textView = (TextView) view.findViewById(R.id.rating_merchant_name);
            if (cJROrderedCart != null) {
                CJROrderSummaryProductDetail productDetail = cJROrderedCart.getProductDetail();
                if (productDetail != null && !TextUtils.isEmpty(productDetail.getMerchantName())) {
                    textView.setText(productDetail.getMerchantName());
                }
            } else {
                textView.setVisibility(8);
            }
            ((TextView) view.findViewById(R.id.rating_visit_store)).setVisibility(8);
            linearLayout2.addView(view);
            View view2 = new View(this);
            view2.setBackgroundColor(getResources().getColor(R.color.gray));
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
            layoutParams.width = -1;
            layoutParams.height = 1;
            view2.setLayoutParams(layoutParams);
            linearLayout2.addView(view2);
            if (cJROrderedCart.getMerchantAdress() != null && !cJROrderedCart.getMerchantAdress().isEmpty() && cJROrderedCart.getMerchantAdress() != null) {
                LinearLayout linearLayout3 = (LinearLayout) getLayoutInflater().inflate(R.layout.merchant_address_lyt, (ViewGroup) null);
                String strELbhX59K = cJROrderedCart.getMerchantAdress().containsKey("address") ? net.one97.paytm.utils.I1KGSb0S.eLbhX59K(cJROrderedCart.getMerchantAdress().get("address")) : "";
                if (cJROrderedCart.getMerchantAdress().containsKey("state")) {
                    String str = cJROrderedCart.getMerchantAdress().get("state");
                    if (cJROrderedCart.getMerchantAdress().containsKey("city")) {
                        String str2 = cJROrderedCart.getMerchantAdress().get("city");
                        if (str != null && !str.equalsIgnoreCase(str2) && !TextUtils.isEmpty(str2)) {
                            strELbhX59K = strELbhX59K + "\n" + net.one97.paytm.utils.I1KGSb0S.eLbhX59K(str2);
                        }
                    }
                    if (!TextUtils.isEmpty(str)) {
                        strELbhX59K = strELbhX59K + "\n" + net.one97.paytm.utils.I1KGSb0S.eLbhX59K(str);
                    }
                }
                if (cJROrderedCart.getMerchantAdress().containsKey(this.b2Rm3GCi) && !TextUtils.isEmpty(cJROrderedCart.getMerchantAdress().get(this.b2Rm3GCi))) {
                    strELbhX59K = strELbhX59K + "\n" + cJROrderedCart.getMerchantAdress().get(this.b2Rm3GCi);
                }
                TextView textView2 = new TextView(this);
                textView2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                textView2.setText(strELbhX59K);
                textView2.setTextColor(getResources().getColor(R.color.cart_black));
                textView2.setTextSize(12.0f);
                linearLayout3.addView(textView2);
                linearLayout2.addView(linearLayout3);
            }
            linearLayout.addView(linearLayout2);
            try {
                if (cJROrderSummaryRatingModel != null || cJRSellerRatings != null) {
                    View view3 = new View(this);
                    view3.setBackgroundColor(getResources().getColor(R.color.gray));
                    ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams(-1, -2);
                    layoutParams2.width = -1;
                    layoutParams2.height = 1;
                    view3.setLayoutParams(layoutParams2);
                    linearLayout.addView(view3);
                    View view4 = (LinearLayout) getLayoutInflater().inflate(R.layout.pdp_sellecr_rating_detail_lyt, (ViewGroup) null);
                    int i10 = R.color.orange_promo_msg;
                    int i11 = 5;
                    int i12 = R.id.rating_bar_detail_pdp;
                    int i13 = R.id.pdp_rating_number;
                    int i14 = R.id.pdp_rating_desc;
                    int i15 = R.layout.seller_rating_detail_pdp;
                    if (cJROrderSummaryRatingModel != null) {
                        LinearLayout linearLayout4 = (LinearLayout) view4.findViewById(R.id.seller_rating_lyt);
                        int i16 = 0;
                        while (i16 < 3) {
                            View viewInflate = getLayoutInflater().inflate(R.layout.seller_rating_detail_pdp, viewGroup);
                            TextView textView3 = (TextView) viewInflate.findViewById(i14);
                            TextView textView4 = (TextView) viewInflate.findViewById(i13);
                            RatingBar ratingBar = (RatingBar) viewInflate.findViewById(i12);
                            ratingBar.setNumStars(i11);
                            if (i16 == 0) {
                                textView3.setText(getResources().getString(R.string.product_as_described_txt));
                                textView4.setText(String.valueOf(cJROrderSummaryRatingModel.getProductDescRating()));
                                ratingBar.setRating(cJROrderSummaryRatingModel.getProductDescRating());
                            } else if (i16 == 1) {
                                textView3.setText(getResources().getString(R.string.packaging_handling_txt));
                                textView4.setText(String.valueOf(cJROrderSummaryRatingModel.getProductPackagingRating()));
                                ratingBar.setRating(cJROrderSummaryRatingModel.getProductPackagingRating());
                            } else if (i16 == 2) {
                                textView3.setText(getResources().getString(R.string.timely_delivery_txt));
                                textView4.setText(String.valueOf(cJROrderSummaryRatingModel.getProductDeliveryRating()));
                                ratingBar.setRating(cJROrderSummaryRatingModel.getProductDeliveryRating());
                            }
                            LayerDrawable layerDrawable = (LayerDrawable) ratingBar.getProgressDrawable();
                            Drawable drawable = layerDrawable.getDrawable(2);
                            int color = getResources().getColor(R.color.orange_promo_msg);
                            PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                            drawable.setColorFilter(color, mode);
                            layerDrawable.getDrawable(1).setColorFilter(getResources().getColor(R.color.gray), mode);
                            layerDrawable.getDrawable(0).setColorFilter(getResources().getColor(R.color.gray), mode);
                            viewInflate.invalidate();
                            linearLayout4.addView(viewInflate);
                            i16++;
                            viewGroup = null;
                            i11 = 5;
                            i12 = R.id.rating_bar_detail_pdp;
                            i13 = R.id.pdp_rating_number;
                            i14 = R.id.pdp_rating_desc;
                        }
                    } else if (cJRSellerRatings != null) {
                        LinearLayout linearLayout5 = (LinearLayout) view4.findViewById(R.id.seller_rating_lyt);
                        List<CJRSellerRatingProp> data = cJRSellerRatings.getData();
                        int i17 = 0;
                        while (i17 < data.size()) {
                            CJRSellerRatingProp cJRSellerRatingProp = data.get(i17);
                            try {
                                View viewInflate2 = getLayoutInflater().inflate(i15, (ViewGroup) null);
                                TextView textView5 = (TextView) viewInflate2.findViewById(R.id.pdp_rating_desc);
                                TextView textView6 = (TextView) viewInflate2.findViewById(R.id.pdp_rating_number);
                                RatingBar ratingBar2 = (RatingBar) viewInflate2.findViewById(R.id.rating_bar_detail_pdp);
                                ratingBar2.setNumStars(5);
                                textView5.setText(cJRSellerRatingProp.getmText());
                                textView5.setTextSize(12.0f);
                                textView6.setText(cJRSellerRatingProp.getmRating());
                                textView6.setTextSize(12.0f);
                                ratingBar2.setRating(Float.parseFloat(cJRSellerRatingProp.getmRating()));
                                LayerDrawable layerDrawable2 = (LayerDrawable) ratingBar2.getProgressDrawable();
                                Drawable drawable2 = layerDrawable2.getDrawable(2);
                                int color2 = getResources().getColor(i10);
                                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_ATOP;
                                drawable2.setColorFilter(color2, mode2);
                                layerDrawable2.getDrawable(1).setColorFilter(getResources().getColor(R.color.gray), mode2);
                                layerDrawable2.getDrawable(0).setColorFilter(getResources().getColor(R.color.gray), mode2);
                                viewInflate2.invalidate();
                                linearLayout5.addView(viewInflate2);
                                i17++;
                                i10 = R.color.orange_promo_msg;
                                i15 = R.layout.seller_rating_detail_pdp;
                            } catch (Exception unused) {
                                return null;
                            }
                        }
                    }
                    linearLayout.addView(view4);
                }
                linearLayout.setPadding(0, 0, 0, 30);
                scrollView.addView(linearLayout);
                return scrollView;
            } catch (Exception unused2) {
                return null;
            }
        } catch (Exception unused3) {
            return viewGroup;
        }
    }

    public final boolean gVPJ4(CJROrderSummaryProductDetail cJROrderSummaryProductDetail) {
        String vertical;
        return (cJROrderSummaryProductDetail == null || (vertical = cJROrderSummaryProductDetail.getVertical()) == null || !vertical.equalsIgnoreCase("Trains")) ? false : true;
    }

    public final boolean gkH7cc5() {
        ArrayList<CJROrderedCart> orderedCartList;
        CJROrderSummaryProductDetail productDetail;
        CJROrderSummary cJROrderSummary = this.t6vEnjR;
        return (cJROrderSummary == null || (orderedCartList = cJROrderSummary.getOrderedCartList()) == null || orderedCartList.size() < 1 || (productDetail = orderedCartList.get(0).getProductDetail()) == null || TextUtils.isEmpty(productDetail.getProductType()) || TextUtils.isEmpty(productDetail.getVertical()) || !productDetail.getProductType().equalsIgnoreCase(p497q7.SFMiYa.MARKETPLACE) || !productDetail.getVertical().equalsIgnoreCase(p497q7.SFMiYa.FS_NAME_TICKETS)) ? false : true;
    }

    public final void glytO0(View view, ArrayList arrayList, String str, boolean z10) {
        if (view != null) {
            try {
                if (view.getTag() == null) {
                    return;
                }
            } catch (Exception e10) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                    return;
                }
                return;
            }
        }
        LzHtV lzHtV = new LzHtV();
        lzHtV.pe41HzYS = (LinearLayout) view.findViewById(R.id.sellar_rate_lyt);
        lzHtV.iqeJCB = (LinearLayout) view.findViewById(R.id.pre_sellar_rate_lyt);
        lzHtV.pCNha = (RelativeLayout) view.findViewById(R.id.post_sellar_rate_lyt);
        lzHtV.leZeY = (TextView) view.findViewById(R.id.pre_rate_sellar_txt);
        lzHtV.qTUhfZ = (TextView) view.findViewById(R.id.post_rate_sellar_txt);
        lzHtV.tLvuDX9 = (RatingBar) view.findViewById(R.id.merchant_rating_bar);
        lzHtV.dSqtT = (ImageView) view.findViewById(R.id.sep_below_rate);
        lzHtV.yRR2N = (LinearLayout) view.findViewById(R.id.sellar_rate_padding_lyt);
        CJROrderedCart cJROrderedCart = (CJROrderedCart) view.getTag();
        if (arrayList == null || arrayList.size() <= 0 || cJROrderedCart == null) {
            return;
        }
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            if (cJROrderedCart.getId() == ((CJROrderSummaryRatingModel) arrayList.get(i10)).getItemId() && ((CJROrderSummaryRatingModel) arrayList.get(i10)).getIsRated()) {
                ahcAgsxX(lzHtV, cJROrderedCart, str);
                lzHtV.pe41HzYS.setVisibility(0);
                gz0McJW(z10, lzHtV);
            } else if (cJROrderedCart.getId() == ((CJROrderSummaryRatingModel) arrayList.get(i10)).getItemId() && !((CJROrderSummaryRatingModel) arrayList.get(i10)).getIsRated()) {
                g4wJm(lzHtV, cJROrderedCart, (CJROrderSummaryRatingModel) arrayList.get(i10), str);
                lzHtV.pe41HzYS.setVisibility(0);
                gz0McJW(z10, lzHtV);
            }
        }
    }

    public final void gqSXcI(ArrayList arrayList, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, CJROrderedCart cJROrderedCart) {
        CJROrderedCart cJROrderedCart2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        textView.setVisibility(0);
        textView5.setVisibility(8);
        textView4.setTypeface(null, 1);
        if (arrayList.size() < 2) {
            textView2.setVisibility(8);
            textView3.setVisibility(8);
        }
        if (arrayList.size() <= 0 || arrayList.get(0) == null || TextUtils.isEmpty(((CJROrderSummaryStatusFlowHistory) arrayList.get(0)).getStatusHistoryMessage())) {
            cJROrderedCart2 = cJROrderedCart;
        } else {
            spannableStringBuilder.append((CharSequence) ((CJROrderSummaryStatusFlowHistory) arrayList.get(0)).getStatusHistoryMessage());
            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.92f), spannableStringBuilder.length() - ((CJROrderSummaryStatusFlowHistory) arrayList.get(0)).getStatusHistoryMessage().length(), spannableStringBuilder.length(), 0);
            if (!TextUtils.isEmpty(((CJROrderSummaryStatusFlowHistory) arrayList.get(0)).getStatusHistoryDate())) {
                spannableStringBuilder.append((CharSequence) "\n");
                spannableStringBuilder.append((CharSequence) Html.fromHtml("<font color=#929292>" + pjQhqb(((CJROrderSummaryStatusFlowHistory) arrayList.get(0)).getStatusHistoryDate(), "") + this.xUx1Ru));
                spannableStringBuilder.setSpan(new RelativeSizeSpan(0.72f), spannableStringBuilder.length() - pjQhqb(((CJROrderSummaryStatusFlowHistory) arrayList.get(0)).getStatusHistoryDate(), "").length(), spannableStringBuilder.length(), 0);
            }
            textView.setText(spannableStringBuilder);
            cJROrderedCart2 = cJROrderedCart;
            fqMRXWn(spannableStringBuilder.toString(), textView, cJROrderedCart2);
        }
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            if (i10 > 0) {
                spannableStringBuilder2.append((CharSequence) "\n\n");
            }
            if (arrayList.size() > i10 && arrayList.get(i10) != null && !TextUtils.isEmpty(((CJROrderSummaryStatusFlowHistory) arrayList.get(i10)).getStatusHistoryMessage())) {
                spannableStringBuilder2.append((CharSequence) ((CJROrderSummaryStatusFlowHistory) arrayList.get(i10)).getStatusHistoryMessage());
                spannableStringBuilder2.setSpan(new RelativeSizeSpan(0.92f), spannableStringBuilder2.length() - ((CJROrderSummaryStatusFlowHistory) arrayList.get(i10)).getStatusHistoryMessage().length(), spannableStringBuilder2.length(), 0);
                if (!TextUtils.isEmpty(((CJROrderSummaryStatusFlowHistory) arrayList.get(i10)).getStatusHistoryDate())) {
                    spannableStringBuilder2.append((CharSequence) "\n");
                    spannableStringBuilder2.append((CharSequence) Html.fromHtml("<font color=#929292>" + pjQhqb(((CJROrderSummaryStatusFlowHistory) arrayList.get(i10)).getStatusHistoryDate(), "") + this.xUx1Ru));
                    spannableStringBuilder2.setSpan(new RelativeSizeSpan(0.72f), spannableStringBuilder2.length() - pjQhqb(((CJROrderSummaryStatusFlowHistory) arrayList.get(i10)).getStatusHistoryDate(), "").length(), spannableStringBuilder2.length(), 0);
                }
            }
        }
        if (arrayList.size() > 1) {
            textView3.setVisibility(4);
            textView2.setVisibility(0);
        }
        textView2.setOnClickListener(new Db8eU7XV(textView2, textView3, textView, textView5, spannableStringBuilder2, cJROrderedCart2));
        textView3.setOnClickListener(new TPlO3(textView3, textView2, textView, textView5));
    }

    public final boolean gwhB7FAW() {
        CJRHomePageV2 cJRHomePageV2 = this.kZTVc;
        return (cJRHomePageV2 == null || cJRHomePageV2.getmPage() == null || this.kZTVc.getmPage().size() <= 0) ? false : true;
    }

    public final void gz0McJW(boolean z10, LzHtV lzHtV) {
        int iMyMyVU = (int) (((double) p497q7.LNd998w.myMyVU(this)) * 1.5d);
        if (z10) {
            lzHtV.dSqtT.setVisibility(0);
            lzHtV.yRR2N.setPadding(0, 0, 0, iMyMyVU);
        } else {
            lzHtV.dSqtT.setVisibility(8);
            lzHtV.yRR2N.setPadding(0, 0, 0, 0);
        }
    }

    public void h0P4LE(String str, String str2, boolean z10) {
        showProgressDialog(this, getResources().getString(R.string.please_wait_progress_msg));
        String strReplace = xDJjduz(str).replace(" ", "%20");
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        if (z10) {
            p601tl.LNd998w.aXYSYCVY(this, strReplace, this, map, null, CJRCommonNetworkCall.MethodType.POST, str2, new CJRReplacementResponse(), CJRCommonNetworkCall.VerticalId.HOME, CJRCommonNetworkCall.UserFacing.SILENT).performNetworkRequest();
        } else {
            p601tl.LNd998w.aXYSYCVY(this, strReplace, this, map, null, CJRCommonNetworkCall.MethodType.POST, str2, new CJRActionResponse(), CJRCommonNetworkCall.VerticalId.HOME, CJRCommonNetworkCall.UserFacing.SILENT).performNetworkRequest();
        }
    }

    public final boolean hRM5qm3() {
        try {
            ArrayList<CJROrderedCart> orderedCartList = this.t6vEnjR.getOrderedCartList();
            return orderedCartList != null && orderedCartList.size() >= 1 && Integer.parseInt(orderedCartList.get(0).getItemStatus()) == 7;
        } catch (Exception e10) {
            e10.getMessage();
        }
        return false;
    }

    public void handleContinueShopping(View view) {
        CJROrderedCart cJROrderedCart;
        CJROrderSummaryProductDetail productDetail;
        try {
            CJROrderSummary cJROrderSummary = this.t6vEnjR;
            if (cJROrderSummary != null && cJROrderSummary.getOrderedCartList() != null && this.t6vEnjR.getOrderedCartList().size() > 0 && (cJROrderedCart = this.t6vEnjR.getOrderedCartList().get(0)) != null && cJROrderedCart.getProductDetail() != null && (productDetail = cJROrderedCart.getProductDetail()) != null && productDetail.getVertical() != null && !TextUtils.isEmpty(productDetail.getVertical()) && productDetail.getVertical().equalsIgnoreCase(p497q7.SFMiYa.FS_NAME_HOTELS)) {
                lHFRx(Ac.RFQ3AA8.GTM_EVENT_CLICKED_CONTINUE_ORDER_SUMMARY);
            }
        } catch (IndexOutOfBoundsException e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        } catch (Exception e11) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e11.getMessage();
            }
        }
        yNamUCt(null, false);
        CJROrderSummary cJROrderSummary2 = this.t6vEnjR;
        if (cJROrderSummary2 == null || cJROrderSummary2.getOrderedCartList().size() <= 0) {
            return;
        }
        CJROrderSummaryProductDetail productDetail2 = this.t6vEnjR.getOrderedCartList().get(0).getProductDetail();
        if ((!"Recharge".equalsIgnoreCase(productDetail2.getVertical()) && !net.one97.paytm.utils.PGzD6265.zDWsfFRp(productDetail2.getVertical(), this.sKXAQ1t)) || TextUtils.isEmpty(this.ymaVJO) || TextUtils.isEmpty(this.fhuc3)) {
            return;
        }
        t5MTdd(String.valueOf(productDetail2.getId()), true);
        finish();
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, com.paytm.network.listener.PaytmCommonApiListener
    public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
        super.handleErrorCode(i10, iJRPaytmDataModel, networkCustomError);
        this.s7zrvy2V.setVisibility(8);
        zrwc2M8();
        removeProgressDialog();
        runOnUiThread(new O5Z56VT6(networkCustomError));
    }

    public final void hb3ZhO(CJRActionResponse cJRActionResponse, boolean z10) {
        if (cJRActionResponse.getStatus() == 200 && cJRActionResponse.getMessage() != null && TextUtils.isEmpty(cJRActionResponse.getMessage())) {
            this.oBgel = true;
            uIJsixdt(this.cYUiV);
            removeProgressDialog();
            zrwc2M8();
            return;
        }
        if (cJRActionResponse.getMessage() != null && !TextUtils.isEmpty(cJRActionResponse.getMessage())) {
            removeProgressDialog();
            zrwc2M8();
            if (z10) {
                uIJsixdt(this.cYUiV);
                return;
            } else {
                yHirl(cJRActionResponse.getMessage());
                return;
            }
        }
        if (cJRActionResponse.getActions() == null) {
            if (TextUtils.isEmpty(cJRActionResponse.getError())) {
                zrwc2M8();
                removeProgressDialog();
                return;
            } else {
                removeProgressDialog();
                zrwc2M8();
                yHirl(cJRActionResponse.getError());
                return;
            }
        }
        ArrayList<CJROrderSummaryAction> actions = cJRActionResponse.getActions();
        if (actions.size() > 0) {
            CJROrderSummaryAction cJROrderSummaryAction = actions.get(0);
            if (!cJROrderSummaryAction.getUiControl().equalsIgnoreCase(p497q7.SFMiYa.ORDER_SUMMARY_TYPE_BROWSER) || cJROrderSummaryAction.getUrlParams() == null || TextUtils.isEmpty(cJROrderSummaryAction.getUrlParams().getUrl())) {
                return;
            }
            new OhhnIqrf(cJROrderSummaryAction.getUrlParams().getUrl(), cJRActionResponse.getTitle(), this).execute(new Void[0]);
        }
    }

    public final boolean hjl7J(CJROrderSummaryProductDetail cJROrderSummaryProductDetail) {
        String vertical;
        return (cJROrderSummaryProductDetail == null || (vertical = cJROrderSummaryProductDetail.getVertical()) == null || !vertical.equalsIgnoreCase(p497q7.SFMiYa.FS_NAME_MOVIES)) ? false : true;
    }

    public final void hmKWj3(String str) {
        AlertDialog alertDialogCreate = new AlertDialog.Builder(this).create();
        alertDialogCreate.setTitle("Need Help?");
        alertDialogCreate.setMessage(str);
        alertDialogCreate.setButton("OK", new LNd998w());
        alertDialogCreate.show();
    }

    public final /* synthetic */ void hza9qIC(DialogInterface dialogInterface, int i10) {
        this.i1TWm.dismiss();
    }

    public final Button i73tA(String str, int i10) {
        Button button = new Button(this);
        button.setText(str);
        button.setTag(str);
        button.setTextColor(getResources().getColor(R.color.paytm_blue));
        button.setTextSize(2, 13.0f);
        button.setPadding(8, 0, 8, 0);
        p497q7.Lx1jI.ahGz5t(this, button, 0);
        return button;
    }

    public boolean iONTfh(CJROrderSummary cJROrderSummary) {
        if ("PENDING".equalsIgnoreCase(cJROrderSummary.getPaymentStatus()) || "PROCESSING".equalsIgnoreCase(cJROrderSummary.getPaymentStatus())) {
            return true;
        }
        return (pZi0n(cJROrderSummary) || mbWjAV(cJROrderSummary)) ? false : true;
    }

    public final void ief2ij4(String str) {
        String str2;
        CJROrderSummaryProductDetail cJROrderSummaryProductDetail;
        ArrayList<CJROrderedCart> orderedCartList = this.t6vEnjR.getOrderedCartList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        for (CJROrderedCart cJROrderedCart : orderedCartList) {
            if (cJROrderedCart.getProductDetail() != null) {
                CJROrderSummaryProductDetail productDetail = cJROrderedCart.getProductDetail();
                String strValueOf = String.valueOf(productDetail.getId());
                productDetail.setDiscountedPrice(cJROrderedCart.getDiscountedPrice());
                ArrayList arrayList = (ArrayList) map.get(strValueOf);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    map.put(strValueOf, arrayList);
                }
                arrayList.add(productDetail);
                map2.put(strValueOf, cJROrderedCart.getMerchantId() + "");
            }
        }
        String id2 = this.t6vEnjR.getId();
        ArrayList arrayList2 = new ArrayList();
        String str3 = "";
        String str4 = str3;
        String str5 = str4;
        String name = str5;
        for (String str6 : map.keySet()) {
            ArrayList arrayList3 = (ArrayList) map.get(str6);
            if (arrayList3 != null && arrayList3.size() > 0 && (cJROrderSummaryProductDetail = (CJROrderSummaryProductDetail) arrayList3.get(0)) != null) {
                str4 = arrayList3.size() + "";
                str5 = cJROrderSummaryProductDetail.getId() + "";
                name = cJROrderSummaryProductDetail.getName();
                str3 = cJROrderSummaryProductDetail.getDiscountedPrice() + "";
                arrayList2.clear();
                Iterator<CJRCategoryMap> it2 = cJROrderSummaryProductDetail.getCategoryMap().iterator();
                while (it2.hasNext()) {
                    arrayList2.add(it2.next().getCategoryId());
                }
            }
            String str7 = str4;
            String str8 = str5;
            String str9 = name;
            Iterator it3 = arrayList3.iterator();
            if (it3.hasNext()) {
                str2 = str3;
                net.one97.paytm.utils.CWlPQz9u.eszJ2B0a.rjljd6i(getApplicationContext(), str, this.t6vEnjR.getAggregateItemPrice(), str2, str8, id2, arrayList2, str7, str9, (String) map2.get(str6));
            } else {
                str2 = str3;
            }
            str3 = str2;
            str5 = str8;
            str4 = str7;
            name = str9;
        }
    }

    public final void iexOGLAG(long j10) {
        try {
            String str = GTMLoader.pGHyP().ueK9oLv() + j10;
            String strBsO5Vo = net.one97.paytm.utils.CPitRVD.eszJ2B0a(getApplicationContext()).bsO5Vo("sso_token=", "", false);
            if (strBsO5Vo.equals("")) {
                strBsO5Vo = null;
            }
            if (str == null || strBsO5Vo == null) {
                return;
            }
            String str2 = str + p497q7.Bv3FS.eLbhX59K(this, true);
            new HashMap().put("Content-Type", "application/json");
            p601tl.LNd998w.aXYSYCVY(this, str2, this, null, null, CJRCommonNetworkCall.MethodType.GET, null, new CJRSellerRatingList(), CJRCommonNetworkCall.VerticalId.HOME, CJRCommonNetworkCall.UserFacing.SILENT).performNetworkRequest();
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public final String ilErYR(String str, String str2) {
        return str + "_" + str2;
    }

    public final void ir62bQQR(LzHtV lzHtV, CJROrderSummaryMetadataResponse cJROrderSummaryMetadataResponse) {
        String latitude = cJROrderSummaryMetadataResponse.getLatitude();
        String longitude = cJROrderSummaryMetadataResponse.getLongitude();
        String cinema = cJROrderSummaryMetadataResponse.getCinema();
        String citySearched = cJROrderSummaryMetadataResponse.getCitySearched();
        if (TextUtils.isEmpty(latitude) || TextUtils.isEmpty(longitude) || TextUtils.isEmpty(cinema) || TextUtils.isEmpty(citySearched)) {
            lzHtV.gUh8W.setVisibility(8);
        } else {
            lzHtV.gUh8W.setOnClickListener(new BgOcqi(latitude, longitude, cinema, citySearched));
        }
    }

    public final boolean isDownloadManagerEnabled() {
        int applicationEnabledSetting = getPackageManager().getApplicationEnabledSetting("com.android.providers.downloads");
        if (applicationEnabledSetting != 2 && applicationEnabledSetting != 3 && applicationEnabledSetting != 4) {
            return true;
        }
        wvlgD(false);
        return false;
    }

    public final boolean isExternalStorageWritable() {
        return "mounted".equals(Environment.getExternalStorageState());
    }

    public final void izYke() {
        zrwc2M8();
        this.fNlKEW8 = 0;
        if (!TextUtils.isEmpty(this.cYUiV)) {
            showProgressDialog(this, getResources().getString(R.string.please_wait_progress_msg));
            uIJsixdt(this.cYUiV);
        }
        fuOP47Cb();
    }

    public final boolean j7OSme1y(CJROrderSummaryAction cJROrderSummaryAction) {
        AJROrderSummaryActivityBase aJROrderSummaryActivityBase;
        try {
            net.one97.paytm.gtm.LNd998w.pCNha(this.sKXAQ1t, net.one97.paytm.recharge.common.utils.AL02fFI.rJCQt16(String.valueOf(this.t6vEnjR.getOrderedCartList().get(0).getProductDetail().getCategoryId())), SDKConstants.AI_CANCEL_TRANSACTION_CLICKED, null);
        } catch (Exception unused) {
        }
        if (cJROrderSummaryAction != null && cJROrderSummaryAction.getUrlParams() != null && cJROrderSummaryAction.getUrlParams().getUrl() != null) {
            if (this.rpQQ1bZ == null) {
                aJROrderSummaryActivityBase = this;
                aJROrderSummaryActivityBase.rpQQ1bZ = new net.one97.paytm.recharge.ordersummary.widget.Gyx10a(aJROrderSummaryActivityBase, this.t6vEnjR, cJROrderSummaryAction.getUrlParams().getUrl(), new CuakH3s9(), this);
            } else {
                aJROrderSummaryActivityBase = this;
            }
            aJROrderSummaryActivityBase.rpQQ1bZ.zPJpxWz(aJROrderSummaryActivityBase.t6vEnjR);
            try {
                aJROrderSummaryActivityBase.rpQQ1bZ.rjljd6i(cJROrderSummaryAction.getUrlParams().getUrl());
            } catch (Exception e10) {
                e10.getMessage();
            }
            if (aJROrderSummaryActivityBase.rpQQ1bZ.dUI84()) {
                aJROrderSummaryActivityBase.rpQQ1bZ.oZ7qYn();
                return true;
            }
        }
        return false;
    }

    public final void jEEShM(String str, Map map) {
        net.one97.paytm.gtm.LNd998w.jwHWK(str, map, this);
    }

    public final void jKZWlL() {
        this.yfybksym.startAnimation(AnimationUtils.loadAnimation(this, R.anim.fade_in));
        this.yfybksym.setVisibility(0);
    }

    public final void jq5Vp9(String str, JSONObject jSONObject) {
        buZWv2l(str, jSONObject);
    }

    public final void jzFdqDgw(CJRReplacementResponse cJRReplacementResponse) {
        if (cJRReplacementResponse == null || cJRReplacementResponse.getL1ReasonList() == null || cJRReplacementResponse.getL1ReasonList().size() <= 0) {
            return;
        }
        findViewById(R.id.contact_us_container).setVisibility(0);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.cst_issues_recycler_view);
        recyclerView.setVisibility(0);
        findViewById(R.id.contact_us_bottom);
        this.t6vEnjR.getOrderedCartList().get(0).setOrderId(this.cYUiV);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(new Nb.MY3jR(this, cJRReplacementResponse.getL1ReasonList(), null, this.t6vEnjR.getOrderedCartList().get(0)));
        if (this.f6F84m) {
            vxfwH(recyclerView);
        }
    }

    public final void k3ZBqHt3(CJROrderedCart cJROrderedCart, LzHtV lzHtV) {
        cJROrderedCart.getQuantity();
        double subTotal = cJROrderedCart.getSubTotal() > 0.0d ? cJROrderedCart.getSubTotal() : 0.0d;
        double dDoubleValue = (cJROrderedCart.getShippingCharge() == null || TextUtils.isEmpty(cJROrderedCart.getShippingCharge())) ? 0.0d : Double.valueOf(cJROrderedCart.getShippingCharge()).doubleValue();
        if (cJROrderedCart.getConvFee() != null && !TextUtils.isEmpty(cJROrderedCart.getConvFee())) {
            Double.valueOf(cJROrderedCart.getConvFee()).getClass();
        }
        if (cJROrderedCart.getOtherTaxes() != null && cJROrderedCart.getOtherTaxes().size() > 0) {
            Iterator<CJROtherTaxes> it2 = cJROrderedCart.getOtherTaxes().iterator();
            while (it2.hasNext()) {
                Double.valueOf(it2.next().getValue()).doubleValue();
            }
        }
        if (cJROrderedCart.getDiscountAmount() > 0.0d) {
            cJROrderedCart.getDiscountAmount();
        }
        double d10 = dDoubleValue + subTotal;
        if (d10 > subTotal || ((cJROrderedCart.getAggregateItemPrice() != null && Double.parseDouble(cJROrderedCart.getAggregateItemPrice()) < subTotal) || cJROrderedCart.getDiscountAmount() > 0.0d)) {
            lzHtV.yiLiUsMh.setCompoundDrawablesWithIntrinsicBounds(0, 0, 2131233730, 0);
        } else {
            lzHtV.yiLiUsMh.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        }
        lzHtV.yiLiUsMh.setText(Html.fromHtml(getResources().getString(R.string.f3885rs) + " " + p497q7.Lx1jI.wtGiK9b(d10)));
    }

    public final void kJtkA(long j10) {
        try {
            boolean booleanExtra = getIntent().hasExtra(p497q7.SFMiYa.ADD_TO_PAYTM_CASH) ? getIntent().getBooleanExtra(p497q7.SFMiYa.ADD_TO_PAYTM_CASH, false) : false;
            boolean booleanExtra2 = getIntent().hasExtra(p497q7.SFMiYa.EXTRA_IS_CANCEL) ? getIntent().getBooleanExtra(p497q7.SFMiYa.EXTRA_IS_CANCEL, false) : false;
            Intent intent = new Intent(this, (Class<?>) AJROrderSummaryActivityBase.class);
            intent.putExtra("tracking_info", this.oXeC8);
            intent.putExtra("Recharge", this.fUgw8K);
            intent.putExtra(p497q7.SFMiYa.ADD_TO_PAYTM_CASH, booleanExtra);
            intent.putExtra("From", this.fuOP47Cb);
            intent.putExtra("order_id", Long.toString(j10));
            intent.putExtra(p497q7.SFMiYa.EXTRA_INTENT_REFERRAL_SOURCE, this.jbJcSKo);
            intent.putExtra(p497q7.SFMiYa.EXTRA_IS_CANCEL, booleanExtra2);
            startActivity(intent);
            finish();
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void kV2yHPB(String str, CJROrderedCart cJROrderedCart) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View viewInflate = getLayoutInflater().inflate(R.layout.layout_confirm_wallet_schedule_amount, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(R.id.text_title)).setText(getResources().getString(R.string.auto_recharge_alert_header));
        CustomAutoCompleteTextView customAutoCompleteTextView = (CustomAutoCompleteTextView) viewInflate.findViewById(R.id.txt_new_label);
        if (cJROrderedCart.getRechargePrice() != null) {
            customAutoCompleteTextView.setText(cJROrderedCart.getRechargePrice());
        }
        builder.setView(viewInflate).setPositiveButton(getResources().getString(R.string.auto_recharge_go_ahead), (DialogInterface.OnClickListener) null).setNegativeButton(getResources().getString(R.string.menu_cancel), new AL02fFI());
        builder.setCancelable(false);
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setCanceledOnTouchOutside(true);
        alertDialogCreate.setOnShowListener(new VX4rr(alertDialogCreate, customAutoCompleteTextView, str, cJROrderedCart));
        alertDialogCreate.show();
        InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
        if (customAutoCompleteTextView == null || customAutoCompleteTextView.getWindowToken() == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(customAutoCompleteTextView.getWindowToken(), 0);
    }

    public final void lHFRx(String str) {
        try {
            net.one97.paytm.gtm.LNd998w.xAepMXB(str, Ac.RFQ3AA8.GTM_KEY_SCREEN_ORDER_SUMMARY, this);
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public final void lHvFAKOX(ArrayList arrayList) {
        if (arrayList == null || arrayList.size() <= 1) {
            return;
        }
        CJRCategoryMap cJRCategoryMap = (CJRCategoryMap) arrayList.get(1);
        HashMap map = new HashMap();
        String lowerCase = cJRCategoryMap.getName().toLowerCase();
        if (lowerCase.equalsIgnoreCase("Recharge")) {
            if (arrayList.size() > 2) {
                String lowerCase2 = ((CJRCategoryMap) arrayList.get(2)).getName().toLowerCase();
                if (lowerCase2.contains("DTH") || lowerCase2.contains("dth")) {
                    net.one97.paytm.gtm.LNd998w.oG3PNj(ilErYR(lowerCase, lowerCase2) + Ac.RFQ3AA8.GTM_EVENT_ORDER_SUCCESSFULL_DISPLAYED, "/summary", ilErYR(lowerCase, lowerCase2) + Ac.RFQ3AA8.GTM_KEY_PAYMENT_STATUS, this.t6vEnjR.getStatus(), this);
                    tjR0mDC();
                    return;
                }
                map.put(ilErYR(lowerCase, lowerCase2) + Ac.RFQ3AA8.GTM_KEY_ORDER_STATUS, this.t6vEnjR.getStatus());
                map.put("recharge_business_sub_vertical", lowerCase2 + "_prepaid");
                map.put("screenName", "/summary");
                net.one97.paytm.gtm.LNd998w.jwHWK(ilErYR(lowerCase, lowerCase2) + Ac.RFQ3AA8.GTM_EVENT_ORDER_SUCCESSFULL_DISPLAYED, map, this);
                tjR0mDC();
                return;
            }
            return;
        }
        if (lowerCase.equalsIgnoreCase(p497q7.SFMiYa.BILL_PAYMENT)) {
            if (arrayList.size() > 2) {
                String lowerCase3 = ((CJRCategoryMap) arrayList.get(2)).getName().toLowerCase();
                if (lowerCase3.equalsIgnoreCase(p497q7.SFMiYa.URL_TYPE_LANDLINE)) {
                    String str = Ac.RFQ3AA8.GTM_KEY_UTILITY + lowerCase3;
                    net.one97.paytm.gtm.LNd998w.oG3PNj(str + Ac.RFQ3AA8.GTM_EVENT_ORDER_SUCCESSFULL_DISPLAYED, "/summary", str + Ac.RFQ3AA8.GTM_KEY_ORDER_STATUS, this.t6vEnjR.getStatus(), this);
                    return;
                }
                map.put(ilErYR("recharge", lowerCase3) + Ac.RFQ3AA8.GTM_KEY_ORDER_STATUS, this.t6vEnjR.getStatus());
                map.put("recharge_business_sub_vertical", lowerCase3 + "_postpaid");
                map.put("screenName", "/summary");
                net.one97.paytm.gtm.LNd998w.jwHWK(ilErYR("recharge", lowerCase3) + Ac.RFQ3AA8.GTM_EVENT_ORDER_SUCCESSFULL_DISPLAYED, map, this);
                tjR0mDC();
                return;
            }
            return;
        }
        if (p497q7.SFMiYa.URL_TYPE_GAS.equalsIgnoreCase(lowerCase)) {
            new p360lm.GU39Hcg(this).gA0EO("gas_pipeline", zDOLcbc(this.t6vEnjR.getOrderedCartList().get(0)), "", "", "cylinder_booking", "", "");
            return;
        }
        if ("cylinder booking".equalsIgnoreCase(lowerCase)) {
            new p360lm.GU39Hcg(this).gA0EO("book_cylinder", zDOLcbc(this.t6vEnjR.getOrderedCartList().get(0)), "", "", "cylinder_booking", "", "");
            return;
        }
        if (lowerCase.equalsIgnoreCase("Metro") || lowerCase.equalsIgnoreCase(p497q7.SFMiYa.LANDLINE_TYPE) || lowerCase.equalsIgnoreCase("Electricity") || lowerCase.equalsIgnoreCase("Insurance") || lowerCase.equalsIgnoreCase(Ac.RFQ3AA8.GTM_VERTICAL_WATER)) {
            String str2 = Ac.RFQ3AA8.GTM_KEY_UTILITY + lowerCase;
            net.one97.paytm.gtm.LNd998w.oG3PNj(str2 + Ac.RFQ3AA8.GTM_EVENT_ORDER_SUCCESSFULL_DISPLAYED, "/summary", str2 + Ac.RFQ3AA8.GTM_KEY_ORDER_STATUS, this.t6vEnjR.getStatus(), this);
            tjR0mDC();
            return;
        }
        if (((CJRCategoryMap) arrayList.get(0)).getName().equalsIgnoreCase(this.ii763sXT)) {
            String str3 = Ac.RFQ3AA8.GTM_KEY_UTILITY + ((CJRCategoryMap) arrayList.get(0)).getName().toLowerCase();
            if (arrayList.size() > 1) {
                map.put(str3 + Ac.RFQ3AA8.GTM_KEY_ORDER_STATUS, this.t6vEnjR.getStatus());
                map.put(Ac.RFQ3AA8.GTM_KEY_EDUCATION_SUB_VERTICAL, loOdI(((CJRCategoryMap) arrayList.get(1)).getName()));
                map.put("screenName", "/summary");
                net.one97.paytm.gtm.LNd998w.jwHWK(str3 + Ac.RFQ3AA8.GTM_EVENT_ORDER_SUCCESSFULL_DISPLAYED, map, this);
                tjR0mDC();
                return;
            }
            return;
        }
        if (lowerCase.equalsIgnoreCase(this.ii763sXT)) {
            String str4 = Ac.RFQ3AA8.GTM_KEY_UTILITY + lowerCase;
            if (arrayList.size() > 1) {
                map.put(str4 + Ac.RFQ3AA8.GTM_KEY_ORDER_STATUS, this.t6vEnjR.getStatus());
                map.put(Ac.RFQ3AA8.GTM_KEY_EDUCATION_SUB_VERTICAL, "fee_payment");
                map.put("screenName", "/summary");
                net.one97.paytm.gtm.LNd998w.jwHWK(str4 + Ac.RFQ3AA8.GTM_EVENT_ORDER_SUCCESSFULL_DISPLAYED, map, this);
                tjR0mDC();
            }
        }
    }

    public final void lWM5n(String str, String str2, ViewGroup viewGroup, int i10) {
        if (this.mEx3H && !TextUtils.isEmpty(this.fuOP47Cb) && (this.fuOP47Cb.equalsIgnoreCase("Payment") || this.fuOP47Cb.equalsIgnoreCase(p497q7.SFMiYa.PAYTM_AUTOMATIC))) {
            int categoryId = (int) this.t6vEnjR.getOrderedCartList().get(0).getProductDetail().getCategoryId();
            this.t6vEnjR.getOrderedCartList().get(0).getProductDetail().getVerticalId();
            if (categoryId == 21 || categoryId == 5 || categoryId == 9) {
                categoryId = 17;
            } else if (categoryId == 23 || categoryId == 7 || categoryId == 11) {
                categoryId = 19;
            } else if (categoryId == 6) {
                categoryId = 18;
            } else if (categoryId == 13) {
                categoryId = 78640;
            }
            p411nc.Gyx10a gyx10aEszJ2B0a = net.one97.paytm.deeplink.RFQ3AA8.ivfTYNl() ? p411nc.JQAVH.eszJ2B0a() : null;
            if (!TextUtils.isEmpty(this.fuOP47Cb) && ((this.fuOP47Cb.equalsIgnoreCase("Payment") || this.fuOP47Cb.equalsIgnoreCase(p497q7.SFMiYa.PAYTM_AUTOMATIC)) && gyx10aEszJ2B0a != null && gyx10aEszJ2B0a.rpQQ1bZ(0, categoryId))) {
                gyx10aEszJ2B0a.unpHX(this);
                nc.O5Z56VT6.MY3jR mY3jR = new nc.O5Z56VT6.MY3jR();
                mY3jR.zDWsfFRp(str2);
                gyx10aEszJ2B0a.k85yoboL(mY3jR.eszJ2B0a(), null);
            }
        }
        if (TextUtils.isEmpty(this.fuOP47Cb) || !this.fuOP47Cb.equalsIgnoreCase("Payment") || this.wfoNLtWI || !"7".equalsIgnoreCase(this.eKMa02P.getItemStatus()) || TextUtils.isEmpty(this.t6vEnjR.getId())) {
            return;
        }
        try {
            new net.one97.paytm.homepage.utils.Lx1jI(-1, "", "").z3luKc(this.t6vEnjR.getId());
            this.wfoNLtWI = true;
            this.t6vEnjR.getId();
        } catch (Exception unused) {
        }
    }

    public void lZ5kd() {
        uchv3v.N1vNRFSd.jAM6dcNA().rjljd6i(this);
    }

    public final void lcRYGw() {
        findViewById(R.id.lyt_address_confirmation).setVisibility(8);
        CJRAddress shippingAddress = this.t6vEnjR.getShippingAddress();
        if (!this.t6vEnjR.getNeedShipping() || shippingAddress == null) {
            findViewById(R.id.lyt_address_details).setVisibility(8);
            findViewById(R.id.sep_2).setVisibility(8);
            return;
        }
        TextView textView = (TextView) findViewById(R.id.txt_address_details);
        findViewById(R.id.lyt_address_details).setVisibility(0);
        findViewById(R.id.sep_delivery).setVisibility(0);
        zVmLcR(textView, shippingAddress);
        if (TextUtils.isEmpty(textView.getText())) {
            findViewById(R.id.lyt_address_details).setVisibility(8);
            findViewById(R.id.sep_2).setVisibility(0);
        }
    }

    public final String lgDOB() {
        ArrayList<CJROrderedCart> orderedCartList;
        if (this.t6vEnjR == null) {
            return null;
        }
        try {
            if (!TextUtils.isEmpty(this.fuOP47Cb) && this.fuOP47Cb.equalsIgnoreCase("Payment") && (orderedCartList = this.t6vEnjR.getOrderedCartList()) != null && orderedCartList.size() >= 1) {
                return orderedCartList.get(0).getItemStatus();
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
        return null;
    }

    public final String loOdI(String str) {
        String[] strArrSplit = str.split(" ");
        String str2 = "";
        for (int i10 = 0; i10 < strArrSplit.length; i10++) {
            str2 = i10 == strArrSplit.length - 1 ? str2 + strArrSplit[i10] : str2 + strArrSplit[i10] + "_";
        }
        return str2.toLowerCase();
    }

    public final void lyH8ExB8(TextView textView, TextView textView2, TextView textView3) {
        textView.setTypeface(null, 0);
        textView2.setTypeface(null, 0);
        if (textView3 != null) {
            textView3.setTypeface(null, 0);
        }
    }

    public final void m4NIP(long j10, long j11) {
        this.mOqPmzTu.eLbhX59K("item_id=" + j10 + "_merchant_id" + j11);
    }

    public final void m8HD8Uh() {
        Sf.Bv3FS.eszJ2B0a.zDWsfFRp();
    }

    public final void mC5zBiS2(boolean z10) {
        ImageView imageView = (ImageView) findViewById(R.id.order_details_arrow);
        CJROrderSummary cJROrderSummary = this.t6vEnjR;
        if (cJROrderSummary != null && cJROrderSummary.getOrderedCartList() != null) {
            this.t6vEnjR.getOrderedCartList().size();
        }
        if (z10) {
            imageView.setBackground(getResources().getDrawable(R.drawable.toggle_blue_arrow_up));
            return;
        }
        Drawable drawable = getResources().getDrawable(R.drawable.arrow_down);
        drawable.setTint(R.color.bright_sky_color);
        imageView.setBackground(drawable);
    }

    public final void mCGnzV2j(Cursor cursor) {
        if (cursor != null) {
            try {
                if (cursor.isClosed()) {
                    return;
                }
                cursor.close();
            } catch (Exception unused) {
            }
        }
    }

    public final boolean mEK9Xv(CJRButton cJRButton) {
        if (cJRButton.getActionUrlRequest() != null && cJRButton.getActionUrlRequest().getOperationType() != null && cJRButton.getActionUrlRequest().getOperationType().equalsIgnoreCase(p497q7.SFMiYa.ORDER_SUMMARY_P2P_TRANSFER)) {
            return true;
        }
        if (cJRButton.getModalButtonList() == null) {
            return false;
        }
        Iterator<CJRModalButton> it2 = cJRButton.getModalButtonList().iterator();
        while (it2.hasNext()) {
            if (it2.next().getModalActionUrlRequest().getOperationType().equalsIgnoreCase(p497q7.SFMiYa.ORDER_SUMMARY_P2P_TRANSFER)) {
                return true;
            }
        }
        return false;
    }

    public void mJ8rD82V(CJROrderedCart cJROrderedCart) {
        showProgressDialog(this, getResources().getString(R.string.please_wait_progress_msg));
        this.jHUNSAOY = true;
        p601tl.LNd998w.aXYSYCVY(this, xDJjduz(cJROrderedCart.getTapAction().getUrlParams().getUrl()).replace(" ", "%20"), this, null, null, CJRCommonNetworkCall.MethodType.GET, null, cJROrderedCart, CJRCommonNetworkCall.VerticalId.HOME, CJRCommonNetworkCall.UserFacing.SILENT).performNetworkRequest();
    }

    public void mMVNn(IJRDataModel iJRDataModel) {
        CJROfferItems cJROfferItems;
        if (!(iJRDataModel instanceof CJROfferItems) || (cJROfferItems = (CJROfferItems) iJRDataModel) == null) {
            return;
        }
        String url = cJROfferItems.getURL();
        if (!TextUtils.isEmpty(url) && url.startsWith("paytmmp://")) {
            tEbMphw(cJROfferItems.getURLType(), iJRDataModel, null, 0, null, false, "");
            return;
        }
        String uRLType = cJROfferItems.getURLType();
        if (uRLType == null || TextUtils.isEmpty(uRLType) || !uRLType.equalsIgnoreCase("embed") || url == null || TextUtils.isEmpty(url)) {
            return;
        }
        tEbMphw(cJROfferItems.getURLType(), iJRDataModel, null, 0, null, false, "homepage");
    }

    public boolean mQ7QZuNA(CJROrderedCart cJROrderedCart) {
        if ("FAILED".equalsIgnoreCase(cJROrderedCart.getStatus()) || "CANCELLED".equalsIgnoreCase(cJROrderedCart.getStatus())) {
            return true;
        }
        String itemStatus = cJROrderedCart.getItemStatus();
        itemStatus.getClass();
        switch (itemStatus) {
            case "6":
            case "18":
            case "34":
                return true;
            default:
                return false;
        }
    }

    @Override // Ml.XbU7b
    public void mTWLV(NetworkCustomError networkCustomError) {
        this.s7zrvy2V.setVisibility(8);
        zrwc2M8();
        removeProgressDialog();
        runOnUiThread(new CPitRVD());
    }

    public final void matvl(int i10, CJROrderSummary cJROrderSummary) {
        try {
            if (yxMZMDE()) {
                bU6Itg(i10);
                return;
            }
            CJROrderedCart cJROrderedCart = cJROrderSummary.getOrderedCartList().get(i10);
            if (cJROrderedCart.getProductDetail().getVerticalId() != 4) {
                if (!GTMLoader.pGHyP().b1ka9() || cJROrderedCart.getProductDetail().getVerticalId() != 16 || (!iONTfh(cJROrderSummary) && !s8FtmDOZ(cJROrderedCart))) {
                    CJROrderedCart cJROrderedCart2 = this.t6vEnjR.getOrderedCartList().get(i10);
                    cJROrderedCart2.setOrderId(this.t6vEnjR.getId());
                    Bundle bundle = new Bundle();
                    bundle.putString("From", gkH7cc5() ? "bus" : "");
                    bundle.putString(p497q7.SFMiYa.INTENT_EXTRA_CST_ORDER_ID, cJROrderSummary.getId());
                    bundle.putInt("extra_intent_item_position", i10);
                    bundle.putSerializable("intent_extra_cst_order_item", cJROrderedCart2);
                    net.one97.paytm.deeplink.AAnYcst.eLbhX59K(getApplicationContext(), bundle);
                    return;
                }
                if (new Date(t9z87atr(cJROrderSummary.getCreatedAt()).getTime() + 900000).compareTo(new Date(System.currentTimeMillis())) != -1) {
                    String strZqwV0 = GTMLoader.pGHyP().zqwV0();
                    if (TextUtils.isEmpty(strZqwV0)) {
                        hmKWj3(getResources().getString(R.string.vertical_16_message));
                        return;
                    } else {
                        hmKWj3(strZqwV0);
                        return;
                    }
                }
                CJROrderedCart cJROrderedCart3 = this.t6vEnjR.getOrderedCartList().get(i10);
                cJROrderedCart3.setOrderId(this.t6vEnjR.getId());
                Bundle bundle2 = new Bundle();
                bundle2.putString("From", gkH7cc5() ? "bus" : "");
                bundle2.putString(p497q7.SFMiYa.INTENT_EXTRA_CST_ORDER_ID, cJROrderSummary.getId());
                bundle2.putInt("extra_intent_item_position", i10);
                bundle2.putSerializable("intent_extra_cst_order_item", cJROrderedCart3);
                net.one97.paytm.deeplink.AAnYcst.eLbhX59K(getApplicationContext(), bundle2);
                return;
            }
            if (GTMLoader.pGHyP().xh7Miikf() && cJROrderedCart.getItemStatus().equalsIgnoreCase("15")) {
                String strSxIF4R1 = GTMLoader.pGHyP().sxIF4R1();
                if (TextUtils.isEmpty(strSxIF4R1)) {
                    hmKWj3(getResources().getString(R.string.order_state_15_message));
                    return;
                } else {
                    hmKWj3(strSxIF4R1);
                    return;
                }
            }
            if (GTMLoader.pGHyP().yFlnvGrD() && cJROrderedCart.getItemStatus().equalsIgnoreCase("2")) {
                String strElpzZmY = GTMLoader.pGHyP().elpzZmY();
                if (TextUtils.isEmpty(strElpzZmY)) {
                    hmKWj3(getResources().getString(R.string.order_state_2_message));
                    return;
                } else {
                    hmKWj3(strElpzZmY);
                    return;
                }
            }
            if (GTMLoader.pGHyP().jG8vLKI() && cJROrderedCart.getItemStatus().equalsIgnoreCase("22")) {
                String strHFmLjv = GTMLoader.pGHyP().hFmLjv();
                if (TextUtils.isEmpty(strHFmLjv)) {
                    hmKWj3(getResources().getString(R.string.order_state_22_message));
                    return;
                } else {
                    hmKWj3(strHFmLjv);
                    return;
                }
            }
            CJROrderedCart cJROrderedCart4 = this.t6vEnjR.getOrderedCartList().get(i10);
            cJROrderedCart4.setOrderId(this.t6vEnjR.getId());
            Bundle bundle3 = new Bundle();
            bundle3.putString("From", gkH7cc5() ? "bus" : "");
            bundle3.putString(p497q7.SFMiYa.INTENT_EXTRA_CST_ORDER_ID, cJROrderSummary.getId());
            bundle3.putInt("extra_intent_item_position", i10);
            bundle3.putSerializable("intent_extra_cst_order_item", cJROrderedCart4);
            net.one97.paytm.deeplink.AAnYcst.eLbhX59K(getApplicationContext(), bundle3);
        } catch (Exception unused) {
        }
    }

    public boolean mbWjAV(CJROrderSummary cJROrderSummary) {
        int orderStatus;
        return "FAILED".equalsIgnoreCase(cJROrderSummary.getPaymentStatus()) || (orderStatus = cJROrderSummary.getOrderStatus()) == 4 || orderStatus == 8;
    }

    public final void mfomz4e() {
        this.baCZg = true;
        this.jm5yZfKh = false;
        CJROrderSummary cJROrderSummary = this.t6vEnjR;
        if (cJROrderSummary == null || cJROrderSummary.getOrderedCartList() == null) {
            return;
        }
        qkT1Yev();
    }

    public final void mlp5Ez() {
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.order_summary_base_lyt);
        int iF4bPf = (int) (((double) p497q7.LNd998w.f4bPf(this)) * 0.6d);
        relativeLayout.getLayoutParams().height = p497q7.LNd998w.sgXstV(this) - iF4bPf;
    }

    public final /* synthetic */ void n2ENTW(View view) {
        ArrayList<CJROrderedCart> orderedCartList;
        CJROrderSummary cJROrderSummary = this.t6vEnjR;
        if (cJROrderSummary == null || this.kZTVc == null || (orderedCartList = cJROrderSummary.getOrderedCartList()) == null || orderedCartList.size() <= 0) {
            return;
        }
        if (this.kZTVc.isOrderDetailsExpanded()) {
            this.kZTVc.setIsOrderDetailsExpanded(false);
            this.jm5yZfKh = true;
            mC5zBiS2(this.kZTVc.isOrderDetailsExpanded());
            dTBoa();
        } else {
            this.kZTVc.setIsOrderDetailsExpanded(true);
            this.jm5yZfKh = false;
            mC5zBiS2(this.kZTVc.isOrderDetailsExpanded());
        }
        s6YWl(orderedCartList);
        if (orderedCartList.get(0).getSubscription() == null || !orderedCartList.get(0).getSubscription().getIsApplicable()) {
            return;
        }
        aZBFIJk(orderedCartList.get(0).getRechargeNumber());
    }

    @Override // net.one97.paytm.widget.VI3TfJlk.AAnYcst
    public void nCkWf(int i10, int i11, IJRDataModel iJRDataModel) {
        CJROrderSummary cJROrderSummary;
        CJROrderedCart cJROrderedCart;
        if (iJRDataModel instanceof CJROrderSummaryActionList) {
            CJROrderSummaryActionList cJROrderSummaryActionList = (CJROrderSummaryActionList) iJRDataModel;
            if (cJROrderSummaryActionList.getAction() != null) {
                CJROrderSummaryAction cJROrderSummaryAction = cJROrderSummaryActionList.getAction().get(i10);
                if (cJROrderSummaryAction != null && cJROrderSummaryAction.getActionName() != null && cJROrderSummaryAction.getActionName().equalsIgnoreCase(p497q7.SFMiYa.REPLACEMENT_ORDER_BUTTON)) {
                    CJROrderSummary cJROrderSummary2 = this.t6vEnjR;
                    if (cJROrderSummary2 == null || cJROrderSummary2.getOrderedCartList() == null || this.t6vEnjR.getOrderedCartList().size() <= i11 || (cJROrderedCart = this.t6vEnjR.getOrderedCartList().get(i11)) == null || cJROrderedCart.getChildOrderId() <= 0) {
                        return;
                    }
                    kJtkA(cJROrderedCart.getChildOrderId());
                    return;
                }
                if (cJROrderSummaryAction != null && cJROrderSummaryAction.getActionName() != null && ((cJROrderSummaryAction.getActionName().equalsIgnoreCase(p497q7.SFMiYa.RETURN_ITEM_NAME) || cJROrderSummaryAction.getActionName().equalsIgnoreCase(p497q7.SFMiYa.REPLACE_ITEM_NAME)) && (cJROrderSummary = this.t6vEnjR) != null && cJROrderSummary.getOrderedCartList() != null && this.t6vEnjR.getOrderedCartList().size() > i11)) {
                    this.lF33E = this.t6vEnjR.getOrderedCartList().get(i11);
                }
                rTaR0(cJROrderSummaryAction);
            }
        }
    }

    public final boolean nLAgXRtO(CJRReplacementResponse cJRReplacementResponse) {
        if (cJRReplacementResponse != null) {
            try {
                if (cJRReplacementResponse.getL1ReasonList() != null && cJRReplacementResponse.getL1ReasonList().size() > 0) {
                    for (CJRReplacementReason cJRReplacementReason : cJRReplacementResponse.getL1ReasonList()) {
                        if (cJRReplacementReason == null || cJRReplacementReason.getChildList() == null || cJRReplacementReason.getChildList().size() == 0) {
                            return false;
                        }
                    }
                    return true;
                }
            } catch (Exception e10) {
                e10.getMessage();
                return true;
            }
        }
        return false;
    }

    public final void nOrgi2F4() {
        CJRRechargeCart cJRRechargeCart;
        TextView textView = (TextView) findViewById(R.id.payment_status_reason_msg);
        String paymentText = this.t6vEnjR.getPaymentText();
        if (TextUtils.isEmpty(paymentText)) {
            textView.setVisibility(8);
        } else {
            textView.setText(paymentText);
            textView.setVisibility(0);
            int iIndexOf = paymentText.indexOf("care@paytm.com");
            if (iIndexOf >= 0) {
                try {
                    textView.setMovementMethod(LinkMovementMethod.getInstance());
                    Spannable spannable = (Spannable) textView.getText();
                    int i10 = 14 + iIndexOf;
                    spannable.setSpan(new ExpandedURLSpanNoUnderline("care@paytm.com", null), iIndexOf, i10, 33);
                    spannable.setSpan(new ForegroundColorSpan(getResources().getColor(R.color.paytm_blue)), iIndexOf, i10, 33);
                } catch (Exception unused) {
                }
            }
        }
        TextView textView2 = (TextView) findViewById(R.id.payment_status_heading);
        if (TextUtils.isEmpty(this.t6vEnjR.getPaymentStatus()) || TextUtils.isEmpty(this.t6vEnjR.getPaymentSummary())) {
            return;
        }
        textView2.setText(this.t6vEnjR.getPaymentSummary());
        if (!TextUtils.isEmpty(this.fuOP47Cb) && this.fuOP47Cb.equalsIgnoreCase("Payment") && ddYrw() && !this.x1WJE9FH) {
            this.x1WJE9FH = true;
            tCPYW();
        }
        if (!pZi0n(this.t6vEnjR) || TextUtils.isEmpty(this.fuOP47Cb) || !this.fuOP47Cb.equalsIgnoreCase("Payment") || this.jLPNJQ) {
            return;
        }
        if (gkH7cc5()) {
            dsbDt();
        }
        if (ddYrw()) {
            q1zfXxSh();
        }
        this.jLPNJQ = true;
        try {
            String strKYt7w = GTMLoader.pGHyP().kYt7w();
            long categoryId = this.t6vEnjR.getOrderedCartList().get(0).getProductDetail().getCategoryId();
            if (!this.rVUZ0kT) {
                boolean zZDWsfFRp = net.one97.paytm.utils.PGzD6265.zDWsfFRp(this.bPMWP, this);
                net.one97.paytm.gtm.LNd998w.ueK9oLv(this, this.t6vEnjR);
                if (this.oXeC8 == null && (cJRRechargeCart = this.vjNfR5j) != null && cJRRechargeCart.getCart() != null && this.vjNfR5j.getCart().getCartItems() != null) {
                    CJRParcelTrackingInfo cJRParcelTrackingInfo = new CJRParcelTrackingInfo();
                    this.oXeC8 = cJRParcelTrackingInfo;
                    cJRParcelTrackingInfo.setCartItemsForTrackingInfo(this.vjNfR5j.getCart().getCartItems());
                }
                net.one97.paytm.gtm.LNd998w.iqeJCB(getApplicationContext(), this.t6vEnjR, this.oXeC8, this.jbJcSKo, zZDWsfFRp, this.bPMWP, strKYt7w, categoryId);
                if (this.t6vEnjR.getOrderedCartList() != null) {
                    d10oaU30(this.t6vEnjR.getOrderedCartList());
                }
                net.one97.paytm.gtm.LNd998w.leZeY(this, zZDWsfFRp, this.t6vEnjR, this.bPMWP, strKYt7w);
                String str = this.bPMWP;
                if (str != null && str.equalsIgnoreCase(p497q7.SFMiYa.FS_NAME_HOTELS)) {
                    lHFRx(Ac.RFQ3AA8.GTM_EVENT_ORDER_SUMMARY_SUCCESS);
                }
            }
            try {
                zDCKM();
            } catch (Exception e10) {
                e10.getMessage();
            }
            try {
                ief2ij4(AFInAppEventType.PURCHASE);
            } catch (Exception e11) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e11.getMessage();
                }
            }
        } catch (Exception e12) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e12.getMessage();
            }
        }
    }

    public final void nQsEPV5B(LzHtV lzHtV, CJROrderSummaryMetadataResponse cJROrderSummaryMetadataResponse) {
        if (!TextUtils.isEmpty(cJROrderSummaryMetadataResponse.getShowTime())) {
            String strAXYSYCVY = net.one97.paytm.utils.I1KGSb0S.aXYSYCVY(cJROrderSummaryMetadataResponse.getShowTime(), "yyyy-MM-dd'T'HH:mm:ss");
            if (!TextUtils.isEmpty(strAXYSYCVY)) {
                String strEImdmIyv = p497q7.Lx1jI.eImdmIyv(this, strAXYSYCVY, "yyyy-MM-dd", "dd");
                String strOqgjooY = !TextUtils.isEmpty(strEImdmIyv) ? p497q7.Lx1jI.oqgjooY(Integer.parseInt(strEImdmIyv)) : "";
                String strEImdmIyv2 = p497q7.Lx1jI.eImdmIyv(this, strAXYSYCVY, "yyyy-MM-dd", "MMMM");
                if (TextUtils.isEmpty(strEImdmIyv) || TextUtils.isEmpty(strEImdmIyv2)) {
                    lzHtV.kYt7w.setVisibility(8);
                    lzHtV.kwniG.setVisibility(8);
                } else {
                    lzHtV.kYt7w.setVisibility(0);
                    lzHtV.kYt7w.setText(strEImdmIyv);
                    lzHtV.eGN7m5.setText(strOqgjooY);
                    lzHtV.kwniG.setText(" " + strEImdmIyv2);
                }
                String strEImdmIyv3 = p497q7.Lx1jI.eImdmIyv(this, strAXYSYCVY, "yyyy-MM-dd'T'HH:mm:ss", "h:mm a");
                if (TextUtils.isEmpty(strEImdmIyv3)) {
                    lzHtV.eeGvX4e.setVisibility(8);
                } else {
                    lzHtV.eeGvX4e.setVisibility(0);
                    lzHtV.eeGvX4e.setText(strEImdmIyv3);
                }
            }
        }
        if (cJROrderSummaryMetadataResponse.getDuration() <= 0) {
            lzHtV.aaT6EaG.setVisibility(8);
        } else {
            lzHtV.aaT6EaG.setVisibility(0);
            lzHtV.aaT6EaG.setText(net.one97.paytm.utils.I1KGSb0S.eszJ2B0a(cJROrderSummaryMetadataResponse.getDuration()));
        }
    }

    public final long nXpFZpm(Uri uri) {
        if (!isDownloadManagerEnabled() || !isExternalStorageWritable()) {
            removeProgressDialog();
            zrwc2M8();
            return 0L;
        }
        this.wPmIc = (DownloadManager) getSystemService(Item.CTA_URL_TYPE_DOWNLOAD);
        DownloadManager.Request request = new DownloadManager.Request(uri);
        String str = p497q7.SFMiYa.INVOICE_TEXT + this.t6vEnjR.getId();
        if (this.t6vEnjR.getOrderedCartList().get(0) != null && this.t6vEnjR.getOrderedCartList().get(0).getProductDetail().getName() != null && this.t6vEnjR.getOrderedCartList().get(0).getProductDetail().getName().equalsIgnoreCase("Bus Ticket")) {
            str = "Ticket_" + this.t6vEnjR.getId();
        }
        request.setTitle(str);
        request.setDescription("Downloading...");
        request.setDestinationInExternalFilesDir(this, Environment.DIRECTORY_DOWNLOADS, str + ".pdf");
        request.setNotificationVisibility(1);
        try {
            return this.wPmIc.enqueue(request);
        } catch (SecurityException e10) {
            e10.getMessage();
            return 0L;
        }
    }

    public final void ndr3tYv(ImageView imageView, String str) {
        Context context = this.sKXAQ1t;
        if (context == null) {
            context = imageView.getContext();
        }
        com.paytm.utility.imagelib.VVpVRy.zPJpxWz(context).pIeOLUO0(str).aXYSYCVY().oFBLnx7(imageView);
    }

    public final void ne1sMd(String str) {
        this.s7zrvy2V.setVisibility(0);
        String strIvfTYNl = p497q7.Bv3FS.ivfTYNl(GTMLoader.pGHyP().wZvYQ(), getBaseContext());
        this.t6vEnjR.getNeedShipping();
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        String strBsO5Vo = net.one97.paytm.utils.CPitRVD.eszJ2B0a(getApplicationContext()).bsO5Vo("sso_token=", "", false);
        if (!strBsO5Vo.equals("")) {
            map.put("ssotoken", strBsO5Vo);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            CJROrderSummary cJROrderSummary = this.t6vEnjR;
            if (cJROrderSummary != null && !TextUtils.isEmpty(cJROrderSummary.getId())) {
                jSONObject.put("merchantOrderId", this.t6vEnjR.getId());
            }
            jSONObject.put("txnType", p497q7.SFMiYa.RTB_MERCHANT_TO_PAYER_COMPLEX_REFUND);
            jSONObject.put("merchantGuid", str);
        } catch (Exception unused) {
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("request", jSONObject);
            CJROrderSummary cJROrderSummary2 = this.t6vEnjR;
            if (cJROrderSummary2 != null && !TextUtils.isEmpty(cJROrderSummary2.getRemoteIP())) {
                jSONObject2.put("ipAddress", this.t6vEnjR.getRemoteIP());
            }
            jSONObject2.put("platformName", "PayTM");
            jSONObject2.put("operationType", p497q7.SFMiYa.RTB_FILTERED_USER_TXN_HISTORY);
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
        CJRCommonNetworkCall cJRCommonNetworkCallAXYSYCVY = p601tl.LNd998w.aXYSYCVY(this, strIvfTYNl, this, map, null, CJRCommonNetworkCall.MethodType.POST, jSONObject2.toString(), new CJRLedger(), CJRCommonNetworkCall.VerticalId.HOME, CJRCommonNetworkCall.UserFacing.SILENT);
        if (p497q7.LNd998w.dhljW(this)) {
            cJRCommonNetworkCallAXYSYCVY.performNetworkRequest();
        } else {
            jMJwZ(cJRCommonNetworkCallAXYSYCVY);
        }
    }

    public final void ngrMjD(int i10, String str) {
        HashMap map = new HashMap();
        map.put("event_category", this.egPsQi);
        map.put("event_action", Ac.RFQ3AA8.GTM_FLIGHT_ORDER_SUMMARU_STATUS);
        map.put("event_label", i10 + " & " + str);
        map.put("user_id", p497q7.LNd998w.gOqrBax(this));
        net.one97.paytm.gtm.LNd998w.jwHWK("custom_event", map, this);
    }

    public final void nsbqqBZ(String str) {
        try {
            findViewById(R.id.adworks_lyt).setVisibility(8);
            OrderSummaryWebView orderSummaryWebView = (OrderSummaryWebView) findViewById(R.id.adworks_webview);
            orderSummaryWebView.getLayoutParams().height = (int) (((double) p497q7.LNd998w.ydGaB1bU(this)) / 3.5d);
            orderSummaryWebView.setWebViewClient(new ZIAa4n());
            orderSummaryWebView.getSettings().setJavaScriptEnabled(true);
            orderSummaryWebView.getSettings().setDomStorageEnabled(true);
            orderSummaryWebView.loadUrl(str);
        } catch (Exception unused) {
        }
    }

    public final void nyKK2WYF(LzHtV lzHtV) {
        lzHtV.mtvoSHYx.setVisibility(8);
        lzHtV.mnnFu.setVisibility(8);
        lzHtV.xtQACAHT.setPadding(0, 0, 0, 0);
        lzHtV.ytuWpJ.setPadding(0, this.gPR8wSDL / 2, 0, 0);
        LinearLayout linearLayout = lzHtV.hykDcAq;
        int i10 = this.gPR8wSDL;
        linearLayout.setPadding(i10, i10, i10, 0);
        lzHtV.o8XBpFs.setPadding(this.gPR8wSDL / 2, 0, 0, 0);
    }

    public final boolean o1ATe() {
        ArrayList<CJROrderedCart> orderedCartList;
        CJROrderSummaryProductDetail productDetail;
        CJROrderSummary cJROrderSummary = this.t6vEnjR;
        return (cJROrderSummary == null || (orderedCartList = cJROrderSummary.getOrderedCartList()) == null || orderedCartList.size() < 1 || (productDetail = orderedCartList.get(0).getProductDetail()) == null || TextUtils.isEmpty(productDetail.getProductType()) || TextUtils.isEmpty(productDetail.getVertical()) || !productDetail.getProductType().equalsIgnoreCase(p497q7.SFMiYa.MARKETPLACE) || !productDetail.getVertical().equalsIgnoreCase("Trains")) ? false : true;
    }

    public final boolean o4gzeD() {
        CJROrderSummaryProductDetail productDetail;
        CJROrderSummary cJROrderSummary = this.t6vEnjR;
        if (cJROrderSummary == null) {
            return false;
        }
        ArrayList<CJROrderedCart> orderedCartList = cJROrderSummary.getOrderedCartList();
        return orderedCartList == null || orderedCartList.size() < 1 || (productDetail = orderedCartList.get(0).getProductDetail()) == null || TextUtils.isEmpty(productDetail.getProductType()) || productDetail.getProductType().equalsIgnoreCase(p497q7.SFMiYa.MARKETPLACE);
    }

    public final void o9Sy5U(String str) {
        try {
            HashMap map = new HashMap();
            map.put("screenName", "/summary");
            String strGOqrBax = p497q7.LNd998w.gOqrBax(this);
            if (!TextUtils.isEmpty(strGOqrBax)) {
                map.put("movie_user_id", strGOqrBax);
            }
            map.put(Ac.RFQ3AA8.GTM_KEY_MOVIE_ORDER_FAILURE_ACTION_NAME, str);
            CJROrderSummary cJROrderSummary = this.t6vEnjR;
            if (cJROrderSummary != null && cJROrderSummary.getOrderedCartList() != null && this.t6vEnjR.getOrderedCartList().size() > 0 && this.t6vEnjR.getOrderedCartList().get(0).getMetaDataResponse() != null) {
                Object metaDataResponse = this.t6vEnjR.getOrderedCartList().get(0).getMetaDataResponse();
                Gson gson = new Gson();
                CJROrderSummaryMetadataResponse cJROrderSummaryMetadataResponse = (CJROrderSummaryMetadataResponse) gson.fromJson(gson.toJson(metaDataResponse), CJROrderSummaryMetadataResponse.class);
                if (!TextUtils.isEmpty(cJROrderSummaryMetadataResponse.getCinema())) {
                    map.put("movie_cinema_name", cJROrderSummaryMetadataResponse.getCinema());
                }
                if (!TextUtils.isEmpty(cJROrderSummaryMetadataResponse.getMovie())) {
                    map.put("movie_movie_name", cJROrderSummaryMetadataResponse.getMovie());
                }
                if (!TextUtils.isEmpty(cJROrderSummaryMetadataResponse.getCitySearched())) {
                    map.put("movie_city_name", cJROrderSummaryMetadataResponse.getCitySearched());
                }
                if (!TextUtils.isEmpty(cJROrderSummaryMetadataResponse.getSource())) {
                    map.put("movie_cinema_listing_type", cJROrderSummaryMetadataResponse.getSource());
                }
                if (!TextUtils.isEmpty(cJROrderSummaryMetadataResponse.getShowTime())) {
                    map.put("movie_show_timing_bucket", cJROrderSummaryMetadataResponse.getShowTime());
                }
            }
            net.one97.paytm.gtm.LNd998w.jwHWK(Ac.RFQ3AA8.GTM_EVENT_MOVIE_ORDER_FAILURE_ACTION_CLICKED, map, this);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void oHohqlH(String str, String str2, String str3, ArrayList arrayList) {
        this.bPMWP = str;
        try {
            if (!this.fuOP47Cb.equalsIgnoreCase("Payment") || this.y2LsG) {
                return;
            }
            String strKYt7w = GTMLoader.pGHyP().kYt7w();
            this.y2LsG = true;
            boolean zZDWsfFRp = net.one97.paytm.utils.PGzD6265.zDWsfFRp(this.bPMWP, this);
            String strIQJlO = p497q7.Lx1jI.iQJlO(getApplicationContext());
            if (strIQJlO == null) {
                strIQJlO = "";
            }
            net.one97.paytm.gtm.LNd998w.n40GqHTQ(str, str2, zZDWsfFRp, str3, strIQJlO, this, arrayList, strKYt7w);
        } catch (Exception unused) {
        }
    }

    public final void oI1gQ9() {
        try {
            String strEHqOrL0f = eHqOrL0f();
            if (TextUtils.isEmpty(strEHqOrL0f) || Dg.MY3jR.aXYSYCVY(this.t6vEnjR) || Dg.MY3jR.eLbhX59K(this, this.t6vEnjR)) {
                return;
            }
            aWpVMptR(strEHqOrL0f);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void oLMJm(LzHtV lzHtV, JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                if (!jSONObject.has("encryptedOrderId") || TextUtils.isEmpty(jSONObject.getString("encryptedOrderId"))) {
                    return;
                }
                String str = GTMLoader.pGHyP().bJd1xA() + "?ticket_key=" + jSONObject.getString("encryptedOrderId") + "&size=10";
                Context context = this.sKXAQ1t;
                if (context == null) {
                    context = lzHtV.jAMNa31d.getContext();
                }
                com.paytm.utility.imagelib.VVpVRy.zPJpxWz(context).aXYSYCVY().pIeOLUO0(str).gbFHS2(null, new CWlPQz9u(lzHtV));
            } catch (JSONException e10) {
                e10.getMessage();
            }
        }
    }

    public final boolean oLd0jsRV(CJROrderSummaryProductDetail cJROrderSummaryProductDetail) {
        String strValueOf = String.valueOf(cJROrderSummaryProductDetail.getId());
        String strXtDvlagA = GTMLoader.pGHyP().xtDvlagA();
        return (TextUtils.isEmpty(strXtDvlagA) || TextUtils.isEmpty(strValueOf) || !strXtDvlagA.equalsIgnoreCase(strValueOf)) ? false : true;
    }

    public final void oM3JvmC(LzHtV lzHtV, View view) {
        int iMyMyVU = p497q7.LNd998w.myMyVU(this);
        lzHtV.mbqfW = (RelativeLayout) view.findViewById(R.id.movie_item_lyt);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.movie_contact_us_card);
        lzHtV.ueK9oLv = linearLayout;
        linearLayout.setPadding(iMyMyVU, iMyMyVU, iMyMyVU, iMyMyVU);
        lzHtV.owktvLvb = (ImageView) view.findViewById(R.id.content_thumbnail_movie);
        lzHtV.ygu2r = (RelativeLayout) view.findViewById(R.id.content_thumbnail_layout_movie);
        lzHtV.fIz14cTt = (ProgressBar) view.findViewById(R.id.loading_movie);
        LinearLayout linearLayout2 = (LinearLayout) view.findViewById(R.id.movie_success_lyt);
        lzHtV.hykDcAq = linearLayout2;
        int i10 = iMyMyVU * 2;
        linearLayout2.setPadding(iMyMyVU, iMyMyVU, iMyMyVU, i10);
        LinearLayout linearLayout3 = (LinearLayout) view.findViewById(R.id.movie_payment_layout);
        lzHtV.ksKCnVS = linearLayout3;
        linearLayout3.setPadding(i10, i10, i10, i10);
        LinearLayout linearLayout4 = (LinearLayout) view.findViewById(R.id.movie_pending_or_failed_lyt);
        lzHtV.vBYu1 = linearLayout4;
        linearLayout4.setPadding(i10, i10, i10, i10);
        Button button = (Button) view.findViewById(R.id.try_again_btn);
        lzHtV.hk3cm = button;
        button.setOnClickListener(new AXWzg4r());
        TextView textView = (TextView) view.findViewById(R.id.movie_name);
        lzHtV.p5ixf7A = textView;
        textView.setPadding(0, iMyMyVU, 0, 0);
        TextView textView2 = (TextView) view.findViewById(R.id.failed_movie_name);
        lzHtV.mO2eijT = textView2;
        int i11 = iMyMyVU + iMyMyVU;
        textView2.setPadding(0, i11, 0, 0);
        lzHtV.kYt7w = (TextView) view.findViewById(R.id.failed_movie_date);
        lzHtV.eGN7m5 = (TextView) view.findViewById(R.id.failed_movie_date_suffix);
        lzHtV.kwniG = (TextView) view.findViewById(R.id.failed_movie_month);
        LinearLayout linearLayout5 = (LinearLayout) view.findViewById(R.id.failed_movie_date_lyt);
        lzHtV.i8UtiT = linearLayout5;
        int i12 = (iMyMyVU / 2) + iMyMyVU;
        linearLayout5.setPadding(0, i12, 0, i11);
        lzHtV.eeGvX4e = (TextView) view.findViewById(R.id.failed_movie_time);
        lzHtV.aaT6EaG = (TextView) view.findViewById(R.id.movie_duration);
        lzHtV.uGNMI = (TextView) view.findViewById(R.id.movie_need_help);
        lzHtV.pYrsb = (TextView) view.findViewById(R.id.movie_date);
        LinearLayout linearLayout6 = (LinearLayout) view.findViewById(R.id.movie_date_lyt);
        lzHtV.vY04b = linearLayout6;
        linearLayout6.setPadding(0, i12, 0, 0);
        lzHtV.lAA5v0F = (TextView) view.findViewById(R.id.movie_date_suffix);
        lzHtV.lLajV96G = (TextView) view.findViewById(R.id.movie_month);
        TextView textView3 = (TextView) view.findViewById(R.id.movie_time);
        lzHtV.t6NhO2 = textView3;
        textView3.setPadding(i11, 0, 0, 0);
        lzHtV.bbHLTg0 = (TextView) view.findViewById(R.id.movie_status_badge);
        TextView textView4 = (TextView) view.findViewById(R.id.movie_payment_txt);
        lzHtV.znIff = textView4;
        textView4.setPadding(0, iMyMyVU, 0, 0);
        TextView textView5 = (TextView) view.findViewById(R.id.direct_to_map);
        lzHtV.gUh8W = textView5;
        textView5.setPadding(iMyMyVU, iMyMyVU, 0, 0);
        TextView textView6 = (TextView) view.findViewById(R.id.cinema_name);
        lzHtV.kHUok5hr = textView6;
        textView6.setPadding(iMyMyVU, iMyMyVU, 0, 0);
        TextView textView7 = (TextView) view.findViewById(R.id.movie_audi);
        lzHtV.fxjjp3L = textView7;
        textView7.setPadding(iMyMyVU, i10, 0, i10);
        lzHtV.dQccS3 = (TextView) view.findViewById(R.id.movie_status_badge);
        TextView textView8 = (TextView) view.findViewById(R.id.movie_seats);
        lzHtV.zY0gbzI = textView8;
        textView8.setPadding(i10, i10, iMyMyVU, i10);
        TextView textView9 = (TextView) view.findViewById(R.id.ticket_breakdown);
        lzHtV.xaBTL6e = textView9;
        textView9.setPadding(0, iMyMyVU, 0, 0);
        LinearLayout linearLayout7 = (LinearLayout) view.findViewById(R.id.payment_lyt_1);
        lzHtV.q621agW = linearLayout7;
        linearLayout7.setPadding(0, iMyMyVU, 0, 0);
        LinearLayout linearLayout8 = (LinearLayout) view.findViewById(R.id.payment_lyt_2);
        lzHtV.wsnPLH = linearLayout8;
        linearLayout8.setPadding(0, iMyMyVU, 0, 0);
        LinearLayout linearLayout9 = (LinearLayout) view.findViewById(R.id.payment_lyt_3);
        lzHtV.mdZSo = linearLayout9;
        linearLayout9.setPadding(0, iMyMyVU, 0, 0);
        LinearLayout linearLayout10 = (LinearLayout) view.findViewById(R.id.payment_lyt_4);
        lzHtV.pRC4y = linearLayout10;
        linearLayout10.setPadding(0, iMyMyVU, 0, iMyMyVU);
        LinearLayout linearLayout11 = (LinearLayout) view.findViewById(R.id.movie_contact_us_lyt);
        lzHtV.hdY4U1I = linearLayout11;
        linearLayout11.setPadding(iMyMyVU, 0, iMyMyVU, 0);
        lzHtV.lRish = (TextView) view.findViewById(R.id.contact_customer_care_txt);
        lzHtV.vtWRdB6 = (TextView) view.findViewById(R.id.sub_total_value);
        lzHtV.rOicYIrx = (TextView) view.findViewById(R.id.total_value);
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(R.id.lyt_movie_total);
        lzHtV.aJzbOa5L = relativeLayout;
        relativeLayout.setPadding(0, iMyMyVU, 0, 0);
        lzHtV.cS1hSU = (TextView) view.findViewById(R.id.payment_value_1);
        lzHtV.hOufK = (TextView) view.findViewById(R.id.payment_value_2);
        lzHtV.m8rcW6 = (TextView) view.findViewById(R.id.payment_value_3);
        lzHtV.lJEvO = (TextView) view.findViewById(R.id.payment_value_4);
        TextView textView10 = (TextView) view.findViewById(R.id.cinema_address);
        lzHtV.nTsRtF9 = textView10;
        textView10.setPadding(iMyMyVU, 0, 0, 0);
        lzHtV.rJZoEBN = (TextView) view.findViewById(R.id.booking_id_value);
        TextView textView11 = (TextView) view.findViewById(R.id.paytm_booking_id);
        lzHtV.rGuJugJ = textView11;
        textView11.setPadding(0, iMyMyVU, 0, 0);
        LinearLayout linearLayout12 = (LinearLayout) view.findViewById(R.id.lyt_sub_total);
        lzHtV.n40GqHTQ = linearLayout12;
        linearLayout12.setPadding(0, iMyMyVU, 0, iMyMyVU);
        RelativeLayout relativeLayout2 = (RelativeLayout) view.findViewById(R.id.movie_success_desc_lyt);
        lzHtV.mpAwBV = relativeLayout2;
        relativeLayout2.setPadding(iMyMyVU, 0, 0, 0);
        RelativeLayout relativeLayout3 = (RelativeLayout) view.findViewById(R.id.movie_qr_code_lyt);
        lzHtV.ytuWpJ = relativeLayout3;
        relativeLayout3.setPadding(iMyMyVU, iMyMyVU * 3, 0, 0);
        RelativeLayout relativeLayout4 = (RelativeLayout) view.findViewById(R.id.movie_qr_lyt);
        lzHtV.xtQACAHT = relativeLayout4;
        relativeLayout4.setPadding(i10, 0, 0, 0);
        lzHtV.o8XBpFs = (TextView) view.findViewById(R.id.download_ticket);
        lzHtV.zqwV0 = (TextView) view.findViewById(R.id.movie_promo_text);
        lzHtV.ouycaSm = (TextView) view.findViewById(R.id.movie_promo_code_badge_text);
        lzHtV.jcL6PiUV = (TextView) view.findViewById(R.id.failed_movie_promo_text);
        lzHtV.ahxwvx7 = (TextView) view.findViewById(R.id.failed_movie_promo_code_badge_text);
        RelativeLayout relativeLayout5 = (RelativeLayout) view.findViewById(R.id.success_movie_promo_lyt);
        lzHtV.j7Fl83 = relativeLayout5;
        relativeLayout5.setVisibility(8);
        RelativeLayout relativeLayout6 = (RelativeLayout) view.findViewById(R.id.failed_movie_promo_lyt);
        lzHtV.ywA25jds = relativeLayout6;
        relativeLayout6.setVisibility(8);
        lzHtV.iH2Sq1o7 = (ImageView) view.findViewById(R.id.movie_ticket_bottom_lyt);
        lzHtV.jAMNa31d = (ImageView) view.findViewById(R.id.content_thumbnail_qr);
        lzHtV.mtvoSHYx = (RelativeLayout) view.findViewById(R.id.content_thumbnail_layout_qr);
        lzHtV.sVizei = (ProgressBar) view.findViewById(R.id.loading_qr);
        lzHtV.m7KrVcu = (ProgressBar) view.findViewById(R.id.movie_refress_loader);
        lzHtV.mnnFu = (TextView) view.findViewById(R.id.qr_desc_txt);
        LinearLayout linearLayout13 = (LinearLayout) view.findViewById(R.id.lyt_tax_info);
        lzHtV.vZ7b2 = linearLayout13;
        linearLayout13.setPadding(0, 0, 0, iMyMyVU);
    }

    public final boolean oOerG9Fl(CJROrderedCart cJROrderedCart) {
        if (cJROrderedCart.getProductDetail().getId() == 154435058) {
            return cJROrderedCart.getRechargeConfiguration().containsKey(this.eLTtT);
        }
        return false;
    }

    public final void oUtADv() {
        try {
            String str = GTMLoader.pGHyP().xaBTL6e() + p497q7.Bv3FS.eLbhX59K(this, true);
            if (str != null && !TextUtils.isEmpty(str) && URLUtil.isValidUrl(str)) {
                String strMK94T = net.one97.paytm.utils.PGzD6265.mK94T(getApplicationContext(), "PG page", "Summary Page");
                HashMap mapZgyCN88q = p497q7.LNd998w.zgyCN88q();
                if (p497q7.LNd998w.dhljW(this)) {
                    p601tl.LNd998w.aXYSYCVY(this, str, new D4KLUvX(), mapZgyCN88q, null, CJRCommonNetworkCall.MethodType.POST, strMK94T, new CJRHomePageV2(), CJRCommonNetworkCall.VerticalId.HOME, CJRCommonNetworkCall.UserFacing.SILENT).performNetworkRequest();
                    return;
                } else {
                    mfomz4e();
                    return;
                }
            }
            mfomz4e();
        } catch (Exception unused) {
            mfomz4e();
        }
    }

    public final void oc8Tbfa(RecyclerView recyclerView) {
        recyclerView.setVisibility(8);
    }

    public final boolean odvXYK9(long j10) {
        return GTMLoader.pGHyP().jdF33N().contains(Long.valueOf(j10));
    }

    public final String ofGNXQ6U(CJROrderedCart cJROrderedCart) {
        String statusText = cJROrderedCart.getStatusText();
        if (!TextUtils.isEmpty(cJROrderedCart.getName()) && cJROrderedCart.getName().equalsIgnoreCase(getString(R.string.paytm_gift_voucher))) {
            String status = cJROrderedCart.getStatus();
            if (cJROrderedCart.getRechargeConfiguration() != null) {
                String str = cJROrderedCart.getRechargeConfiguration().containsKey("name") ? cJROrderedCart.getRechargeConfiguration().get("name") : cJROrderedCart.getRechargeConfiguration().get(this.eLTtT);
                boolean zContainsKey = cJROrderedCart.getRechargeConfiguration().containsKey(this.eLTtT);
                if (!TextUtils.isEmpty(str) && status.equalsIgnoreCase("SUCCESS")) {
                    return !zContainsKey ? getString(R.string.gv_purchase_self) : getString(R.string.gv_success_sent_to, str);
                }
            }
        }
        return statusText;
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 3 && i11 == -1) {
            if (getIntent() != null && getIntent().getData() != null) {
                this.pJRO5 = getIntent().getData().getQueryParameter("url");
            }
            this.fuOP47Cb = p497q7.SFMiYa.ORDER_SUMMARY_DEEP_LINKING;
            rDW7xvU(this.pJRO5);
            return;
        }
        if (i10 == 2) {
            if (i11 == -1) {
                if (intent != null) {
                    String stringExtra = intent.hasExtra("order_id") ? intent.getStringExtra("order_id") : "";
                    if (!TextUtils.isEmpty(stringExtra)) {
                        this.cYUiV = stringExtra;
                    }
                }
            } else if (i11 == 0) {
                finish();
            }
            izYke();
        }
    }

    @Override // net.one97.paytm.CJROrderBaseActivity, net.one97.paytm.CJRActionBarBaseActivity, com.paytm.network.listener.PaytmCommonApiListener
    public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
        boolean z10;
        boolean z11;
        CJRAutomaticSubscriptionCheckModel cJRAutomaticSubscriptionCheckModel;
        CJROrderedCart cJROrderedCart;
        String isRoundTrip;
        if (isFinishing()) {
            return;
        }
        super.onApiSuccess(iJRPaytmDataModel);
        String paymentMethod = null;
        if (iJRPaytmDataModel instanceof CJROrderSummary) {
            this.fNlKEW8 = 0;
            CJROrderSummary cJROrderSummary = (CJROrderSummary) iJRPaytmDataModel;
            this.t6vEnjR = cJROrderSummary;
            if (cJROrderSummary.getOrderedCartList() == null || this.t6vEnjR.getOrderedCartList().isEmpty()) {
                z10 = false;
            } else {
                z10 = false;
                for (CJROrderedCart cJROrderedCart2 : this.t6vEnjR.getOrderedCartList()) {
                    if (Dg.MY3jR.zDWsfFRp(cJROrderedCart2)) {
                        Object metaDataResponse = cJROrderedCart2.getMetaDataResponse();
                        Gson gson = new Gson();
                        CJRBusOrderSummaryMetaDataResponse cJRBusOrderSummaryMetaDataResponse = (CJRBusOrderSummaryMetaDataResponse) gson.fromJson(gson.toJson(metaDataResponse), CJRBusOrderSummaryMetaDataResponse.class);
                        if (cJRBusOrderSummaryMetaDataResponse != null && (isRoundTrip = cJRBusOrderSummaryMetaDataResponse.getIsRoundTrip()) != null && isRoundTrip.equals("1.0")) {
                            z10 = true;
                        }
                    }
                }
            }
            if (z10 && !this.aDAs2Wj) {
                this.aDAs2Wj = true;
                this.yfybksym.setVisibility(8);
            }
            try {
                if (this.t6vEnjR != null && beUusN9Z() && (cJROrderedCart = this.t6vEnjR.getOrderedCartList().get(0)) != null && pZi0n(this.t6vEnjR) && eg2JS(cJROrderedCart) && !TextUtils.isEmpty(this.fuOP47Cb) && (this.fuOP47Cb.equalsIgnoreCase("Payment") || this.fuOP47Cb.equalsIgnoreCase(p497q7.SFMiYa.PAYTM_AUTOMATIC))) {
                    CJRRecentsLazyLoader.INSTANCE.eszJ2B0a(getApplicationContext());
                }
            } catch (Exception e10) {
                Ac.HicDZW.zDWsfFRp(e10);
            }
            if (this.zHXKq7 && (cJRAutomaticSubscriptionCheckModel = this.nZA6mbkU) != null) {
                qi41xwp(cJRAutomaticSubscriptionCheckModel);
            }
            try {
                z11 = "storefront_view".equalsIgnoreCase((String) ((Map) this.t6vEnjR.getOrderedCartList().get(0).getMetaDataResponse()).get(p497q7.SFMiYa.POST_ORDER_VIEW_TYPE)) && "Payment".equalsIgnoreCase(this.fuOP47Cb);
            } catch (Exception e11) {
                Ac.HicDZW.zDWsfFRp(e11);
            }
            if (z11) {
                vpxfL5(this.t6vEnjR);
            }
            ag50RLn1();
            if (this.pWVfDNv) {
                xPVGQCf();
                findViewById(R.id.queries_clarifications).setVisibility(0);
                findViewById(R.id.img_contact_us).setVisibility(0);
            } else {
                CJROrderSummary cJROrderSummary2 = this.t6vEnjR;
                if (cJROrderSummary2 == null || cJROrderSummary2.getOrderedCartList() == null || this.t6vEnjR.getOrderedCartList().size() != 1) {
                    findViewById(R.id.contact_us_container).setVisibility(0);
                    findViewById(R.id.need_help_header_layout).setOnClickListener(new XbU7b());
                } else {
                    findViewById(R.id.contact_us_container).setVisibility(0);
                }
            }
            net.one97.paytm.gtm.LNd998w.vY04b(this.t6vEnjR, this.v89owQ, this);
            vl34YdT(this.t6vEnjR);
            removeProgressDialog();
            try {
                CJROrderSummary cJROrderSummary3 = this.t6vEnjR;
                if (cJROrderSummary3 != null) {
                    if (!this.fl0uGCpi) {
                        this.fl0uGCpi = true;
                    }
                    this.cYUiV = cJROrderSummary3.getId();
                    String str = this.fuOP47Cb;
                    if (str != null && !str.equalsIgnoreCase("Payment")) {
                        if (rXpArQh()) {
                            Sf.Bv3FS.eszJ2B0a.ivfTYNl(this.cYUiV);
                            finish();
                        }
                        qkT1Yev();
                    } else if (ddYrw()) {
                        mlp5Ez();
                        qkT1Yev();
                    } else if (o1ATe()) {
                        qkT1Yev();
                    } else if (this.qg4zObi && gwhB7FAW()) {
                        qkT1Yev();
                        xK57Pq();
                    } else if (this.baCZg) {
                        qkT1Yev();
                    }
                    if (lKnpM7O()) {
                        kMsy29Bg(this.t6vEnjR, this.yhZm6, this.zECWbFJ, this.zQo6G);
                    }
                } else {
                    findViewById(R.id.summary_progress_bar).setVisibility(8);
                }
            } catch (Exception e12) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e12.getMessage();
                }
            }
            if (gkH7cc5() && hRM5qm3()) {
                CJRInAppNotificationGenerator.aXYSYCVY(getApplicationContext(), 10);
                if (!TextUtils.isEmpty(this.fuOP47Cb) && this.fuOP47Cb.equalsIgnoreCase("Payment")) {
                    ngrMjD(this.t6vEnjR.getOrderStatus(), this.cYUiV);
                }
            }
            if (gkH7cc5() && pZi0n(this.t6vEnjR) && this.fuOP47Cb.equalsIgnoreCase("Payment")) {
                for (CJROrderSummaryPayment cJROrderSummaryPayment : this.t6vEnjR.getPaymentInfo()) {
                    if (!TextUtils.isEmpty(cJROrderSummaryPayment.getPaymentMethod())) {
                        paymentMethod = cJROrderSummaryPayment.getPaymentMethod();
                    }
                    zM4BwO6(paymentMethod);
                }
            }
            fXhhr6w(this.t6vEnjR);
            return;
        }
        if (iJRPaytmDataModel instanceof CJROrderedCart) {
            CJROrderedCart cJROrderedCart3 = (CJROrderedCart) iJRPaytmDataModel;
            if (cJROrderedCart3 != null && cJROrderedCart3.getVersion() < this.k1LND7E1) {
                zxMefF8u(cJROrderedCart3);
            }
            removeProgressDialog();
            return;
        }
        if (iJRPaytmDataModel instanceof CJRActionResponse) {
            hb3ZhO((CJRActionResponse) iJRPaytmDataModel, false);
            return;
        }
        if (iJRPaytmDataModel instanceof CJRContingency) {
            CJRContingency cJRContingency = (CJRContingency) iJRPaytmDataModel;
            if (cJRContingency == null || !cJRContingency.getStatus()) {
                return;
            }
            Intent intent = new Intent(this, (Class<?>) AJRWebViewActivity.class);
            intent.putExtra("url", cJRContingency.getUrl());
            intent.putExtra("title", cJRContingency.getMessage());
            intent.putExtra("From", "Contingency");
            intent.putExtra("Close", cJRContingency.getClose());
            startActivity(intent);
            if (cJRContingency.getClose()) {
                return;
            }
            finish();
            return;
        }
        if (iJRPaytmDataModel instanceof CJRRechargeCart) {
            removeProgressDialog();
            CJRRechargeCart cJRRechargeCart = (CJRRechargeCart) iJRPaytmDataModel;
            try {
                net.one97.paytm.gtm.LNd998w.k3b39g5(cJRRechargeCart.getCart().getCartItems().get(0), this, cJRRechargeCart.getCart().getCartItems().get(0).getCategoryPathForGTM(), Ac.RFQ3AA8.GTM_KEY_SCREEN_CART_SCREEN);
            } catch (Exception e13) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e13.getMessage();
                }
            }
            if (cJRRechargeCart.getCartStatus() == null || !cJRRechargeCart.getCartStatus().getResult().equalsIgnoreCase("SUCCESS") || i2VlO(cJRRechargeCart)) {
                zrwc2M8();
                String string = getResources().getString(R.string.network_error_message);
                if (cJRRechargeCart.getCartStatus() != null && cJRRechargeCart.getCartStatus().getMessage() != null && cJRRechargeCart.getCartStatus().getMessage().getMessage() != null && cJRRechargeCart.getCartStatus().getMessage().getMessage().trim().length() > 0) {
                    string = cJRRechargeCart.getCartStatus().getMessage().getMessage();
                }
                String string2 = getResources().getString(R.string.network_error_heading);
                if (cJRRechargeCart.getCartStatus() != null && cJRRechargeCart.getCartStatus().getMessage() != null && cJRRechargeCart.getCartStatus().getMessage().getTitle() != null && cJRRechargeCart.getCartStatus().getMessage().getTitle().trim().length() > 0) {
                    string2 = cJRRechargeCart.getCartStatus().getMessage().getTitle();
                }
                p497q7.Lx1jI.iu8f9oI(this, string2, string);
                return;
            }
            String str2 = this.fhuc3;
            if (str2 != null && !TextUtils.isEmpty(str2)) {
                t5MTdd(cJRRechargeCart.getCart().getCartItems().get(0).getProductId(), true);
                return;
            }
            zrwc2M8();
            removeProgressDialog();
            try {
                zrwc2M8();
                removeProgressDialog();
                Ac.HicDZW.eLbhX59K("mRepeatRetryUrl is null or empty");
                Ac.HicDZW.eLbhX59K("Cart Item Data - Cart: " + new Gson().toJson(cJRRechargeCart));
                Ac.HicDZW.zDWsfFRp(new IllegalAccessError("Coupons Activity has been removed."));
                return;
            } catch (Exception e14) {
                Ac.HicDZW.zDWsfFRp(e14);
                return;
            }
        }
        if (iJRPaytmDataModel instanceof CJRStatus) {
            this.idA9qq = (CJRStatus) iJRPaytmDataModel;
            removeProgressDialog();
            this.lCjgB6Qn = true;
            return;
        }
        if (iJRPaytmDataModel instanceof CJRLedger) {
            CJRLedger cJRLedger = (CJRLedger) iJRPaytmDataModel;
            if (cJRLedger != null) {
                ydWkWRd(cJRLedger);
                return;
            }
            return;
        }
        if (iJRPaytmDataModel instanceof CJRPGTokenList) {
            uzOFe9((CJRPGTokenList) iJRPaytmDataModel);
            return;
        }
        if (iJRPaytmDataModel instanceof CJRLedgerResponse) {
            removeProgressDialog();
            wes11E((CJRLedgerResponse) iJRPaytmDataModel);
            if (this.aIDER) {
                uIJsixdt(this.cYUiV);
                this.aIDER = false;
                return;
            }
            return;
        }
        if (iJRPaytmDataModel instanceof CJRRechargePayment) {
            CJRRechargePayment cJRRechargePayment = (CJRRechargePayment) iJRPaytmDataModel;
            removeProgressDialog();
            if (cJRRechargePayment.getStatus() != null && cJRRechargePayment.getStatus().equalsIgnoreCase("SUCCESS")) {
                Intent intent2 = new Intent(this, (Class<?>) AJRRechargePaymentActivity.class);
                intent2.putExtra("Recharge_Payment_info", cJRRechargePayment);
                intent2.putExtra("From", "Recharge");
                intent2.putExtra(p497q7.SFMiYa.EXTRA_INTENT_REFERRAL_SOURCE, this.jbJcSKo);
                removeProgressDialog();
                startActivity(intent2);
                return;
            }
            removeProgressDialog();
            if (cJRRechargePayment.getCode() == 401) {
                v8p4FNN(null);
                return;
            } else {
                if (cJRRechargePayment.getError() != null) {
                    p497q7.Lx1jI.iu8f9oI(this, cJRRechargePayment.getError().getTitle(), cJRRechargePayment.getError().getMessage());
                    return;
                }
                return;
            }
        }
        if (iJRPaytmDataModel instanceof CJROrderSummarySellarRating) {
            CJROrderSummarySellarRating cJROrderSummarySellarRating = (CJROrderSummarySellarRating) iJRPaytmDataModel;
            if (cJROrderSummarySellarRating != null) {
                fwqBfA(cJROrderSummarySellarRating.getSellarRatingModel(), p497q7.SFMiYa.ORDER_SUMMARY_IS_FROM_API);
                return;
            }
            return;
        }
        if (iJRPaytmDataModel instanceof CJRHotelCarouselModel) {
            this.dq5uT66 = true;
            tfU2Um2C((CJRHotelCarouselModel) iJRPaytmDataModel);
            return;
        }
        if (iJRPaytmDataModel instanceof CJRStoreFrontBanners) {
            this.eYV4OT = (CJRStoreFrontBanners) iJRPaytmDataModel;
            ot8ywK(c6hwpH());
            return;
        }
        if (iJRPaytmDataModel instanceof CJRSellerRatingList) {
            CJRSellerRatingList cJRSellerRatingList = (CJRSellerRatingList) iJRPaytmDataModel;
            if (cJRSellerRatingList == null || cJRSellerRatingList.getRatingList() == null || cJRSellerRatingList.getRatingList().size() <= 0) {
                return;
            }
            twGkNBv(cJRSellerRatingList.getRatingList().get(0));
            return;
        }
        if (iJRPaytmDataModel instanceof CJRReplacementResponse) {
            CJRReplacementResponse cJRReplacementResponse = (CJRReplacementResponse) iJRPaytmDataModel;
            removeProgressDialog();
            zrwc2M8();
            if (nLAgXRtO(cJRReplacementResponse)) {
                w9iRcFks(cJRReplacementResponse);
            } else {
                p497q7.Lx1jI.iu8f9oI(this, getResources().getString(R.string.replacement_validate_error_heading), getResources().getString(R.string.replacement_validate_error_message));
            }
            this.lF33E = null;
            return;
        }
        if (iJRPaytmDataModel instanceof CJRNpsTrackingResponse) {
            removeProgressDialog();
            pkC1aPfm((CJRNpsTrackingResponse) iJRPaytmDataModel);
            findViewById(R.id.nps_capture_lyt).setVisibility(8);
        } else if (iJRPaytmDataModel instanceof CJRAutomaticSubscriptionCheckModel) {
            removeProgressDialog();
            this.nZA6mbkU = (CJRAutomaticSubscriptionCheckModel) iJRPaytmDataModel;
            if (!beUusN9Z() || this.zHXKq7) {
                qi41xwp(this.nZA6mbkU);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.need_help_header_layout) {
            return;
        }
        if (!b4iD7lts()) {
            if (yxMZMDE()) {
                bU6Itg(0);
                return;
            } else if (this.dtqdTx) {
                dOa1Vk(this.verQq);
                return;
            } else {
                f5ULtAb();
                return;
            }
        }
        if (!p497q7.LNd998w.dhljW(this)) {
            p497q7.Lx1jI.iu8f9oI(this, getString(R.string.no_connection), getString(R.string.no_internet_message));
            return;
        }
        if (SystemClock.elapsedRealtime() - this.hKDYFgjB < 1000) {
            return;
        }
        this.hKDYFgjB = SystemClock.elapsedRealtime();
        CJROrderedCart cJROrderedCart = this.t6vEnjR.getOrderedCartList().get(0);
        cJROrderedCart.setOrderId(this.t6vEnjR.getId());
        show();
        Bundle bundle = new Bundle();
        bundle.putSerializable("intent_extra_cst_order_item", cJROrderedCart);
        net.one97.paytm.deeplink.AAnYcst.q1ORKN(this, bundle, this);
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.content_frame);
        this.dNE3s = frameLayout;
        frameLayout.addView(getLayoutInflater().inflate(R.layout.order_summary_base_lyt, (ViewGroup) null));
        qfNLGfG(true);
        utI2b6(false);
        initializeViews();
        this.d2pAT = (RelativeLayout) findViewById(R.id.scroll_view);
        this.cb8NZGY = (LinearLayout) findViewById(R.id.home_lyt_container);
        this.mC2esWGU = (LinearLayout) findViewById(R.id.rtb_btn_lyt);
        this.eeNMl = (ViewGroup) findViewById(R.id.lyt_container_active_tickets);
        this.qOG2riO = getLayoutInflater();
        this.fuOP47Cb = getIntent().getStringExtra("From");
        if (getIntent().hasExtra(p497q7.SFMiYa.TYPE_GOLD_IS_BUY_FLOW)) {
            this.r3XKhbvb = getIntent().getBooleanExtra(p497q7.SFMiYa.TYPE_GOLD_IS_BUY_FLOW, false);
        }
        this.cYUiV = getIntent().getStringExtra("order_id");
        this.fUgw8K = getIntent().getBooleanExtra("Recharge", false);
        this.oXeC8 = (CJRParcelTrackingInfo) getIntent().getParcelableExtra("tracking_info");
        if (getIntent().hasExtra(p497q7.SFMiYa.INTENT_CART)) {
            this.vjNfR5j = (CJRRechargeCart) getIntent().getSerializableExtra(p497q7.SFMiYa.INTENT_CART);
        }
        this.pWVfDNv = getIntent().getBooleanExtra(p497q7.SFMiYa.INTENT_EXTRA_IS_FROM_BUS_TICKET, false);
        this.gTWZq6s = getIntent().getBooleanExtra("isEducationVertical", false);
        this.f6F84m = getIntent().getBooleanExtra(p497q7.SFMiYa.INTENT_EXTRA_IS_FROM_CONTACT_US, false);
        if (getIntent().hasExtra("intent_extra_wallet_paytm_assist_gtmevents")) {
            this.v89owQ = (Mxizm49z) getIntent().getSerializableExtra("intent_extra_wallet_paytm_assist_gtmevents");
        }
        try {
            this.jbJcSKo = getIntent().getStringExtra(p497q7.SFMiYa.EXTRA_INTENT_REFERRAL_SOURCE);
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
        if (getIntent() != null && getIntent().hasExtra(p497q7.SFMiYa.PARAM_TAB_NAME)) {
            this.zECWbFJ = getIntent().getStringExtra(p497q7.SFMiYa.PARAM_TAB_NAME);
        }
        if (getIntent() != null && getIntent().hasExtra("origin")) {
            this.zQo6G = getIntent().getStringExtra("origin");
        }
        if (getIntent() != null && getIntent().hasExtra("product_id")) {
            this.yhZm6 = getIntent().getStringExtra("product_id");
        }
        sRtu3PUY();
        getIntent().getBooleanExtra(p497q7.SFMiYa.ADD_TO_PAYTM_CASH, false);
        if (TextUtils.isEmpty(this.fuOP47Cb) || !(this.fuOP47Cb.equalsIgnoreCase("Payment") || this.fuOP47Cb.equalsIgnoreCase(p497q7.SFMiYa.PAYTM_AUTOMATIC))) {
            setTitle(getResources().getString(R.string.order_history_title_txt));
        } else {
            setTitle(getResources().getString(R.string.order_summary_title_txt));
        }
        bAWPvA();
        this.vuQglJb = false;
        int iF4bPf = p497q7.LNd998w.f4bPf(this);
        this.gPR8wSDL = iF4bPf;
        this.kNsovV = iF4bPf / 2;
        this.s7zrvy2V = (ProgressBar) findViewById(R.id.rtb_buttons_loader);
        this.z8FYmQ = (RelativeLayout) findViewById(R.id.next_page_loading_progress);
        FrameLayout frameLayout2 = (FrameLayout) findViewById(R.id.book_return_ticket_lyt);
        this.yfybksym = frameLayout2;
        frameLayout2.setOnClickListener(new DrXCNOo9());
        Button button = (Button) findViewById(R.id.book_return_ticket_btn);
        this.loUCr = button;
        button.setOnClickListener(new KpPYc30());
        ImageView imageView = (ImageView) findViewById(R.id.book_return_ticket_close_btn);
        this.ut8kMkOs = imageView;
        imageView.setOnClickListener(new BcXKTU());
        lZ5kd();
        yUyMZu();
        net.one97.paytm.DrXCNOo9 drXCNOo9 = new net.one97.paytm.DrXCNOo9(getApplicationContext());
        this.mOqPmzTu = drXCNOo9;
        drXCNOo9.ivfTYNl(this);
        this.tGEOvI2 = (Map) getIntent().getSerializableExtra(p497q7.SFMiYa.RECHARGE_GA_DATA_FOR_SUMMARY);
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        try {
            Timer timer = this.catQJwg;
            if (timer != null) {
                timer.cancel();
                this.catQJwg.purge();
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        if (adapterView instanceof CJRHorizontalListView) {
            CJRHomePageItem cJRHomePageItem = (CJRHomePageItem) ((CJRHorizontalListView) adapterView).getItemAtPosition(i10);
            String uRLType = cJRHomePageItem.getURLType();
            if (uRLType != null) {
                tEbMphw(uRLType, cJRHomePageItem, null, i10, uRLType.equalsIgnoreCase("product") ? this.kZTVc.getParentListForItem("row", cJRHomePageItem) : null, false, "summary");
            }
            uRLType.equalsIgnoreCase("product");
            return;
        }
        if (adapterView instanceof ExpandableHeightListView) {
            CJRHomePageItem cJRHomePageItem2 = (CJRHomePageItem) ((ExpandableHeightListView) adapterView).getItemAtPosition(i10);
            CJRCatalogItem cJRCatalogItem = new CJRCatalogItem();
            cJRCatalogItem.setName(cJRHomePageItem2.getName());
            cJRCatalogItem.setUrl(cJRHomePageItem2.getURL());
            cJRCatalogItem.setImageIconUrl(cJRHomePageItem2.getImageUrl());
            cJRCatalogItem.setURLType(cJRHomePageItem2.getURLType());
            cJRCatalogItem.setImageData(cJRHomePageItem2.getURL());
            cJRCatalogItem.setBrand(cJRHomePageItem2.getBrand());
            tEbMphw(cJRHomePageItem2.getURLType(), cJRHomePageItem2, null, i10, null, false, "summary");
        }
    }

    public void onMailAtPaytmClicked(View view) {
        pgvA2PRh();
        HashMap map = new HashMap();
        map.put("screenName", "/order history page");
        map.put("contact_us_current_screen_type", "order_hostory");
        net.one97.paytm.gtm.LNd998w.jwHWK("contact_us_clicked", map, this);
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        removeProgressDialog();
        qxaeMne0();
        try {
            unregisterReceiver(this.zqnm7T);
        } catch (IllegalArgumentException | RuntimeException unused) {
        }
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        setSearchButtonVisibility(false);
        setEditViewVisibility(false);
        String str = this.fuOP47Cb;
        if (str != null && str.equalsIgnoreCase(p497q7.SFMiYa.ORDER_SUMMARY_DEEP_LINKING)) {
            setNotificationViewVisibility(false);
        }
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i10, strArr, iArr);
        if (i10 == 56) {
            if (p497q7.VX4rr.q1ORKN(iArr)) {
                if (this.bHQIPFRl != null) {
                    ybuvckV();
                }
            } else {
                if (p497q7.VX4rr.qLLw0g(strArr, iArr, "android.permission.WRITE_EXTERNAL_STORAGE", this) == 1) {
                    return;
                }
                wvlgD(true);
            }
        }
    }

    @Override // Ml.XbU7b
    public void onResponse(IJRPaytmDataModel iJRPaytmDataModel) {
        if (iJRPaytmDataModel instanceof CJRActionResponse) {
            hb3ZhO((CJRActionResponse) iJRPaytmDataModel, true);
        }
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.jMJwZ) {
            this.jMJwZ = false;
            izYke();
        }
        zrwc2M8();
    }

    @Override // net.one97.paytm.CJROrderBaseActivity, net.one97.paytm.CJRActionBarBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        net.one97.paytm.widget.LksRT6.osx7Pl0E(getApplicationContext());
        boolean zMK94T = GTMLoader.pGHyP().mK94T("disableAppIndexing", false);
        boolean zMK94T2 = GTMLoader.pGHyP().mK94T("disableAppActions", false);
        if (zMK94T) {
            p399n.RFQ3AA8.eszJ2B0a(this).aXYSYCVY(((n.GU39Hcg.MY3jR) ((n.GU39Hcg.MY3jR) ((n.GU39Hcg.MY3jR) new n.GU39Hcg.MY3jR().zDWsfFRp(this.iQdQxA)).eLbhX59K(getString(R.string.app_name))).ivfTYNl("android-app://net.one97.paytm/paytmgn/paytm.com/homepage")).eszJ2B0a());
        }
        if (zMK94T2) {
            p399n.W7Cnq5.aXYSYCVY(this).eLbhX59K(p430o.MY3jR.eszJ2B0a(this.iQdQxA, "android-app://net.one97.paytm/paytmgn/paytm.com/homepage"));
        }
    }

    @Override // net.one97.paytm.CJROrderBaseActivity, net.one97.paytm.CJRActionBarBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        if (GTMLoader.pGHyP().mK94T("disableAppActions", false)) {
            p399n.W7Cnq5.aXYSYCVY(this).eszJ2B0a(p430o.MY3jR.eszJ2B0a(this.iQdQxA, "android-app://net.one97.paytm/paytmgn/paytm.com/homepage"));
        }
        super.onStop();
    }

    public void ot8ywK(CJRFlightOffer cJRFlightOffer) {
        if (cJRFlightOffer == null || cJRFlightOffer.getmOffers() == null || cJRFlightOffer.getmOffers().getmOfferDetails() == null) {
            return;
        }
        try {
            FjjWA4N fjjWA4N = new FjjWA4N();
            CJROffersDetails cJROffersDetails = null;
            for (int i10 = 0; i10 < cJRFlightOffer.getmOffers().getmOfferDetails().size(); i10++) {
                if (cJRFlightOffer.getmOffers().getmOfferDetails().get(i10) != null && cJRFlightOffer.getmOffers().getmOfferDetails().get(i10).getmOfferItems().size() > 0 && cJRFlightOffer.getmOffers().getmOfferDetails() != null && cJRFlightOffer.getmOffers().getmOfferDetails().size() > 0 && cJRFlightOffer.getmOffers().getmOfferDetails().get(i10).getmOfferItems() != null && cJRFlightOffer.getmOffers().getmOfferDetails().get(i10).getmOfferItems() != null && cJRFlightOffer.getmOffers().getmOfferDetails().get(i10).getmOfferItems().size() > 0) {
                    cJROffersDetails = cJRFlightOffer.getmOffers().getmOfferDetails().get(i10);
                }
            }
            if (cJROffersDetails != null) {
                eQJA4mG(fjjWA4N, cJROffersDetails);
            } else {
                fjjWA4N.eszJ2B0a.setVisibility(8);
            }
        } catch (Exception unused) {
        }
    }

    public final void p5haE(LzHtV lzHtV, CJROrderedCart cJROrderedCart, TextView textView) {
        boolean z10;
        CJROrderSummaryProductDetail productDetail = cJROrderedCart.getProductDetail();
        CJROrderSummaryAction tapAction = cJROrderedCart.getTapAction();
        boolean z11 = true;
        if (TextUtils.isEmpty(cJROrderedCart.getPromoText()) || TextUtils.isEmpty(cJROrderedCart.getPromoText().trim()) || cJROrderedCart.getPromoCode() == null || TextUtils.isEmpty(cJROrderedCart.getPromoCode()) || ddYrw()) {
            lzHtV.rtsRj.setVisibility(8);
            z10 = false;
        } else {
            lzHtV.zPJpxWz.setText(cJROrderedCart.getPromoCode());
            lzHtV.rjljd6i.setText(cJROrderedCart.getPromoText());
            lzHtV.rtsRj.setVisibility(0);
            z10 = true;
        }
        if (ddYrw()) {
            lzHtV.rtsRj.setVisibility(8);
        }
        if (productDetail == null || TextUtils.isEmpty(productDetail.getPromoText()) || TextUtils.isEmpty(productDetail.getPromoText().trim())) {
            lzHtV.jAM6dcNA.setVisibility(8);
            z11 = z10;
        } else {
            lzHtV.qLLw0g.setText(productDetail.getPromoText());
            lzHtV.jAM6dcNA.setVisibility(0);
            if (!ddYrw()) {
                lzHtV.g6RGH0.setVisibility(0);
            }
        }
        if (tapAction == null && cJROrderedCart.getAction() == null && cJROrderedCart.getTapActions() == null && TextUtils.isEmpty(cJROrderedCart.getTapActionMessage()) && !z11) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.arrow_up, 0);
        }
        if (tapAction == null || TextUtils.isEmpty(tapAction.getMessage())) {
            lzHtV.q1ORKN.setVisibility(8);
        } else {
            lzHtV.q1ORKN.setText(tapAction.getMessage());
            lzHtV.q1ORKN.setVisibility(0);
        }
        textView.setOnClickListener(new ZnYtB8l(lzHtV, textView));
    }

    @Override // net.one97.paytm.DrXCNOo9.RFQ3AA8
    public void pCNha(CJROrderSummarySellarRating cJROrderSummarySellarRating) {
        if (cJROrderSummarySellarRating != null) {
            fwqBfA(cJROrderSummarySellarRating.getSellarRatingModel(), p497q7.SFMiYa.ORDER_SUMMARY_IS_FROM_CACHE);
        }
    }

    public final void pI1P8L2(Map map) {
        if (map != null) {
            try {
                if (map.containsKey(p497q7.SFMiYa.MOVIE_SUMMARY_MOVIE_CINEMA_NAME) && map.containsKey(p497q7.SFMiYa.MOVIE_SUMMARY_MOVIE_CINEMA_ID)) {
                    C6.AAnYcst aAnYcstAXYSYCVY = net.one97.paytm.utils.CPitRVD.aXYSYCVY(getApplicationContext());
                    aAnYcstAXYSYCVY.wtGiK9b(p497q7.SFMiYa.MOVIES_CACHED_CINEMA_ID, (String) map.get(p497q7.SFMiYa.MOVIE_SUMMARY_MOVIE_CINEMA_ID), true);
                    aAnYcstAXYSYCVY.wtGiK9b(p497q7.SFMiYa.MOVIES_CACHED_CINEMA_NAME, (String) map.get(p497q7.SFMiYa.MOVIE_SUMMARY_MOVIE_CINEMA_NAME), true);
                }
            } catch (Exception e10) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                }
            }
        }
    }

    public void pRUK4fGj(ImageView imageView, String str, Boolean bool, Boolean bool2) {
        if (!bool.booleanValue() && !bool2.booleanValue()) {
            imageView.setImageResource(R.drawable.status_flow_normal);
            return;
        }
        if (bool.booleanValue()) {
            imageView.setImageResource(R.drawable.round_grey_button);
            return;
        }
        if (str != null && !bool.booleanValue() && str.equalsIgnoreCase(p497q7.SFMiYa.ORDER_SUMMARY_STATUS_COLOR_RED) && bool2.booleanValue()) {
            imageView.setImageResource(R.drawable.status_flow_cancel);
        } else if (bool.booleanValue() || !bool2.booleanValue()) {
            imageView.setImageResource(R.drawable.status_flow_final);
        } else {
            imageView.setImageResource(R.drawable.status_flow_final);
        }
    }

    public final void pZBMPZgl() {
        findViewById(R.id.lyt_address_details).setVisibility(8);
        CJRAddress shippingAddress = this.t6vEnjR.getShippingAddress();
        if (!this.t6vEnjR.getNeedShipping() || shippingAddress == null) {
            findViewById(R.id.lyt_address_confirmation).setVisibility(8);
            return;
        }
        TextView textView = (TextView) findViewById(R.id.txt_address_confirmation);
        findViewById(R.id.lyt_address_confirmation).setVisibility(0);
        findViewById(R.id.sep_2).setVisibility(0);
        zVmLcR(textView, shippingAddress);
        if (TextUtils.isEmpty(textView.getText())) {
            findViewById(R.id.lyt_address_confirmation).setVisibility(8);
        }
    }

    public boolean pZi0n(CJROrderSummary cJROrderSummary) {
        return "SUCCESS".equalsIgnoreCase(cJROrderSummary.getPaymentStatus()) || cJROrderSummary.getOrderStatus() == 2;
    }

    public final void pgvA2PRh() {
        if (this.t6vEnjR != null) {
            this.v8p4FNN = new ArrayList();
            this.xcLzV = new ArrayList();
            for (int i10 = 0; i10 < this.t6vEnjR.getOrderedCartList().size(); i10++) {
                this.v8p4FNN.add(this.t6vEnjR.getOrderedCartList().get(i10).getName());
                this.xcLzV.add(this.t6vEnjR.getOrderedCartList().get(i10).getName());
            }
            if (yxMZMDE() && this.t6vEnjR.getOrderedCartList() != null && this.t6vEnjR.getOrderedCartList().size() == 1) {
                bU6Itg(0);
            } else {
                wsyZI(this.t6vEnjR);
            }
        }
    }

    public final String pjQhqb(String str, String str2) {
        Date date;
        SimpleDateFormat simpleDateFormat;
        if (str == null || str.trim().length() <= 0) {
            return "";
        }
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        simpleDateFormat2.setTimeZone(TimeZone.getTimeZone(p497q7.SFMiYa.ORDER_SUMMARY_TIME_ZONE_FORMAT));
        try {
            date = simpleDateFormat2.parse(str);
        } catch (ParseException e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
            date = null;
        }
        if (!str2.equalsIgnoreCase(p497q7.SFMiYa.ORDER_SUMMARY_STATUS_FLOW)) {
            simpleDateFormat = new SimpleDateFormat(p497q7.SFMiYa.ORDER_SUMMARY_STATUS_FLOW_DATE_FORMAT);
        } else if (str2.equalsIgnoreCase(p497q7.SFMiYa.FS_NAME_TICKETS)) {
            simpleDateFormat = new SimpleDateFormat(p497q7.SFMiYa.ORDER_SUMMARY_BUS_TICKETS_DATE_FORMAT);
        } else {
            simpleDateFormat = str2.equalsIgnoreCase(p497q7.SFMiYa.FS_NAME_TICKETS) ? new SimpleDateFormat("dd MMM yy") : new SimpleDateFormat(p497q7.SFMiYa.ORDER_SUMMARY_COMMON_DATE_FORMAT);
        }
        simpleDateFormat.setTimeZone(TimeZone.getDefault());
        String str3 = simpleDateFormat.format(date);
        if (TextUtils.isEmpty(str3)) {
            return str;
        }
        return !str2.equalsIgnoreCase(p497q7.SFMiYa.ORDER_SUMMARY_STATUS_FLOW) ? str3.replace(Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, ", ") : str3;
    }

    public void pkC1aPfm(CJRNpsTrackingResponse cJRNpsTrackingResponse) {
        if (cJRNpsTrackingResponse == null || cJRNpsTrackingResponse.getMessage() == null) {
            return;
        }
        View viewInflate = getLayoutInflater().inflate(R.layout.sellar_rating_custom_toast, (ViewGroup) findViewById(R.id.sellar_rating_custom_toast_lyt));
        ((TextView) viewInflate.findViewById(R.id.toast_msg)).setText(cJRNpsTrackingResponse.getMessage());
        Toast toast = new Toast(this);
        toast.setDuration(0);
        toast.setGravity(17, 0, 0);
        toast.setView(viewInflate);
        toast.show();
    }

    public final void pl75G(String str, CJROrderedCart cJROrderedCart, String str2) {
        try {
            String thumbnail = cJROrderedCart.getProductDetail().getThumbnail();
            Intent intent = new Intent(this, (Class<?>) AJRPaytmAutomaticConfirmActivity.class);
            CJROrderSummaryProductDetail productDetail = cJROrderedCart.getProductDetail();
            if (productDetail != null && productDetail.getVertical() != null) {
                if (productDetail.getVertical().equalsIgnoreCase(getResources().getString(R.string.fs_name_recharge))) {
                    if (!TextUtils.isEmpty(cJROrderedCart.getRechargeNumber()) && cJROrderedCart.getRechargeNumber() != null) {
                        intent.putExtra("recharge_number", cJROrderedCart.getRechargeNumber());
                    }
                    if (!TextUtils.isEmpty(cJROrderedCart.getRechargePrice()) && cJROrderedCart.getRechargePrice() != null) {
                        intent.putExtra("price", cJROrderedCart.getRechargePrice());
                    }
                } else if (productDetail.getVertical().equalsIgnoreCase(getResources().getString(R.string.fs_name_wallet))) {
                    intent.putExtra("price", str2);
                }
            }
            intent.putExtra("duration", str);
            intent.putExtra(p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE, qYChtxHu(str));
            if (!TextUtils.isEmpty(thumbnail)) {
                intent.putExtra(p497q7.SFMiYa.AUTOMATIC_RECHARGE_OPERATOR_URL, thumbnail);
            }
            intent.putExtra("cart", cJROrderedCart);
            if (!TextUtils.isEmpty(cJROrderedCart.getName())) {
                intent.putExtra(p497q7.SFMiYa.AUTOMATIC_NAME, cJROrderedCart.getName());
            }
            startActivity(intent);
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public final void q1zfXxSh() {
        try {
            net.one97.paytm.gtm.LNd998w.rD35B(Ac.RFQ3AA8.GTM_EVENT_MOVIE_PAYMENT_SUCCESSFUL, this);
            String strEHqOrL0f = eHqOrL0f();
            if (TextUtils.isEmpty(strEHqOrL0f) || !strEHqOrL0f.equalsIgnoreCase("SUCCESS")) {
                return;
            }
            wPa3aKv();
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public final void q4v0tnx() {
        int iMyMyVU = p497q7.LNd998w.myMyVU(this);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.show_order_details_lyt);
        relativeLayout.setPadding(iMyMyVU, iMyMyVU, 0, iMyMyVU);
        CJROrderSummary cJROrderSummary = this.t6vEnjR;
        if (cJROrderSummary == null || cJROrderSummary.getOrderedCartList() == null || this.t6vEnjR.getOrderedCartList().size() <= 1) {
            relativeLayout.setVisibility(8);
        } else {
            relativeLayout.setVisibility(0);
        }
        TextView textView = (TextView) findViewById(R.id.contact_us_txt);
        textView.setPadding(iMyMyVU, iMyMyVU, 0, iMyMyVU);
        String strMyMyVU = GTMLoader.pGHyP().myMyVU();
        if (strMyMyVU != null && strMyMyVU.equalsIgnoreCase(SDKConstants.FALSE)) {
            textView.setVisibility(8);
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.AXWzg4r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.fEcEORqe(view);
            }
        });
        relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.JmXmcSi
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.n2ENTW(view);
            }
        });
    }

    public final /* synthetic */ void q5Y9H(TextView textView, DialogInterface dialogInterface, int i10) {
        rhd4zG((String) this.dJso1.get(this.rmtav5sj), textView);
        this.i1TWm.dismiss();
    }

    public void q8NbyM(String str) {
        if (str != null) {
            try {
                Uri uri = Uri.parse(str);
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setDataAndType(uri, "application/pdf");
                intent.setFlags(67108864);
                intent.setFlags(1);
                try {
                    startActivity(intent);
                } catch (ActivityNotFoundException unused) {
                    Toast.makeText(this, getResources().getString(R.string.no_pdf_view_msg), 0).show();
                }
            } catch (Exception unused2) {
            }
        }
    }

    public final void qD9SsQx(LzHtV lzHtV, CJROrderedCart cJROrderedCart) {
        if (!zMO5wV()) {
            lzHtV.tF6en9aP.setVisibility(8);
        } else {
            lzHtV.tF6en9aP.setVisibility(0);
            qwNwr2s(lzHtV, cJROrderedCart);
        }
    }

    public final /* synthetic */ void qIu9rR4o(View view) {
        p745yi.MY3jR.eszJ2B0a(this, "paytmmp://cash_wallet?featuretype=cash_ledger");
    }

    public final void qbfkQByY(TextView textView) {
        String string = getString(R.string.auto_subscription_my_profile_text);
        textView.setText(R.string.auto_subscription_my_profile_text);
        if (string.contains("My Profile")) {
            int iIndexOf = string.indexOf("My Profile");
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            Spannable spannable = (Spannable) textView.getText();
            int i10 = 10 + iIndexOf;
            spannable.setSpan(new ExpandedProfileURLSpanNoUnderline("My Profile"), iIndexOf, i10, 33);
            spannable.setSpan(new ForegroundColorSpan(fc6oya3h.RFQ3AA8.eLbhX59K(getApplicationContext(), R.color.paytm_blue)), iIndexOf, i10, 33);
        }
    }

    public final void qi41xwp(CJRAutomaticSubscriptionCheckModel cJRAutomaticSubscriptionCheckModel) {
        if (this.nZA6mbkU == null) {
            this.nZA6mbkU = cJRAutomaticSubscriptionCheckModel;
        }
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.auto_subscription_order_summary_lyt);
        if (frameLayout.getVisibility() != 0) {
            frameLayout.setVisibility(0);
            View viewInflate = ((LayoutInflater) getSystemService("layout_inflater")).inflate(R.layout.auto_subscription_order_summary_layout, (ViewGroup) null);
            CJRAutomaticSubscriptionCheckModel cJRAutomaticSubscriptionCheckModel2 = this.nZA6mbkU;
            if (cJRAutomaticSubscriptionCheckModel2 == null) {
                Ac.HicDZW.zDWsfFRp(new NullPointerException("mSubscriptionStatus cannot be null"));
                return;
            }
            if (cJRAutomaticSubscriptionCheckModel2.getStatus().intValue() != 0) {
                if (this.nZA6mbkU.getStatus().intValue() == 1) {
                    viewInflate.findViewById(R.id.auto_subscription_status_1_lyt).setVisibility(0);
                    viewInflate.findViewById(R.id.auto_subscription_status_0_lyt).setVisibility(8);
                    qbfkQByY((TextView) viewInflate.findViewById(R.id.auto_subscription_my_profile_text));
                    frameLayout.addView(viewInflate);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(getString(R.string.auto_subscription_already_active_text));
                    spannableStringBuilder.setSpan(new StyleSpan(1), 0, 17, 33);
                    ((TextView) findViewById(R.id.auto_subscription_already_active_text)).setText(spannableStringBuilder);
                    return;
                }
                return;
            }
            HashMap map = new HashMap();
            map.put("user_id", p497q7.LNd998w.gOqrBax(this));
            map.put("automatic_button_visible_yes_or_no", "yes");
            map.put(Ac.RFQ3AA8.GTM_EVENT_RECHARGE_UTILITY_SERVICE_TYPE, this.eKMa02P.getProductDetail().getAttributes().getService());
            jEEShM("automatic_bill_payment_summary_screen_button_visibility", map);
            viewInflate.findViewById(R.id.auto_subscription_status_0_lyt).setVisibility(0);
            viewInflate.findViewById(R.id.auto_subscription_status_1_lyt).setVisibility(8);
            viewInflate.findViewById(R.id.automatic_subscription_btn).setOnClickListener(new PNhZ1c());
            viewInflate.findViewById(R.id.faq_text_view).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.VI3TfJlk
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.njNibPNp.f90vzB(view);
                }
            });
            frameLayout.addView(viewInflate);
        }
    }

    public final void qkT1Yev() {
        ArrayList<CJROrderSummaryStatusFlow> statusFlow;
        if (!rXpArQh()) {
            findViewById(R.id.scroll_view).setVisibility(0);
            findViewById(R.id.summary_progress_bar).setVisibility(8);
        }
        if (this.t6vEnjR != null && gkH7cc5() && hRM5qm3() && !this.aDAs2Wj) {
            jKZWlL();
            new Handler().postDelayed(new Lx1jI(), SprintConfig.DEFAULT_CACHE_TIMEOUT);
        }
        if (o1ATe()) {
            pLtJR(this.t6vEnjR);
        }
        String str = this.fuOP47Cb;
        if (str == null || !str.equalsIgnoreCase("Payment") || lgDOB() == null || lgDOB().equalsIgnoreCase("7") || lgDOB().equalsIgnoreCase("6")) {
            findViewById(R.id.nps_capture_lyt).setVisibility(8);
        } else {
            findViewById(R.id.nps_capture_lyt).setVisibility(8);
        }
        try {
            CJRStatusError error = this.t6vEnjR.getError();
            if (error != null) {
                if (!TextUtils.isEmpty(error.getmResult()) && error.getmResult().equalsIgnoreCase("failure") && error.getmMessage() != null) {
                    p497q7.Lx1jI.iu8f9oI(this, error.getmMessage().getTitle(), error.getmMessage().getMessage());
                }
                findViewById(R.id.scroll_view).setVisibility(8);
                findViewById(R.id.summary_progress_bar).setVisibility(8);
            }
            ArrayList<CJROrderedCart> orderedCartList = this.t6vEnjR.getOrderedCartList();
            aCxWR();
            if (orderedCartList == null || orderedCartList.size() <= 0) {
                findViewById(R.id.text_no_of_cart_items).setVisibility(8);
            } else {
                s6YWl(orderedCartList);
                if (!TextUtils.isEmpty(orderedCartList.get(0).getStatus()) && (eg2JS(orderedCartList.get(0)) || orderedCartList.get(0).getStatus().equalsIgnoreCase(p497q7.SFMiYa.STATUS_BOOKED))) {
                    if (this.pWVfDNv) {
                        ciOei64V(this.t6vEnjR.getId(), (LinearLayout) findViewById(R.id.cashback_order_summary_lyt));
                    } else {
                        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.linear_layout_post_animation);
                        lWM5n(null, this.t6vEnjR.getId(), linearLayout, linearLayout.indexOfChild((FrameLayout) findViewById(R.id.auto_subscription_order_summary_lyt)));
                    }
                }
                if (orderedCartList.get(0).getSubscription() != null && orderedCartList.get(0).getSubscription().getIsApplicable()) {
                    aZBFIJk(orderedCartList.get(0).getRechargeNumber());
                }
                TextView textView = (TextView) findViewById(R.id.text_no_of_cart_items);
                if (!o4gzeD() || ddYrw()) {
                    textView.setVisibility(8);
                    if (ddYrw()) {
                        findViewById(R.id.sep_1).setVisibility(8);
                        findViewById(R.id.sep_2).setVisibility(8);
                    }
                } else if (o1ATe()) {
                    textView.setText(getResources().getString(R.string.traveller_Details));
                    textView.setVisibility(0);
                } else {
                    int size = orderedCartList.size();
                    String string = size == 1 ? getString(R.string.order_summary_single_item_text, Integer.valueOf(size)) : getString(R.string.order_summary_multiple_item_text, Integer.valueOf(size));
                    if (!TextUtils.isEmpty(string)) {
                        textView.setText(string);
                        textView.setVisibility(0);
                    }
                }
            }
            if (orderedCartList != null) {
                try {
                    if (orderedCartList.size() > 0) {
                        String str2 = "";
                        for (int i10 = 0; i10 < orderedCartList.size(); i10++) {
                            if (orderedCartList.get(i10) != null && orderedCartList.get(i10).getProductDetail() != null && orderedCartList.get(i10).getProductDetail().getProductType() != null && !orderedCartList.get(i10).getProductDetail().getProductType().equalsIgnoreCase("Recharge") && (statusFlow = orderedCartList.get(i10).getStatusFlow()) != null && statusFlow.size() > 0 && statusFlow.size() == 3 && !statusFlow.get(2).getDisabled().booleanValue() && statusFlow.get(2).getLabel() != null && statusFlow.get(2).getLabel().equalsIgnoreCase("Delivered")) {
                                str2 = TextUtils.isEmpty(str2) ? str2 + orderedCartList.get(i10).getId() : str2 + "," + orderedCartList.get(i10).getId();
                            }
                        }
                        if (str2 != null && !TextUtils.isEmpty(str2)) {
                            yhHcx(str2);
                        }
                    }
                } catch (IndexOutOfBoundsException e10) {
                    if (p497q7.Lx1jI.jAM6dcNA) {
                        e10.getMessage();
                    }
                } catch (Exception e11) {
                    if (p497q7.Lx1jI.jAM6dcNA) {
                        e11.getMessage();
                    }
                }
            }
            if (ddYrw()) {
                findViewById(R.id.continue_shopping_btn).setVisibility(8);
            } else {
                findViewById(R.id.continue_shopping_btn).setVisibility(0);
            }
            if (orderedCartList != null && orderedCartList.size() > 0 && orderedCartList.get(0).getProductDetail() != null) {
                CJROrderSummaryProductDetail productDetail = orderedCartList.get(0).getProductDetail();
                String string2 = Long.toString(productDetail.getCategoryId());
                String strValueOf = String.valueOf(this.t6vEnjR.getGrandTotal());
                TextView textView2 = (TextView) findViewById(R.id.continue_shopping_btn);
                oHohqlH(productDetail.getVertical(), string2, strValueOf, orderedCartList);
                if (productDetail.getProductType() == null || !productDetail.getProductType().equalsIgnoreCase("Recharge")) {
                    textView2.setText(getResources().getString(R.string.continue_shopping));
                } else {
                    textView2.setText(getResources().getString(R.string.recharge_again));
                }
            }
            if (orderedCartList.get(0).getProductDetail().getCategoryMap() != null && !this.a3NdtE) {
                this.a3NdtE = true;
                sVOtr9(orderedCartList.get(0).getProductDetail().getCategoryMap());
                lHvFAKOX(orderedCartList.get(0).getProductDetail().getCategoryMap());
            }
            nOrgi2F4();
            if (o1ATe() || (orderedCartList.size() <= 1 && !this.t6vEnjR.getNeedShipping() && this.t6vEnjR.getDiscountAmount() <= 0.0d)) {
                findViewById(R.id.lyt_sub_payment_amount).setVisibility(8);
                findViewById(R.id.sep_3).setVisibility(0);
                findViewById(R.id.txt_order_total_summary).setVisibility(8);
            } else {
                xAA2Jx();
                findViewById(R.id.sep_3).setVisibility(8);
                findViewById(R.id.txt_order_total_summary).setVisibility(0);
            }
            if (orderedCartList.size() < 2) {
                this.zmu1x = true;
            }
            xFmLf4P();
            if (TextUtils.isEmpty(this.fuOP47Cb) || !this.fuOP47Cb.equalsIgnoreCase("Payment")) {
                lcRYGw();
            } else if (gwhB7FAW()) {
                findViewById(R.id.lyt_address_confirmation).setVisibility(8);
            } else {
                pZBMPZgl();
            }
            CJROrderSummaryRefundToBank refund = this.t6vEnjR.getRefund();
            if (refund != null) {
                findViewById(R.id.lyt_refund_to_bank).setVisibility(0);
                findViewById(R.id.sep_transaction).setVisibility(0);
                vrMnTL(refund);
            } else {
                findViewById(R.id.lyt_refund_to_bank).setVisibility(8);
                findViewById(R.id.sep_transaction).setVisibility(8);
            }
            cmX42grb();
            t7ntMvl6();
            if (this.v5dmPkk) {
                this.vdTItb1 = true;
            }
            oI1gQ9();
            if (!this.dq5uT66 && gkH7cc5()) {
                veWbWp();
            }
            String str3 = this.fuOP47Cb;
            if (str3 != null && str3.equalsIgnoreCase("Payment") && !this.aYNvW) {
                this.aYNvW = true;
                String strOsx7Pl0E = GTMLoader.pGHyP().osx7Pl0E();
                if (strOsx7Pl0E == null || TextUtils.isEmpty(strOsx7Pl0E) || !URLUtil.isValidUrl(strOsx7Pl0E)) {
                    findViewById(R.id.adworks_lyt).setVisibility(8);
                    findViewById(R.id.sep_ad_works).setVisibility(8);
                } else {
                    nsbqqBZ(strOsx7Pl0E);
                }
            }
            q4v0tnx();
        } catch (Exception e12) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e12.getMessage();
            }
            findViewById(R.id.scroll_view).setVisibility(8);
            findViewById(R.id.summary_progress_bar).setVisibility(8);
        }
    }

    public final void qkdRjZYW(TextView textView, String str, String str2) {
        if (str.equalsIgnoreCase(p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL)) {
            return;
        }
        textView.setText(str);
        if (str2.equalsIgnoreCase(p497q7.SFMiYa.ORDER_SUMMARY_STATUS_COLOR_RED)) {
            textView.setTextColor(getResources().getColor(R.color.ledger_status_failure));
        }
    }

    public final void qwNwr2s(LzHtV lzHtV, CJROrderedCart cJROrderedCart) {
        lzHtV.iQJlO.setOnClickListener(new UjGBKKw(cJROrderedCart));
    }

    public final void qxaeMne0() {
        HUwff hUwff = this.yuVF0a;
        if (hUwff != null) {
            hUwff.cancel();
            this.yuVF0a = null;
        }
    }

    public final void rBh3F() {
        HashMap map = new HashMap();
        map.put("event_category", this.egPsQi);
        map.put("event_action", "download_clicked");
        map.put("screenName", "/bus-tickets-summary");
        map.put("vertical_name", "bus");
        map.put("user_id", p497q7.LNd998w.gOqrBax(this));
        net.one97.paytm.gtm.LNd998w.jwHWK("custom_event", map, this);
    }

    public final void rDW7xvU(String str) {
        String str2;
        String stringExtra;
        if (str == null || TextUtils.isEmpty(str)) {
            mr1fTNK();
            return;
        }
        if (TextUtils.isEmpty(net.one97.paytm.utils.CPitRVD.eszJ2B0a(getApplicationContext()).bsO5Vo("sso_token=", "", false))) {
            aHNr8zNe(str);
            return;
        }
        String strOsx7Pl0E = p497q7.Bv3FS.osx7Pl0E(str, this);
        if (TextUtils.isEmpty(this.fuOP47Cb) || (!(this.fuOP47Cb.equalsIgnoreCase("Payment") || this.fuOP47Cb.equalsIgnoreCase(p497q7.SFMiYa.PAYTM_AUTOMATIC)) || this.pWVfDNv || this.gTWZq6s)) {
            str2 = strOsx7Pl0E + p497q7.SFMiYa.ORDER_HISTORY_URL;
        } else {
            str2 = strOsx7Pl0E + p497q7.SFMiYa.ORDER_SUMMARY_URL;
        }
        if (getIntent() != null && (stringExtra = getIntent().getStringExtra("pg_screen")) != null) {
            str2 = str2 + p497q7.SFMiYa.ORDER_PG_SCREEN_URL + stringExtra;
        }
        HashMap map = new HashMap();
        map.put("sso_token", p497q7.LNd998w.d3penA(this));
        this.gCEutX = Boolean.FALSE;
        p601tl.LNd998w.aXYSYCVY(this, str2, this, map, null, CJRCommonNetworkCall.MethodType.GET, null, new CJROrderSummary(), CJRCommonNetworkCall.VerticalId.HOME, CJRCommonNetworkCall.UserFacing.SILENT).performNetworkRequest();
    }

    public final void rQM0RBQ1(CJROrderedCart cJROrderedCart, RelativeLayout relativeLayout, ImageView imageView, Button button, Button button2, TextView textView, boolean z10) {
        textView.setText(Html.fromHtml("<u>" + getResources().getString(R.string.order_summary_select_txt) + "</u"));
        ArrayList arrayList = new ArrayList(Arrays.asList(getResources().getStringArray(R.array.automatic_recharge_duration)));
        this.dJso1 = arrayList;
        this.cVesuPTl = (String) arrayList.get(0);
        textView.setOnClickListener(new ECK8f(textView));
        button.setOnClickListener(new ZTkvew3(textView, z10, cJROrderedCart));
        button2.setOnClickListener(new ZQB7k());
    }

    public void rTaR0(CJROrderSummaryAction cJROrderSummaryAction) {
        if (cJROrderSummaryAction.getAlert() != null || !TextUtils.isEmpty(cJROrderSummaryAction.getConfirmation())) {
            uQYm2Wum(cJROrderSummaryAction, cJROrderSummaryAction.getAlert() != null);
            return;
        }
        if (cJROrderSummaryAction.getActionName() != null && cJROrderSummaryAction.getActionName().equalsIgnoreCase(p497q7.SFMiYa.CANCEL_BUTTON_ORDER_SUMMARY) && gkH7cc5() && cJROrderSummaryAction.getActionName().equalsIgnoreCase(p497q7.SFMiYa.ORDER_SUMMARY_TYPE_INVOICE) && this.fuOP47Cb.equalsIgnoreCase("Payment")) {
            rBh3F();
        }
        bglEEIR(cJROrderSummaryAction);
    }

    public final boolean rXpArQh() {
        ArrayList<CJROrderedCart> orderedCartList;
        CJROrderSummaryProductDetail productDetail;
        CJROrderSummary cJROrderSummary = this.t6vEnjR;
        return (cJROrderSummary == null || (orderedCartList = cJROrderSummary.getOrderedCartList()) == null || orderedCartList.size() < 1 || (productDetail = orderedCartList.get(0).getProductDetail()) == null || TextUtils.isEmpty(productDetail.getProductType()) || TextUtils.isEmpty(productDetail.getVertical()) || !productDetail.getProductType().equalsIgnoreCase(p497q7.SFMiYa.MARKETPLACE) || !productDetail.getVertical().equalsIgnoreCase(p497q7.SFMiYa.FS_NAME_MOVIES)) ? false : true;
    }

    public final void rhd4zG(String str, TextView textView) {
        this.cVesuPTl = str;
        textView.setText(Html.fromHtml("<u>" + str + "</u"));
    }

    public final float rqdlQdup(float f10, float f11, float f12) {
        return ((f10 + f11) + f12) / 3.0f;
    }

    public final /* synthetic */ void rtIwDL(Nb.N1vNRFSd n1vNRFSd, AdapterView adapterView, View view, int i10, long j10) {
        if (n1vNRFSd != null) {
            n1vNRFSd.eszJ2B0a((String) n1vNRFSd.getItem(i10));
        }
        if (this.i1TWm.isShowing()) {
            this.rmtav5sj = i10;
        }
    }

    public final void rx4HzuJv(LzHtV lzHtV, CJROrderSummaryMetadataResponse cJROrderSummaryMetadataResponse) {
        try {
            if (TextUtils.isEmpty(cJROrderSummaryMetadataResponse.getMovie())) {
                lzHtV.p5ixf7A.setVisibility(8);
            } else {
                lzHtV.p5ixf7A.setVisibility(0);
                String movie = cJROrderSummaryMetadataResponse.getMovie();
                this.ekiPo = movie;
                if (!TextUtils.isEmpty(cJROrderSummaryMetadataResponse.getLanguage())) {
                    movie = movie + " | " + cJROrderSummaryMetadataResponse.getLanguage();
                }
                lzHtV.p5ixf7A.setText(movie);
            }
            if (!TextUtils.isEmpty(cJROrderSummaryMetadataResponse.getShowTime())) {
                String strAXYSYCVY = net.one97.paytm.utils.I1KGSb0S.aXYSYCVY(cJROrderSummaryMetadataResponse.getShowTime(), "yyyy-MM-dd'T'HH:mm:ss");
                if (!TextUtils.isEmpty(strAXYSYCVY)) {
                    String strEImdmIyv = p497q7.Lx1jI.eImdmIyv(this, strAXYSYCVY, "yyyy-MM-dd", "dd");
                    String strOqgjooY = TextUtils.isEmpty(strEImdmIyv) ? "" : p497q7.Lx1jI.oqgjooY(Integer.parseInt(strEImdmIyv));
                    String strEImdmIyv2 = p497q7.Lx1jI.eImdmIyv(this, strAXYSYCVY, "yyyy-MM-dd", "MMMM");
                    if (TextUtils.isEmpty(strEImdmIyv)) {
                        lzHtV.pYrsb.setVisibility(8);
                        lzHtV.pYrsb.setVisibility(8);
                    } else {
                        lzHtV.pYrsb.setVisibility(0);
                        lzHtV.pYrsb.setText(strEImdmIyv);
                        if (!TextUtils.isEmpty(strEImdmIyv)) {
                            lzHtV.pYrsb.setVisibility(0);
                            lzHtV.pYrsb.setText(strEImdmIyv);
                            lzHtV.lAA5v0F.setText(strOqgjooY);
                            lzHtV.lLajV96G.setText(" " + strEImdmIyv2);
                        }
                    }
                    String strEImdmIyv3 = p497q7.Lx1jI.eImdmIyv(this, strAXYSYCVY, "yyyy-MM-dd'T'HH:mm:ss", "h:mm a");
                    if (TextUtils.isEmpty(strEImdmIyv)) {
                        lzHtV.t6NhO2.setVisibility(8);
                        lzHtV.t6NhO2.setVisibility(8);
                    } else {
                        lzHtV.t6NhO2.setVisibility(0);
                        lzHtV.t6NhO2.setText(strEImdmIyv3);
                    }
                }
            }
            if (TextUtils.isEmpty(cJROrderSummaryMetadataResponse.getCinema())) {
                lzHtV.kHUok5hr.setVisibility(8);
            } else {
                lzHtV.kHUok5hr.setVisibility(0);
                lzHtV.kHUok5hr.setText(cJROrderSummaryMetadataResponse.getCinema());
            }
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public final void s6YWl(ArrayList arrayList) {
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.ordered_item_list);
        linearLayout.removeAllViews();
        int size = (!gwhB7FAW() || this.kZTVc.isOrderDetailsExpanded() || o1ATe()) ? arrayList.size() : 1;
        CJRHomePageV2 cJRHomePageV2 = this.kZTVc;
        if (cJRHomePageV2 == null || cJRHomePageV2.isOrderDetailsExpanded()) {
            findViewById(R.id.sep_above_order_details_txt).setVisibility(0);
        } else {
            findViewById(R.id.sep_above_order_details_txt).setVisibility(8);
        }
        for (int i10 = 0; i10 < size; i10++) {
            if (arrayList != null && arrayList.get(i10) != null) {
                View viewDmQvF = dmQvF((CJROrderedCart) arrayList.get(i10), i10);
                ImageView imageView = (ImageView) viewDmQvF.findViewById(R.id.list_sep);
                boolean z10 = (((CJROrderedCart) arrayList.get(i10)).getProductDetail() == null || ((CJROrderedCart) arrayList.get(i10)).getProductDetail().getProductType() == null) ? false : true;
                if (i10 + 1 == arrayList.size()) {
                    imageView.setVisibility(8);
                } else if (z10) {
                    imageView.setVisibility(0);
                }
                linearLayout.addView(viewDmQvF);
            }
        }
    }

    public boolean s8FtmDOZ(CJROrderedCart cJROrderedCart) {
        if ("PENDING".equalsIgnoreCase(cJROrderedCart.getStatus()) || "PROCESSING".equalsIgnoreCase(cJROrderedCart.getStatus())) {
            return true;
        }
        return (eg2JS(cJROrderedCart) || mQ7QZuNA(cJROrderedCart)) ? false : true;
    }

    public final void sBDQw(LzHtV lzHtV, CJROrderedCart cJROrderedCart) {
        if (lzHtV != null) {
            lzHtV.pe41HzYS.setVisibility(0);
            lzHtV.leZeY.setVisibility(8);
            lzHtV.iqeJCB.setVisibility(0);
            lzHtV.pCNha.setVisibility(8);
            lzHtV.dSqtT.setVisibility(8);
            lzHtV.yRR2N.setPadding(0, 0, 0, 0);
            tRWwZ1(lzHtV, cJROrderedCart, null);
        }
    }

    public final void sIewS(LzHtV lzHtV, CJROrderedCart cJROrderedCart) {
        try {
            setNotificationViewVisibility(false);
            int iApplyDimension = (int) TypedValue.applyDimension(1, 10.0f, getResources().getDisplayMetrics());
            ((LinearLayout.LayoutParams) lzHtV.eImdmIyv.getLayoutParams()).setMargins(iApplyDimension, 0, iApplyDimension, 0);
            lzHtV.eImdmIyv.setVisibility(8);
            if (cJROrderedCart == null) {
                this.mWpOmnr5.setVisibility(0);
                this.hbAvDA5.setVisibility(0);
                lzHtV.mbqfW.setVisibility(8);
                lzHtV.g6RGH0.setVisibility(8);
                return;
            }
            this.mWpOmnr5.setVisibility(8);
            this.hbAvDA5.setVisibility(8);
            lzHtV.g6RGH0.setVisibility(8);
            lzHtV.zPJpxWz.setTextSize(2, 12.0f);
            lzHtV.rjljd6i.setTextSize(2, 12.0f);
            lzHtV.rjljd6i.setTextColor(getResources().getColor(R.color.color_de000000));
            if (cJROrderedCart.getMetaDataResponse() != null) {
                Object metaDataResponse = cJROrderedCart.getMetaDataResponse();
                Gson gson = new Gson();
            }
            String status = cJROrderedCart.getStatus();
            lzHtV.lRish.setOnClickListener(new O0DWnU(cJROrderedCart));
            CJROrderSummary cJROrderSummary = this.t6vEnjR;
            if (cJROrderSummary == null || cJROrderSummary.getFooter() == null || TextUtils.isEmpty(this.t6vEnjR.getFooter().getDescription())) {
                lzHtV.uGNMI.setVisibility(0);
            } else {
                lzHtV.uGNMI.setVisibility(0);
                lzHtV.uGNMI.setText(this.t6vEnjR.getFooter().getDescription());
            }
            if (status != null && status.equalsIgnoreCase("SUCCESS")) {
                String str = this.fuOP47Cb;
                if (str != null && str.equalsIgnoreCase("Payment")) {
                    pI1P8L2(cJROrderedCart.getRechargeConfiguration());
                }
                lzHtV.hykDcAq.setVisibility(0);
                lzHtV.vBYu1.setVisibility(8);
                lzHtV.ueK9oLv.setVisibility(0);
                lzHtV.ksKCnVS.setVisibility(0);
                lzHtV.iH2Sq1o7.setVisibility(0);
                i6onOZ(lzHtV, cJROrderedCart);
                return;
            }
            if (status == null || !status.equalsIgnoreCase("FAILED")) {
                lzHtV.hykDcAq.setVisibility(8);
                lzHtV.vBYu1.setVisibility(0);
                lzHtV.ksKCnVS.setVisibility(0);
                lzHtV.ueK9oLv.setVisibility(0);
                lzHtV.hk3cm.setVisibility(8);
                fgYey(lzHtV, cJROrderedCart, status);
                return;
            }
            lzHtV.vBYu1.setVisibility(0);
            lzHtV.ksKCnVS.setVisibility(8);
            lzHtV.hykDcAq.setVisibility(8);
            lzHtV.ueK9oLv.setVisibility(0);
            fgYey(lzHtV, cJROrderedCart, status);
            lzHtV.hk3cm.setVisibility(0);
            ucH1C(cJROrderedCart, lzHtV);
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public final void sVOtr9(ArrayList arrayList) {
        if (arrayList == null || arrayList.size() <= 1) {
            return;
        }
        CJRCategoryMap cJRCategoryMap = (CJRCategoryMap) arrayList.get(1);
        HashMap map = new HashMap();
        String lowerCase = cJRCategoryMap.getName().toLowerCase();
        if (lowerCase.equalsIgnoreCase("Recharge")) {
            if (arrayList.size() > 2) {
                String lowerCase2 = ((CJRCategoryMap) arrayList.get(2)).getName().toLowerCase();
                if (lowerCase2.contains("DTH") || lowerCase2.contains("dth")) {
                    net.one97.paytm.gtm.LNd998w.oG3PNj(ilErYR(lowerCase, lowerCase2) + Ac.RFQ3AA8.GTM_EVENT_SUMMARY_SCREEN_LOADED, "/summary", ilErYR(lowerCase, lowerCase2) + Ac.RFQ3AA8.GTM_KEY_PAYMENT_STATUS, this.t6vEnjR.getPaymentStatus(), this);
                    zwaEps();
                    return;
                }
                map.put(ilErYR(lowerCase, lowerCase2) + Ac.RFQ3AA8.GTM_KEY_PAYMENT_STATUS, this.t6vEnjR.getPaymentStatus());
                map.put("recharge_business_sub_vertical", lowerCase2 + "_prepaid");
                map.put("screenName", "/summary");
                net.one97.paytm.gtm.LNd998w.jwHWK(ilErYR(lowerCase, lowerCase2) + Ac.RFQ3AA8.GTM_EVENT_SUMMARY_SCREEN_LOADED, map, this);
                zwaEps();
                return;
            }
            return;
        }
        if (lowerCase.equalsIgnoreCase(p497q7.SFMiYa.BILL_PAYMENT)) {
            if (arrayList.size() > 2) {
                String lowerCase3 = ((CJRCategoryMap) arrayList.get(2)).getName().toLowerCase();
                if (lowerCase3.equalsIgnoreCase(p497q7.SFMiYa.URL_TYPE_LANDLINE)) {
                    String str = Ac.RFQ3AA8.GTM_KEY_UTILITY + lowerCase3;
                    net.one97.paytm.gtm.LNd998w.oG3PNj(str + Ac.RFQ3AA8.GTM_EVENT_SUMMARY_SCREEN_LOADED, "/summary", str + Ac.RFQ3AA8.GTM_KEY_PAYMENT_STATUS, this.t6vEnjR.getPaymentStatus(), this);
                    return;
                }
                map.put(ilErYR("recharge", lowerCase3) + Ac.RFQ3AA8.GTM_KEY_PAYMENT_STATUS, this.t6vEnjR.getPaymentStatus());
                map.put("recharge_business_sub_vertical", lowerCase3 + "_postpaid");
                map.put("screenName", "/summary");
                net.one97.paytm.gtm.LNd998w.jwHWK(ilErYR("recharge", lowerCase3) + Ac.RFQ3AA8.GTM_EVENT_SUMMARY_SCREEN_LOADED, map, this);
                zwaEps();
                return;
            }
            return;
        }
        if (p497q7.SFMiYa.URL_TYPE_GAS.equalsIgnoreCase(lowerCase)) {
            net.one97.paytm.gtm.LNd998w.hdY4U1I(this, "/gas-pipeline/summary");
            new p360lm.GU39Hcg(this).gA0EO("gas_pipeline", Ac.RFQ3AA8.GTM_SUMMARY_PAGE_LOADED_PAYMENT + this.t6vEnjR.getPaymentStatus(), "", "", "cylinder_booking", "", "");
            return;
        }
        if ("cylinder booking".equalsIgnoreCase(lowerCase)) {
            net.one97.paytm.gtm.LNd998w.hdY4U1I(this, "/book-cylinder/summary");
            new p360lm.GU39Hcg(this).gA0EO("book_cylinder", Ac.RFQ3AA8.GTM_SUMMARY_PAGE_LOADED_PAYMENT + this.t6vEnjR.getPaymentStatus(), "", "", "cylinder_booking", "", "");
            return;
        }
        if (lowerCase.equalsIgnoreCase("Metro") || lowerCase.equalsIgnoreCase(p497q7.SFMiYa.LANDLINE_TYPE) || lowerCase.equalsIgnoreCase("Electricity") || lowerCase.equalsIgnoreCase("Insurance") || lowerCase.equalsIgnoreCase(Ac.RFQ3AA8.GTM_VERTICAL_WATER)) {
            String str2 = Ac.RFQ3AA8.GTM_KEY_UTILITY + lowerCase;
            net.one97.paytm.gtm.LNd998w.oG3PNj(str2 + Ac.RFQ3AA8.GTM_EVENT_SUMMARY_SCREEN_LOADED, "/summary", str2 + Ac.RFQ3AA8.GTM_KEY_PAYMENT_STATUS, this.t6vEnjR.getPaymentStatus(), this);
            zwaEps();
            return;
        }
        if (lowerCase.equalsIgnoreCase(this.ii763sXT)) {
            String str3 = Ac.RFQ3AA8.GTM_KEY_UTILITY + lowerCase;
            if (arrayList.size() > 1) {
                map.put(str3 + Ac.RFQ3AA8.GTM_KEY_PAYMENT_STATUS, this.t6vEnjR.getPaymentStatus());
                map.put(Ac.RFQ3AA8.GTM_KEY_EDUCATION_SUB_VERTICAL, "fee_payment");
                map.put("screenName", "/summary");
                net.one97.paytm.gtm.LNd998w.jwHWK(str3 + Ac.RFQ3AA8.GTM_EVENT_SUMMARY_SCREEN_LOADED, map, this);
                zwaEps();
                return;
            }
            return;
        }
        if (((CJRCategoryMap) arrayList.get(0)).getName().equalsIgnoreCase(this.ii763sXT)) {
            String str4 = Ac.RFQ3AA8.GTM_KEY_UTILITY + ((CJRCategoryMap) arrayList.get(0)).getName().toLowerCase();
            if (arrayList.size() > 1) {
                map.put(str4 + Ac.RFQ3AA8.GTM_KEY_PAYMENT_STATUS, this.t6vEnjR.getPaymentStatus());
                map.put(Ac.RFQ3AA8.GTM_KEY_EDUCATION_SUB_VERTICAL, loOdI(((CJRCategoryMap) arrayList.get(1)).getName()));
                map.put("screenName", "/summary");
                net.one97.paytm.gtm.LNd998w.jwHWK(str4 + Ac.RFQ3AA8.GTM_EVENT_SUMMARY_SCREEN_LOADED, map, this);
                zwaEps();
            }
        }
    }

    @Override // net.one97.paytm.DuA2vx
    public void show() {
        RelativeLayout relativeLayout = this.z8FYmQ;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
    }

    public final void t5MTdd(String str, boolean z10) {
        this.ngYtJ1cC.put("product_id", str);
        Intent intent = new Intent("android.intent.action.VIEW");
        CJRHomePageItem cJRHomePageItem = new CJRHomePageItem();
        StringBuilder sb2 = new StringBuilder("paytmmp://" + this.ymaVJO + p497q7.SFMiYa.DEEPLINK_APPEND_URL + this.fhuc3);
        if (!TextUtils.isEmpty(this.h8vFiYqL)) {
            sb2.append("$title=" + this.h8vFiYqL);
        }
        if (z10) {
            for (Map.Entry entry : this.ngYtJ1cC.entrySet()) {
                sb2.append("&" + ((String) entry.getKey()) + p497q7.SFMiYa.EQUAL_TO + ((String) entry.getValue()));
            }
        }
        cJRHomePageItem.setUrlType(this.ymaVJO);
        cJRHomePageItem.setUrl(new String(sb2));
        intent.setData(Uri.parse(new String(sb2)));
        removeProgressDialog();
        net.one97.paytm.utils.H8UuVVi.rJCQt16(this, this.ymaVJO, cJRHomePageItem, null, 0, null, false, null, null);
    }

    public final void t7ntMvl6() {
        TextView textView = (TextView) findViewById(R.id.you_money_safe_with_us_header);
        TextView textView2 = (TextView) findViewById(R.id.you_money_safe_with_us);
        CJROrdersummaryFooter footer = this.t6vEnjR.getFooter();
        if (footer == null) {
            textView.setVisibility(8);
            textView2.setVisibility(8);
            return;
        }
        if (TextUtils.isEmpty(footer.getHeader())) {
            textView.setVisibility(8);
        } else {
            textView.setText(footer.getHeader());
        }
        if (TextUtils.isEmpty(footer.getDescription())) {
            textView2.setVisibility(8);
        } else {
            textView2.setText(footer.getDescription());
            fqMRXWn(footer.getDescription(), textView2, null);
        }
    }

    public final void t8XH8(TextView textView, String str) {
        if (str == null || str.equalsIgnoreCase(p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL)) {
            return;
        }
        if (str.equalsIgnoreCase(p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL)) {
            textView.setTextColor(getResources().getColor(R.color.white));
            return;
        }
        textView.setText(getResources().getString(R.string.order_summary_est_by_txt) + "\n" + pjQhqb(str, p497q7.SFMiYa.ORDER_SUMMARY_STATUS_FLOW));
    }

    public final Date t9z87atr(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone(p497q7.SFMiYa.ORDER_SUMMARY_TIME_ZONE_FORMAT));
        try {
            return simpleDateFormat.parse(str);
        } catch (ParseException unused) {
            return null;
        }
    }

    public final void tCPYW() {
        String str;
        try {
            HashMap map = new HashMap();
            map.put("screenName", "/summary");
            CJROrderSummary cJROrderSummary = this.t6vEnjR;
            if (cJROrderSummary != null && !TextUtils.isEmpty(cJROrderSummary.getPaymentStatus())) {
                map.put(Ac.RFQ3AA8.GTM_EVENT_MOVIE_SUMMARY_PAYMENT_STATUS, this.t6vEnjR.getPaymentStatus());
            }
            ArrayList<CJROrderSummaryPayment> paymentInfo = this.t6vEnjR.getPaymentInfo();
            if (paymentInfo != null) {
                int size = paymentInfo.size();
                str = "";
                for (int i10 = 0; i10 < size; i10++) {
                    str = str + paymentInfo.get(0).getPaymentMethod();
                    if (i10 < size - 1) {
                        str = str + " + ";
                    }
                }
            } else {
                str = "";
            }
            map.put(Ac.RFQ3AA8.GTM_EVENT_MOVIE_PAYMENT_TYPE, "" + str);
            CJROrderSummary cJROrderSummary2 = this.t6vEnjR;
            if (cJROrderSummary2 != null && cJROrderSummary2.getPaymentStatus() != null && !pZi0n(this.t6vEnjR) && !TextUtils.isEmpty(this.t6vEnjR.getPaymentSummary())) {
                map.put(Ac.RFQ3AA8.GTM_EVENT_MOVIE_SUMMARY_PAYMENT_ERROR_MSG, this.t6vEnjR.getPaymentSummary());
            }
            String strGOqrBax = p497q7.LNd998w.gOqrBax(this);
            if (!TextUtils.isEmpty(strGOqrBax)) {
                map.put("movie_user_id", strGOqrBax);
            }
            CJROrderSummary cJROrderSummary3 = this.t6vEnjR;
            if (cJROrderSummary3 != null) {
                map.put(Ac.RFQ3AA8.GTM_KEY_MOVIE_AMOUNT, Double.valueOf(cJROrderSummary3.getGrandTotal()));
            }
            CJROrderSummary cJROrderSummary4 = this.t6vEnjR;
            if (cJROrderSummary4 != null && cJROrderSummary4.getOrderedCartList() != null && this.t6vEnjR.getOrderedCartList().size() > 0 && this.t6vEnjR.getOrderedCartList().get(0).getMetaDataResponse() != null) {
                Object metaDataResponse = this.t6vEnjR.getOrderedCartList().get(0).getMetaDataResponse();
                Gson gson = new Gson();
                CJROrderSummaryMetadataResponse cJROrderSummaryMetadataResponse = (CJROrderSummaryMetadataResponse) gson.fromJson(gson.toJson(metaDataResponse), CJROrderSummaryMetadataResponse.class);
                if (!TextUtils.isEmpty(cJROrderSummaryMetadataResponse.getCitySearched())) {
                    map.put("movie_city_name", cJROrderSummaryMetadataResponse.getCitySearched());
                }
                if (!TextUtils.isEmpty(cJROrderSummaryMetadataResponse.getSource())) {
                    map.put("movie_cinema_listing_type", cJROrderSummaryMetadataResponse.getSource());
                }
                if (!TextUtils.isEmpty(cJROrderSummaryMetadataResponse.getShowTime())) {
                    map.put("movie_show_timing_bucket", p497q7.Lx1jI.ksKCnVS(p497q7.Lx1jI.tLvuDX9(cJROrderSummaryMetadataResponse.getShowTime())));
                }
            }
            net.one97.paytm.gtm.LNd998w.jwHWK(Ac.RFQ3AA8.GTM_EVENT_MOVIE_SUMMARY_PAYMENT_STATUS_DISPLAYED, map, this);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void tIhTLZm1(String str) {
        try {
            String strEszJ2B0a = p497q7.LNd998w.eszJ2B0a(this, GTMLoader.pGHyP().aB0u11());
            String strELbhX59K = net.one97.paytm.utils.O0DWnU.eLbhX59K(this);
            if (!TextUtils.isEmpty(strELbhX59K)) {
                strEszJ2B0a = strEszJ2B0a + "&cart_id=" + strELbhX59K;
            }
            p601tl.LNd998w.aXYSYCVY(this, strEszJ2B0a + "&order_id=" + str, new AjKBk(), p497q7.LNd998w.aXYSYCVY(new HashMap(), this), null, CJRCommonNetworkCall.MethodType.GET, null, new CJRContingency(), CJRCommonNetworkCall.VerticalId.HOME, CJRCommonNetworkCall.UserFacing.SILENT).performNetworkRequest();
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public final void tRWwZ1(LzHtV lzHtV, CJROrderedCart cJROrderedCart, CJRSellerRatings cJRSellerRatings) {
        if (lzHtV != null) {
            lzHtV.r1Qlf.setOnClickListener(new W7Cnq5(cJROrderedCart, cJRSellerRatings));
        }
    }

    public final void tcmO9O8A(CJRButton cJRButton, String str) {
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(1);
        dialog.setContentView(R.layout.dialog_modal);
        ((RoboTextView) dialog.findViewById(R.id.title)).setText(cJRButton.getModalButtonHeader());
        ((RoboTextView) dialog.findViewById(R.id.message)).setText(cJRButton.getModalButtonText());
        LinearLayout linearLayout = (LinearLayout) dialog.findViewById(R.id.lyt_btn_container);
        ArrayList<CJRModalButton> modalButtonList = cJRButton.getModalButtonList();
        linearLayout.removeAllViews();
        for (CJRModalButton cJRModalButton : modalButtonList) {
            if (cJRModalButton.getModalActionUrlRequest() == null || cJRModalButton.getModalActionUrlRequest().getOperationType() != p497q7.SFMiYa.ORDER_SUMMARY_P2P_TRANSFER) {
                Button button = new Button(this);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                layoutParams.weight = 1.0f;
                button.setLayoutParams(layoutParams);
                button.setText(cJRModalButton.getmModalButtonName());
                button.setTextSize(2, 16.0f);
                p497q7.Lx1jI.ziEMq(this, button, 0);
                button.setOnClickListener(new U080F(cJRModalButton, dialog));
                linearLayout.addView(button);
            }
        }
        dialog.show();
    }

    public final void te3k8(NetworkCustomError networkCustomError) {
        try {
            String alertMessage = networkCustomError.getAlertMessage();
            String alertTitle = networkCustomError.getAlertTitle();
            if (TextUtils.isEmpty(alertTitle) || TextUtils.isEmpty(alertMessage)) {
                alertMessage = getResources().getString(R.string.replacement_fraud_error);
                alertTitle = getResources().getString(R.string.replacement_fraud_error_title);
            }
            p497q7.Lx1jI.iu8f9oI(this, alertTitle, alertMessage);
        } catch (Resources.NotFoundException e10) {
            e10.getMessage();
        }
    }

    public final void tfU2Um2C(CJRHotelCarouselModel cJRHotelCarouselModel) {
        if (cJRHotelCarouselModel != null) {
            try {
                CJRCarouselData carouselData = cJRHotelCarouselModel.getCarouselData();
                if (carouselData != null) {
                    ArrayList<CJRHomePageLayout> carouselOffers = carouselData.getCarouselOffers();
                    ArrayList arrayList = new ArrayList();
                    if (carouselOffers != null && carouselOffers.size() > 0) {
                        for (int i10 = 0; i10 < carouselOffers.size(); i10++) {
                            String layout = carouselOffers.get(i10).getLayout();
                            if (layout != null && !TextUtils.isEmpty(layout) && layout.equalsIgnoreCase("carousel")) {
                                arrayList.add(carouselOffers.get(i10));
                            }
                        }
                    }
                    if (arrayList.size() > 0) {
                        vqHdWA((CJRHomePageLayout) arrayList.get(0));
                    }
                }
            } catch (IndexOutOfBoundsException e10) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                }
            } catch (Exception e11) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e11.getMessage();
                }
            }
        }
    }

    public final void tjR0mDC() {
        if (this.tGEOvI2 == null) {
            this.tGEOvI2 = new HashMap();
        }
        this.tGEOvI2.put(Ac.RFQ3AA8.GTM_EVENT_RECHARGE_UTILITY_ITEM_STATUS_CODE, this.t6vEnjR.getStatus());
        this.tGEOvI2.put(Ac.RFQ3AA8.GTM_EVENT_RECHARGE_UTILITY_ORDER_ID, this.cYUiV);
        net.one97.paytm.gtm.LNd998w.jwHWK(Ac.RFQ3AA8.GTM_EVENT_RECHARGE_UTILITY_ORDER_SUCCESSFUL_DISPLAYED, this.tGEOvI2, getApplicationContext());
    }

    @Override // net.one97.paytm.CJROrderBaseActivity, net.one97.paytm.CJRActionBarBaseActivity
    public void tsE7SX() {
        super.tsE7SX();
        if (!TextUtils.isEmpty(this.fuOP47Cb) && this.fuOP47Cb.equalsIgnoreCase("Payment")) {
            oUtADv();
            if (!getIntent().getBooleanExtra(p497q7.SFMiYa.EXTRA_IS_CANCEL, false)) {
                tIhTLZm1(this.cYUiV);
            }
            unpHX(this);
        }
        gKMtu();
    }

    public final void twGkNBv(CJRSellerRatings cJRSellerRatings) {
        try {
            LinearLayout linearLayout = (LinearLayout) findViewById(R.id.ordered_item_list);
            if (linearLayout == null || linearLayout.getChildCount() <= 0) {
                return;
            }
            int i10 = 0;
            while (i10 < linearLayout.getChildCount()) {
                int i11 = i10 + 1;
                wh4NEL(linearLayout.getChildAt(i10), cJRSellerRatings, i11 == linearLayout.getChildCount());
                i10 = i11;
            }
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public final boolean uGqEAGg(CJROrderedCart cJROrderedCart) {
        CJROrderSummaryProductDetail productDetail;
        return (cJROrderedCart == null || (productDetail = cJROrderedCart.getProductDetail()) == null || TextUtils.isEmpty(productDetail.getProductType()) || TextUtils.isEmpty(productDetail.getVertical()) || !productDetail.getProductType().equalsIgnoreCase(p497q7.SFMiYa.MARKETPLACE) || productDetail.getVerticalId() != 49) ? false : true;
    }

    public final void uIJsixdt(String str) {
        try {
            String verticalLabel = getIntent().hasExtra("recharge.os.history.item") ? ((CJROrderList) getIntent().getSerializableExtra("recharge.os.history.item")).getOrderItems().get(0).getProduct().getVerticalLabel() : "";
            if (TextUtils.isEmpty(verticalLabel) || !("Recharge".equalsIgnoreCase(verticalLabel) || net.one97.paytm.utils.PGzD6265.zDWsfFRp(verticalLabel, this))) {
                this.pJRO5 = GTMLoader.pGHyP().tV9jQB5() + str;
            } else {
                this.pJRO5 = GTMLoader.pGHyP().tV9jQB5() + str;
            }
            String stringExtra = getIntent().getStringExtra("INSURANCE_LABEL");
            if (!TextUtils.isEmpty(stringExtra) && "insurance-retail".equalsIgnoreCase(stringExtra)) {
                this.pJRO5 = GTMLoader.pGHyP().asrpyB() + str;
            }
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
        rDW7xvU(this.pJRO5);
    }

    public final void uQYm2Wum(CJROrderSummaryAction cJROrderSummaryAction, boolean z10) {
        try {
            net.one97.paytm.recharge.common.utils.UjGBKKw ujGBKKwAXYSYCVY = new net.one97.paytm.recharge.common.utils.UjGBKKw(cJROrderSummaryAction).aXYSYCVY(Boolean.valueOf(z10));
            try {
                Dialog dialogEszJ2B0a = net.one97.paytm.recharge.common.utils.UjGBKKw.eszJ2B0a(this, ujGBKKwAXYSYCVY.aXYSYCVY, ujGBKKwAXYSYCVY.eLbhX59K, ujGBKKwAXYSYCVY.zDWsfFRp, ujGBKKwAXYSYCVY.ivfTYNl, new IJQvNt(cJROrderSummaryAction));
                this.pShAnnp = dialogEszJ2B0a;
                dialogEszJ2B0a.show();
            } catch (Exception e10) {
                e = e10;
                Exception exc = e;
                if (p497q7.Lx1jI.jAM6dcNA) {
                    exc.getMessage();
                }
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    public final boolean uVuh9VFA(CJROrderSummaryProductDetail cJROrderSummaryProductDetail) {
        return (cJROrderSummaryProductDetail == null || TextUtils.isEmpty(cJROrderSummaryProductDetail.getProductType()) || TextUtils.isEmpty(cJROrderSummaryProductDetail.getVertical()) || !cJROrderSummaryProductDetail.getProductType().equalsIgnoreCase(p497q7.SFMiYa.MARKETPLACE) || !net.one97.paytm.utils.PGzD6265.zDWsfFRp(cJROrderSummaryProductDetail.getVertical(), this)) ? false : true;
    }

    public final void uaWRkESX(LzHtV lzHtV, View view, int i10) {
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(R.id.train_item_lyt);
        lzHtV.rFPiQv6 = relativeLayout;
        relativeLayout.setPadding(i10, i10, i10, 0);
        lzHtV.lfkSI = (TextView) view.findViewById(R.id.train_traveller_name);
        lzHtV.xh7Miikf = (TextView) view.findViewById(R.id.order_status_train_badge);
        TextView textView = (TextView) view.findViewById(R.id.train_traveller_status);
        lzHtV.nuVNgEgU = textView;
        textView.setPadding(0, i10 / 2, 0, 0);
    }

    public final void ubdQqMyP(ArrayList arrayList) {
        if (arrayList.size() > 0) {
            CJROrderSummaryTransaction cJROrderSummaryTransaction = (CJROrderSummaryTransaction) arrayList.get(0);
            findViewById(R.id.lyt_bank_payment).setVisibility(0);
            f1iP4((TextView) findViewById(R.id.bank_payment_label), (TextView) findViewById(R.id.bank_payment), cJROrderSummaryTransaction);
        }
        if (arrayList.size() > 1) {
            CJROrderSummaryTransaction cJROrderSummaryTransaction2 = (CJROrderSummaryTransaction) arrayList.get(1);
            findViewById(R.id.lyt_bank_payment_transaction).setVisibility(0);
            f1iP4((TextView) findViewById(R.id.bank_transaction_no_label), (TextView) findViewById(R.id.bank_transaction_no), cJROrderSummaryTransaction2);
        }
        if (arrayList.size() > 2) {
            CJROrderSummaryTransaction cJROrderSummaryTransaction3 = (CJROrderSummaryTransaction) arrayList.get(2);
            findViewById(R.id.lyt_paytm_payment).setVisibility(0);
            f1iP4((TextView) findViewById(R.id.paytm_payment_label), (TextView) findViewById(R.id.paytm_payment), cJROrderSummaryTransaction3);
        }
        if (arrayList.size() > 3) {
            CJROrderSummaryTransaction cJROrderSummaryTransaction4 = (CJROrderSummaryTransaction) arrayList.get(3);
            findViewById(R.id.lyt_paytm_payment_transaction).setVisibility(0);
            f1iP4((TextView) findViewById(R.id.paytm_transaction_no_label), (TextView) findViewById(R.id.paytm_transaction_no), cJROrderSummaryTransaction4);
        }
    }

    public final void ucH1C(CJROrderedCart cJROrderedCart, LzHtV lzHtV) {
        if (TextUtils.isEmpty(cJROrderedCart.getPromoText()) || TextUtils.isEmpty(cJROrderedCart.getPromoText().trim()) || cJROrderedCart.getPromoCode() == null || TextUtils.isEmpty(cJROrderedCart.getPromoCode())) {
            lzHtV.ywA25jds.setVisibility(8);
            return;
        }
        lzHtV.ahxwvx7.setText(cJROrderedCart.getPromoCode());
        lzHtV.jcL6PiUV.setText(cJROrderedCart.getPromoText());
        lzHtV.ywA25jds.setVisibility(0);
    }

    public final void uwVTjyq(String str) {
        p601tl.LNd998w.aXYSYCVY(this, p497q7.Lx1jI.ivfTYNl(this, GTMLoader.pGHyP().ydGaB1bU()) + "&order_id=" + str + "&item_id=" + this.t6vEnjR.getOrderedCartList().get(0).getId() + "&order_flag=1&parent_issue_id=" + p497q7.SFMiYa.CST_RECENT_ORDERS, new ROakya(), null, null, CJRCommonNetworkCall.MethodType.GET, null, new CJRReplacementResponse(), CJRCommonNetworkCall.VerticalId.CST, CJRCommonNetworkCall.UserFacing.SILENT).performNetworkRequest();
    }

    public final boolean uwfLmJn(String str) {
        return GTMLoader.pGHyP().wtGiK9b().contains(str);
    }

    public final boolean uyFebS() {
        ArrayList<CJROrderedCart> orderedCartList;
        CJROrderSummaryProductDetail productDetail;
        CJROrderSummary cJROrderSummary = this.t6vEnjR;
        return (cJROrderSummary == null || (orderedCartList = cJROrderSummary.getOrderedCartList()) == null || orderedCartList.size() < 1 || (productDetail = orderedCartList.get(0).getProductDetail()) == null || TextUtils.isEmpty(productDetail.getProductType()) || TextUtils.isEmpty(productDetail.getVertical()) || !productDetail.getProductType().equalsIgnoreCase(p497q7.SFMiYa.MARKETPLACE) || productDetail.getVerticalId() != 49) ? false : true;
    }

    public final void uzOFe9(CJRPGTokenList cJRPGTokenList) {
        String strOsx7Pl0E = net.one97.paytm.utils.O0DWnU.osx7Pl0E(cJRPGTokenList);
        if (TextUtils.isEmpty(strOsx7Pl0E)) {
            v8p4FNN(null);
        } else if (this.cHqesYC) {
            this.cHqesYC = false;
            vod7XQu(this.awwDYus, this.sxFvHXY, strOsx7Pl0E);
        }
    }

    public final void v0f69u99(CJRLedger cJRLedger, int i10) {
        showProgressDialog(this, getResources().getString(R.string.please_wait_progress_msg));
        this.aIDER = true;
        CJRButton buttonWithTag = cJRLedger.getTransactionList().get(0).getButtonWithTag(i10);
        String txnAmount = cJRLedger.getTransactionList().get(0).getTxnAmount();
        if (buttonWithTag != null) {
            aI4k8(buttonWithTag, txnAmount);
        }
    }

    public final boolean v7YrX3(CJROrderSummaryAction cJROrderSummaryAction) {
        return (cJROrderSummaryAction == null || cJROrderSummaryAction.getActionName() == null || !cJROrderSummaryAction.getActionName().equalsIgnoreCase(p497q7.SFMiYa.REPLACE_ITEM_NAME)) ? false : true;
    }

    public final void veWbWp() {
        String strRCZ0V = GTMLoader.pGHyP().rCZ0V();
        if (gkH7cc5()) {
            strRCZ0V = GTMLoader.pGHyP().nyeBEo();
        }
        if (URLUtil.isValidUrl(strRCZ0V)) {
            String strIvfTYNl = p497q7.Lx1jI.ivfTYNl(this, strRCZ0V);
            if (p497q7.LNd998w.dhljW(this)) {
                if (gkH7cc5()) {
                    p601tl.LNd998w.aXYSYCVY(this, strIvfTYNl, this, null, null, CJRCommonNetworkCall.MethodType.POST, null, new CJRStoreFrontBanners(), CJRCommonNetworkCall.VerticalId.HOME, CJRCommonNetworkCall.UserFacing.SILENT).performNetworkRequest();
                } else {
                    p601tl.LNd998w.aXYSYCVY(this, strIvfTYNl, this, null, null, CJRCommonNetworkCall.MethodType.GET, null, new CJRHotelCarouselModel(), CJRCommonNetworkCall.VerticalId.HOME, CJRCommonNetworkCall.UserFacing.SILENT).performNetworkRequest();
                }
            }
        }
    }

    public final void vl34YdT(CJROrderSummary cJROrderSummary) {
        this.ngYtJ1cC.clear();
        if (cJROrderSummary.getOrderedCartList() == null || cJROrderSummary.getOrderedCartList().get(0) == null) {
            return;
        }
        CJROrderedCart cJROrderedCart = cJROrderSummary.getOrderedCartList().get(0);
        this.ngYtJ1cC.putAll(cJROrderedCart.getRechargeConfiguration());
        if (cJROrderedCart.getProductDetail() == null) {
            this.fhuc3 = null;
            this.ymaVJO = null;
            this.h8vFiYqL = null;
            return;
        }
        String strValueOf = String.valueOf(net.one97.paytm.recharge.common.utils.AL02fFI.oyaOvpOs(cJROrderedCart.getProductDetail().getCategoryId()));
        this.fhuc3 = (String) HomeBaseActivity.aunfN.get(strValueOf);
        this.ymaVJO = (String) HomeBaseActivity.lxTJQA.get(strValueOf);
        if (TextUtils.isEmpty(this.fhuc3)) {
            this.fhuc3 = (String) net.one97.paytm.recharge.common.utils.ItX6BnZf.eszJ2B0a.zDWsfFRp().get(strValueOf);
        }
        if (TextUtils.isEmpty(this.ymaVJO)) {
            this.ymaVJO = (String) net.one97.paytm.recharge.common.utils.ItX6BnZf.eszJ2B0a.ivfTYNl().get(strValueOf);
        }
        if (cJROrderedCart.getProductDetail().getAttributes() != null) {
            this.h8vFiYqL = cJROrderedCart.getProductDetail().getAttributes().getService();
        }
    }

    public final void vod7XQu(String str, JSONObject jSONObject, String str2) {
        String strIvfTYNl = p497q7.Lx1jI.ivfTYNl(this, str);
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        map.put("ssotoken", str2);
        CJRCommonNetworkCall cJRCommonNetworkCallAXYSYCVY = p601tl.LNd998w.aXYSYCVY(this, strIvfTYNl, this, map, null, CJRCommonNetworkCall.MethodType.POST, jSONObject != null ? jSONObject.toString() : null, new CJRLedgerResponse(), CJRCommonNetworkCall.VerticalId.HOME, CJRCommonNetworkCall.UserFacing.SILENT);
        if (p497q7.LNd998w.dhljW(this)) {
            cJRCommonNetworkCallAXYSYCVY.performNetworkRequest();
        } else {
            jMJwZ(cJRCommonNetworkCallAXYSYCVY);
        }
    }

    public final void vpxfL5(CJROrderSummary cJROrderSummary) {
        ArrayList<CJROrderedCart> orderedCartList;
        String strSMxPLer = GTMLoader.pGHyP().sMxPLer();
        if (TextUtils.isEmpty(strSMxPLer)) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("From", this.fuOP47Cb);
        bundle.putSerializable(p497q7.SFMiYa.EXTRA_ORDERED_ITEM, cJROrderSummary);
        bundle.putString(p497q7.SFMiYa.KEY_STORE_FRONT_URL, strSMxPLer);
        Fragment fragmentIQPti = getSupportFragmentManager().iQPti(Sl.HicDZW.class.getName());
        if (fragmentIQPti == null) {
            getSupportFragmentManager().rtsRj().eLbhX59K(this.dNE3s.getId(), Fragment.instantiate(this, Sl.HicDZW.class.getName(), bundle), Sl.HicDZW.class.getName()).oZ7qYn("FJRSuccessRechargeStorefrontFragment").qLLw0g();
        } else {
            if (!(fragmentIQPti instanceof Sl.HicDZW) || cJROrderSummary == null || (orderedCartList = cJROrderSummary.getOrderedCartList()) == null || orderedCartList.isEmpty()) {
                return;
            }
            ((Sl.HicDZW) fragmentIQPti).aI4k8(cJROrderSummary.getOrderedCartList().get(0));
        }
    }

    public final void vqHdWA(CJRHomePageLayout cJRHomePageLayout) {
        try {
            LinearLayout linearLayout = (LinearLayout) findViewById(R.id.bus_hotel_banner_lyt);
            ImageView imageView = (ImageView) findViewById(R.id.carousal_list);
            if (cJRHomePageLayout == null) {
                linearLayout.setVisibility(8);
                return;
            }
            if (cJRHomePageLayout.getHomePageItemList() != null && cJRHomePageLayout.getHomePageItemList().size() > 0) {
                CJRHomePageItem cJRHomePageItem = cJRHomePageLayout.getHomePageItemList().get(0);
                imageView.setTag(cJRHomePageItem);
                if (cJRHomePageItem != null && cJRHomePageItem.getImageUrl() != null) {
                    Context context = this.sKXAQ1t;
                    if (context == null) {
                        context = imageView.getContext();
                    }
                    com.paytm.utility.imagelib.VVpVRy.zPJpxWz(context).pIeOLUO0(cJRHomePageItem.getImageUrl().replace(" ", "%20")).aXYSYCVY().gbFHS2(null, new HicDZW(imageView, linearLayout));
                }
            }
            imageView.setOnClickListener(new JQAVH());
        } catch (IndexOutOfBoundsException e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        } catch (Exception e11) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e11.getMessage();
            }
        }
    }

    public final void vrMnTL(CJROrderSummaryRefundToBank cJROrderSummaryRefundToBank) {
        TextView textView = (TextView) findViewById(R.id.refund_header);
        TextView textView2 = (TextView) findViewById(R.id.refund_text);
        if (TextUtils.isEmpty(cJROrderSummaryRefundToBank.getTitle()) || TextUtils.isEmpty(cJROrderSummaryRefundToBank.getMessage())) {
            textView.setVisibility(8);
            textView2.setVisibility(8);
        } else {
            textView.setText(cJROrderSummaryRefundToBank.getTitle());
            String str = cJROrderSummaryRefundToBank.getMessage() + ". " + getResources().getString(R.string.order_summary_what_is_paytm_wallet) + "?";
            textView2.setText(str);
            String str2 = getResources().getString(R.string.order_summary_what_is_paytm_wallet) + "?";
            int iIndexOf = str.indexOf(str2);
            try {
                textView2.setMovementMethod(LinkMovementMethod.getInstance());
                Spannable spannable = (Spannable) textView2.getText();
                spannable.setSpan(new ExpandedURLSpanNoUnderline(str2, null), iIndexOf, str2.length() + iIndexOf, 33);
                spannable.setSpan(new ForegroundColorSpan(getResources().getColor(R.color.paytm_blue)), iIndexOf, str2.length() + iIndexOf, 33);
            } catch (Exception e10) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                }
            }
        }
        ((TextView) findViewById(R.id.wallet_statement)).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.Jg4Z0Io9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.qIu9rR4o(view);
            }
        });
        if (!cJROrderSummaryRefundToBank.getBankRefundButtons()) {
            this.s7zrvy2V.setVisibility(8);
        } else {
            if (TextUtils.isEmpty(cJROrderSummaryRefundToBank.getWalletGuid())) {
                return;
            }
            ne1sMd(cJROrderSummaryRefundToBank.getWalletGuid());
        }
    }

    public void vxViW(String str, boolean z10) {
        showProgressDialog(this, getResources().getString(R.string.please_wait_progress_msg));
        String strReplace = xDJjduz(str).replace(" ", "%20");
        if (z10) {
            p601tl.LNd998w.aXYSYCVY(this, strReplace, this, null, null, CJRCommonNetworkCall.MethodType.GET, null, new CJRReplacementResponse(), CJRCommonNetworkCall.VerticalId.HOME, CJRCommonNetworkCall.UserFacing.SILENT).performNetworkRequest();
        } else {
            p601tl.LNd998w.aXYSYCVY(this, strReplace, this, null, null, CJRCommonNetworkCall.MethodType.GET, null, new CJRActionResponse(), CJRCommonNetworkCall.VerticalId.HOME, CJRCommonNetworkCall.UserFacing.SILENT).performNetworkRequest();
        }
    }

    public final void vxfwH(RecyclerView recyclerView) {
        recyclerView.setVisibility(0);
    }

    public final void w9iRcFks(CJRReplacementResponse cJRReplacementResponse) {
        Intent intent = new Intent();
        intent.putExtra("extra_home_data", cJRReplacementResponse);
        intent.putExtra("fragment_name", "select_reason_fragment");
        intent.putExtra(p497q7.SFMiYa.EXTRA_SERIALIZABLE_SHIPPING_ADDRESS, this.t6vEnjR.getShippingAddress());
        CJROrderedCart cJROrderedCart = this.lF33E;
        if (cJROrderedCart != null && cJROrderedCart.getProductDetail() != null) {
            intent.putExtra(p497q7.SFMiYa.CART_ITEM, this.lF33E);
            intent.putExtra(p497q7.SFMiYa.IS_CHILD_ORDER, this.lF33E.isReplacement());
            if (!TextUtils.isEmpty(this.n9X1Hwmn)) {
                intent.putExtra(p497q7.SFMiYa.EXTRA_REPLACE_TITLE, this.n9X1Hwmn);
            }
            if (!TextUtils.isEmpty(this.cYUiV)) {
                intent.putExtra(p497q7.SFMiYa.REPLACEMENT_PARENT_ORDER, this.cYUiV);
            }
        }
        intent.putExtra("target_activity_tag", "RNRActivityTag");
        intent.putExtra("result_code_required", 2);
        p594te.MY3jR.ceTXybVl(this, intent);
    }

    public final void wH5JEJI(CJRCSTRaiseIssueList cJRCSTRaiseIssueList) {
        if (cJRCSTRaiseIssueList.containsMetaData()) {
            this.k5jtefQd = cJRCSTRaiseIssueList.getMetaData();
        }
        if (cJRCSTRaiseIssueList.isContainingIssues()) {
            findViewById(R.id.contact_us_container).setVisibility(0);
            RecyclerView recyclerView = (RecyclerView) findViewById(R.id.cst_issues_recycler_view);
            recyclerView.setVisibility(0);
            this.t6vEnjR.getOrderedCartList().get(0).setOrderId(this.t6vEnjR.getId());
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            Nb.MY3jR mY3jR = new Nb.MY3jR(this, null, cJRCSTRaiseIssueList.getIssueTypeObjects(), this.t6vEnjR.getOrderedCartList().get(0));
            recyclerView.setAdapter(mY3jR);
            ArrayList arrayList = this.k5jtefQd;
            if (arrayList != null) {
                mY3jR.rJCQt16(arrayList);
            }
            if (this.f6F84m) {
                vxfwH(recyclerView);
            }
        }
    }

    public final void wPa3aKv() {
        try {
            net.one97.paytm.gtm.LNd998w.rD35B(Ac.RFQ3AA8.GTM_EVENT_MOVIE_BOOKING_SUCCESSFUL, this);
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public final void waq9tYt(CJRItem cJRItem) {
        if (cJRItem != null) {
            this.zJbzlQN.put("search_type", cJRItem.getSearchType());
            this.zJbzlQN.put("search_category", cJRItem.getSearchCategory());
            this.zJbzlQN.put("search_term", cJRItem.getSearchTerm());
            this.zJbzlQN.put("search_result_type", cJRItem.getSearchResultType());
        }
    }

    public void wes11E(CJRLedgerResponse cJRLedgerResponse) {
        if (cJRLedgerResponse != null) {
            p497q7.Lx1jI.iu8f9oI(this, null, cJRLedgerResponse.getDisplayMessage());
        }
    }

    public final void wh4NEL(View view, CJRSellerRatings cJRSellerRatings, boolean z10) {
        if (view != null) {
            try {
                if (view.getTag() == null) {
                    return;
                }
            } catch (Exception e10) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                    return;
                }
                return;
            }
        }
        LzHtV lzHtV = new LzHtV();
        lzHtV.r1Qlf = (TextView) view.findViewById(R.id.seller_info_txt);
        tRWwZ1(lzHtV, (CJROrderedCart) view.getTag(), cJRSellerRatings);
    }

    public final void wly6k() {
        if (net.one97.paytm.widget.LksRT6.rjljd6i()) {
            qxaeMne0();
            this.yuVF0a = new HUwff();
            new Timer().schedule(this.yuVF0a, p497q7.SFMiYa.ANIM_VIEWPAGER_DELAY);
        }
    }

    public void wsyZI(CJROrderSummary cJROrderSummary) {
        if (cJROrderSummary.getOrderedCartList().size() < 2) {
            matvl(0, cJROrderSummary);
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        TextView textView = new TextView(this);
        textView.setText(getResources().getString(R.string.contact_us_title_query_regarding));
        textView.setPadding(10, 10, 10, 10);
        textView.setGravity(17);
        textView.setTextSize(20.0f);
        textView.setTextColor(getResources().getColor(R.color.color_33b5e5));
        ListView listView = new ListView(this);
        listView.setChoiceMode(1);
        listView.setAdapter((ListAdapter) new Ctz0A(this));
        listView.setOnItemClickListener(new AAnYcst());
        builder.setCustomTitle(textView);
        builder.setCancelable(true);
        builder.setInverseBackgroundForced(true);
        builder.setPositiveButton(R.string.f3883ok, new RFQ3AA8(listView, cJROrderSummary));
        builder.setView(listView);
        AlertDialog alertDialogCreate = builder.create();
        this.nQhc4EwB = alertDialogCreate;
        alertDialogCreate.setCanceledOnTouchOutside(true);
        this.pnM8H = 0;
        this.nQhc4EwB.show();
    }

    public final void wt5kWWR() {
        Intent intentRjljd6i = net.one97.paytm.utils.Wl27nX2.rjljd6i(this);
        intentRjljd6i.putExtra("previousScreen", p497q7.SFMiYa.URL_TYPE_BUS_ORDER_SUMMARY);
        startActivity(intentRjljd6i);
    }

    public final void x4oUodZ() {
        TextView textView = (TextView) findViewById(R.id.txt_tax_data_total);
        CJROrderSummary cJROrderSummary = this.t6vEnjR;
        if (cJROrderSummary == null || cJROrderSummary.getOtherTaxes() == null || this.t6vEnjR.getOtherTaxes().size() <= 0) {
            findViewById(R.id.lyt_tax_data).setVisibility(8);
            return;
        }
        Iterator<CJROtherTaxes> it2 = this.t6vEnjR.getOtherTaxes().iterator();
        double dDoubleValue = 0.0d;
        while (it2.hasNext()) {
            dDoubleValue += Double.valueOf(it2.next().getValue()).doubleValue();
        }
        textView.setText(getString(R.string.rupee_symbol) + " " + p497q7.Lx1jI.wtGiK9b(dDoubleValue));
        findViewById(R.id.lyt_tax_data).setVisibility(0);
        ((ImageView) findViewById(R.id.txt_tax_info)).setOnClickListener(new UvR31Td());
    }

    public final void xAA2Jx() {
        if (this.t6vEnjR.getAggregateItemPrice() == null || this.t6vEnjR.getAggregateItemPrice().equalsIgnoreCase("0")) {
            findViewById(R.id.lyt_order_total).setVisibility(8);
        } else {
            ((TextView) findViewById(R.id.txt_order_total)).setText(getResources().getString(R.string.f3885rs) + " " + p497q7.Lx1jI.gA0EO(String.valueOf(this.t6vEnjR.getAggregateItemPrice())));
        }
        TextView textView = (TextView) findViewById(R.id.txt_shipping_charge);
        TextView textView2 = (TextView) findViewById(R.id.txt_conv_fee);
        if (this.t6vEnjR.getNeedShipping()) {
            if (this.t6vEnjR.getOrderedCartList() != null && this.t6vEnjR.getOrderedCartList().size() == 1 && uyFebS()) {
                if (this.t6vEnjR.getShippingAmount() > 0.0d) {
                    ((TextView) findViewById(R.id.txt_shipping_charge_lable)).setText(getResources().getString(R.string.convenience_fee));
                    findViewById(R.id.lyt_convinience_fee).setVisibility(8);
                } else if (this.t6vEnjR.getConvFee() > 0.0d) {
                    findViewById(R.id.lyt_shipping_charge).setVisibility(8);
                    textView2.setText(getResources().getString(R.string.f3885rs) + " " + p497q7.Lx1jI.gA0EO(String.valueOf(this.t6vEnjR.getConvFee())));
                }
            }
            if (this.t6vEnjR.getShippingAmount() > 0.0d) {
                textView.setText(getResources().getString(R.string.f3885rs) + " " + p497q7.Lx1jI.gA0EO(String.valueOf(this.t6vEnjR.getShippingAmount())));
            } else {
                textView.setText(getResources().getString(R.string.order_summary_free_txt));
            }
        } else {
            findViewById(R.id.lyt_shipping_charge).setVisibility(8);
        }
        if (gkH7cc5()) {
            if (this.t6vEnjR.getmConFee() > 0.0d) {
                textView2.setText(getResources().getString(R.string.f3885rs) + " " + p497q7.Lx1jI.gA0EO(String.valueOf(this.t6vEnjR.getmConFee())));
            } else {
                findViewById(R.id.lyt_convinience_fee).setVisibility(8);
            }
        } else if (this.t6vEnjR.getConvFee() > 0.0d) {
            textView2.setText(getResources().getString(R.string.f3885rs) + " " + p497q7.Lx1jI.gA0EO(String.valueOf(this.t6vEnjR.getConvFee())));
        } else {
            findViewById(R.id.lyt_convinience_fee).setVisibility(8);
        }
        if (this.t6vEnjR.getDiscountAmount() > 0.0d) {
            ((TextView) findViewById(R.id.txt_discount)).setText("- " + getResources().getString(R.string.f3885rs) + " " + p497q7.Lx1jI.gA0EO(String.valueOf(this.t6vEnjR.getDiscountAmount())));
        } else {
            findViewById(R.id.lyt_discount).setVisibility(8);
        }
        x4oUodZ();
        if (TextUtils.isEmpty(this.t6vEnjR.getPromoDescription()) || TextUtils.isEmpty(this.t6vEnjR.getPromoDescription().trim())) {
            findViewById(R.id.lyt_extra_discount).setVisibility(8);
        } else {
            TextView textView3 = (TextView) findViewById(R.id.txt_extra_discount_lable);
            int iMyMyVU = p497q7.LNd998w.myMyVU(this);
            textView3.setPadding(iMyMyVU, 0, iMyMyVU, iMyMyVU);
            textView3.setText(this.t6vEnjR.getPromoDescription());
            findViewById(R.id.lyt_extra_discount).setVisibility(0);
        }
        if (findViewById(R.id.lyt_order_total).getVisibility() == 8 && findViewById(R.id.lyt_shipping_charge).getVisibility() == 8 && findViewById(R.id.lyt_discount).getVisibility() == 8) {
            findViewById(R.id.sep_above_total).setVisibility(8);
        }
    }

    public String xDJjduz(String str) {
        String str2;
        Uri uri = Uri.parse(str);
        if (uri == null) {
            str2 = str + "&";
        } else if (uri.getQuery() != null) {
            str2 = str + "&";
        } else {
            str2 = str + "?";
        }
        return str2 + "sso_token=" + net.one97.paytm.utils.CPitRVD.eszJ2B0a(getApplicationContext()).bsO5Vo("sso_token=", "", false);
    }

    public final void xFmLf4P() {
        try {
            ((TextView) findViewById(R.id.txt_total_payment)).setText(getResources().getString(R.string.f3885rs) + " " + p497q7.Lx1jI.gA0EO(String.valueOf(this.t6vEnjR.getGrandTotal())));
            TextView textView = (TextView) findViewById(R.id.txt_total_amount_payed);
            if ((this.t6vEnjR.getOrderedCartList() == null || this.t6vEnjR.getOrderedCartList().get(0).getSubscription() == null || this.t6vEnjR.getOrderedCartList().get(0).getSubscription().getSubscriptionInfo() == null) ? false : this.t6vEnjR.getOrderedCartList().get(0).getSubscription().getIsSubscribed()) {
                textView.setText(getResources().getString(R.string.f3885rs) + " " + p497q7.Lx1jI.gA0EO(String.valueOf(this.t6vEnjR.getOrderedCartList().get(0).getSubscription().getSubscriptionInfo().getSubscriptionAmount())));
                return;
            }
            textView.setText(getResources().getString(R.string.f3885rs) + " " + p497q7.Lx1jI.gA0EO(String.valueOf(this.t6vEnjR.getGrandTotal())));
        } catch (Exception unused) {
        }
    }

    public final void xJ8JYB4(LzHtV lzHtV, CJROrderedCart cJROrderedCart) {
        if (cJROrderedCart != null && cJROrderedCart.getStatus() != null) {
            lzHtV.xh7Miikf.setVisibility(0);
            lzHtV.xh7Miikf.setText(p497q7.Lx1jI.dPwO8aR(cJROrderedCart.getStatus()));
            if (cJROrderedCart.getStatus() == null || TextUtils.isEmpty(cJROrderedCart.getStatus())) {
                lzHtV.xh7Miikf.setVisibility(8);
            } else {
                lzHtV.xh7Miikf.setVisibility(0);
                bSWlk2Z(lzHtV.xh7Miikf, cJROrderedCart, null);
            }
        }
        fJY40(lzHtV.xh7Miikf.getText().toString(), lzHtV.dUI84.getText().toString(), lzHtV.kOOHmYh);
    }

    public final void xK57Pq() {
        if (this.rezJjFJo) {
            return;
        }
        this.rezJjFJo = true;
        this.hbAvDA5 = (RelativeLayout) findViewById(R.id.order_summary_footer_lyt);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.banner_header_lyt);
        CJRHomePageV2 cJRHomePageV2 = this.kZTVc;
        if (cJRHomePageV2 != null) {
            ArrayList arrayListZYX19F2d = zYX19F2d(cJRHomePageV2);
            if (arrayListZYX19F2d == null || arrayListZYX19F2d.size() <= 0 || o1ATe()) {
                this.hbAvDA5.setVisibility(0);
                relativeLayout.setVisibility(8);
            } else {
                zJ92UHD();
                this.hbAvDA5.setVisibility(8);
                relativeLayout.setVisibility(0);
            }
        }
    }

    public final void xPVGQCf() {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        CJROrderSummary cJROrderSummary = this.t6vEnjR;
        if (cJROrderSummary == null) {
            return;
        }
        try {
            Iterator<CJROrderedCart> it2 = cJROrderSummary.getOrderedCartList().iterator();
            String str = "";
            String str2 = "";
            String str3 = str2;
            String str4 = str3;
            String str5 = str4;
            String str6 = str5;
            String string = str6;
            String str7 = null;
            String str8 = string;
            while (true) {
                i10 = 0;
                if (!it2.hasNext()) {
                    break;
                }
                CJROrderedCart next = it2.next();
                if (Dg.MY3jR.zDWsfFRp(next)) {
                    JSONObject fullFillment = next.getFullFillmentOject().getFullFillment();
                    if (Dg.MY3jR.ivfTYNl(fullFillment)) {
                        JSONObject jSONObject = fullFillment.getJSONObject("order_data").getJSONArray("items").getJSONObject(0).getJSONObject("journey_detail");
                        String string2 = jSONObject.getString("boarding_date_time");
                        String string3 = fullFillment.getString("from");
                        String string4 = fullFillment.getString("to");
                        String string5 = jSONObject.getString("arrival_date_time");
                        String strEszJ2B0a = Dg.MY3jR.eszJ2B0a("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", string2, "hh:mm a");
                        String strEszJ2B0a2 = Dg.MY3jR.eszJ2B0a("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", string5, "hh:mm a");
                        String string6 = jSONObject.getString("bus_type");
                        String string7 = jSONObject.getString(Ac.RFQ3AA8.GTM_KEY_BUS_OPERATOR_NAME);
                        string = jSONObject.getString("boarding_point_name");
                        str = strEszJ2B0a;
                        str5 = string7;
                        str7 = string3;
                        str2 = string2;
                        str8 = strEszJ2B0a2;
                        str6 = string6;
                        str4 = string4;
                        str3 = string5;
                    }
                }
            }
            Calendar calendar = Calendar.getInstance();
            if (TextUtils.isEmpty(str) || str.length() <= 5) {
                i11 = 0;
                i12 = 0;
            } else {
                int i22 = Integer.parseInt(str.substring(0, 2));
                int i23 = Integer.parseInt(str.substring(3, 5));
                if (i22 >= 12) {
                    i22 = i22 < 24 ? i22 - 12 : 0;
                }
                i11 = i22;
                i12 = i23;
            }
            if (TextUtils.isEmpty(str2) || str2.length() <= 9) {
                i13 = 0;
                i14 = 0;
                i15 = 0;
            } else {
                try {
                    i13 = Integer.parseInt(str2.substring(0, 4));
                    try {
                        i14 = Integer.parseInt(str2.substring(5, 7));
                        try {
                            i15 = Integer.parseInt(str2.substring(8, 10));
                        } catch (Exception e10) {
                            e = e10;
                            e.getMessage();
                            i15 = 0;
                        }
                    } catch (Exception e11) {
                        e = e11;
                        i14 = 0;
                    }
                } catch (Exception e12) {
                    e = e12;
                    i13 = 0;
                    i14 = 0;
                }
            }
            calendar.set(i13, i14 - 1, i15, i11, i12);
            int i24 = i11;
            long timeInMillis = calendar.getTimeInMillis();
            if (TextUtils.isEmpty(str8) || str8.length() <= 5) {
                i16 = 0;
                i17 = 0;
            } else {
                int i25 = Integer.parseInt(str8.substring(0, 2));
                int i26 = Integer.parseInt(str8.substring(3, 5));
                if (i24 >= 12) {
                    i25 = i25 < 24 ? i25 - 12 : 0;
                }
                i16 = i25;
                i17 = i26;
            }
            Calendar calendar2 = Calendar.getInstance();
            if (TextUtils.isEmpty(str3) || str3.length() <= 9) {
                i18 = 0;
                i19 = 0;
            } else {
                try {
                    i21 = Integer.parseInt(str3.substring(0, 4));
                    try {
                        i20 = Integer.parseInt(str3.substring(5, 7));
                        try {
                            i10 = Integer.parseInt(str3.substring(8, 10));
                        } catch (Exception e13) {
                            e = e13;
                            e.getMessage();
                        }
                    } catch (Exception e14) {
                        e = e14;
                        i20 = 0;
                    }
                } catch (Exception e15) {
                    e = e15;
                    i20 = 0;
                    i21 = 0;
                }
                i18 = i21;
                i19 = i10;
                i10 = i20;
            }
            calendar2.set(i18, i10 - 1, i19, i16, i17);
            long timeInMillis2 = calendar2.getTimeInMillis();
            ContentResolver contentResolver = getContentResolver();
            ContentValues contentValues = new ContentValues();
            contentValues.put("dtstart", Long.valueOf(timeInMillis));
            contentValues.put("dtend", Long.valueOf(timeInMillis2));
            contentValues.put("title", "Bus from " + str7 + " to " + str4);
            contentValues.put(p497q7.SFMiYa.UTILITY_KEY_DESCRIPTION, "Operator Name: " + str5 + " \nBus Type: " + str6 + "\nBoarding Point: " + string);
            contentValues.put("calendar_id", (Long) 3L);
            contentValues.put("eventTimezone", "America/Los_Angeles");
            contentResolver.insert(CalendarContract.Events.CONTENT_URI, contentValues);
        } catch (Exception e16) {
            e16.getMessage();
        }
    }

    public final boolean xpUQKT(CJROrderSummaryProductDetail cJROrderSummaryProductDetail) {
        if (cJROrderSummaryProductDetail != null) {
            return "Deals".equalsIgnoreCase(cJROrderSummaryProductDetail.getVertical());
        }
        return false;
    }

    public final int xpah1X(ArrayList arrayList, CJROrderedCart cJROrderedCart) {
        if (cJROrderedCart == null || arrayList == null || arrayList.size() == 0) {
            return 0;
        }
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            if (cJROrderedCart.getId() == ((CJROrderedCart) arrayList.get(i10)).getId()) {
                return i10;
            }
        }
        return 0;
    }

    public void yCg4C59z() {
        HashMap map = new HashMap();
        map.put(GAUtil.EVENT, "custom_event");
        map.put("user_id", p497q7.LNd998w.gOqrBax(this.sKXAQ1t));
        map.put("vertical_name", Ac.RFQ3AA8.GTM_DIGITAL_GOLD_VERTICAL_NAME);
        map.put("event_category", "digital_sip_gold");
        map.put("event_action", "create_gold_plan_summary_page_clicked");
        try {
            net.one97.paytm.gtm.LNd998w.cSo0B(map, this.sKXAQ1t);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void yHirl(String str) {
        if (this.b1ifR025) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage(str).setCancelable(false);
        builder.setPositiveButton(getResources().getString(R.string.f3883ok), new Q5YIo());
        builder.show();
        this.b1ifR025 = true;
    }

    public final void yUyMZu() {
        this.xdu68 = (getApplicationContext() == null || GTMLoader.pGHyP() == null) ? null : GTMLoader.pGHyP().lLajV96G();
    }

    public final void ybuvckV() {
        AJROrderSummaryActivityBase aJROrderSummaryActivityBase;
        IntentFilter intentFilter = new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE");
        if (Build.VERSION.SDK_INT >= 26) {
            aJROrderSummaryActivityBase = this;
            aJROrderSummaryActivityBase.registerReceiver(this.zqnm7T, intentFilter, AddMoneyConstants.PERMISSION_STRING_COMMON_RECEIVER, null, 4);
        } else {
            aJROrderSummaryActivityBase = this;
            registerReceiver(aJROrderSummaryActivityBase.zqnm7T, intentFilter, AddMoneyConstants.PERMISSION_STRING_COMMON_RECEIVER, null);
        }
        aJROrderSummaryActivityBase.oXxpXY = nXpFZpm(Uri.parse(aJROrderSummaryActivityBase.bHQIPFRl));
    }

    public final void ycA86(View view) {
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.pfa_description_layout, (ViewGroup) null);
        viewInflate.setBackground(getResources().getDrawable(R.drawable.more_info_callout_pdp_02));
        List listYeAakhkZ = GTMLoader.pGHyP().yeAakhkZ();
        TextView textView = (TextView) viewInflate.findViewById(R.id.pfa_desc_text_1);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.pfa_desc_text_2);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.pfa_desc_text_3);
        TextView textView4 = (TextView) viewInflate.findViewById(R.id.pfa_desc_text_4);
        if (listYeAakhkZ != null && listYeAakhkZ.size() > 0) {
            if (listYeAakhkZ.get(0) != null) {
                textView.setText((CharSequence) listYeAakhkZ.get(0));
            }
            if (listYeAakhkZ.get(1) != null) {
                textView2.setText((CharSequence) listYeAakhkZ.get(1));
            }
            if (listYeAakhkZ.get(2) != null) {
                textView3.setText((CharSequence) listYeAakhkZ.get(2));
            }
            if (listYeAakhkZ.get(3) != null) {
                textView4.setText((CharSequence) listYeAakhkZ.get(3));
            }
        }
        PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2);
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setOutsideTouchable(true);
        popupWindow.showAsDropDown(view);
    }

    public final void ydGOtm8(TextView textView, TextView textView2, String str, CJROrderedCart cJROrderedCart) {
        textView.setVisibility(8);
        CJROrderSummaryProductDetail productDetail = cJROrderedCart.getProductDetail();
        if (productDetail != null) {
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(productDetail.getVertical())) {
                textView2.setVisibility(8);
                return;
            }
            if (this.vuQglJb) {
                textView2.setVisibility(8);
                return;
            }
            if (productDetail.getVertical() == null || TextUtils.isEmpty(productDetail.getVertical())) {
                textView2.setVisibility(8);
                return;
            }
            if (cJROrderedCart.getIsRepeat()) {
                textView2.setVisibility(0);
                textView2.setText(getResources().getString(R.string.order_summary_repeat_txt));
            } else if (cJROrderedCart.getIsRetry()) {
                textView2.setVisibility(0);
                textView2.setText(getResources().getString(R.string.order_summary_retry_txt));
            } else {
                textView2.setVisibility(8);
            }
            textView2.setOnClickListener(new B7egvu(productDetail, cJROrderedCart, this));
        }
    }

    public final void ydWkWRd(CJRLedger cJRLedger) {
        this.s7zrvy2V.setVisibility(8);
        if (cJRLedger.getTransactionList() == null || cJRLedger.getTransactionList().size() < 1) {
            return;
        }
        ArrayList<CJRButton> buttonList = cJRLedger.getTransactionList().get(0).getButtonList();
        if (buttonList == null || buttonList.size() <= 0) {
            this.mC2esWGU.setVisibility(8);
            return;
        }
        this.mC2esWGU.setVisibility(0);
        this.mC2esWGU.removeAllViews();
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < buttonList.size(); i10++) {
            if (!mEK9Xv(buttonList.get(i10))) {
                int size = arrayList.size();
                arrayList.add(buttonList.get(i10).getButtonName());
                buttonList.get(i10).setButtonTag(size);
            }
        }
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            Button buttonI73tA = i73tA((String) arrayList.get(i11), i11);
            LinearLayout linearLayout = new LinearLayout(this);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            linearLayout.setPadding(0, 0, (int) (((double) this.gPR8wSDL) * 0.5d), 0);
            linearLayout.addView(buttonI73tA, layoutParams);
            buttonI73tA.setBackgroundResource(R.drawable.bg_btn_transaction);
            buttonI73tA.getLayoutParams().height = (int) ((getResources().getDisplayMetrics().density * 35.0f) + 0.5f);
            buttonI73tA.setOnClickListener(new SFMiYa(cJRLedger, i11));
            this.mC2esWGU.addView(linearLayout);
        }
    }

    public final void yhHcx(String str) {
        try {
            String strJQ1un5PA = GTMLoader.pGHyP().jQ1un5PA();
            String strBsO5Vo = net.one97.paytm.utils.CPitRVD.eszJ2B0a(getApplicationContext()).bsO5Vo("sso_token=", "", false);
            if (strJQ1un5PA == null || strBsO5Vo.equals("")) {
                return;
            }
            String str2 = (strJQ1un5PA + "?sso_token=" + strBsO5Vo) + "&item_id" + p497q7.SFMiYa.EQUAL_TO + str;
            new HashMap().put("Content-Type", "application/json");
            p601tl.LNd998w.aXYSYCVY(this, str2, this, null, null, CJRCommonNetworkCall.MethodType.GET, null, new CJROrderSummarySellarRating(), CJRCommonNetworkCall.VerticalId.HOME, CJRCommonNetworkCall.UserFacing.SILENT).performNetworkRequest();
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public final /* synthetic */ Unit ysuR0() {
        SanitizedResponseModel sanitizedResponse = SFInterface.INSTANCE.getSanitizedResponse((HomeResponse) new Gson().fromJson(new Gson().toJson(this.kZTVc), HomeResponse.class), false);
        this.jpIDt.post(new FtRxP0tp(new Nb.RFQ3AA8(this, sanitizedResponse.getRvWidgets(), sanitizedResponse.getGaListener())));
        return null;
    }

    public final boolean yxMZMDE() {
        return true;
    }

    public final void yxYvjLW(CJROrderedCart cJROrderedCart) {
        try {
            AlertDialog alertDialogCreate = new AlertDialog.Builder(this).create();
            View viewInflate = getLayoutInflater().inflate(R.layout.tax_breakdown_layout, (ViewGroup) null);
            LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.price_break_up_container);
            TextView textView = (TextView) viewInflate.findViewById(R.id.container_header);
            if (cJROrderedCart != null) {
                textView.setText(getResources().getString(R.string.price_breakup));
            } else {
                textView.setText(getResources().getString(R.string.tax_breakup));
            }
            if (cJROrderedCart != null) {
                linearLayout.addView(gN3IwJ(String.valueOf(cJROrderedCart.getAggregateItemPrice()), getResources().getString(R.string.price)));
                String convFee = cJROrderedCart.getConvFee();
                if (convFee != null && !TextUtils.isEmpty(convFee) && !convFee.equalsIgnoreCase(p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL)) {
                    linearLayout.addView(gN3IwJ(String.valueOf(Double.parseDouble(cJROrderedCart.getConvFee())), getResources().getString(R.string.convenience_fee) + " " + getResources().getString(R.string.inclusive_of_tax_braces)));
                }
                if (cJROrderedCart.getDiscountAmount() > 0.0d) {
                    linearLayout.addView(gN3IwJ(String.valueOf(cJROrderedCart.getDiscountAmount()), getResources().getString(R.string.discount)));
                }
            }
            alertDialogCreate.setView(viewInflate);
            alertDialogCreate.setCancelable(true);
            alertDialogCreate.setCanceledOnTouchOutside(true);
            alertDialogCreate.show();
        } catch (Exception e10) {
            getLocalClassName();
            e10.getMessage();
        }
    }

    public final void z7TeL(LzHtV lzHtV, CJROrderedCart cJROrderedCart) {
        if (cJROrderedCart != null) {
            aZjgV67(lzHtV, cJROrderedCart);
            xJ8JYB4(lzHtV, cJROrderedCart);
            if (cJROrderedCart.getStatusText() == null || TextUtils.isEmpty(cJROrderedCart.getStatusText())) {
                lzHtV.nuVNgEgU.setVisibility(8);
            } else {
                lzHtV.nuVNgEgU.setVisibility(0);
                lzHtV.nuVNgEgU.setText(cJROrderedCart.getStatusText());
            }
        }
    }

    public final void zDCKM() {
        ArrayList<CJROrderedCart> orderedCartList = this.t6vEnjR.getOrderedCartList();
        HashMap map = new HashMap();
        for (CJROrderedCart cJROrderedCart : orderedCartList) {
            if (cJROrderedCart.getProductDetail() != null) {
                CJROrderSummaryProductDetail productDetail = cJROrderedCart.getProductDetail();
                String strValueOf = String.valueOf(productDetail.getId());
                productDetail.setDiscountedPrice(cJROrderedCart.getTotalPrice());
                ArrayList arrayList = (ArrayList) map.get(strValueOf);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    map.put(strValueOf, arrayList);
                }
                arrayList.add(productDetail);
            }
        }
        Iterator it2 = map.keySet().iterator();
        while (it2.hasNext()) {
            Iterator it3 = ((ArrayList) map.get((String) it2.next())).iterator();
            if (it3.hasNext()) {
                CJROrderSummaryProductDetail cJROrderSummaryProductDetail = (CJROrderSummaryProductDetail) it3.next();
                net.one97.paytm.B7egvu.eszJ2B0a(net.one97.paytm.B7egvu.eszJ2B0a + cJROrderSummaryProductDetail.getCategoryMapPath(), String.valueOf(cJROrderSummaryProductDetail.getDiscountedPrice()));
            }
        }
    }

    public final Object zDOLcbc(CJROrderedCart cJROrderedCart) {
        if (pZi0n(this.t6vEnjR) && eg2JS(cJROrderedCart)) {
            return Ac.RFQ3AA8.GTM_EVENT_ACTION_ORDER_SUCCESS;
        }
        return (mbWjAV(this.t6vEnjR) || mQ7QZuNA(cJROrderedCart)) ? Ac.RFQ3AA8.GTM_EVENT_ACTION_ORDER_UNSUCCESSFUL : Ac.RFQ3AA8.GTM_EVENT_ACTION_ORDER_IN_PROCESS;
    }

    public void zDYgPsj(CJROrderSummaryRatingModel cJROrderSummaryRatingModel, CJROrderedCart cJROrderedCart, CJRSellerRatings cJRSellerRatings) {
        AlertDialog.Builder builder = p497q7.Lx1jI.wzitIAJ8() >= 11 ? new AlertDialog.Builder(this, 3) : new AlertDialog.Builder(this);
        View viewGQPRgpV = gQPRgpV(cJROrderSummaryRatingModel, cJROrderedCart, cJRSellerRatings);
        if (viewGQPRgpV != null) {
            builder.setView(viewGQPRgpV);
            builder.show();
        }
    }

    public final void zJ92UHD() {
        com.paytm.utility.storage.MY3jR.eszJ2B0a(new Function0() { // from class: net.one97.paytm.U080F
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.njNibPNp.ysuR0();
            }
        });
    }

    public final void zM4BwO6(String str) {
        HashMap map = new HashMap();
        map.put("event_category", this.egPsQi);
        map.put("event_action", "payment_successful");
        map.put("event_label", str);
        map.put("user_id", p497q7.LNd998w.gOqrBax(this));
        net.one97.paytm.gtm.LNd998w.jwHWK("custom_event", map, this);
    }

    public final boolean zMO5wV() {
        ArrayList<CJROrderedCart> orderedCartList;
        CJROrderSummaryProductDetail productDetail;
        CJROrderSummary cJROrderSummary = this.t6vEnjR;
        return (cJROrderSummary == null || (orderedCartList = cJROrderSummary.getOrderedCartList()) == null || orderedCartList.size() < 1 || (productDetail = orderedCartList.get(0).getProductDetail()) == null || TextUtils.isEmpty(productDetail.getProductType()) || TextUtils.isEmpty(productDetail.getVertical()) || !productDetail.getProductType().equalsIgnoreCase(p497q7.SFMiYa.MARKETPLACE) || !productDetail.getVertical().equalsIgnoreCase(p497q7.SFMiYa.FS_NAME_HOTELS)) ? false : true;
    }

    public final void zVmLcR(TextView textView, CJRAddress cJRAddress) {
        textView.setText("");
        if (cJRAddress.getName() != null) {
            textView.append(Html.fromHtml(cJRAddress.getName() + "<br/>"));
        }
        if (cJRAddress.getAddress1() != null) {
            textView.append(Html.fromHtml(cJRAddress.getAddress1() + ",<br/>"));
        }
        if (cJRAddress.getAddress2() != null) {
            textView.append(Html.fromHtml(cJRAddress.getAddress2() + ",<br/>"));
        }
        if (cJRAddress.getCity() != null) {
            textView.append(Html.fromHtml(cJRAddress.getCity() + "- "));
        }
        if (cJRAddress.getPin() != null) {
            textView.append(Html.fromHtml(cJRAddress.getPin() + ", <br/>"));
        }
        if (cJRAddress.getState() != null) {
            textView.append(Html.fromHtml(cJRAddress.getState() + ",<br/>"));
        }
        if (cJRAddress.getMobile() != null) {
            textView.append(Html.fromHtml(getResources().getString(R.string.label_mobile) + ": +91" + cJRAddress.getMobile()));
        }
    }

    public final long zYSqZs0r() {
        CJROrderSummary cJROrderSummary = this.t6vEnjR;
        if (cJROrderSummary != null) {
            for (CJROrderedCart cJROrderedCart : cJROrderSummary.getOrderedCartList()) {
                if (cJROrderedCart != null && cJROrderedCart.isReplacement() && cJROrderedCart.getParentOrderId() > 0) {
                    return cJROrderedCart.getParentOrderId();
                }
            }
        }
        return 0L;
    }

    public ArrayList zYX19F2d(CJRHomePageV2 cJRHomePageV2) {
        ArrayList<CJRHomePageDetailV2> arrayList = cJRHomePageV2.getmPage();
        ArrayList arrayList2 = new ArrayList();
        Iterator<CJRHomePageDetailV2> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.addAll(it2.next().getHomePageLayoutList());
        }
        return arrayList2;
    }

    public void zf8FpS1(final TextView textView) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        TextView textView2 = new TextView(this);
        int iMyMyVU = p497q7.LNd998w.myMyVU(this);
        textView2.setText(getResources().getString(R.string.change_alert_title));
        textView2.setPadding(iMyMyVU, iMyMyVU, iMyMyVU, iMyMyVU);
        textView2.setGravity(17);
        textView2.setTextSize(20.0f);
        textView2.setTextColor(getResources().getColor(R.color.color_33b5e5));
        ListView listView = new ListView(this);
        listView.setChoiceMode(1);
        final Nb.N1vNRFSd n1vNRFSd = new Nb.N1vNRFSd(this, this.cVesuPTl, this.dJso1, iMyMyVU);
        listView.setAdapter((ListAdapter) n1vNRFSd);
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: net.one97.paytm.Gyx10a
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
                this.njNibPNp.rtIwDL(n1vNRFSd, adapterView, view, i10, j10);
            }
        });
        builder.setCustomTitle(textView2);
        builder.setCancelable(false);
        builder.setInverseBackgroundForced(true);
        builder.setPositiveButton(getResources().getString(R.string.f3883ok), new DialogInterface.OnClickListener() { // from class: net.one97.paytm.NUIvmoc
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                this.njNibPNp.q5Y9H(textView, dialogInterface, i10);
            }
        });
        builder.setNegativeButton(getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() { // from class: net.one97.paytm.O5Z56VT6
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                this.njNibPNp.hza9qIC(dialogInterface, i10);
            }
        });
        builder.setView(listView);
        AlertDialog alertDialogCreate = builder.create();
        this.i1TWm = alertDialogCreate;
        this.rmtav5sj = 0;
        alertDialogCreate.show();
    }

    public final void zq6V6ss(LzHtV lzHtV, CJROrderSummaryMetadataResponse cJROrderSummaryMetadataResponse, CJROrderedCart cJROrderedCart) {
        try {
            CJROrderSummary cJROrderSummary = this.t6vEnjR;
            if (cJROrderSummary == null || TextUtils.isEmpty(cJROrderSummary.getPaymentSummary())) {
                lzHtV.znIff.setVisibility(8);
            } else {
                lzHtV.znIff.setVisibility(0);
                lzHtV.znIff.setText(this.t6vEnjR.getPaymentSummary());
            }
            if (TextUtils.isEmpty(cJROrderSummaryMetadataResponse.getMovie())) {
                lzHtV.mO2eijT.setVisibility(8);
                return;
            }
            lzHtV.mO2eijT.setVisibility(0);
            String movie = cJROrderSummaryMetadataResponse.getMovie();
            if (!TextUtils.isEmpty(cJROrderSummaryMetadataResponse.getLanguage())) {
                movie = movie + " | " + cJROrderSummaryMetadataResponse.getLanguage();
            }
            lzHtV.mO2eijT.setText(movie);
        } catch (Exception unused) {
        }
    }

    public final void zrwc2M8() {
        RelativeLayout relativeLayout = this.z8FYmQ;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
    }

    public final void zwaEps() {
        if (this.tGEOvI2 == null) {
            this.tGEOvI2 = new HashMap();
        }
        this.tGEOvI2.put(Ac.RFQ3AA8.GTM_EVENT_RECHARGE_UTILITY_PAYMENT_STATUS, this.t6vEnjR.getPaymentStatus());
        this.tGEOvI2.put(Ac.RFQ3AA8.GTM_EVENT_RECHARGE_UTILITY_ORDER_ID, this.cYUiV);
        net.one97.paytm.gtm.LNd998w.jwHWK(Ac.RFQ3AA8.GTM_EVENT_RECHARGE_UTILITY_SUMMARY_PAGE_LOADED, this.tGEOvI2, getApplicationContext());
    }

    public void zxMefF8u(CJROrderedCart cJROrderedCart) {
        CJRAutomaticSubscriptionCheckModel cJRAutomaticSubscriptionCheckModel;
        if (cJROrderedCart != null) {
            try {
                this.gCEutX = Boolean.TRUE;
                LinearLayout linearLayout = (LinearLayout) findViewById(R.id.ordered_item_list);
                ArrayList<CJROrderedCart> orderedCartList = this.t6vEnjR.getOrderedCartList();
                if (!orderedCartList.contains(cJROrderedCart) || this.o5jRF) {
                    return;
                }
                int iXpah1X = xpah1X(orderedCartList, cJROrderedCart);
                orderedCartList.remove(iXpah1X);
                orderedCartList.add(iXpah1X, cJROrderedCart);
                View viewDmQvF = dmQvF(cJROrderedCart, iXpah1X);
                ImageView imageView = (ImageView) viewDmQvF.findViewById(R.id.list_sep);
                boolean z10 = (cJROrderedCart.getProductDetail() == null || cJROrderedCart.getProductDetail().getProductType() == null) ? false : true;
                if (iXpah1X + 1 == orderedCartList.size()) {
                    imageView.setVisibility(8);
                } else if (z10) {
                    imageView.setVisibility(0);
                }
                if (!TextUtils.isEmpty(orderedCartList.get(0).getStatus()) && (eg2JS(orderedCartList.get(0)) || orderedCartList.get(0).getStatus().equalsIgnoreCase(p497q7.SFMiYa.STATUS_BOOKED))) {
                    if (this.pWVfDNv) {
                        ciOei64V(this.t6vEnjR.getId(), (LinearLayout) viewDmQvF.findViewById(R.id.cashback_order_summary_lyt));
                    } else {
                        LinearLayout linearLayout2 = (LinearLayout) viewDmQvF.findViewById(R.id.linear_layout_post_animation);
                        lWM5n(null, this.t6vEnjR.getId(), linearLayout2, linearLayout2.indexOfChild((FrameLayout) viewDmQvF.findViewById(R.id.auto_subscription_order_summary_lyt)));
                    }
                }
                if (linearLayout != null) {
                    linearLayout.removeViewAt(iXpah1X);
                    linearLayout.addView(viewDmQvF, iXpah1X);
                }
                if (!this.zHXKq7 || (cJRAutomaticSubscriptionCheckModel = this.nZA6mbkU) == null) {
                    return;
                }
                qi41xwp(cJRAutomaticSubscriptionCheckModel);
            } catch (Exception unused) {
            }
        }
    }

    public final /* synthetic */ void f90vzB(View view) {
        CJROrderSummary cJROrderSummary = this.t6vEnjR;
        if (cJROrderSummary != null) {
            CJROrderedCart cJROrderedCart = cJROrderSummary.getOrderedCartList().get(0);
            HashMap map = new HashMap();
            map.put(Ac.RFQ3AA8.GA_KEY_AUTOMATIC_PAYMENT_VERTICAL, cJROrderedCart.getProductDetail().getVertical());
            map.put(Ac.RFQ3AA8.GA_KEY_AUTOMATIC_PAYMENT_OPERATOR, cJROrderedCart.getProductDetail().getBrandName());
            map.put(YiyAhAFssd.szwEyTc, Double.valueOf(cJROrderedCart.getTotalPrice()));
            map.put("user_id", p497q7.LNd998w.gOqrBax(view.getContext()));
            map.put(Ac.RFQ3AA8.GTM_EVENT_RECHARGE_UTILITY_SERVICE_TYPE, cJROrderedCart.getProductDetail().getAttributes().getService());
            map.put("service_type", cJROrderedCart.getProductDetail().getAttributes().getService());
            jEEShM(Ac.RFQ3AA8.GTM_EVENT_AUTOMATIC_PAYMENT_SUMMARY_SCREEN_FAQ_CLICKED, map);
        }
        startActivity(new Intent(view.getContext(), (Class<?>) AJRAutomaticPaymentFAQs.class));
    }

    public boolean lKnpM7O() {
        ArrayList<CJROrderedCart> orderedCartList;
        CJROrderSummaryProductDetail productDetail;
        CJROrderSummary cJROrderSummary = this.t6vEnjR;
        return (cJROrderSummary == null || (orderedCartList = cJROrderSummary.getOrderedCartList()) == null || orderedCartList.size() < 1 || (productDetail = orderedCartList.get(0).getProductDetail()) == null || TextUtils.isEmpty(productDetail.getName()) || TextUtils.isEmpty(productDetail.getVertical()) || !productDetail.getProductType().equalsIgnoreCase(p497q7.SFMiYa.MARKETPLACE) || (!productDetail.getVertical().equalsIgnoreCase("Digital Gold") && !productDetail.getVertical().equalsIgnoreCase(p497q7.SFMiYa.FS_NAME_DIGITAL_GOLD_BUY) && !productDetail.getVertical().equalsIgnoreCase("Digital Gold Sell") && !productDetail.getVertical().toLowerCase(Locale.getDefault()).contains(HKdYpEQOaC.bOJIaJSDRXoSc))) ? false : true;
    }

    public final void m6vg7Z2j(CJROrderSummary cJROrderSummary) {
        try {
            if (this.rnrPz2FW.equalsIgnoreCase(cJROrderSummary.getId())) {
                return;
            }
            this.rnrPz2FW = cJROrderSummary.getId();
            if (gkH7cc5()) {
                HashMap map = new HashMap();
                map.put(Ac.RFQ3AA8.GTM_KEY_BUS_PAYMENT_TYPE, cJROrderSummary.getPaymentMethodForGA());
                net.one97.paytm.gtm.LNd998w.jwHWK(Ac.RFQ3AA8.GTM_EVENT_BUS_ORDER_SUMMARY_PAYMET_SUCCESSFUL, map, getApplicationContext());
                HashMap map2 = new HashMap();
                map2.put(jGfEYZZVjlBl.EsCk, cJROrderSummary.getStatus());
                net.one97.paytm.gtm.LNd998w.jwHWK(Ac.RFQ3AA8.GTM_EVENT_BUS_ORDER_SUMMARY_STATUS, map2, getApplicationContext());
            }
        } catch (Exception unused) {
        }
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (!TextUtils.isEmpty(this.fuOP47Cb) && (this.fuOP47Cb.equalsIgnoreCase(meAnPBps.XkA) || this.fuOP47Cb.equalsIgnoreCase(p497q7.SFMiYa.PAYTM_AUTOMATIC))) {
            Fragment fragmentIQPti = getSupportFragmentManager().iQPti(Sl.HicDZW.class.getName());
            if (fragmentIQPti != null && (fragmentIQPti instanceof Sl.HicDZW)) {
                getSupportFragmentManager().fJF5ikJ();
                return;
            }
            if (this.t6vEnjR != null && !this.p6iT88D) {
                this.p6iT88D = true;
                yNamUCt(null, false);
                if (this.t6vEnjR.getOrderedCartList().size() > 0) {
                    CJROrderSummaryProductDetail productDetail = this.t6vEnjR.getOrderedCartList().get(0).getProductDetail();
                    if ((!"Recharge".equalsIgnoreCase(productDetail.getVertical()) && !net.one97.paytm.utils.PGzD6265.zDWsfFRp(productDetail.getVertical(), this.sKXAQ1t)) || TextUtils.isEmpty(this.ymaVJO) || TextUtils.isEmpty(this.fhuc3)) {
                        return;
                    }
                    t5MTdd(String.valueOf(productDetail.getId()), false);
                    finish();
                    return;
                }
                return;
            }
        }
        Intent intent = new Intent();
        intent.putExtra("extra_action_updated", this.oBgel);
        setResult(-1, intent);
        finish();
    }

    private void eHSR2Y6h() {
        if (!TextUtils.isEmpty(net.one97.paytm.utils.CPitRVD.eszJ2B0a(getApplicationContext()).bsO5Vo("sso_token=", jGfEYZZVjlBl.tPduDm, false))) {
            net.one97.paytm.utils.O0DWnU.zPJpxWz(this, this, CJRCommonNetworkCall.VerticalId.RECHARGES);
        } else {
            removeProgressDialog();
            v8p4FNN(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003e  */
    /* JADX WARN: Code duplicated, block: B:23:0x008a A[Catch: Exception -> 0x008f, TRY_LEAVE, TryCatch #0 {Exception -> 0x008f, blocks: (B:18:0x004c, B:20:0x0052, B:22:0x005c, B:23:0x008a), top: B:76:0x004c }] */
    public final void i6onOZ(LzHtV lzHtV, CJROrderedCart cJROrderedCart) {
        JSONObject fullFillment;
        try {
            e5gPaDTm(lzHtV, cJROrderedCart);
            if (cJROrderedCart.getMetaDataResponse() != null) {
                Object metaDataResponse = cJROrderedCart.getMetaDataResponse();
                Gson gson = new Gson();
                CJROrderSummaryMetadataResponse cJROrderSummaryMetadataResponse = (CJROrderSummaryMetadataResponse) gson.fromJson(gson.toJson(metaDataResponse), CJROrderSummaryMetadataResponse.class);
                if (cJROrderSummaryMetadataResponse != null) {
                    ir62bQQR(lzHtV, cJROrderSummaryMetadataResponse);
                    if (cJROrderedCart.getFullFillmentOject() != null) {
                        CJRFullFillmentObject fullFillmentOject = cJROrderedCart.getFullFillmentOject();
                        if (fullFillmentOject.getFullFillment() != null) {
                            fullFillment = fullFillmentOject.getFullFillment();
                            oLMJm(lzHtV, fullFillment);
                        } else {
                            fullFillment = null;
                        }
                    } else {
                        fullFillment = null;
                    }
                    duWev1h(metaDataResponse, cJROrderSummaryMetadataResponse, lzHtV, cJROrderedCart);
                    rx4HzuJv(lzHtV, cJROrderSummaryMetadataResponse);
                    if (fullFillment != null) {
                        try {
                            if (fullFillment.has("uniqueBookingId") && !TextUtils.isEmpty(fullFillment.getString("uniqueBookingId"))) {
                                lzHtV.rJZoEBN.setVisibility(0);
                                lzHtV.rJZoEBN.setText(getResources().getString(R.string.bookin_id) + " : " + fullFillment.getString("uniqueBookingId"));
                            } else {
                                lzHtV.rJZoEBN.setVisibility(8);
                            }
                        } catch (Exception unused) {
                        }
                    } else {
                        lzHtV.rJZoEBN.setVisibility(8);
                    }
                    if (cJROrderSummaryMetadataResponse.getStringAddress() != null && !TextUtils.isEmpty(cJROrderSummaryMetadataResponse.getStringAddress())) {
                        lzHtV.nTsRtF9.setVisibility(0);
                        lzHtV.nTsRtF9.setText(cJROrderSummaryMetadataResponse.getStringAddress());
                    } else {
                        lzHtV.nTsRtF9.setVisibility(8);
                    }
                    if (!cJROrderSummaryMetadataResponse.isFreeSeating()) {
                        if (cJROrderSummaryMetadataResponse.getAudi() != null && !TextUtils.isEmpty(cJROrderSummaryMetadataResponse.getAudi())) {
                            String[] strArrSplit = cJROrderSummaryMetadataResponse.getAudi().split(COsHXoE.EiSvjzwYjobhQFE, 2);
                            String str = strArrSplit[0];
                            String str2 = strArrSplit[1];
                            lzHtV.fxjjp3L.setVisibility(0);
                            lzHtV.fxjjp3L.setText(Html.fromHtml(this.nixfT0 + str + this.xUx1Ru + "  " + this.bbm3Ae8Q + "<b>" + str2 + "</b>" + this.xUx1Ru));
                        } else {
                            lzHtV.fxjjp3L.setVisibility(8);
                        }
                        if (cJROrderSummaryMetadataResponse.getSeatIdsReturned() != null && !TextUtils.isEmpty(cJROrderSummaryMetadataResponse.getSeatIdsReturned())) {
                            String strAXYSYCVY = net.one97.paytm.utils.RNKsLmd.aXYSYCVY(cJROrderSummaryMetadataResponse.getSeatIdsReturned());
                            if (strAXYSYCVY != null && strAXYSYCVY.length() > 0) {
                                lzHtV.zY0gbzI.setVisibility(0);
                                lzHtV.zY0gbzI.setText(Html.fromHtml(this.nixfT0 + getResources().getString(R.string.seats) + this.xUx1Ru + "  " + this.bbm3Ae8Q + "<b>" + strAXYSYCVY + "</b>" + this.xUx1Ru));
                                return;
                            }
                            lzHtV.zY0gbzI.setVisibility(0);
                            lzHtV.zY0gbzI.setText(Html.fromHtml(this.nixfT0 + getResources().getString(R.string.seats) + this.xUx1Ru + "  " + this.bbm3Ae8Q + "<b>" + cJROrderSummaryMetadataResponse.getSeatIdsReturned() + "</b>" + this.xUx1Ru));
                            return;
                        }
                        return;
                    }
                    try {
                        if (cJROrderSummaryMetadataResponse.getCircleName() != null && !TextUtils.isEmpty(cJROrderSummaryMetadataResponse.getCircleName())) {
                            String circleName = cJROrderSummaryMetadataResponse.getCircleName();
                            String[] strArrSplit2 = circleName.split("\\(");
                            if (strArrSplit2 != null && strArrSplit2.length > 0) {
                                circleName = strArrSplit2[0];
                            }
                            lzHtV.fxjjp3L.setVisibility(0);
                            lzHtV.fxjjp3L.setText(Html.fromHtml(this.nixfT0 + "Circle" + this.xUx1Ru + "  " + this.bbm3Ae8Q + "<b>" + circleName + "'s</b>" + this.xUx1Ru));
                        } else {
                            lzHtV.fxjjp3L.setVisibility(8);
                        }
                        if (cJROrderSummaryMetadataResponse.getTicketCount() > 0) {
                            lzHtV.zY0gbzI.setVisibility(0);
                            lzHtV.zY0gbzI.setText(Html.fromHtml(this.nixfT0 + getResources().getString(R.string.no_of_tickets) + this.xUx1Ru + "  " + this.bbm3Ae8Q + "<b>" + cJROrderSummaryMetadataResponse.getTicketCount() + "</b>" + this.xUx1Ru));
                            return;
                        }
                        lzHtV.zY0gbzI.setVisibility(8);
                    } catch (Resources.NotFoundException e10) {
                        e10.getMessage();
                    }
                }
            }
        } catch (Exception e11) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e11.getMessage();
            }
        }
    }

    public void izL1tQ93() {
    }

    public final void odQfI1() {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class HicDZW implements B7.RFQ3AA8 {
        public final /* synthetic */ LinearLayout aXYSYCVY;
        public final /* synthetic */ ImageView eszJ2B0a;

        public HicDZW(ImageView imageView, LinearLayout linearLayout) {
            this.eszJ2B0a = imageView;
            this.aXYSYCVY = linearLayout;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Bitmap bitmap, B7.LNd998w lNd998w) {
            if (bitmap != null) {
                this.eszJ2B0a.setImageBitmap(bitmap);
                this.aXYSYCVY.setVisibility(0);
            }
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class JmXmcSi implements B7.RFQ3AA8 {
        public final /* synthetic */ LzHtV aXYSYCVY;
        public final /* synthetic */ CJROrderSummaryProductDetail eszJ2B0a;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements View.OnClickListener {
            public MY3jR() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String url = JmXmcSi.this.eszJ2B0a.getURL();
                if (TextUtils.isEmpty(url)) {
                    return;
                }
                net.one97.paytm.utils.HUwff.rjljd6i(url);
            }
        }

        public JmXmcSi(CJROrderSummaryProductDetail cJROrderSummaryProductDetail, LzHtV lzHtV) {
            this.eszJ2B0a = cJROrderSummaryProductDetail;
            this.aXYSYCVY = lzHtV;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Bitmap bitmap, B7.LNd998w lNd998w) {
            if (bitmap != null) {
                if (!this.eszJ2B0a.getProductType().equalsIgnoreCase(p497q7.SFMiYa.MARKETPLACE)) {
                    if (this.eszJ2B0a.getProductType().equalsIgnoreCase("Recharge")) {
                        this.aXYSYCVY.akPTh9t.setImageBitmap(bitmap);
                        this.aXYSYCVY.aNB31q.setVisibility(8);
                        return;
                    }
                    return;
                }
                this.aXYSYCVY.oqgjooY.setImageBitmap(bitmap);
                this.aXYSYCVY.ydGaB1bU.setVisibility(8);
                if (AJROrderSummaryActivityBase.this.xpUQKT(this.eszJ2B0a)) {
                    this.aXYSYCVY.oqgjooY.setOnClickListener(new MY3jR());
                }
            }
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
        }
    }

    @Override // android.view.Window.Callback
    public void onPointerCaptureChanged(boolean z10) {
    }

    public void pLtJR(CJROrderSummary cJROrderSummary) {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements DialogInterface.OnClickListener {
        public final /* synthetic */ ListView njNibPNp;
        public final /* synthetic */ CJROrderSummary vo5p9AUA;

        public RFQ3AA8(ListView listView, CJROrderSummary cJROrderSummary) {
            this.njNibPNp = listView;
            this.vo5p9AUA = cJROrderSummary;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            Resources resources = AJROrderSummaryActivityBase.this.getResources();
            if (AJROrderSummaryActivityBase.eQ6LSz5a(this.njNibPNp) != 0) {
                AJROrderSummaryActivityBase.this.nQhc4EwB.dismiss();
                AJROrderSummaryActivityBase aJROrderSummaryActivityBase = AJROrderSummaryActivityBase.this;
                aJROrderSummaryActivityBase.matvl(aJROrderSummaryActivityBase.pnM8H, this.vo5p9AUA);
                return;
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(AJROrderSummaryActivityBase.this);
            TextView textView = new TextView(AJROrderSummaryActivityBase.this);
            textView.setText(AJROrderSummaryActivityBase.this.getResources().getString(R.string.error));
            textView.setPadding(10, 10, 10, 10);
            textView.setGravity(17);
            textView.setTextSize(20.0f);
            textView.setTextColor(AJROrderSummaryActivityBase.this.getResources().getColor(R.color.color_33b5e5));
            builder.setCustomTitle(textView);
            builder.setMessage(AJROrderSummaryActivityBase.this.getResources().getString(R.string.contact_us_select_item_message));
            builder.setPositiveButton(resources.getString(R.string.f3883ok), new MY3jR());
            AJROrderSummaryActivityBase.this.gYrer6 = builder.create();
            AJROrderSummaryActivityBase.this.gYrer6.setCanceledOnTouchOutside(true);
            AJROrderSummaryActivityBase.this.gYrer6.show();
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements DialogInterface.OnClickListener {
            public MY3jR() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class ZTkvew3 implements View.OnClickListener {
        public final /* synthetic */ CJROrderedCart gmzPK;
        public final /* synthetic */ TextView njNibPNp;
        public final /* synthetic */ boolean vo5p9AUA;

        public ZTkvew3(TextView textView, boolean z10, CJROrderedCart cJROrderedCart) {
            this.njNibPNp = textView;
            this.vo5p9AUA = z10;
            this.gmzPK = cJROrderedCart;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.njNibPNp.getText().toString() == null || !this.njNibPNp.getText().toString().equalsIgnoreCase(AJROrderSummaryActivityBase.this.getResources().getString(R.string.order_summary_select_txt))) {
                if (this.vo5p9AUA) {
                    AJROrderSummaryActivityBase.this.pl75G(this.njNibPNp.getText().toString(), this.gmzPK, "");
                    return;
                } else {
                    AJROrderSummaryActivityBase.this.kV2yHPB(this.njNibPNp.getText().toString(), this.gmzPK);
                    return;
                }
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(AJROrderSummaryActivityBase.this);
            builder.setTitle(AJROrderSummaryActivityBase.this.getResources().getString(R.string.automatic_interval_alert_header));
            builder.setMessage(AJROrderSummaryActivityBase.this.getResources().getString(R.string.automatic_interval_alert_message)).setCancelable(false);
            builder.setPositiveButton(AJROrderSummaryActivityBase.this.getResources().getString(R.string.order_summary_got_it_txt), new MY3jR());
            builder.show();
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements DialogInterface.OnClickListener {
            public MY3jR() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class AL02fFI implements DialogInterface.OnClickListener {
        public AL02fFI() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Gyx10a implements DialogInterface.OnClickListener {
        public Gyx10a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements DialogInterface.OnClickListener {
        public LNd998w() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
        }
    }

    public void bRXGY6SL(int i10, CJROffersDetails cJROffersDetails) {
    }

    public final void hYBrF(String str, RelativeLayout relativeLayout) {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class AjKBk implements PaytmCommonApiListener {
        public AjKBk() {
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            AJROrderSummaryActivityBase.this.onApiSuccess(iJRPaytmDataModel);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class ROakya implements PaytmCommonApiListener {
        public ROakya() {
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            if (iJRPaytmDataModel instanceof CJRReplacementResponse) {
                AJROrderSummaryActivityBase.this.jzFdqDgw((CJRReplacementResponse) iJRPaytmDataModel);
                AJROrderSummaryActivityBase.this.removeProgressDialog();
            }
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
        }
    }

    public final void ixjriGg(LzHtV lzHtV, Object obj, CJROrderSummaryMetadataResponse cJROrderSummaryMetadataResponse) {
    }

    public void kMsy29Bg(CJROrderSummary cJROrderSummary, String str, String str2, String str3) {
    }
}
