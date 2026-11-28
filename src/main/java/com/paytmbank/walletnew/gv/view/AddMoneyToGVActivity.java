package com.paytmbank.walletnew.gv.view;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.UvR31Td;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.paytm.utility.imagelib.VVpVRy;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkCustomVolleyError;
import com.paytmbank.walletnew.BlLMP4ep;
import com.paytmbank.walletnew.Ctz0A;
import com.paytmbank.walletnew.G3aFYR0;
import com.paytmbank.walletnew.GOEop;
import com.paytmbank.walletnew.HKw5x78;
import com.paytmbank.walletnew.IN53Wicu;
import com.paytmbank.walletnew.InternationalUserConfig;
import com.paytmbank.walletnew.JnqQe;
import com.paytmbank.walletnew.KOcix7AQ;
import com.paytmbank.walletnew.LgYNFRin;
import com.paytmbank.walletnew.MkXy0K3;
import com.paytmbank.walletnew.OTtpwH;
import com.paytmbank.walletnew.Qhv76;
import com.paytmbank.walletnew.R4Fn7SA;
import com.paytmbank.walletnew.STpyeugG;
import com.paytmbank.walletnew.Si68Zh;
import com.paytmbank.walletnew.Sk4GIh;
import com.paytmbank.walletnew.UpCEL;
import com.paytmbank.walletnew.W4ATocO;
import com.paytmbank.walletnew.XlD7V;
import com.paytmbank.walletnew.YPuLKyXn;
import com.paytmbank.walletnew.coreModel.PBRechargePayment;
import com.paytmbank.walletnew.gv.contract.FetchPaymentListener;
import com.paytmbank.walletnew.gv.view.AddMoneyToGVActivity;
import com.paytmbank.walletnew.passbook.base.BaseActivity;
import com.paytmbank.walletnew.provider.AddMoneyDeepLinkConstant;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.utilitycommon.CJRAddMoneyHelper;
import com.paytmbank.walletnew.utilitycommon.CJRWalletUtility;
import com.paytmbank.walletnew.utilitycommon.CustomAmountTextInputEditText;
import com.paytmbank.walletnew.utilitycommon.c;
import com.paytmbank.walletnew.utilitycommon.common.paymethodresponse.CJPayMethodResponse;
import com.paytmbank.walletnew.utilitycommon.d;
import com.paytmbank.walletnew.walletaddmoney.AddMoneyBaseToolbarActivity;
import com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.JmXmcSi;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0092\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0004Õ\u0001Ö\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u0007J\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u0007J\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0007J\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\fJ\u000f\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0007J\u000f\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0007J\u000f\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0007J\u000f\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0007J\u000f\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0007J\u000f\u0010\u0016\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0007J\u000f\u0010\u0017\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0007J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\u0007J\u000f\u0010\u001c\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\u0007J\u000f\u0010\u001d\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001d\u0010\u0007J\u001f\u0010\u0011\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u0011\u0010!J\u000f\u0010\"\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\"\u0010\u001aJ\u000f\u0010#\u001a\u00020\nH\u0002¢\u0006\u0004\b#\u0010\u0007J\u0017\u0010&\u001a\u00020\n2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u0019\u0010)\u001a\u00020\n2\b\u0010(\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b)\u0010\fJ\u0017\u0010+\u001a\u00020\u00182\u0006\u0010*\u001a\u00020\u001eH\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\nH\u0002¢\u0006\u0004\b-\u0010\u0007J\u001b\u00101\u001a\u00020\n2\n\u00100\u001a\u00060.j\u0002`/H\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\nH\u0002¢\u0006\u0004\b3\u0010\u0007J\u000f\u00104\u001a\u00020\nH\u0002¢\u0006\u0004\b4\u0010\u0007J\u000f\u00105\u001a\u00020\nH\u0002¢\u0006\u0004\b5\u0010\u0007J\u000f\u00106\u001a\u00020\nH\u0002¢\u0006\u0004\b6\u0010\u0007J\u000f\u00107\u001a\u00020\nH\u0002¢\u0006\u0004\b7\u0010\u0007J\u000f\u00108\u001a\u00020\nH\u0002¢\u0006\u0004\b8\u0010\u0007J\u000f\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u000209H\u0016¢\u0006\u0004\b<\u0010;J\u0019\u0010?\u001a\u00020\n2\b\u0010>\u001a\u0004\u0018\u00010=H\u0014¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\nH\u0014¢\u0006\u0004\bA\u0010\u0007J\u000f\u0010B\u001a\u00020\nH\u0014¢\u0006\u0004\bB\u0010\u0007J\u0019\u0010E\u001a\u00020\n2\b\u0010D\u001a\u0004\u0018\u00010CH\u0016¢\u0006\u0004\bE\u0010FJ)\u0010I\u001a\u00020\n2\u0006\u0010G\u001a\u0002092\u0006\u0010H\u001a\u0002092\b\u0010(\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\bI\u0010JJ\u0017\u0010M\u001a\u00020\n2\u0006\u0010L\u001a\u00020KH\u0016¢\u0006\u0004\bM\u0010NJ\u000f\u0010P\u001a\u00020OH\u0016¢\u0006\u0004\bP\u0010QJ\u0011\u0010R\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\bR\u0010SJ\u0011\u0010T\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\bT\u0010SJ\u0011\u0010U\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\bU\u0010SJ\u0015\u0010X\u001a\u00020\n2\u0006\u0010W\u001a\u00020V¢\u0006\u0004\bX\u0010YJ\u0017\u0010[\u001a\u00020\n2\u0006\u0010Z\u001a\u00020\u0018H\u0016¢\u0006\u0004\b[\u0010\\J\u001f\u0010_\u001a\u00020\n2\u000e\u0010\u001f\u001a\n\u0018\u00010]j\u0004\u0018\u0001`^H\u0016¢\u0006\u0004\b_\u0010`J\u0019\u0010b\u001a\u00020\n2\b\u0010a\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\bb\u0010cJ#\u0010f\u001a\u00020\n2\b\u0010d\u001a\u0004\u0018\u00010\u001e2\b\u0010e\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\bf\u0010!J#\u0010h\u001a\u00020\n2\b\u0010g\u001a\u0004\u0018\u00010\u001e2\b\u0010a\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\bh\u0010!J\u000f\u0010i\u001a\u00020\nH\u0016¢\u0006\u0004\bi\u0010\u0007J#\u0010k\u001a\u00020\n2\b\u0010j\u001a\u0004\u0018\u00010\u001e2\b\u0010a\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\bk\u0010!J\u001f\u0010l\u001a\u00020\n2\u000e\u00100\u001a\n\u0018\u00010.j\u0004\u0018\u0001`/H\u0016¢\u0006\u0004\bl\u00102J\u001f\u0010p\u001a\u00020\n2\u0006\u0010n\u001a\u00020m2\u0006\u0010o\u001a\u000209H\u0016¢\u0006\u0004\bp\u0010qJ\u001f\u0010t\u001a\u00020\n2\u0006\u0010r\u001a\u00020\u00182\u0006\u0010s\u001a\u000209H\u0016¢\u0006\u0004\bt\u0010uJ\r\u0010v\u001a\u00020\n¢\u0006\u0004\bv\u0010\u0007J\u0017\u0010w\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\bw\u0010\fJ\u000f\u0010x\u001a\u00020\nH\u0016¢\u0006\u0004\bx\u0010\u0007R\u0018\u0010z\u001a\u0004\u0018\u00010y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0018\u0010}\u001a\u0004\u0018\u00010|8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R\u0018\u0010\u007f\u001a\u0004\u0018\u00010|8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u007f\u0010~R\u001a\u0010\u0080\u0001\u001a\u0004\u0018\u00010|8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010~R\u001a\u0010\u0081\u0001\u001a\u0004\u0018\u00010|8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010~R\u001c\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0082\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u001b\u0010\u0085\u0001\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001a\u0010\u0087\u0001\u001a\u0004\u0018\u00010|8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0087\u0001\u0010~R\u001c\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0088\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001a\u0010\u008b\u0001\u001a\u0004\u0018\u00010y8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008b\u0001\u0010{R\u001b\u0010\u008c\u0001\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u0086\u0001R\u001a\u0010\u008d\u0001\u001a\u0004\u0018\u00010|8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008d\u0001\u0010~R \u0010\u008f\u0001\u001a\t\u0018\u00010\u008e\u0001R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R \u0010\u0092\u0001\u001a\t\u0018\u00010\u0091\u0001R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u001a\u0010\u0094\u0001\u001a\u0004\u0018\u00010|8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0094\u0001\u0010~R\u001c\u0010\u0096\u0001\u001a\u0005\u0018\u00010\u0095\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R\u001b\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R\u001b\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u0099\u0001R\u001b\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u0099\u0001R\u0019\u0010\u009c\u0001\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R\u0019\u0010\u009e\u0001\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009d\u0001R\u0019\u0010\u009f\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u001b\u0010¡\u0001\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u001c\u0010¤\u0001\u001a\u0005\u0018\u00010£\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R\u001b\u0010¦\u0001\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010\u0099\u0001R\u001b\u0010§\u0001\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0001\u0010\u0099\u0001R\u001b\u0010¨\u0001\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010\u0099\u0001R\u001b\u0010©\u0001\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0001\u0010\u0099\u0001R\u001c\u0010«\u0001\u001a\u0005\u0018\u00010ª\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R\"\u0010®\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u00ad\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001R\u0017\u0010°\u0001\u001a\u0002098\u0002X\u0082D¢\u0006\b\n\u0006\b°\u0001\u0010\u009d\u0001R\u0018\u0010±\u0001\u001a\u0004\u0018\u00010|8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b±\u0001\u0010~R\u0018\u0010²\u0001\u001a\u0004\u0018\u00010|8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b²\u0001\u0010~R\u0018\u0010³\u0001\u001a\u0004\u0018\u00010|8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b³\u0001\u0010~R\u0019\u0010´\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b´\u0001\u0010 \u0001R\u001b\u0010µ\u0001\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bµ\u0001\u0010\u0099\u0001R\u001a\u0010¶\u0001\u001a\u0004\u0018\u00010y8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¶\u0001\u0010{R\u001c\u0010¸\u0001\u001a\u0005\u0018\u00010·\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¸\u0001\u0010¹\u0001R\u001b\u0010º\u0001\u001a\u0004\u0018\u00010m8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bº\u0001\u0010»\u0001R\u001c\u0010½\u0001\u001a\u0005\u0018\u00010¼\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b½\u0001\u0010¾\u0001R\u001c\u0010¿\u0001\u001a\u0005\u0018\u00010¼\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0001\u0010¾\u0001R\u001c\u0010Á\u0001\u001a\u0005\u0018\u00010À\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÁ\u0001\u0010Â\u0001R\u001c\u0010Ã\u0001\u001a\u0005\u0018\u00010\u0095\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÃ\u0001\u0010\u0097\u0001R\u001a\u0010Ä\u0001\u001a\u0004\u0018\u00010y8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÄ\u0001\u0010{R\u001a\u0010Å\u0001\u001a\u0004\u0018\u00010|8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÅ\u0001\u0010~R\u001a\u0010Æ\u0001\u001a\u0004\u0018\u00010|8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÆ\u0001\u0010~R\u001c\u0010È\u0001\u001a\u0005\u0018\u00010Ç\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010É\u0001R\u001c\u0010Ë\u0001\u001a\u0005\u0018\u00010Ê\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bË\u0001\u0010Ì\u0001R\u0019\u0010Í\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÍ\u0001\u0010 \u0001R\u001c\u0010Ï\u0001\u001a\u0005\u0018\u00010Î\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÏ\u0001\u0010Ð\u0001R\u0019\u0010Ñ\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÑ\u0001\u0010 \u0001R\u0019\u0010Ò\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÒ\u0001\u0010 \u0001R\u0019\u0010Ó\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÓ\u0001\u0010 \u0001R\u0016\u0010Ô\u0001\u001a\u00020\u00188BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÔ\u0001\u0010\u001a¨\u0006×\u0001"}, d2 = {"Lcom/paytmbank/walletnew/gv/view/AddMoneyToGVActivity;", "Lcom/paytmbank/walletnew/walletaddmoney/AddMoneyBaseToolbarActivity;", "Lcom/paytmbank/walletnew/HKw5x78;", "Landroid/view/View$OnClickListener;", "Lcom/paytmbank/walletnew/LgYNFRin$AAnYcst;", "Landroid/widget/RadioGroup$OnCheckedChangeListener;", "<init>", "()V", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "", "initializeView", "(Landroid/content/Intent;)V", "initCollapseToolbar", "setInitialContact", "setGvRecieverContact", "initializeDataForRepeatOrder", "showAlertDialog", "initViews", "customizeAmountField", "setTitle", "setSelfContact", "setClickListeners", "setTextWatchers", "", "isSelfGiftCard", "()Z", "OpenBottomSheetGVPreview", "showInvalidNumberError", "showAmountInvalidError", "", AddMoneyConstants.THIRD_PARTY_ERROR, "msg", "(Ljava/lang/String;Ljava/lang/String;)V", "validate", "pickContact", "Lcom/paytmbank/walletnew/Ctz0A;", "contactItemModel", "onContactSelected", "(Lcom/paytmbank/walletnew/Ctz0A;)V", "data", "contactPicked", "mobileNumber", "isValidMobile", "(Ljava/lang/String;)Z", "logoutUserSession", "Lcom/paytmbank/walletnew/coreModel/PBRechargePayment;", "Lcom/paytmbank/walletnew/walletlibalias/WalletCJRRechargePayment;", "rechargePayment", "hitPg", "(Lcom/paytmbank/walletnew/coreModel/PBRechargePayment;)V", "showInvalidMobileError", "initAmountList", "setEnterAmountViewOnly", "resetAmountEditText", "updateAmountInWords", "removeTextWatcher", "", "getLayoutId", "()I", "getToolbarLayoutId", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onDestroy", "Lcom/paytmbank/walletnew/Qhv76;", "presenter", "setPresenter", "(Lcom/paytmbank/walletnew/Qhv76;)V", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "onActivityResult", "(IILandroid/content/Intent;)V", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", "", "getAmount", "()D", "getMobileNumber", "()Ljava/lang/String;", "getGiftMessage", "getReceiverName", "Landroid/app/Activity;", "activity", "showKnowMoreBottomSheet", "(Landroid/app/Activity;)V", "doShow", "showLoader", "(Z)V", "Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;", "Lcom/paytmbank/walletnew/walletlibalias/WalletNetworkCustomError;", "onSessionTimeoutError", "(Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;)V", "errorMessage", "onPaymentCombinationError", "(Ljava/lang/String;)V", "displayName", "phoneNumber", "onPaymentCombinationSuccess", "errorCode", "onWalletLimitFailure", "onWalletLimitSuccess", "errorType", "onCartCheckoutError", "onCartCheckoutResponse", "Landroid/widget/RadioGroup;", "group", "checkedId", "onCheckedChanged", "(Landroid/widget/RadioGroup;I)V", "value", "position", "onCheckChanged", "(ZI)V", "showNoNetworkDialog", "onNewIntent", "showSessionTimeOut", "Landroid/widget/ImageView;", "mIvBack", "Landroid/widget/ImageView;", "Landroid/widget/TextView;", "mTvTitle", "Landroid/widget/TextView;", "mTvSubtitle", "mTvKnowMore", "mTvRupee", "Lcom/paytmbank/walletnew/utilitycommon/CustomAmountTextInputEditText;", "mEtAmount", "Lcom/paytmbank/walletnew/utilitycommon/CustomAmountTextInputEditText;", "mAmountDivider", "Landroid/view/View;", "mTvContactName", "Landroid/widget/EditText;", "mEtContact", "Landroid/widget/EditText;", "mIvContactPicker", "mContactDivider", "mBtnProceed", "Lcom/paytmbank/walletnew/gv/view/AddMoneyToGVActivity$MY3jR;", "mTwAmount", "Lcom/paytmbank/walletnew/gv/view/AddMoneyToGVActivity$MY3jR;", "Lcom/paytmbank/walletnew/gv/view/AddMoneyToGVActivity$AAnYcst;", "mTwContact", "Lcom/paytmbank/walletnew/gv/view/AddMoneyToGVActivity$AAnYcst;", "mTvRecipientName", "Landroid/widget/LinearLayout;", "bottomView", "Landroid/widget/LinearLayout;", "mSelfName", "Ljava/lang/String;", "mSelfContact", "mTitle", "mGvMinAmount", "I", "mGvMaxAmount", "mIsNumberVerified", "Z", "mPresenter", "Lcom/paytmbank/walletnew/Qhv76;", "Lcom/paytmbank/walletnew/XlD7V;", "mCustomWalletLoaderDialog", "Lcom/paytmbank/walletnew/XlD7V;", "mGvAmount", "previousGVAmount", "mGvRecieverName", "mGVRecievrContact", "Lcom/paytmbank/walletnew/LgYNFRin;", "mAddMoneyToGVAmountSelectAdapter", "Lcom/paytmbank/walletnew/LgYNFRin;", "", "mSelectAmountList", "Ljava/util/List;", "AMOUNT_SPAN_COUNT", "mTvSelectAmountTitle", "mTvEnterAmountTitle", "mTvSendGvToFriendOrFamily", "isAmountSelectedFromList", "mCollapsingTitle", "ivMotif", "Landroidx/core/widget/NestedScrollView;", "nestedScrollView", "Landroidx/core/widget/NestedScrollView;", "rgGVType", "Landroid/widget/RadioGroup;", "Landroid/widget/RadioButton;", "rbGVSelf", "Landroid/widget/RadioButton;", "rbGVFriends", "Landroidx/constraintlayout/widget/ConstraintLayout;", "mFriendsFamilyWrapper", "Landroidx/constraintlayout/widget/ConstraintLayout;", "mSelfWrapper", "mIvContactPickerFF", "mAmountInWords", "mErrorNameNumber", "Lcom/paytmbank/walletnew/Sk4GIh;", "contactListFragment", "Lcom/paytmbank/walletnew/Sk4GIh;", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "coordinatorLayout", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "isFFForRepeatOrder", "Lcom/paytmbank/walletnew/PURLX;", "internationUserConfig", "Lcom/paytmbank/walletnew/PURLX;", "isInternationalNumber", "buySendGVCTAEnabled", "isDialogShown", "isSelectAmountListAvailble", "MY3jR", "AAnYcst", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AddMoneyToGVActivity extends AddMoneyBaseToolbarActivity implements HKw5x78, View.OnClickListener, LgYNFRin.AAnYcst, RadioGroup.OnCheckedChangeListener {
    private LinearLayout bottomView;
    private Sk4GIh contactListFragment;
    private CoordinatorLayout coordinatorLayout;
    private InternationalUserConfig internationUserConfig;
    private boolean isAmountSelectedFromList;
    private boolean isDialogShown;
    private boolean isFFForRepeatOrder;
    private boolean isInternationalNumber;
    private ImageView ivMotif;
    private LgYNFRin mAddMoneyToGVAmountSelectAdapter;
    private View mAmountDivider;
    private TextView mAmountInWords;
    private TextView mBtnProceed;
    private String mCollapsingTitle;
    private View mContactDivider;
    private XlD7V mCustomWalletLoaderDialog;
    private TextView mErrorNameNumber;
    private CustomAmountTextInputEditText mEtAmount;
    private EditText mEtContact;
    private ConstraintLayout mFriendsFamilyWrapper;
    private String mGVRecievrContact;
    private String mGvAmount;
    private int mGvMaxAmount;
    private int mGvMinAmount;
    private String mGvRecieverName;
    private boolean mIsNumberVerified;
    private ImageView mIvBack;
    private ImageView mIvContactPicker;
    private ImageView mIvContactPickerFF;
    private Qhv76 mPresenter;
    private List<String> mSelectAmountList;
    private String mSelfContact;
    private String mSelfName;
    private LinearLayout mSelfWrapper;
    private String mTitle;
    private TextView mTvContactName;
    private final TextView mTvEnterAmountTitle;
    private TextView mTvKnowMore;
    private TextView mTvRecipientName;
    private TextView mTvRupee;
    private final TextView mTvSelectAmountTitle;
    private final TextView mTvSendGvToFriendOrFamily;
    private TextView mTvSubtitle;
    private TextView mTvTitle;
    private MY3jR mTwAmount;
    private AAnYcst mTwContact;
    private NestedScrollView nestedScrollView;
    private String previousGVAmount;
    private RadioButton rbGVFriends;
    private RadioButton rbGVSelf;
    private RadioGroup rgGVType;
    private final int AMOUNT_SPAN_COUNT = 3;
    private boolean buySendGVCTAEnabled = true;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst implements TextWatcher {
        public AAnYcst() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s10) {
            Intrinsics.checkNotNullParameter(s10, "s");
            AddMoneyToGVActivity.this.mIsNumberVerified = false;
            TextView textView = AddMoneyToGVActivity.this.mTvContactName;
            if (textView != null) {
                textView.setText("");
            }
            if (s10.length() <= 0 || s10.length() != 10) {
                return;
            }
            if (!AddMoneyToGVActivity.this.isValidMobile(s10.toString())) {
                AddMoneyToGVActivity.this.showInvalidMobileError();
                return;
            }
            if (StringsKt.equals(s10.toString(), AddMoneyToGVActivity.this.mSelfContact, true)) {
                AddMoneyToGVActivity.this.setSelfContact();
                return;
            }
            if (Lx1jI.eGN7m5(AddMoneyToGVActivity.this)) {
                Qhv76 qhv76 = AddMoneyToGVActivity.this.mPresenter;
                if (qhv76 != null) {
                    qhv76.d(s10.toString());
                    return;
                }
                return;
            }
            AddMoneyToGVActivity.this.showNoNetworkDialog();
            EditText editText = AddMoneyToGVActivity.this.mEtContact;
            if (editText != null) {
                editText.setText("");
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s10, int i10, int i11, int i12) {
            Intrinsics.checkNotNullParameter(s10, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s10, int i10, int i11, int i12) {
            Intrinsics.checkNotNullParameter(s10, "s");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements OTtpwH {
        public GU39Hcg() {
        }

        @Override // com.paytmbank.walletnew.OTtpwH
        public void eszJ2B0a(Ctz0A contactItemModel) {
            Intrinsics.checkNotNullParameter(contactItemModel, "contactItemModel");
            UvR31Td uvR31TdRtsRj = AddMoneyToGVActivity.this.getSupportFragmentManager().rtsRj();
            Sk4GIh sk4GIh = AddMoneyToGVActivity.this.contactListFragment;
            Intrinsics.checkNotNull(sk4GIh);
            uvR31TdRtsRj.rtsRj(sk4GIh).qLLw0g();
            AddMoneyToGVActivity.this.onContactSelected(contactItemModel);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW implements DialogInterface.OnDismissListener {
        public final /* synthetic */ BottomSheetBehavior njNibPNp;

        public HicDZW(BottomSheetBehavior bottomSheetBehavior) {
            this.njNibPNp = bottomSheetBehavior;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            this.njNibPNp.setState(4);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements AppBarLayout.N1vNRFSd {
        public final /* synthetic */ CollapsingToolbarLayout gmzPK;
        public boolean njNibPNp = true;
        public int vo5p9AUA = -1;
        public final /* synthetic */ AddMoneyToGVActivity zYD7SXW6;

        public LNd998w(CollapsingToolbarLayout collapsingToolbarLayout, AddMoneyToGVActivity addMoneyToGVActivity) {
            this.gmzPK = collapsingToolbarLayout;
            this.zYD7SXW6 = addMoneyToGVActivity;
        }

        @Override // com.google.android.material.appbar.AppBarLayout.AAnYcst
        public void onOffsetChanged(AppBarLayout appBarLayout, int i10) {
            Intrinsics.checkNotNullParameter(appBarLayout, "appBarLayout");
            if (this.vo5p9AUA == -1) {
                this.vo5p9AUA = appBarLayout.getTotalScrollRange();
            }
            int i11 = this.vo5p9AUA;
            int i12 = i10 + i11;
            if (i12 == 0 || i12 <= i11 / 2) {
                this.gmzPK.setTitle(this.zYD7SXW6.mCollapsingTitle);
                TextView textView = this.zYD7SXW6.mTvTitle;
                if (textView != null) {
                    textView.setVisibility(4);
                }
                ImageView imageView = this.zYD7SXW6.ivMotif;
                if (imageView != null) {
                    imageView.setVisibility(4);
                }
                this.njNibPNp = true;
                return;
            }
            if (this.njNibPNp) {
                this.gmzPK.setTitle(" ");
                TextView textView2 = this.zYD7SXW6.mTvTitle;
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
                ImageView imageView2 = this.zYD7SXW6.ivMotif;
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                }
                this.njNibPNp = false;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR implements TextWatcher {
        public MY3jR() {
        }

        /* JADX WARN: Code duplicated, block: B:39:0x00cc  */
        /* JADX WARN: Code duplicated, block: B:41:0x00d4  */
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s10) {
            TextView textView;
            RadioButton radioButton;
            LgYNFRin lgYNFRin;
            Intrinsics.checkNotNullParameter(s10, "s");
            if (s10.length() > 0) {
                CustomAmountTextInputEditText customAmountTextInputEditText = AddMoneyToGVActivity.this.mEtAmount;
                Intrinsics.checkNotNull(customAmountTextInputEditText);
                if (!TextUtils.isEmpty(String.valueOf(customAmountTextInputEditText.getText()))) {
                    AddMoneyToGVActivity addMoneyToGVActivity = AddMoneyToGVActivity.this;
                    addMoneyToGVActivity.previousGVAmount = addMoneyToGVActivity.mGvAmount;
                }
            }
            if (s10.length() > 0) {
                AddMoneyToGVActivity.this.isAmountSelectedFromList = false;
                if (AddMoneyToGVActivity.this.mAddMoneyToGVAmountSelectAdapter != null && (lgYNFRin = AddMoneyToGVActivity.this.mAddMoneyToGVAmountSelectAdapter) != null) {
                    lgYNFRin.zPJpxWz();
                }
                TextView textView2 = AddMoneyToGVActivity.this.mTvRupee;
                if (textView2 != null) {
                    textView2.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(AddMoneyToGVActivity.this, GOEop.color_222222));
                }
                AddMoneyToGVActivity.this.mGvAmount = s10.toString();
            } else {
                TextView textView3 = AddMoneyToGVActivity.this.mTvRupee;
                if (textView3 != null) {
                    textView3.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(AddMoneyToGVActivity.this, GOEop.color_b8c2cb));
                }
                if (!AddMoneyToGVActivity.this.isAmountSelectedFromList) {
                    AddMoneyToGVActivity.this.mGvAmount = s10.toString();
                }
            }
            if (s10.length() <= 0) {
                textView = AddMoneyToGVActivity.this.mBtnProceed;
                if (textView != null) {
                    textView.setText(AddMoneyToGVActivity.this.getString(KOcix7AQ.uam_gv_proceed));
                }
            } else {
                EditText editText = AddMoneyToGVActivity.this.mEtContact;
                if (TextUtils.isEmpty(String.valueOf(editText != null ? editText.getText() : null)) || (radioButton = AddMoneyToGVActivity.this.rbGVFriends) == null || !radioButton.isChecked()) {
                    textView = AddMoneyToGVActivity.this.mBtnProceed;
                    if (textView != null) {
                        textView.setText(AddMoneyToGVActivity.this.getString(KOcix7AQ.uam_gv_proceed));
                    }
                } else {
                    TextView textView4 = AddMoneyToGVActivity.this.mBtnProceed;
                    if (textView4 != null) {
                        textView4.setText(AddMoneyToGVActivity.this.getString(KOcix7AQ.uam_gv_proceed_to_preview));
                    }
                }
            }
            if (!TextUtils.isEmpty(AddMoneyToGVActivity.this.mGvAmount)) {
                String str = AddMoneyToGVActivity.this.mGvAmount;
                Intrinsics.checkNotNull(str);
                if (Integer.parseInt(StringsKt.replace$default(str, ",", "", false, 4, (Object) null)) > 10000) {
                    CustomAmountTextInputEditText customAmountTextInputEditText2 = AddMoneyToGVActivity.this.mEtAmount;
                    Intrinsics.checkNotNull(customAmountTextInputEditText2);
                    customAmountTextInputEditText2.setText(AddMoneyToGVActivity.this.previousGVAmount);
                    return;
                }
            }
            AddMoneyToGVActivity.this.updateAmountInWords();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s10, int i10, int i11, int i12) {
            Intrinsics.checkNotNullParameter(s10, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s10, int i10, int i11, int i12) {
            Intrinsics.checkNotNullParameter(s10, "s");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements com.paytmbank.walletnew.gv.view.MY3jR.InterfaceC1291MY3jR {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements ViewTreeObserver.OnGlobalLayoutListener {
        public W7Cnq5() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            View rootView;
            Rect rect = new Rect();
            CoordinatorLayout coordinatorLayout = AddMoneyToGVActivity.this.coordinatorLayout;
            if (coordinatorLayout != null) {
                coordinatorLayout.getWindowVisibleDisplayFrame(rect);
            }
            CoordinatorLayout coordinatorLayout2 = AddMoneyToGVActivity.this.coordinatorLayout;
            int height = (coordinatorLayout2 == null || (rootView = coordinatorLayout2.getRootView()) == null) ? 0 : rootView.getHeight();
            if (height - rect.bottom > ((double) height) * 0.15d) {
                LinearLayout linearLayout = AddMoneyToGVActivity.this.bottomView;
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                    return;
                }
                return;
            }
            LinearLayout linearLayout2 = AddMoneyToGVActivity.this.bottomView;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(0);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements FetchPaymentListener {
        public final /* synthetic */ PBRechargePayment aXYSYCVY;

        public XbU7b(PBRechargePayment pBRechargePayment) {
            this.aXYSYCVY = pBRechargePayment;
        }

        @Override // com.paytmbank.walletnew.gv.contract.FetchPaymentListener
        public void onPaymentOptionsError() {
            AddMoneyToGVActivity.this.showLoader(false);
            AddMoneyToGVActivity.this.hitPg(this.aXYSYCVY);
        }

        @Override // com.paytmbank.walletnew.gv.contract.FetchPaymentListener
        public void onPaymentOptionsReceived(CJPayMethodResponse cjPayMethodResponse) {
            Intrinsics.checkNotNullParameter(cjPayMethodResponse, "cjPayMethodResponse");
        }

        @Override // com.paytmbank.walletnew.gv.contract.FetchPaymentListener
        public void onRequestEnd() {
            AddMoneyToGVActivity.this.hitPg(this.aXYSYCVY);
        }

        @Override // com.paytmbank.walletnew.gv.contract.FetchPaymentListener
        public void onRequestStart() {
            AddMoneyToGVActivity.this.showLoader(true);
        }
    }

    private final void OpenBottomSheetGVPreview() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(SFMiYa.BUS_TICKET_FOOTER_DATE_FORMAT);
        calendar.add(1, 10);
        String str = simpleDateFormat.format(calendar.getTime());
        CustomAmountTextInputEditText customAmountTextInputEditText = this.mEtAmount;
        Intrinsics.checkNotNull(customAmountTextInputEditText);
        String strValueOf = String.valueOf(customAmountTextInputEditText.getText());
        EditText editText = this.mEtContact;
        String strValueOf2 = String.valueOf(editText != null ? editText.getText() : null);
        TextView textView = this.mTvContactName;
        com.paytmbank.walletnew.gv.view.MY3jR mY3jR = new com.paytmbank.walletnew.gv.view.MY3jR(TextUtils.isEmpty(this.mSelfName) ? this.mSelfContact : this.mSelfName, String.valueOf(textView != null ? textView.getText() : null), strValueOf, str, strValueOf2, Boolean.valueOf(isSelfGiftCard()));
        mY3jR.show(getSupportFragmentManager(), mY3jR.getTag());
        mY3jR.wPmIc(new RFQ3AA8());
    }

    private final void contactPicked(Intent data) throws Throwable {
        TextView textView;
        if (data == null) {
            return;
        }
        Cursor cursor = null;
        cursor = null;
        try {
            try {
                Uri data2 = data.getData();
                if (data2 == null) {
                    return;
                }
                Cursor cursorQuery = getContentResolver().query(data2, null, null, null, null);
                if (cursorQuery != null) {
                    try {
                        cursorQuery.moveToFirst();
                        int columnIndex = cursorQuery.getColumnIndex("data1");
                        int columnIndex2 = cursorQuery.getColumnIndex("display_name");
                        String string = cursorQuery.getString(columnIndex);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        String string2 = cursorQuery.getString(columnIndex2);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        CJRWalletUtility cJRWalletUtility = CJRWalletUtility.INSTANCE;
                        String strRemoveSpaceAndBracketP2P = cJRWalletUtility.removeSpaceAndBracketP2P(this, string);
                        if (strRemoveSpaceAndBracketP2P.length() > 10) {
                            strRemoveSpaceAndBracketP2P = cJRWalletUtility.filterMobileNumberP2P(this, strRemoveSpaceAndBracketP2P);
                        }
                        if (isValidMobile(strRemoveSpaceAndBracketP2P)) {
                            EditText editText = this.mEtContact;
                            if (editText != null) {
                                editText.setText(strRemoveSpaceAndBracketP2P);
                            }
                        } else {
                            if (strRemoveSpaceAndBracketP2P.length() > 5) {
                                strRemoveSpaceAndBracketP2P = new StringBuilder(strRemoveSpaceAndBracketP2P).insert(5, ' ').toString();
                            }
                            EditText editText2 = this.mEtContact;
                            if (editText2 != null) {
                                editText2.setText(strRemoveSpaceAndBracketP2P);
                            }
                            EditText editText3 = this.mEtContact;
                            if (editText3 != null) {
                                Editable text = editText3.getText();
                                Integer numValueOf = text != null ? Integer.valueOf(text.length()) : null;
                                Intrinsics.checkNotNull(numValueOf);
                                editText3.setSelection(numValueOf.intValue());
                            }
                        }
                        if (!TextUtils.isEmpty(string2) && (textView = this.mTvContactName) != null) {
                            textView.setText(string2);
                        }
                    } catch (Exception e10) {
                        e = e10;
                        cursor = cursorQuery;
                    } catch (Throwable th2) {
                        th = th2;
                        cursor = cursorQuery;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                    return;
                }
                return;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e11) {
            e = e11;
        }
        e.printStackTrace();
        if (cursor != null) {
            cursor.close();
        }
    }

    private final void customizeAmountField() {
        CustomAmountTextInputEditText customAmountTextInputEditText = this.mEtAmount;
        Intrinsics.checkNotNull(customAmountTextInputEditText);
        customAmountTextInputEditText.setPrefix("");
        CustomAmountTextInputEditText customAmountTextInputEditText2 = this.mEtAmount;
        Intrinsics.checkNotNull(customAmountTextInputEditText2);
        customAmountTextInputEditText2.setMaxDigitsAfterDecimalPoint(0);
        CustomAmountTextInputEditText customAmountTextInputEditText3 = this.mEtAmount;
        Intrinsics.checkNotNull(customAmountTextInputEditText3);
        customAmountTextInputEditText3.setMaxDigitsBeforeDecimalPoint(String.valueOf(this.mGvMaxAmount).length());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hitPg(PBRechargePayment rechargePayment) {
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        Intent intentForAJRRechargePaymentActivity = companion.getAddMoneyListener().getIntentForAJRRechargePaymentActivity(this);
        intentForAJRRechargePaymentActivity.putExtra("Recharge_Payment_info", rechargePayment);
        intentForAJRRechargePaymentActivity.putExtra("add_money_to_gv", true);
        companion.getAddMoneyListener().initPostVerifyNativePGFlow(rechargePayment, intentForAJRRechargePaymentActivity);
        startActivityForResult(intentForAJRRechargePaymentActivity, 1006);
        showLoader(false);
    }

    private final void initAmountList() {
        String stringfromGTM = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.GTM_KEY_GV_SELECT_AMOUNT_LIST);
        if (TextUtils.isEmpty(stringfromGTM)) {
            setEnterAmountViewOnly();
            return;
        }
        getWindowManager().getDefaultDisplay().getMetrics(new DisplayMetrics());
        getResources().getDimension(BlLMP4ep.uam_gv_select_amount_item_width);
        getResources().getDimension(BlLMP4ep.uam_gv_select_amount_padding);
        getResources().getDimension(BlLMP4ep.uam_gv_padding_start_rv);
        List<String> listSplit$default = stringfromGTM != null ? StringsKt.split$default((CharSequence) stringfromGTM, new String[]{","}, false, 0, 6, (Object) null) : null;
        this.mSelectAmountList = listSplit$default;
        LgYNFRin lgYNFRin = new LgYNFRin(listSplit$default, this);
        this.mAddMoneyToGVAmountSelectAdapter = lgYNFRin;
        lgYNFRin.mTWLV(-1);
    }

    private final void initCollapseToolbar() {
        View viewFindViewById = findViewById(IN53Wicu.toolbar_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) viewFindViewById;
        collapsingToolbarLayout.setExpandedTitleTextAppearance(G3aFYR0.expandedappbar_gv);
        collapsingToolbarLayout.setCollapsedTitleTextAppearance(G3aFYR0.collapsedappbar_gv);
        View viewFindViewById2 = findViewById(IN53Wicu.app_bar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        AppBarLayout appBarLayout = (AppBarLayout) viewFindViewById2;
        TextView textView = this.mTvTitle;
        if (textView != null) {
            textView.setText(this.mCollapsingTitle);
        }
        appBarLayout.zDWsfFRp(new LNd998w(collapsingToolbarLayout, this));
    }

    private final void initViews() {
        this.mIvBack = (ImageView) findViewById(IN53Wicu.iv_back_arrow);
        this.mTvTitle = (TextView) findViewById(IN53Wicu.tv_toolbar_title);
        this.mTvSubtitle = (TextView) findViewById(IN53Wicu.tv_toolbar_message);
        this.mTvKnowMore = (TextView) findViewById(IN53Wicu.tv_toolbar_know_more);
        this.mTvRupee = (TextView) findViewById(IN53Wicu.tv_rupee_prefix);
        CustomAmountTextInputEditText customAmountTextInputEditText = (CustomAmountTextInputEditText) findViewById(IN53Wicu.et_amount);
        this.mEtAmount = customAmountTextInputEditText;
        Intrinsics.checkNotNull(customAmountTextInputEditText);
        CustomAmountTextInputEditText customAmountTextInputEditText2 = this.mEtAmount;
        Intrinsics.checkNotNull(customAmountTextInputEditText2);
        Editable text = customAmountTextInputEditText2.getText();
        Intrinsics.checkNotNull(text);
        customAmountTextInputEditText.setSelection(text.length());
        this.mAmountDivider = findViewById(IN53Wicu.v_amount_divider);
        this.mTvContactName = (TextView) findViewById(IN53Wicu.tv_contact_name);
        this.mEtContact = (EditText) findViewById(IN53Wicu.et_contact);
        this.mIvContactPicker = (ImageView) findViewById(IN53Wicu.iv_contact);
        this.mTvRecipientName = (TextView) findViewById(IN53Wicu.name_mobile_tv);
        this.mBtnProceed = (TextView) findViewById(IN53Wicu.btn_proceed);
        this.ivMotif = (ImageView) findViewById(IN53Wicu.expandedImage);
        this.nestedScrollView = (NestedScrollView) findViewById(IN53Wicu.scroll_view);
        this.rgGVType = (RadioGroup) findViewById(IN53Wicu.rg_gv_type);
        RadioButton radioButton = (RadioButton) findViewById(IN53Wicu.rb_gv_self);
        this.rbGVSelf = radioButton;
        if (radioButton != null) {
            radioButton.setTypeface(Typeface.create("sans-serif-medium", 1));
        }
        RadioButton radioButton2 = (RadioButton) findViewById(IN53Wicu.rb_gv_friends);
        this.rbGVFriends = radioButton2;
        if (radioButton2 != null) {
            radioButton2.setChecked(this.isFFForRepeatOrder);
        }
        this.mFriendsFamilyWrapper = (ConstraintLayout) findViewById(IN53Wicu.friend_family_wrapper);
        this.mSelfWrapper = (LinearLayout) findViewById(IN53Wicu.ll_select_contact);
        this.mAmountInWords = (TextView) findViewById(IN53Wicu.amount_in_words);
        this.mContactDivider = findViewById(IN53Wicu.v_name_mobile_divider);
        this.mIvContactPickerFF = (ImageView) findViewById(IN53Wicu.iv_contact_ff);
        this.mErrorNameNumber = (TextView) findViewById(IN53Wicu.error_name_number);
        this.bottomView = (LinearLayout) findViewById(IN53Wicu.bottomView);
    }

    private final void initializeDataForRepeatOrder(Intent intent) {
        if (intent.getStringExtra(AddMoneyConstants.EXTRA_ADD_MONEY_GV_RECIEVER_MOBILE) != null) {
            this.mGvRecieverName = intent.getStringExtra(AddMoneyConstants.EXTRA_ADD_MONEY_GV_RECIEVER_NAME);
            String stringExtra = intent.getStringExtra(AddMoneyConstants.EXTRA_ADD_MONEY_GV_RECIEVER_MOBILE);
            this.mGVRecievrContact = stringExtra;
            if (!Intrinsics.areEqual(stringExtra, Lx1jI.jQ1un5PA(this))) {
                this.isFFForRepeatOrder = true;
            }
        }
        if (intent.getStringExtra("amount") != null) {
            this.mGvAmount = intent.getStringExtra("amount");
        }
    }

    private final void initializeView(Intent intent) {
        RadioButton radioButton;
        this.mSelfName = Lx1jI.sgCXktTD(this);
        this.mSelfContact = Lx1jI.jQ1un5PA(this);
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        String giftVoucherTitleNew = companion.getAddMoneyListener().getGiftVoucherTitleNew();
        if (giftVoucherTitleNew == null) {
            giftVoucherTitleNew = "";
        }
        this.mTitle = giftVoucherTitleNew;
        this.mGvMinAmount = companion.getAddMoneyListener().getIntfromGTM(AddMoneyGTMConstants.KEY_GV_MIN_VALUE);
        this.mGvMaxAmount = companion.getAddMoneyListener().getIntfromGTM(AddMoneyGTMConstants.KEY_GV_MAX_VALUE);
        initializeDataForRepeatOrder(intent);
        removeTextWatcher();
        initViews();
        initAmountList();
        customizeAmountField();
        setTitle();
        setClickListeners();
        setTextWatchers();
        setInitialContact();
        updateAmountInWords();
        CJRAddMoneyHelper cJRAddMoneyHelper = new CJRAddMoneyHelper(false);
        cJRAddMoneyHelper.setProceedButtonClicked(true);
        cJRAddMoneyHelper.onAttachToFragment(this, new N1vNRFSd());
        JnqQe jnqQeELbhX59K = YPuLKyXn.eLbhX59K(getApplicationContext(), this);
        Intrinsics.checkNotNullExpressionValue(jnqQeELbhX59K, "provideAddMoneyToGvRepository(...)");
        this.mPresenter = new STpyeugG(this, jnqQeELbhX59K, cJRAddMoneyHelper);
        initCollapseToolbar();
        if (!intent.getBooleanExtra(AddMoneyDeepLinkConstant.IS_FOR_FRIENDS, false) || (radioButton = this.rbGVFriends) == null) {
            return;
        }
        radioButton.setChecked(true);
    }

    private final boolean isSelectAmountListAvailble() {
        List<String> list = this.mSelectAmountList;
        if (list == null) {
            return false;
        }
        Intrinsics.checkNotNull(list);
        return list.size() > 0;
    }

    private final boolean isSelfGiftCard() {
        EditText editText = this.mEtContact;
        Intrinsics.checkNotNull(editText);
        return StringsKt.equals(editText.getText().toString(), this.mSelfContact, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isValidMobile(String mobileNumber) {
        if (!TextUtils.isEmpty(mobileNumber)) {
            try {
                if (Integer.parseInt(String.valueOf(mobileNumber.charAt(0))) > 4 && mobileNumber.length() == 10) {
                    return true;
                }
            } catch (NumberFormatException unused) {
            }
        }
        return false;
    }

    private final void logoutUserSession() {
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        companion.getAddMoneyListener().performSignOut(this, false, null);
        Intent aJRAuthActivityIntent = companion.getAddMoneyListener().getAJRAuthActivityIntent(this);
        aJRAuthActivityIntent.addFlags(67108864);
        aJRAuthActivityIntent.addFlags(268435456);
        startActivity(aJRAuthActivityIntent);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCartCheckoutError$lambda$8(String str, AddMoneyToGVActivity addMoneyToGVActivity, JmXmcSi jmXmcSi, View view) {
        if (StringsKt.equals("AuthFailureError", str, true)) {
            addMoneyToGVActivity.logoutUserSession();
        }
        jmXmcSi.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onContactSelected(Ctz0A contactItemModel) {
        TextView textView = this.mErrorNameNumber;
        if (textView != null) {
            textView.setText("");
        }
        if (!Lx1jI.eGN7m5(this)) {
            showNoNetworkDialog();
            return;
        }
        ImageView imageView = this.mIvContactPickerFF;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        LinearLayout linearLayout = this.mSelfWrapper;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        ConstraintLayout constraintLayout = this.mFriendsFamilyWrapper;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
        ImageView imageView2 = this.mIvContactPicker;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        TextView textView2 = this.mTvContactName;
        if (textView2 != null) {
            textView2.setText(contactItemModel.a());
        }
        EditText editText = this.mEtContact;
        if (editText != null) {
            editText.setText(contactItemModel.b());
        }
    }

    private final void pickContact() {
        UvR31Td uvR31TdRtsRj = getSupportFragmentManager().rtsRj();
        Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj, "beginTransaction(...)");
        this.contactListFragment = new Sk4GIh(new GU39Hcg());
        new Sk4GIh(Lx1jI.jQ1un5PA(this));
        int i10 = W4ATocO.fragment_bottom_up;
        int i11 = W4ATocO.wallet_fade_out;
        uvR31TdRtsRj.c1pvtY(i10, i11, i10, i11);
        int i12 = IN53Wicu.fragmentContainer;
        Sk4GIh sk4GIh = this.contactListFragment;
        Intrinsics.checkNotNull(sk4GIh);
        uvR31TdRtsRj.eLbhX59K(i12, sk4GIh, Sk4GIh.class.getName()).oZ7qYn(Sk4GIh.class.getName());
        uvR31TdRtsRj.qLLw0g();
    }

    private final void removeTextWatcher() {
        AAnYcst aAnYcst;
        EditText editText = this.mEtContact;
        if (editText != null && (aAnYcst = this.mTwContact) != null) {
            editText.removeTextChangedListener(aAnYcst);
        }
        CustomAmountTextInputEditText customAmountTextInputEditText = this.mEtAmount;
        if (customAmountTextInputEditText != null) {
            Intrinsics.checkNotNull(customAmountTextInputEditText);
            customAmountTextInputEditText.removeTextChangedListener(this.mTwAmount);
        }
    }

    private final void resetAmountEditText() {
        CustomAmountTextInputEditText customAmountTextInputEditText = this.mEtAmount;
        Intrinsics.checkNotNull(customAmountTextInputEditText);
        customAmountTextInputEditText.setText("");
    }

    private final void setClickListeners() {
        ImageView imageView = this.mIvBack;
        if (imageView != null) {
            imageView.setOnClickListener(this);
        }
        TextView textView = this.mTvKnowMore;
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        ImageView imageView2 = this.mIvContactPicker;
        if (imageView2 != null) {
            imageView2.setOnClickListener(this);
        }
        ImageView imageView3 = this.mIvContactPickerFF;
        if (imageView3 != null) {
            imageView3.setOnClickListener(this);
        }
        TextView textView2 = this.mTvRecipientName;
        if (textView2 != null) {
            textView2.setOnClickListener(this);
        }
        TextView textView3 = this.mBtnProceed;
        if (textView3 != null) {
            textView3.setOnClickListener(this);
        }
        RadioGroup radioGroup = this.rgGVType;
        if (radioGroup != null) {
            radioGroup.setOnCheckedChangeListener(this);
        }
    }

    private final void setGvRecieverContact() {
        EditText editText;
        EditText editText2;
        TextView textView;
        if (!TextUtils.isEmpty(this.mGvRecieverName) && (textView = this.mTvContactName) != null) {
            textView.setText(this.mGvRecieverName);
        }
        if (TextUtils.isEmpty(this.mGVRecievrContact)) {
            return;
        }
        AAnYcst aAnYcst = this.mTwContact;
        if (aAnYcst != null && (editText2 = this.mEtContact) != null) {
            editText2.removeTextChangedListener(aAnYcst);
        }
        EditText editText3 = this.mEtContact;
        if (editText3 != null) {
            editText3.setText(this.mGVRecievrContact);
        }
        AAnYcst aAnYcst2 = this.mTwContact;
        if (aAnYcst2 != null && (editText = this.mEtContact) != null) {
            editText.addTextChangedListener(aAnYcst2);
        }
        this.mIsNumberVerified = true;
    }

    private final void setInitialContact() {
        if (TextUtils.isEmpty(this.mGVRecievrContact) || StringsKt.equals(this.mGVRecievrContact, this.mSelfContact, true)) {
            setSelfContact();
        } else {
            setGvRecieverContact();
        }
        if (this.mGvAmount != null) {
            CustomAmountTextInputEditText customAmountTextInputEditText = this.mEtAmount;
            Intrinsics.checkNotNull(customAmountTextInputEditText);
            customAmountTextInputEditText.setText(this.mGvAmount);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setSelfContact() {
        EditText editText;
        EditText editText2;
        TextView textView;
        if (!TextUtils.isEmpty(this.mSelfName) && (textView = this.mTvContactName) != null) {
            textView.setText(this.mSelfName);
        }
        if (TextUtils.isEmpty(this.mSelfContact)) {
            return;
        }
        AAnYcst aAnYcst = this.mTwContact;
        if (aAnYcst != null && (editText2 = this.mEtContact) != null) {
            editText2.removeTextChangedListener(aAnYcst);
        }
        EditText editText3 = this.mEtContact;
        if (editText3 != null) {
            editText3.setText(this.mSelfContact);
        }
        AAnYcst aAnYcst2 = this.mTwContact;
        if (aAnYcst2 != null && (editText = this.mEtContact) != null) {
            editText.addTextChangedListener(aAnYcst2);
        }
        this.mIsNumberVerified = true;
    }

    private final void setTextWatchers() {
        this.mTwAmount = new MY3jR();
        CustomAmountTextInputEditText customAmountTextInputEditText = this.mEtAmount;
        Intrinsics.checkNotNull(customAmountTextInputEditText);
        customAmountTextInputEditText.addTextChangedListener(this.mTwAmount);
        CustomAmountTextInputEditText customAmountTextInputEditText2 = this.mEtAmount;
        Intrinsics.checkNotNull(customAmountTextInputEditText2);
        customAmountTextInputEditText2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: W8.GU39Hcg
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                AddMoneyToGVActivity.setTextWatchers$lambda$0(this.njNibPNp, view, z10);
            }
        });
        AAnYcst aAnYcst = new AAnYcst();
        this.mTwContact = aAnYcst;
        EditText editText = this.mEtContact;
        if (editText != null) {
            editText.addTextChangedListener(aAnYcst);
        }
        EditText editText2 = this.mEtContact;
        if (editText2 != null) {
            editText2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: W8.HicDZW
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z10) {
                    AddMoneyToGVActivity.setTextWatchers$lambda$1(this.njNibPNp, view, z10);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setTextWatchers$lambda$0(AddMoneyToGVActivity addMoneyToGVActivity, View view, boolean z10) {
        if (!z10) {
            View view2 = addMoneyToGVActivity.mAmountDivider;
            Intrinsics.checkNotNull(view2);
            view2.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(addMoneyToGVActivity, GOEop.color_f3f7f8));
        } else {
            MkXy0K3.aXYSYCVY(addMoneyToGVActivity, "gift_voucher", "gv_amount_clicked", "/gift-voucher", null, null);
            View view3 = addMoneyToGVActivity.mAmountDivider;
            Intrinsics.checkNotNull(view3);
            view3.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(addMoneyToGVActivity, GOEop.color_00b9f5));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setTextWatchers$lambda$1(AddMoneyToGVActivity addMoneyToGVActivity, View view, boolean z10) {
        if (z10) {
            MkXy0K3.aXYSYCVY(addMoneyToGVActivity, "gift_voucher", "gv_edit_phonenumber_clicked", "/gift-voucher", null, null);
            EditText editText = addMoneyToGVActivity.mEtContact;
            TextUtils.isEmpty(String.valueOf(editText != null ? editText.getText() : null));
        }
    }

    private final void setTitle() {
        this.mCollapsingTitle = getString(KOcix7AQ.am_gv_gift_voucher);
    }

    private final void showAlertDialog() {
        if (!isFinishing() && this.isInternationalNumber) {
            Boolean bool = Boolean.TRUE;
            InternationalUserConfig internationalUserConfig = this.internationUserConfig;
            Intrinsics.checkNotNull(internationalUserConfig);
            if (Intrinsics.areEqual(bool, internationalUserConfig.getIsGiftVoucherDisabled())) {
                String string = getString(KOcix7AQ.am_international_user_message);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                d.dUI84(this, string);
            }
        }
        if (isFinishing() || this.buySendGVCTAEnabled) {
            return;
        }
        String string2 = getString(KOcix7AQ.am_buy_send_gv_feature_disable__message);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        d.dUI84(this, string2);
    }

    private final void showAmountInvalidError() {
        TextView textView = this.mAmountInWords;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = this.mAmountInWords;
        if (textView2 != null) {
            textView2.setText(getString(KOcix7AQ.gv_enter_amount_between, "1", "10000"));
        }
        TextView textView3 = this.mAmountInWords;
        if (textView3 != null) {
            textView3.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, GOEop.wallet_error));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showInvalidMobileError() {
        Toast.makeText(this, getString(KOcix7AQ.uam_gv_enter_valid_mobile_number), 0).show();
    }

    private final void showInvalidNumberError() {
        TextView textView = this.mErrorNameNumber;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = this.mErrorNameNumber;
        if (textView2 != null) {
            textView2.setText(getString(KOcix7AQ.select_contact_number));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showKnowMoreBottomSheet$lambda$3(AddMoneyToGVActivity addMoneyToGVActivity, BottomSheetDialog bottomSheetDialog, View view) {
        MkXy0K3.aXYSYCVY(addMoneyToGVActivity, "gift_voucher", "gv_knowmore_closed", "/gift-voucher", null, null);
        bottomSheetDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showKnowMoreBottomSheet$lambda$4(Activity activity, BottomSheetDialog bottomSheetDialog, View view) {
        Intent intentForAJRWebViewActivity = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getIntentForAJRWebViewActivity(activity);
        intentForAJRWebViewActivity.putExtra("url", AddMoneyConstants.ADD_MONEY_GV_KNOW_MORE_URL);
        intentForAJRWebViewActivity.putExtra("title", activity.getString(KOcix7AQ.uam_gv_t_n_c));
        activity.startActivity(intentForAJRWebViewActivity);
        bottomSheetDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showSessionTimeOut$lambda$10(JmXmcSi jmXmcSi, AddMoneyToGVActivity addMoneyToGVActivity, View view) {
        jmXmcSi.dismiss();
        addMoneyToGVActivity.logoutUserSession();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateAmountInWords() {
        if (TextUtils.isEmpty(this.mGvAmount)) {
            TextView textView = this.mAmountInWords;
            if (textView != null) {
                textView.setVisibility(8);
                return;
            }
            return;
        }
        TextView textView2 = this.mAmountInWords;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        TextView textView3 = this.mAmountInWords;
        if (textView3 != null) {
            textView3.setTextColor(Color.rgb(139, 166, 193));
        }
        if (Intrinsics.areEqual(this.mGvAmount, "1")) {
            TextView textView4 = this.mAmountInWords;
            if (textView4 != null) {
                String string = getString(KOcix7AQ.uam_rupee);
                String str = this.mGvAmount;
                Intrinsics.checkNotNull(str);
                textView4.setText(string + " " + Si68Zh.aXYSYCVY(StringsKt.replace$default(str, ",", "", false, 4, (Object) null)) + " only");
                return;
            }
            return;
        }
        TextView textView5 = this.mAmountInWords;
        if (textView5 != null) {
            String string2 = getString(KOcix7AQ.uam_rupees);
            String str2 = this.mGvAmount;
            Intrinsics.checkNotNull(str2);
            textView5.setText(string2 + " " + Si68Zh.aXYSYCVY(StringsKt.replace$default(str2, ",", "", false, 4, (Object) null)) + " only");
        }
    }

    private final boolean validate() {
        EditText editText;
        Editable text;
        EditText editText2 = this.mEtContact;
        if (!TextUtils.isEmpty(String.valueOf(editText2 != null ? editText2.getText() : null)) && (editText = this.mEtContact) != null && (text = editText.getText()) != null && text.length() == 10) {
            EditText editText3 = this.mEtContact;
            if (isValidMobile(String.valueOf(editText3 != null ? editText3.getText() : null))) {
                if (!this.mIsNumberVerified) {
                    onPaymentCombinationError(null);
                    return false;
                }
                if (!this.isAmountSelectedFromList) {
                    CustomAmountTextInputEditText customAmountTextInputEditText = this.mEtAmount;
                    Intrinsics.checkNotNull(customAmountTextInputEditText);
                    if (TextUtils.isEmpty(String.valueOf(customAmountTextInputEditText.getText()))) {
                        MkXy0K3.aXYSYCVY(this, "gift_voucher", "gv_proceed_clicked_error_amount ", "/gift-voucher", null, null);
                        return false;
                    }
                }
                double amount = getAmount();
                if (Double.compare(amount, this.mGvMinAmount) >= 0 && Double.compare(amount, this.mGvMaxAmount) <= 0) {
                    return true;
                }
                MkXy0K3.aXYSYCVY(this, "gift_voucher", "gv_proceed_clicked_error_amount ", "/gift-voucher", null, null);
                return false;
            }
        }
        MkXy0K3.aXYSYCVY(this, "gift_voucher", "gv_proceed_clicked_error_mobile ", "/gift-voucher", null, null);
        Toast.makeText(this, getString(KOcix7AQ.uam_gv_enter_valid_mobile_number), 0).show();
        return false;
    }

    @Override // com.paytmbank.walletnew.HKw5x78
    public double getAmount() {
        String strRJCQt16;
        if (this.isAmountSelectedFromList) {
            LgYNFRin lgYNFRin = this.mAddMoneyToGVAmountSelectAdapter;
            if (lgYNFRin != null) {
                Intrinsics.checkNotNull(lgYNFRin);
                strRJCQt16 = lgYNFRin.rJCQt16();
            } else {
                strRJCQt16 = "0";
            }
        } else {
            CustomAmountTextInputEditText customAmountTextInputEditText = this.mEtAmount;
            Intrinsics.checkNotNull(customAmountTextInputEditText);
            strRJCQt16 = Lx1jI.gOqrBax(String.valueOf(customAmountTextInputEditText.getText()));
        }
        try {
            Intrinsics.checkNotNull(strRJCQt16);
            return Double.parseDouble(strRJCQt16);
        } catch (NumberFormatException unused) {
            return 0.0d;
        }
    }

    @Override // com.paytmbank.walletnew.HKw5x78
    public String getGiftMessage() {
        return null;
    }

    @Override // com.paytmbank.walletnew.walletaddmoney.AddMoneyBaseToolbarActivity
    public int getLayoutId() {
        return UpCEL.uam_activity_gv_purchase;
    }

    @Override // com.paytmbank.walletnew.HKw5x78
    /* JADX INFO: renamed from: getMobileNumber */
    public String getQ7.SFMiYa.CONTACT_MSG java.lang.String() {
        EditText editText = this.mEtContact;
        Intrinsics.checkNotNull(editText);
        return editText.getText().toString();
    }

    @Override // com.paytmbank.walletnew.HKw5x78
    public String getReceiverName() {
        TextView textView = this.mTvContactName;
        Intrinsics.checkNotNull(textView);
        return textView.getText().toString();
    }

    @Override // com.paytmbank.walletnew.walletaddmoney.AddMoneyBaseToolbarActivity
    public int getToolbarLayoutId() {
        return AddMoneyBaseToolbarActivity.INSTANCE.eszJ2B0a();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) throws Throwable {
        super.onActivityResult(requestCode, resultCode, data);
        showLoader(false);
        if (resultCode == -1) {
            if (requestCode != 104 && requestCode != 1006) {
                if (requestCode != 1007) {
                    return;
                }
                contactPicked(data);
                return;
            }
            if (isSelfGiftCard()) {
                if (data != null) {
                    data.setClass(getApplicationContext(), AddMoneyToGvSelfStatusActivity.class);
                }
                if (data != null) {
                    data.putExtra("From", "GV_FLOW");
                }
            } else if (data != null) {
                data.setClass(getApplicationContext(), AddMoneyToGVStatusActivity.class);
            }
            if (data != null) {
                data.putExtra("order_id", data.getStringExtra("intent_extra_wallet_order_id"));
            }
            if (data != null) {
                data.putExtra(AddMoneyConstants.DO_CHECK_ORDER_STATUS_BY_POLLING, true);
            }
            startActivity(data);
            finish();
        }
    }

    public void onCartCheckoutError(final String errorType, String errorMessage) {
        if (c.eszJ2B0a.mTWLV(this)) {
            String string = getString(KOcix7AQ.uam_error);
            if (StringsKt.equals("AuthFailureError", errorType, true)) {
                string = getString(KOcix7AQ.session_time_out);
            }
            String string2 = getString(KOcix7AQ.uam_error_random);
            if (TextUtils.isEmpty(errorMessage)) {
                errorMessage = string2;
            }
            final JmXmcSi jmXmcSi = new JmXmcSi(this);
            jmXmcSi.setTitle(string);
            jmXmcSi.zDWsfFRp(errorMessage);
            jmXmcSi.eLbhX59K(-3, getString(KOcix7AQ.upi_ok), new View.OnClickListener() { // from class: W8.MY3jR
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AddMoneyToGVActivity.onCartCheckoutError$lambda$8(errorType, this, jmXmcSi, view);
                }
            });
            jmXmcSi.show();
        }
    }

    public void onCartCheckoutResponse(PBRechargePayment rechargePayment) {
        if ((rechargePayment != null ? rechargePayment.getStatus() : null) != null) {
            if (StringsKt.equals$default(rechargePayment != null ? rechargePayment.getStatus() : null, "SUCCESS", false, 2, null)) {
                if (Intrinsics.areEqual("1", rechargePayment != null ? rechargePayment.isNativeEnabled() : null)) {
                    AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().fetchpaymentOptions(getApplicationContext(), rechargePayment, new XbU7b(rechargePayment));
                    return;
                } else {
                    showLoader(false);
                    hitPg(rechargePayment);
                    return;
                }
            }
        }
        showLoader(false);
        if (rechargePayment == null || rechargePayment.getCode() != 401) {
            if (rechargePayment == null || rechargePayment.getError() == null) {
                return;
            }
            Lx1jI.vX83xAS8(this, rechargePayment.getError().getTitle(), rechargePayment.getError().getMessage());
            return;
        }
        PBNetworkCustomVolleyError pBNetworkCustomVolleyError = new PBNetworkCustomVolleyError();
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        String stringfromGTM = companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.KEY_CART_CHECKOUT);
        if (!TextUtils.isEmpty(stringfromGTM)) {
            pBNetworkCustomVolleyError.setUrl(stringfromGTM);
            if (rechargePayment.getError() != null && !TextUtils.isEmpty(rechargePayment.getError().getMessage())) {
                pBNetworkCustomVolleyError.setAlertMessage(rechargePayment.getError().getMessage());
            }
        }
        companion.getAddMoneyListener().showSessionTimeoutAlert(this, null, null, pBNetworkCustomVolleyError);
    }

    @Override // com.paytmbank.walletnew.LgYNFRin.AAnYcst
    public void onCheckChanged(boolean value, int position) {
        Integer numQLLw0g;
        if (this.mAddMoneyToGVAmountSelectAdapter != null) {
            resetAmountEditText();
            LgYNFRin lgYNFRin = this.mAddMoneyToGVAmountSelectAdapter;
            if (lgYNFRin == null || (numQLLw0g = lgYNFRin.qLLw0g()) == null || position != numQLLw0g.intValue()) {
                this.isAmountSelectedFromList = true;
                LgYNFRin lgYNFRin2 = this.mAddMoneyToGVAmountSelectAdapter;
                this.mGvAmount = lgYNFRin2 != null ? lgYNFRin2.rjljd6i(position) : null;
                LgYNFRin lgYNFRin3 = this.mAddMoneyToGVAmountSelectAdapter;
                if (lgYNFRin3 != null) {
                    lgYNFRin3.q1ORKN(position);
                }
            } else {
                this.isAmountSelectedFromList = false;
                this.mGvAmount = "";
                LgYNFRin lgYNFRin4 = this.mAddMoneyToGVAmountSelectAdapter;
                if (lgYNFRin4 != null) {
                    lgYNFRin4.zPJpxWz();
                }
            }
            updateAmountInWords();
        }
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup group, int checkedId) {
        Intrinsics.checkNotNullParameter(group, "group");
        if (group == this.rgGVType) {
            if (checkedId != IN53Wicu.rb_gv_self) {
                if (checkedId == IN53Wicu.rb_gv_friends) {
                    RadioButton radioButton = this.rbGVSelf;
                    if (radioButton != null) {
                        radioButton.setTypeface(Typeface.create("sans-serif-medium", 0));
                    }
                    RadioButton radioButton2 = this.rbGVFriends;
                    if (radioButton2 != null) {
                        radioButton2.setTypeface(Typeface.create("sans-serif-medium", 1));
                    }
                    TextView textView = this.mBtnProceed;
                    if (textView != null) {
                        textView.setText(getString(KOcix7AQ.uam_gv_proceed));
                    }
                    EditText editText = this.mEtContact;
                    if (editText != null) {
                        editText.setText("");
                    }
                    LinearLayout linearLayout = this.mSelfWrapper;
                    if (linearLayout != null) {
                        linearLayout.setVisibility(8);
                    }
                    ConstraintLayout constraintLayout = this.mFriendsFamilyWrapper;
                    if (constraintLayout != null) {
                        constraintLayout.setVisibility(0);
                    }
                    TextView textView2 = this.mAmountInWords;
                    if (textView2 != null) {
                        textView2.setText("");
                    }
                    TextView textView3 = this.mErrorNameNumber;
                    if (textView3 != null) {
                        textView3.setText("");
                    }
                    CustomAmountTextInputEditText customAmountTextInputEditText = this.mEtAmount;
                    Intrinsics.checkNotNull(customAmountTextInputEditText);
                    customAmountTextInputEditText.setText("");
                    MkXy0K3.aXYSYCVY(this, "add_money", "gv_for_family_selected", Ac.RFQ3AA8.GTM_SCREEN_NAME_ADD_MONEY, null, null);
                    return;
                }
                return;
            }
            TextView textView4 = this.mTvContactName;
            if (textView4 != null) {
                textView4.setText(this.mSelfName);
            }
            EditText editText2 = this.mEtContact;
            if (editText2 != null) {
                editText2.setText(this.mSelfContact);
            }
            RadioButton radioButton3 = this.rbGVSelf;
            if (radioButton3 != null) {
                radioButton3.setTypeface(Typeface.create("sans-serif-medium", 1));
            }
            RadioButton radioButton4 = this.rbGVFriends;
            if (radioButton4 != null) {
                radioButton4.setTypeface(Typeface.create("sans-serif-medium", 0));
            }
            TextView textView5 = this.mBtnProceed;
            if (textView5 != null) {
                textView5.setText(getString(KOcix7AQ.uam_gv_proceed));
            }
            ConstraintLayout constraintLayout2 = this.mFriendsFamilyWrapper;
            if (constraintLayout2 != null) {
                constraintLayout2.setVisibility(8);
            }
            ImageView imageView = this.mIvContactPickerFF;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            LinearLayout linearLayout2 = this.mSelfWrapper;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(0);
            }
            TextView textView6 = this.mAmountInWords;
            if (textView6 != null) {
                textView6.setText("");
            }
            TextView textView7 = this.mErrorNameNumber;
            if (textView7 != null) {
                textView7.setText("");
            }
            CustomAmountTextInputEditText customAmountTextInputEditText2 = this.mEtAmount;
            Intrinsics.checkNotNull(customAmountTextInputEditText2);
            customAmountTextInputEditText2.setText("");
            MkXy0K3.aXYSYCVY(this, "add_money", "gv_for_self_selected", Ac.RFQ3AA8.GTM_SCREEN_NAME_ADD_MONEY, null, null);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        Intrinsics.checkNotNullParameter(v10, "v");
        int id2 = v10.getId();
        if (id2 == IN53Wicu.iv_back_arrow) {
            MkXy0K3.aXYSYCVY(this, "gift_voucher", "buy_giftvoucher_back_clicked", "/gift-voucher", null, null);
            BaseActivity.Companion companion = BaseActivity.INSTANCE;
            if (companion.eszJ2B0a() == 1 || companion.eszJ2B0a() == 0) {
                showLogoutDialog();
                return;
            } else {
                super.onBackPressed();
                return;
            }
        }
        if (id2 == IN53Wicu.tv_toolbar_know_more) {
            MkXy0K3.aXYSYCVY(this, "gift_voucher", "gv_knowmore_clicked", "/gift-voucher", null, null);
            showKnowMoreBottomSheet(this);
            return;
        }
        if (id2 == IN53Wicu.iv_contact || id2 == IN53Wicu.name_mobile_tv || id2 == IN53Wicu.iv_contact_ff) {
            pickContact();
            return;
        }
        if (id2 == IN53Wicu.btn_proceed) {
            RadioButton radioButton = this.rbGVSelf;
            if (radioButton != null && radioButton.isChecked()) {
                CustomAmountTextInputEditText customAmountTextInputEditText = this.mEtAmount;
                Intrinsics.checkNotNull(customAmountTextInputEditText);
                if (TextUtils.isEmpty(String.valueOf(customAmountTextInputEditText.getText()))) {
                    showAmountInvalidError();
                } else if (Lx1jI.eGN7m5(this)) {
                    Qhv76 qhv76 = this.mPresenter;
                    if (qhv76 != null) {
                        double amount = getAmount();
                        EditText editText = this.mEtContact;
                        qhv76.ivfTYNl(amount, String.valueOf(editText != null ? editText.getText() : null), isSelfGiftCard());
                    }
                    MkXy0K3.aXYSYCVY(this, "add_money", "gv_proceed_clicked", Ac.RFQ3AA8.GTM_SCREEN_NAME_ADD_MONEY, "paytm_wallet", null);
                } else {
                    showNoNetworkDialog();
                }
            }
            RadioButton radioButton2 = this.rbGVFriends;
            if (radioButton2 == null || !radioButton2.isChecked()) {
                return;
            }
            EditText editText2 = this.mEtContact;
            if (TextUtils.isEmpty(String.valueOf(editText2 != null ? editText2.getText() : null))) {
                showInvalidNumberError();
            }
            CustomAmountTextInputEditText customAmountTextInputEditText2 = this.mEtAmount;
            Intrinsics.checkNotNull(customAmountTextInputEditText2);
            if (TextUtils.isEmpty(String.valueOf(customAmountTextInputEditText2.getText()))) {
                showAmountInvalidError();
            }
            EditText editText3 = this.mEtContact;
            if (TextUtils.isEmpty(String.valueOf(editText3 != null ? editText3.getText() : null))) {
                return;
            }
            CustomAmountTextInputEditText customAmountTextInputEditText3 = this.mEtAmount;
            Intrinsics.checkNotNull(customAmountTextInputEditText3);
            if (TextUtils.isEmpty(String.valueOf(customAmountTextInputEditText3.getText()))) {
                return;
            }
            OpenBottomSheetGVPreview();
        }
    }

    @Override // com.paytmbank.walletnew.walletaddmoney.AddMoneyBaseToolbarActivity, com.paytmbank.walletnew.passbook.base.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        ViewTreeObserver viewTreeObserver;
        super.onCreate(savedInstanceState);
        this.coordinatorLayout = (CoordinatorLayout) findViewById(IN53Wicu.rootview);
        R4Fn7SA.eszJ2B0a.aXYSYCVY(this, fc6oya3h.RFQ3AA8.eLbhX59K(this, GOEop.app_theme_color), true);
        CoordinatorLayout coordinatorLayout = this.coordinatorLayout;
        if (coordinatorLayout != null && (viewTreeObserver = coordinatorLayout.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new W7Cnq5());
        }
        if (getIntent() != null) {
            Intent intent = getIntent();
            Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
            initializeView(intent);
        }
        MkXy0K3.eszJ2B0a(this, "/add-money/gv");
        this.isInternationalNumber = Lx1jI.rJZoEBN(this);
        this.internationUserConfig = d.zDWsfFRp();
        String strANB31q = Lx1jI.aNB31q(this);
        String stringfromGTM = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.WALLET_BUY_SEND_GV_CTA_ENABLED, AddMoneyConstants.WALLET_COMPLIANCE_DEFAULT_VERSION);
        this.buySendGVCTAEnabled = (strANB31q == null || stringfromGTM.length() == 0 || !CJRWalletUtility.INSTANCE.isFeatureCompatibleWithMinVersion(stringfromGTM, strANB31q)) ? false : true;
    }

    @Override // com.paytmbank.walletnew.passbook.base.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Qhv76 qhv76 = this.mPresenter;
        if (qhv76 != null) {
            qhv76.destroy();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        initializeView(intent);
    }

    @Override // com.paytmbank.walletnew.HKw5x78
    public void onPaymentCombinationError(String errorMessage) {
        this.mIsNumberVerified = false;
        String string = getString(KOcix7AQ.uam_error);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(KOcix7AQ.uam_gv_sent_error, this.mTitle);
        if (TextUtils.isEmpty(errorMessage)) {
            errorMessage = string2;
        }
        MkXy0K3.aXYSYCVY(this, "gift_voucher", "gv_phonenumber_edit_error ", "/gift-voucher", null, null);
        final JmXmcSi jmXmcSi = new JmXmcSi(this);
        jmXmcSi.setTitle(string);
        jmXmcSi.zDWsfFRp(errorMessage);
        jmXmcSi.eLbhX59K(-3, getString(KOcix7AQ.upi_ok), new View.OnClickListener() { // from class: W8.JQAVH
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                jmXmcSi.dismiss();
            }
        });
        jmXmcSi.show();
        LinearLayout linearLayout = this.mSelfWrapper;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        ConstraintLayout constraintLayout = this.mFriendsFamilyWrapper;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(0);
        }
        EditText editText = this.mEtContact;
        if (editText != null) {
            editText.setText("");
        }
        CustomAmountTextInputEditText customAmountTextInputEditText = this.mEtAmount;
        Intrinsics.checkNotNull(customAmountTextInputEditText);
        customAmountTextInputEditText.setText("");
    }

    @Override // com.paytmbank.walletnew.HKw5x78
    public void onPaymentCombinationSuccess(String displayName, String phoneNumber) {
        if (!TextUtils.isEmpty(displayName)) {
            TextView textView = this.mTvContactName;
            if (textView != null) {
                textView.setText(displayName);
            }
            this.mGvRecieverName = displayName;
        }
        this.mIsNumberVerified = true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.isDialogShown) {
            return;
        }
        this.isDialogShown = true;
        showAlertDialog();
    }

    @Override // com.paytmbank.walletnew.HKw5x78
    public void onWalletLimitFailure(String errorCode, String errorMessage) {
        String strName;
        String string = getString(KOcix7AQ.uam_error);
        PBNetworkCustomError.ErrorType errorType = PBNetworkCustomError.ErrorType.AuthFailureError;
        Boolean boolValueOf = (errorType == null || (strName = errorType.name()) == null) ? null : Boolean.valueOf(StringsKt.equals(strName, errorCode, true));
        Intrinsics.checkNotNull(boolValueOf);
        if (boolValueOf.booleanValue()) {
            string = getString(KOcix7AQ.session_time_out);
        }
        String string2 = getString(KOcix7AQ.uam_error_random);
        if (TextUtils.isEmpty(errorMessage)) {
            errorMessage = string2;
        }
        final JmXmcSi jmXmcSi = new JmXmcSi(this);
        jmXmcSi.setTitle(string);
        jmXmcSi.zDWsfFRp(errorMessage);
        jmXmcSi.eLbhX59K(-3, getString(KOcix7AQ.upi_ok), new View.OnClickListener() { // from class: W8.LNd998w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                jmXmcSi.dismiss();
            }
        });
        jmXmcSi.show();
    }

    @Override // com.paytmbank.walletnew.HKw5x78
    public void onWalletLimitSuccess() {
        Qhv76 qhv76 = this.mPresenter;
        if (qhv76 != null) {
            qhv76.a(isSelfGiftCard());
        }
    }

    public final void showKnowMoreBottomSheet(final Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        String giftVoucherTitleNew = companion.getAddMoneyListener().getGiftVoucherTitleNew();
        if (giftVoucherTitleNew == null) {
            giftVoucherTitleNew = "";
        }
        View viewInflate = activity.getLayoutInflater().inflate(UpCEL.uam_gv_layout_know_more, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        final BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(activity);
        bottomSheetDialog.setContentView(viewInflate);
        Object parent = viewInflate.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from((View) parent);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        bottomSheetBehaviorFrom.setPeekHeight(displayMetrics.heightPixels);
        bottomSheetDialog.setOnDismissListener(new HicDZW(bottomSheetBehaviorFrom));
        bottomSheetBehaviorFrom.setState(3);
        if (!activity.isFinishing()) {
            bottomSheetDialog.show();
        }
        View viewFindViewById = viewInflate.findViewById(IN53Wicu.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        ((TextView) viewFindViewById).setText(giftVoucherTitleNew);
        View viewFindViewById2 = viewInflate.findViewById(IN53Wicu.iv_close);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        ((ImageView) viewFindViewById2).setOnClickListener(new View.OnClickListener() { // from class: W8.N1vNRFSd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddMoneyToGVActivity.showKnowMoreBottomSheet$lambda$3(this.njNibPNp, bottomSheetDialog, view);
            }
        });
        View viewFindViewById3 = viewInflate.findViewById(IN53Wicu.tv_info_2);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        ((TextView) viewFindViewById3).setText(activity.getString(KOcix7AQ.uam_gv_info_2, giftVoucherTitleNew));
        String stringfromGTM = companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.KEY_GV_POP_UP_KNOW_MORE);
        if (!TextUtils.isEmpty(stringfromGTM)) {
            View viewFindViewById4 = viewInflate.findViewById(IN53Wicu.iv_success_3);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            ((ImageView) viewFindViewById4).setVisibility(0);
            View viewFindViewById5 = viewInflate.findViewById(IN53Wicu.tv_info_3);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            TextView textView = (TextView) viewFindViewById5;
            textView.setText(stringfromGTM);
            textView.setVisibility(0);
        }
        View viewFindViewById6 = viewInflate.findViewById(IN53Wicu.tv_hint);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        ((TextView) viewFindViewById6).setText(activity.getString(KOcix7AQ.uam_gv_hint, giftVoucherTitleNew));
        ImageView imageView = (ImageView) viewInflate.findViewById(IN53Wicu.iv_know_more);
        String stringfromGTM2 = companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.WALLET_GV_KNOW_MORE_LOGO_URL_3, AddMoneyConstants.WALLET_GV_KNOW_MORE_LOGO_URL);
        if (!TextUtils.isEmpty(stringfromGTM2)) {
            VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
            Context context = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), stringfromGTM2, null, 2, null), imageView, null, 2, null);
        }
        View viewFindViewById7 = viewInflate.findViewById(IN53Wicu.tv_terms_and_condition);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        ((TextView) viewFindViewById7).setOnClickListener(new View.OnClickListener() { // from class: W8.XbU7b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddMoneyToGVActivity.showKnowMoreBottomSheet$lambda$4(activity, bottomSheetDialog, view);
            }
        });
    }

    @Override // com.paytmbank.walletnew.J9DzB
    public void showLoader(boolean doShow) {
        try {
            if (this.mCustomWalletLoaderDialog == null) {
                this.mCustomWalletLoaderDialog = new XlD7V(this);
            }
            if (!doShow) {
                XlD7V xlD7V = this.mCustomWalletLoaderDialog;
                if (xlD7V != null) {
                    xlD7V.eszJ2B0a();
                    return;
                }
                return;
            }
            XlD7V xlD7V2 = this.mCustomWalletLoaderDialog;
            if (xlD7V2 != null) {
                xlD7V2.aXYSYCVY(getString(KOcix7AQ.uam_processing_request));
                XlD7V xlD7V3 = this.mCustomWalletLoaderDialog;
                if (xlD7V3 != null) {
                    xlD7V3.eLbhX59K();
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public final void showNoNetworkDialog() {
        final JmXmcSi jmXmcSi = new JmXmcSi(this);
        jmXmcSi.setTitle(getResources().getString(KOcix7AQ.no_connection));
        jmXmcSi.zDWsfFRp(getResources().getString(KOcix7AQ.no_internet));
        jmXmcSi.eLbhX59K(-3, getString(KOcix7AQ.upi_ok), new View.OnClickListener() { // from class: W8.W7Cnq5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                jmXmcSi.dismiss();
            }
        });
        jmXmcSi.show();
    }

    @Override // com.paytmbank.walletnew.HKw5x78
    public void showSessionTimeOut() {
        final JmXmcSi jmXmcSi = new JmXmcSi(this);
        jmXmcSi.setTitle(getResources().getString(KOcix7AQ.session_time_out));
        jmXmcSi.zDWsfFRp(getResources().getString(KOcix7AQ.uam_session_timed_out_msg));
        jmXmcSi.eLbhX59K(-3, getString(KOcix7AQ.upi_ok), new View.OnClickListener() { // from class: W8.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddMoneyToGVActivity.showSessionTimeOut$lambda$10(jmXmcSi, this, view);
            }
        });
        jmXmcSi.show();
    }

    private final void showAlertDialog(String error, String msg) {
        final JmXmcSi jmXmcSi = new JmXmcSi(this);
        jmXmcSi.setTitle(error);
        jmXmcSi.zDWsfFRp(msg);
        jmXmcSi.eLbhX59K(-3, getString(KOcix7AQ.upi_ok), new View.OnClickListener() { // from class: W8.RFQ3AA8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                jmXmcSi.dismiss();
            }
        });
        jmXmcSi.show();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements IJRAddMoneyHelperListener {
        public N1vNRFSd() {
        }

        @Override // com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener
        public boolean isFromThirdPartyApp() {
            return false;
        }

        @Override // com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener
        public boolean isManualPromoAppmanagerEnabled() {
            return false;
        }

        @Override // com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener
        public boolean isOROffersFlowEnabled() {
            return false;
        }

        @Override // com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener
        public void onAddMoneyInvalidAmountEntered(String error) {
            Intrinsics.checkNotNullParameter(error, "error");
        }

        @Override // com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener
        public void onAddMoneyRequestComplete() {
            AddMoneyToGVActivity.this.showLoader(false);
        }

        @Override // com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener
        public void onAddMoneyVerifyResponse(String appliedPromoCode) {
            Intrinsics.checkNotNullParameter(appliedPromoCode, "appliedPromoCode");
        }

        @Override // com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener
        public void onAddMoneyRequestStart() {
        }

        @Override // com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener
        public void handlePromoClick(String str) {
        }

        @Override // com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener
        public void isExtraVerifyCall(boolean z10) {
        }
    }

    private final void setEnterAmountViewOnly() {
    }

    @Override // com.paytmbank.walletnew.J9DzB
    public void onSessionTimeoutError(PBNetworkCustomError error) {
    }

    public void setPresenter(Qhv76 presenter) {
    }
}
