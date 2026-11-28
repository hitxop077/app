package com.paytmbank.ppssdk.util;

import B7.AAnYcst;
import M8.AfGFIA;
import M8.Ctz0A;
import M8.DfHk7;
import M8.GAJbYy;
import M8.IxACKa;
import M8.JnxaAci;
import M8.KPH7ZX6;
import M8.NZ3tK;
import M8.OTtpwH;
import M8.S9Hj6Bxi;
import M8.U080F;
import M8.UvR31Td;
import M8.VxC6IxVA;
import M8.WU4rYI;
import M8.XLs0bX;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.Html;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.StyleSpan;
import android.text.style.SuperscriptSpan;
import android.view.View;
import android.view.Window;
import android.webkit.URLUtil;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.bottomsheet.RFQ3AA8;
import com.google.gson.Gson;
import com.paytm.utility.imagelib.VVpVRy;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.ppssdk.BankMTPpsInstrumnetDataModel;
import com.paytmbank.ppssdk.BankPPSMTPaymentInstrumnetItem;
import com.paytmbank.ppssdk.C2;
import com.paytmbank.ppssdk.helper.BankPPSMtPPSGTMHelper;
import com.paytmbank.ppssdk.model.BankMTPPSMandateInfoDataModel;
import com.paytmbank.ppssdk.model.BankPPPSMetaInfo;
import com.paytmbank.ppssdk.model.BankPPSCTA;
import com.paytmbank.ppssdk.model.BankPPSPostTransactionUIDataModel;
import com.paytmbank.ppssdk.model.BankPPSPostTxnAnalyticsDataModel;
import com.paytmbank.ppssdk.model.BankPPSShareReceipt;
import com.paytmbank.ppssdk.model.BankPPSTxnMeta;
import com.paytmbank.ppssdk.model.ppsEnum.BanKPPSBottomLogoType;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSCTATheme;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSPaymentInstrumentType;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSSourceVertical;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSTimeLineNodeStatus;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSUITheme;
import com.paytmbank.ppssdk.util.BankMTPpsUtils;
import com.paytmbank.ppssdk.view.fragments.BankPPSMinimalisticBottomSheetDialogFragment;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.text.DateFormatSymbols;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.random.Random;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kvnq9ju.LNd998w;
import kvnq9ju.N1vNRFSd;
import net.one97.paytm.oauth.utils.Oyh.RMYshdd;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000¸\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\f\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0011\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0010J%\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0013\u001a\u0004\u0018\u00010\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J3\u0010 \u001a\u00020\u001f2\b\b\u0001\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b \u0010!J5\u0010$\u001a\u00020\u001f2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\b\u0001\u0010\u0019\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u00020\u001f2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b&\u0010'J?\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010(\u001a\u00020\u00142\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00052\b\u0010)\u001a\u0004\u0018\u00010\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020*2\b\u0010/\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b0\u00101J1\u00106\u001a\u00020\u001f2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u00102\u001a\u00020\"2\b\u00103\u001a\u0004\u0018\u00010\u00052\b\u00105\u001a\u0004\u0018\u000104¢\u0006\u0004\b6\u00107J!\u00109\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t082\u0006\u0010\u000e\u001a\u00020\u0005¢\u0006\u0004\b9\u0010:J\u0013\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b;\u0010<J\u0019\u0010>\u001a\u0004\u0018\u00010\u00052\b\u0010=\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b>\u0010\u0010Jg\u0010K\u001a\u00020\u001f2\u0006\u0010@\u001a\u00020?2\b\u0010A\u001a\u0004\u0018\u00010\u00052\b\u0010C\u001a\u0004\u0018\u00010B2\b\u0010D\u001a\u0004\u0018\u00010B2\u0006\u0010E\u001a\u0002042\b\u0010F\u001a\u0004\u0018\u00010\u00052\b\u0010G\u001a\u0004\u0018\u00010\u00052\u0016\b\u0002\u0010J\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0018\u00010Hj\u0004\u0018\u0001`I¢\u0006\u0004\bK\u0010LJ'\u0010P\u001a\u00020\u00052\u0006\u0010N\u001a\u00020M2\u0006\u00102\u001a\u00020\"2\b\b\u0002\u0010O\u001a\u00020\t¢\u0006\u0004\bP\u0010QJ\u001f\u0010T\u001a\u00020*2\b\u0010R\u001a\u0004\u0018\u00010\u00052\u0006\u0010S\u001a\u00020*¢\u0006\u0004\bT\u0010UJ\u001d\u0010W\u001a\u00020\u001f2\u0006\u0010/\u001a\u00020\u00052\u0006\u0010V\u001a\u00020?¢\u0006\u0004\bW\u0010XJ%\u0010Z\u001a\u00020\u001f2\u0006\u0010/\u001a\u00020\u00052\u0006\u0010V\u001a\u00020?2\u0006\u0010Y\u001a\u00020\t¢\u0006\u0004\bZ\u0010[J\u001f\u0010W\u001a\u00020\u001f2\b\u0010\\\u001a\u0004\u0018\u00010\t2\u0006\u0010V\u001a\u00020?¢\u0006\u0004\bW\u0010]J\u0017\u0010`\u001a\u00020\t2\b\u0010_\u001a\u0004\u0018\u00010^¢\u0006\u0004\b`\u0010aJ)\u0010d\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005082\u0006\u00102\u001a\u00020\"2\u0006\u0010c\u001a\u00020b¢\u0006\u0004\bd\u0010eJ\u0017\u0010g\u001a\u0004\u0018\u00010\u00052\u0006\u0010f\u001a\u00020\u0005¢\u0006\u0004\bg\u0010\u0010J\u0017\u0010g\u001a\u0004\u0018\u00010\u00052\u0006\u0010i\u001a\u00020h¢\u0006\u0004\bg\u0010jJ\u0017\u0010k\u001a\u0004\u0018\u00010\u00052\u0006\u0010i\u001a\u00020h¢\u0006\u0004\bk\u0010jJ\u0017\u0010l\u001a\u0004\u0018\u00010\u00052\u0006\u0010i\u001a\u00020h¢\u0006\u0004\bl\u0010jJ\u0019\u0010n\u001a\u0004\u0018\u00010\u00052\b\u0010m\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\bn\u0010\u0010J!\u0010r\u001a\u0004\u0018\u00010q2\u0006\u0010o\u001a\u00020\u00052\b\u0010p\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\br\u0010sJ\u0017\u0010w\u001a\u0004\u0018\u00010v2\u0006\u0010u\u001a\u00020t¢\u0006\u0004\bw\u0010xJ\u0017\u0010z\u001a\u0004\u0018\u00010v2\u0006\u0010y\u001a\u00020t¢\u0006\u0004\bz\u0010xJ\u0017\u0010}\u001a\u0004\u0018\u00010v2\u0006\u0010|\u001a\u00020{¢\u0006\u0004\b}\u0010~J\"\u0010\u0080\u0001\u001a\u00020*2\u0006\u00102\u001a\u00020\"2\b\u0010\u007f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J!\u0010\u0083\u0001\u001a\u00020\u00052\u0006\u00102\u001a\u00020\"2\u0007\u0010\u0082\u0001\u001a\u00020*¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J&\u0010\u0085\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005082\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J1\u0010\u008a\u0001\u001a\u00020\u001f2\t\u0010#\u001a\u0005\u0018\u00010\u0087\u00012\t\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u00052\t\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u0005¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J(\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u00052\t\u0010\u008c\u0001\u001a\u0004\u0018\u00010M2\t\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u0005¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J#\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u00052\u0006\u00102\u001a\u00020\"2\u0007\u0010\u0090\u0001\u001a\u00020\u0005¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001JN\u0010\u0099\u0001\u001a\u0014\u0012\u0004\u0012\u00020\u00050\u0097\u0001j\t\u0012\u0004\u0012\u00020\u0005`\u0098\u00012\t\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u00052\t\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u00052\t\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u00052\t\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u0005¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J/\u0010 \u0001\u001a\u00030\u009f\u00012\u0007\u0010\u009b\u0001\u001a\u00020\u00052\u0007\u0010\u009c\u0001\u001a\u00020\u00052\n\u0010\u009e\u0001\u001a\u0005\u0018\u00010\u009d\u0001¢\u0006\u0006\b \u0001\u0010¡\u0001J.\u0010 \u0001\u001a\u00030\u009f\u00012\u0007\u0010\u009b\u0001\u001a\u00020\u00052\u0007\u0010\u009c\u0001\u001a\u00020\u00052\t\u0010¢\u0001\u001a\u0004\u0018\u00010\u0005¢\u0006\u0006\b \u0001\u0010£\u0001J4\u0010¦\u0001\u001a\u00020\u001f2\u0006\u0010V\u001a\u00020?2\u0007\u0010¤\u0001\u001a\u00020\u00052\u0006\u00102\u001a\u00020\"2\t\u0010¥\u0001\u001a\u0004\u0018\u00010\u0005¢\u0006\u0006\b¦\u0001\u0010§\u0001J\u001d\u0010©\u0001\u001a\u00030¨\u00012\n\u0010\u009e\u0001\u001a\u0005\u0018\u00010\u009d\u0001¢\u0006\u0006\b©\u0001\u0010ª\u0001J/\u0010®\u0001\u001a\u00030\u00ad\u00012\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010y\u001a\u00020t2\n\u0010¬\u0001\u001a\u0005\u0018\u00010«\u0001¢\u0006\u0006\b®\u0001\u0010¯\u0001J\u001c\u0010°\u0001\u001a\u0004\u0018\u00010\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0006\b°\u0001\u0010±\u0001J\u001c\u0010²\u0001\u001a\u0004\u0018\u00010\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0006\b²\u0001\u0010±\u0001J\u001c\u0010³\u0001\u001a\u0004\u0018\u00010\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0006\b³\u0001\u0010±\u0001J\u001c\u0010´\u0001\u001a\u0004\u0018\u00010\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0006\b´\u0001\u0010±\u0001J\u001a\u0010µ\u0001\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0006\bµ\u0001\u0010±\u0001J\u001a\u0010¸\u0001\u001a\u00020\u00052\b\u0010·\u0001\u001a\u00030¶\u0001¢\u0006\u0006\b¸\u0001\u0010¹\u0001J\u001c\u0010º\u0001\u001a\u0004\u0018\u00010\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0006\bº\u0001\u0010±\u0001J\u001c\u0010»\u0001\u001a\u0004\u0018\u00010\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0006\b»\u0001\u0010±\u0001J\u001c\u0010¼\u0001\u001a\u0004\u0018\u00010\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0006\b¼\u0001\u0010±\u0001J\u001c\u0010½\u0001\u001a\u0004\u0018\u00010\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0006\b½\u0001\u0010±\u0001J\u001c\u0010¾\u0001\u001a\u0004\u0018\u00010\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0006\b¾\u0001\u0010±\u0001J\u001a\u0010¿\u0001\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0006\b¿\u0001\u0010±\u0001J\u001c\u0010À\u0001\u001a\u0004\u0018\u00010\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0006\bÀ\u0001\u0010±\u0001J\u001c\u0010Á\u0001\u001a\u0004\u0018\u00010\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0006\bÁ\u0001\u0010±\u0001J\u0018\u0010Ã\u0001\u001a\u00020\u00052\u0007\u0010Â\u0001\u001a\u00020\u0005¢\u0006\u0005\bÃ\u0001\u0010\u0010J\u001c\u0010Ä\u0001\u001a\u0004\u0018\u00010\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0006\bÄ\u0001\u0010±\u0001J\"\u0010Æ\u0001\u001a\u00020\u001f2\u0007\u0010#\u001a\u00030\u0087\u00012\u0007\u0010Å\u0001\u001a\u00020\t¢\u0006\u0006\bÆ\u0001\u0010Ç\u0001J\u001b\u0010Ë\u0001\u001a\u00030Ê\u00012\b\u0010É\u0001\u001a\u00030È\u0001¢\u0006\u0006\bË\u0001\u0010Ì\u0001J\u001a\u0010Î\u0001\u001a\u00030Í\u00012\u0007\u0010\u0089\u0001\u001a\u00020\u0005¢\u0006\u0006\bÎ\u0001\u0010Ï\u0001J*\u0010Ñ\u0001\u001a\u00020\u001f2\u0006\u00102\u001a\u00020\"2\b\u0010Ð\u0001\u001a\u00030Ê\u00012\u0006\u0010V\u001a\u00020?¢\u0006\u0006\bÑ\u0001\u0010Ò\u0001J1\u0010Ô\u0001\u001a\u00020\u001f2\u0006\u00102\u001a\u00020\"2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010V\u001a\u00020?2\u0007\u0010Ó\u0001\u001a\u00020B¢\u0006\u0006\bÔ\u0001\u0010Õ\u0001JE\u0010Ø\u0001\u001a\u00020\u001f2\u0006\u00102\u001a\u00020\"2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010V\u001a\u00020?2\u0007\u0010Ó\u0001\u001a\u00020B2\u0012\u0010×\u0001\u001a\r\u0012\u0004\u0012\u00020B0Hj\u0003`Ö\u0001¢\u0006\u0006\bØ\u0001\u0010Ù\u0001JJ\u0010Û\u0001\u001a\u00020\u001f2\u0006\u00102\u001a\u00020\"2\u0007\u0010Ú\u0001\u001a\u00020\u00052\u0006\u0010V\u001a\u00020?2\u0007\u0010Ó\u0001\u001a\u00020B2\u0016\u0010×\u0001\u001a\u0011\u0012\u0004\u0012\u00020B\u0018\u00010Hj\u0005\u0018\u0001`Ö\u0001¢\u0006\u0006\bÛ\u0001\u0010Ü\u0001J\u001c\u0010Ý\u0001\u001a\u0004\u0018\u00010\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0006\bÝ\u0001\u0010Þ\u0001J(\u0010ã\u0001\u001a\u0004\u0018\u00010\u00162\n\u0010à\u0001\u001a\u0005\u0018\u00010ß\u00012\b\u0010â\u0001\u001a\u00030á\u0001¢\u0006\u0006\bã\u0001\u0010ä\u0001J\u001b\u0010æ\u0001\u001a\u00020\u001f2\t\u0010y\u001a\u0005\u0018\u00010å\u0001¢\u0006\u0006\bæ\u0001\u0010ç\u0001J\u001b\u0010è\u0001\u001a\u00020\u001f2\t\u0010y\u001a\u0005\u0018\u00010å\u0001¢\u0006\u0006\bè\u0001\u0010ç\u0001R\u0017\u0010é\u0001\u001a\u00020\u00058\u0006X\u0086T¢\u0006\b\n\u0006\bé\u0001\u0010ê\u0001¨\u0006ë\u0001"}, d2 = {"Lcom/paytmbank/ppssdk/util/BankMTPpsUtils;", "", "<init>", "()V", "", "", "nameArray", "start", "end", "", "startPos", "endPos", "getWordNotStartFromNumericList", "([Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)Ljava/lang/String;", "amount", "convertToTwoPlaces", "(Ljava/lang/String;)Ljava/lang/String;", "ifsc", "getBankIconUrl", "defaultGtmdata", "Lcom/paytmbank/ppssdk/model/BankPPSPostTransactionUIDataModel;", "data", "Lcom/paytmbank/ppssdk/T;", "getDefaultModel", "(Ljava/lang/String;Lcom/paytmbank/ppssdk/model/BankPPSPostTransactionUIDataModel;)Lcom/paytmbank/ppssdk/T;", "containerViewId", "Landroidx/fragment/app/Fragment;", "fragment", Item.KEY_TAG, "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "", "loadFragmentWithFade", "(ILandroidx/fragment/app/Fragment;Ljava/lang/String;Landroidx/fragment/app/FragmentManager;)V", "Landroid/content/Context;", "activity", "loadPostTxnFragment", "(Landroid/content/Context;ILjava/lang/String;Landroidx/fragment/app/FragmentManager;)V", "checkMandatoryValuesAvailable", "(Lcom/paytmbank/ppssdk/model/BankPPSPostTransactionUIDataModel;)V", "ppsModel", "formattedDate", "", "isCancelable", "Lcom/google/android/material/bottomsheet/RFQ3AA8;", "loadBottomSheetFragment", "(Lcom/paytmbank/ppssdk/model/BankPPSPostTransactionUIDataModel;Ljava/lang/String;Ljava/lang/String;Landroidx/fragment/app/FragmentManager;Z)Lcom/google/android/material/bottomsheet/RFQ3AA8;", "url", "isUrlOrDeeplink", "(Ljava/lang/String;)Z", "context", "foreignCurrency", "Landroid/widget/TextView;", "textView", "formatAmount", "(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;Landroid/widget/TextView;)V", "Lkotlin/Pair;", "getIndices", "(Ljava/lang/String;)Lkotlin/Pair;", "getColorArray", "()[Ljava/lang/String;", "rawName", "getNameInitials", "Landroid/widget/ImageView;", "iv", "imgUrl", "Landroid/graphics/drawable/Drawable;", "placeHolder", AddMoneyConstants.THIRD_PARTY_ERROR, "nameInitialTv", "name", "bgColor", "LB7/RFQ3AA8;", "Lcom/paytmbank/ppssdk/libalias/MTTPPSImageCallbackAny;", "listener", "loadProfileImage", "(Landroid/widget/ImageView;Ljava/lang/String;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/widget/TextView;Ljava/lang/String;Ljava/lang/String;LB7/RFQ3AA8;)V", "", "tranxProcessTimeInMs", "maxSeconds", "getMessagePostPaymentRocketAnimation", "(JLandroid/content/Context;I)Ljava/lang/String;", "deeplink", "isFlowWithExistingTxnId", "isValidCTA", "(Ljava/lang/String;Z)Z", "imageView", "loadImage", "(Ljava/lang/String;Landroid/widget/ImageView;)V", "errorIcon", "loadImagewithErrorIcon", "(Ljava/lang/String;Landroid/widget/ImageView;I)V", "resource", "(Ljava/lang/Integer;Landroid/widget/ImageView;)V", "Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSTimeLineNodeStatus;", "nodeStatus", "getStatusNodeStatusDrawable", "(Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSTimeLineNodeStatus;)I", "Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSTxnStatus;", "status", "getPrimaryAndSecondaryTxnStatus", "(Landroid/content/Context;Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSTxnStatus;)Lkotlin/Pair;", "priceStr", "priceToString", "", "price", "(D)Ljava/lang/String;", "priceWithDecimal", "priceWithoutDecimal", "str", "getCleanString", "prefix", "refNo", "Landroid/text/SpannableString;", "formatReferenceNumberToPartiallyBold", "(Ljava/lang/String;Ljava/lang/String;)Landroid/text/SpannableString;", "Landroid/view/View;", "v", "Landroid/graphics/Bitmap;", "getBitmapFromView", "(Landroid/view/View;)Landroid/graphics/Bitmap;", SFConstants.VIEW, "viewToBitmap", "Landroid/widget/ScrollView;", "scrollView", "scrollViewToBitmap", "(Landroid/widget/ScrollView;)Landroid/graphics/Bitmap;", "packageName", "isAppInstalled", "(Landroid/content/Context;Ljava/lang/String;)Z", "refer", "getShareMessage", "(Landroid/content/Context;Z)Ljava/lang/String;", "getPaymentStatusAndRc", "(Lcom/paytmbank/ppssdk/model/BankPPSPostTransactionUIDataModel;)Lkotlin/Pair;", "Landroid/app/Activity;", "key", "text", "copyTextToClipboard", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)V", "timestamp", "format", "getDateFromMiliSeconds", "(Ljava/lang/Long;Ljava/lang/String;)Ljava/lang/String;", "accountNo", "getFormattedMaskedAcc", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "label1", "label2", "label3", "label4", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getLabels", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/ArrayList;", "eventAction", "category", "Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSSourceVertical;", "source", "LM8/Ctz0A;", "getEventBuilder", "(Ljava/lang/String;Ljava/lang/String;Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSSourceVertical;)LM8/Ctz0A;", "sourceVertical", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LM8/Ctz0A;", "ifscCode", "screenName", "setBankIconForReceipt", "(Landroid/widget/ImageView;Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)V", "Lcom/paytmbank/networkmodule/PBCommonNetworkCall$VerticalId;", "getVerticalID", "(Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSSourceVertical;)Lcom/paytmbank/networkmodule/PBCommonNetworkCall$VerticalId;", "Lcom/paytmbank/ppssdk/model/BankPPSShareReceipt;", "bankPPSShareReceipt", "Lcom/paytmbank/ppssdk/C2;", "getShareMediaFlowModel", "(Lcom/paytmbank/ppssdk/model/BankPPSPostTransactionUIDataModel;Landroid/view/View;Lcom/paytmbank/ppssdk/model/BankPPSShareReceipt;)Lcom/paytmbank/ppssdk/C2;", "getErrorCode", "(Lcom/paytmbank/ppssdk/model/BankPPSPostTransactionUIDataModel;)Ljava/lang/String;", "getTxnType", "getPaymentCategory", "getPaymentMode", "getPaymentStatus", "Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSCTATheme;", "theme", "getEventActionForBottomSheetCTA", "(Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSCTATheme;)Ljava/lang/String;", "getEventCategory", "getLabel4AsPassed", "getLabel5AsPassed", "getLabel6AsPassed", "getPpblOrNonPpbl", "getSourcePosition", "getMetaInfoLabels", "getMetaInfoCTAs", "value", "getLastFiveDigitWithTwoX", "getLabel7AsPassed", "color", "setBottomNavigationBarColor", "(Landroid/app/Activity;I)V", "Lcom/paytmbank/ppssdk/model/ppsEnum/BanKPPSBottomLogoType;", "banKPPSBottomLogoType", "LM8/UvR31Td;", "getLogoUrlFromBottomLogoType", "(Lcom/paytmbank/ppssdk/model/ppsEnum/BanKPPSBottomLogoType;)LM8/UvR31Td;", "Landroid/text/Spanned;", "getCompatableHtmlText", "(Ljava/lang/String;)Landroid/text/Spanned;", "logo", "renderLogofromUrl", "(Landroid/content/Context;LM8/UvR31Td;Landroid/widget/ImageView;)V", "fallbackImageView", "showHeaderCardLogo", "(Landroid/content/Context;Lcom/paytmbank/ppssdk/model/BankPPSPostTransactionUIDataModel;Landroid/widget/ImageView;Landroid/graphics/drawable/Drawable;)V", "Lcom/paytmbank/ppssdk/libalias/MTPPSImageCallbackDrawable;", "callback", "showPrimaryCardLogo", "(Landroid/content/Context;Lcom/paytmbank/ppssdk/model/BankPPSPostTransactionUIDataModel;Landroid/widget/ImageView;Landroid/graphics/drawable/Drawable;LB7/RFQ3AA8;)V", "logoUrl", "renderImageViewfromUrl", "(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;Landroid/graphics/drawable/Drawable;LB7/RFQ3AA8;)V", "getInstrumentLogoModel", "(Lcom/paytmbank/ppssdk/model/BankPPSPostTransactionUIDataModel;)Lcom/paytmbank/ppssdk/T;", "Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSPaymentInstrumentType;", "type", "Lcom/paytmbank/ppssdk/g;", "model", "getInstrumentModelFromGtm", "(Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSPaymentInstrumentType;Lcom/paytmbank/ppssdk/g;)Lcom/paytmbank/ppssdk/T;", "Lcom/airbnb/lottie/LottieAnimationView;", "startWalletLoader", "(Lcom/airbnb/lottie/LottieAnimationView;)V", "stopWalletLoader", RkpDetection.RKP_TAG, "Ljava/lang/String;", "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankMTPpsUtils {
    public static final int $stable = 0;
    public static final BankMTPpsUtils INSTANCE = new BankMTPpsUtils();
    public static final String TAG = "BankMTPpsUtils";

    private BankMTPpsUtils() {
    }

    @JvmStatic
    public static final String convertToTwoPlaces(String amount) {
        Double dValueOf;
        DecimalFormat decimalFormat = new DecimalFormat("0.00", DecimalFormatSymbols.getInstance(Locale.ENGLISH));
        if (amount != null) {
            try {
                dValueOf = Double.valueOf(Double.parseDouble(amount));
            } catch (Exception unused) {
                return amount;
            }
        } else {
            dValueOf = null;
        }
        return decimalFormat.format(dValueOf);
    }

    private final String getBankIconUrl(String ifsc) {
        if (!TextUtils.isEmpty(ifsc) && ifsc.length() > 4) {
            String upiBankLogoUrl = BankPPSMtPPSGTMHelper.INSTANCE.getUpiBankLogoUrl();
            if (ifsc.length() > 3) {
                ifsc = ifsc.substring(0, 4);
                Intrinsics.checkNotNullExpressionValue(ifsc, "substring(...)");
            }
            try {
                String string = Uri.parse(upiBankLogoUrl).buildUpon().appendPath(ifsc + ".png").build().toString();
                Intrinsics.checkNotNull(string);
                return string;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    private final BankPPSMTPaymentInstrumnetItem getDefaultModel(String defaultGtmdata, BankPPSPostTransactionUIDataModel data) {
        BankMTPpsInstrumnetDataModel bankMTPpsInstrumnetDataModel = (BankMTPpsInstrumnetDataModel) new Gson().fromJson(defaultGtmdata, BankMTPpsInstrumnetDataModel.class);
        BankPPSPaymentInstrumentType ppsPaymnetInstrumentType = data != null ? data.getPpsPaymnetInstrumentType() : null;
        Intrinsics.checkNotNull(bankMTPpsInstrumnetDataModel);
        return getInstrumentModelFromGtm(ppsPaymnetInstrumentType, bankMTPpsInstrumnetDataModel);
    }

    public static /* synthetic */ String getMessagePostPaymentRocketAnimation$default(BankMTPpsUtils bankMTPpsUtils, long j10, Context context, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = 5000;
        }
        return bankMTPpsUtils.getMessagePostPaymentRocketAnimation(j10, context, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence getMetaInfoCTAs$lambda$15(BankPPPSMetaInfo it2) {
        String label;
        Intrinsics.checkNotNullParameter(it2, "it");
        BankPPSCTA bankPPSCTA = it2.getBankPPSCTA();
        return (bankPPSCTA == null || (label = bankPPSCTA.getLabel()) == null) ? "" : label;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence getMetaInfoLabels$lambda$13(BankPPPSMetaInfo it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        String label = it2.getLabel();
        return label != null ? label : "";
    }

    private final String getWordNotStartFromNumericList(String[] nameArray, String start, String end, int startPos, int endPos) {
        int length = nameArray.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (Character.isLetter(nameArray[i10].charAt(0)) && (((startPos == -1 && endPos == -1) || startPos != endPos) && endPos != i10 && start.length() == 0)) {
                start = String.valueOf(nameArray[i10].charAt(0));
                startPos = i10;
            }
            int i11 = (length - i10) - 1;
            if (Character.isLetter(nameArray[i11].charAt(0)) && (((startPos == -1 && endPos == -1) || startPos != endPos) && startPos != i11 && end.length() == 0)) {
                end = String.valueOf(nameArray[i11].charAt(0));
                endPos = i11;
            }
            if (start.length() > 0 && end.length() > 0) {
                return start + end;
            }
        }
        if (start.length() > 0) {
            return start;
        }
        return end.length() > 0 ? end : "";
    }

    public static /* synthetic */ RFQ3AA8 loadBottomSheetFragment$default(BankMTPpsUtils bankMTPpsUtils, BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel, String str, String str2, FragmentManager fragmentManager, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        return bankMTPpsUtils.loadBottomSheetFragment(bankPPSPostTransactionUIDataModel, str, str2, fragmentManager, z10);
    }

    public final void checkMandatoryValuesAvailable(BankPPSPostTransactionUIDataModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public final void copyTextToClipboard(Activity activity, String key, String text) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        Object systemService = activity.getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        try {
            ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText(key, text));
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public final void formatAmount(String amount, Context context, String foreignCurrency, TextView textView) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(context, "context");
        if (textView != null) {
            textView.setTypeface(null, 0);
        }
        if (foreignCurrency != null && foreignCurrency.length() != 0) {
            String string = context.getResources().getString(DfHk7.bank_pps_rupees_with_amount);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String strReplace$default = StringsKt.replace$default(amount, string, "", false, 4, (Object) null);
            SpannableString spannableString = new SpannableString(strReplace$default);
            spannableString.setSpan(new SuperscriptSpan(), 0, foreignCurrency.length(), 33);
            spannableString.setSpan(new AbsoluteSizeSpan(context.getResources().getDimensionPixelSize(KPH7ZX6.dimen_14sp)), 0, foreignCurrency.length(), 33);
            Pair<Integer, Integer> indices = getIndices(strReplace$default);
            int iIntValue = indices.getSecond().intValue();
            int iIntValue2 = indices.getFirst().intValue();
            if (1 <= iIntValue2 && iIntValue2 < iIntValue) {
                spannableString.setSpan(new StyleSpan(1), foreignCurrency.length(), indices.getFirst().intValue(), 33);
                spannableString.setSpan(new StyleSpan(0), indices.getFirst().intValue(), indices.getSecond().intValue(), 33);
            }
            if (textView != null) {
                textView.setText(spannableString, TextView.BufferType.SPANNABLE);
                return;
            }
            return;
        }
        Pair<Integer, Integer> indices2 = getIndices(amount);
        int iIntValue3 = indices2.getSecond().intValue();
        int iIntValue4 = indices2.getFirst().intValue();
        if (1 <= iIntValue4 && iIntValue4 < iIntValue3) {
            SpannableString spannableString2 = new SpannableString(amount);
            spannableString2.setSpan(new StyleSpan(1), 0, indices2.getFirst().intValue(), 33);
            spannableString2.setSpan(new StyleSpan(0), indices2.getFirst().intValue(), indices2.getSecond().intValue(), 33);
            if (textView != null) {
                textView.setText(spannableString2, TextView.BufferType.SPANNABLE);
                return;
            }
            return;
        }
        if (indices2.getFirst().intValue() < 0) {
            SpannableString spannableString3 = new SpannableString(amount);
            spannableString3.setSpan(new StyleSpan(1), 0, indices2.getSecond().intValue(), 33);
            if (textView != null) {
                textView.setText(spannableString3, TextView.BufferType.SPANNABLE);
            }
        }
    }

    public final SpannableString formatReferenceNumberToPartiallyBold(String prefix, String refNo) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        if (refNo == null) {
            return null;
        }
        if (refNo.length() < 5) {
            return new SpannableString(prefix + " " + refNo);
        }
        String strSubstring = refNo.substring(0, refNo.length() - 5);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = refNo.substring(refNo.length() - 5);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        String str = prefix + " " + strSubstring + " " + strSubstring2;
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new StyleSpan(1), str.length() - 5, str.length(), 18);
        return spannableString;
    }

    public final Bitmap getBitmapFromView(View v10) {
        Intrinsics.checkNotNullParameter(v10, "v");
        if (v10.getMeasuredHeight() > 0) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(v10.getMeasuredWidth(), v10.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            v10.layout(0, 0, v10.getMeasuredWidth(), v10.getMeasuredHeight());
            canvas.drawColor(-1);
            v10.draw(canvas);
            return bitmapCreateBitmap;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        v10.measure(iMakeMeasureSpec, iMakeMeasureSpec);
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(v10.getMeasuredWidth(), v10.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap2, "createBitmap(...)");
        Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
        v10.layout(0, 0, v10.getMeasuredWidth(), v10.getMeasuredHeight());
        canvas2.drawColor(-1);
        v10.draw(canvas2);
        return bitmapCreateBitmap2;
    }

    public final String getCleanString(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        String strReplace = new Regex("[₹, ]").replace(str, "");
        int length = strReplace.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean z11 = Intrinsics.compare((int) strReplace.charAt(!z10 ? i10 : length), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                }
                length--;
            } else if (z11) {
                i10++;
            } else {
                z10 = true;
            }
        }
        return new Regex("\\s+").replace(strReplace.subSequence(i10, length + 1).toString(), "");
    }

    public final String[] getColorArray() {
        return new String[]{"#62ccb3", "#6c7cff", "#ffa400", "#b069ec", "#40cdd8", "#c46277", "#f2c110", "#f36bb4", "#3ab6f4", "#a6b7be"};
    }

    public final Spanned getCompatableHtmlText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        Spanned spannedFromHtml = Html.fromHtml(text, 63);
        Intrinsics.checkNotNull(spannedFromHtml);
        return spannedFromHtml;
    }

    public final String getDateFromMiliSeconds(Long timestamp, String format) {
        if (format != null && !StringsKt.isBlank(format)) {
            try {
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(timestamp != null ? timestamp.longValue() : 0L);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(format);
                DateFormatSymbols dateFormatSymbols = new DateFormatSymbols();
                dateFormatSymbols.setAmPmStrings(new String[]{"AM", "PM"});
                simpleDateFormat.setDateFormatSymbols(dateFormatSymbols);
                return simpleDateFormat.format(calendar.getTime());
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
        return "";
    }

    public final String getErrorCode(BankPPSPostTransactionUIDataModel data) {
        BankMTPPSMandateInfoDataModel mandateInfo;
        BankMTPPSMandateInfoDataModel mandateInfo2;
        BankPPSPostTxnAnalyticsDataModel analyticsDataModel;
        if ((data != null ? data.getBankPPSTxnStatus() : null) == BankPPSTxnStatus.FAILURE) {
            if (data == null || (analyticsDataModel = data.getAnalyticsDataModel()) == null) {
                return null;
            }
            return analyticsDataModel.getLabelErrorCode();
        }
        String mandateSubType = (data == null || (mandateInfo2 = data.getMandateInfo()) == null) ? null : mandateInfo2.getMandateSubType();
        if (mandateSubType == null || StringsKt.isBlank(mandateSubType) || data == null || (mandateInfo = data.getMandateInfo()) == null) {
            return null;
        }
        return mandateInfo.getMandateSubType();
    }

    public final String getEventActionForBottomSheetCTA(BankPPSCTATheme theme) {
        Intrinsics.checkNotNullParameter(theme, "theme");
        int i10 = IxACKa.zDWsfFRp[theme.ordinal()];
        if (i10 != 1) {
            return i10 != 2 ? "secondary_cta_clicked" : "tertiary_cta_clicked";
        }
        return "primary_cta_clicked";
    }

    public final Ctz0A getEventBuilder(String eventAction, String category, BankPPSSourceVertical source) {
        Intrinsics.checkNotNullParameter(eventAction, "eventAction");
        Intrinsics.checkNotNullParameter(category, RMYshdd.wLzUMopjfjyIXX);
        return new Ctz0A(eventAction).eLbhX59K("event_category", category).eLbhX59K("screenName", BankMTPpsConstants.BANK_PPS_SCREEN_NAME).eszJ2B0a(BankMTPpsConstants.INSTANCE.getVerticalName(source));
    }

    public final String getEventCategory(BankPPSPostTransactionUIDataModel data) {
        BankPPSPostTxnAnalyticsDataModel analyticsDataModel;
        String eventCategory;
        return (data == null || (analyticsDataModel = data.getAnalyticsDataModel()) == null || (eventCategory = analyticsDataModel.getEventCategory()) == null) ? (String) NZ3tK.dUI84.getValue() : eventCategory;
    }

    public final String getFormattedMaskedAcc(Context context, String accountNo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(accountNo, "accountNo");
        if (TextUtils.isEmpty(accountNo)) {
            return "";
        }
        int i10 = DfHk7.bank_pps_upi_ac_no_format;
        String strSubstring = accountNo.substring(accountNo.length() - 4);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return context.getString(i10, strSubstring);
    }

    public final Pair<Integer, Integer> getIndices(String amount) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        return new Pair<>(Integer.valueOf(StringsKt.indexOf$default((CharSequence) amount, ".", 0, false, 6, (Object) null)), Integer.valueOf(amount.length()));
    }

    public final BankPPSMTPaymentInstrumnetItem getInstrumentLogoModel(BankPPSPostTransactionUIDataModel data) {
        String str;
        BankPPSSourceVertical source = data != null ? data.getSource() : null;
        int i10 = source == null ? -1 : IxACKa.eLbhX59K[source.ordinal()];
        String instrumentationLogosVisiblityForP2P = BankPPSMtPPSGTMHelper.GTM_LOGOS_DEFAULT_DATA_P2P;
        if (i10 == 1) {
            instrumentationLogosVisiblityForP2P = BankPPSMtPPSGTMHelper.INSTANCE.getInstrumentationLogosVisiblityForP2P();
            str = BankPPSMtPPSGTMHelper.GTM_LOGOS_DEFAULT_DATA_P2P;
        } else if (i10 == 2) {
            instrumentationLogosVisiblityForP2P = BankPPSMtPPSGTMHelper.INSTANCE.getInstrumentationLogosVisiblityForP2M();
            str = BankPPSMtPPSGTMHelper.GTM_LOGOS_DEFAULT_DATA_P2M;
        } else if (i10 != 3) {
            str = null;
        } else {
            instrumentationLogosVisiblityForP2P = BankPPSMtPPSGTMHelper.INSTANCE.getInstrumentationLogosVisiblityForWallet();
            str = BankPPSMtPPSGTMHelper.GTM_LOGOS_DEFAULT_DATA_WALLET;
        }
        Objects.toString(data != null ? data.getSource() : null);
        if (instrumentationLogosVisiblityForP2P == null || StringsKt.isBlank(instrumentationLogosVisiblityForP2P)) {
            return getDefaultModel(str, data);
        }
        try {
            BankMTPpsInstrumnetDataModel bankMTPpsInstrumnetDataModel = (BankMTPpsInstrumnetDataModel) new Gson().fromJson(instrumentationLogosVisiblityForP2P, BankMTPpsInstrumnetDataModel.class);
            BankPPSPaymentInstrumentType ppsPaymnetInstrumentType = data != null ? data.getPpsPaymnetInstrumentType() : null;
            Intrinsics.checkNotNull(bankMTPpsInstrumnetDataModel);
            BankPPSMTPaymentInstrumnetItem instrumentModelFromGtm = getInstrumentModelFromGtm(ppsPaymnetInstrumentType, bankMTPpsInstrumnetDataModel);
            if (instrumentModelFromGtm != null && instrumentModelFromGtm.getHeaderVisibility() != null && instrumentModelFromGtm.getCardVisibility() != null) {
                return instrumentModelFromGtm;
            }
            return getDefaultModel(str, data);
        } catch (Exception unused) {
            return getDefaultModel(str, data);
        }
    }

    public final BankPPSMTPaymentInstrumnetItem getInstrumentModelFromGtm(BankPPSPaymentInstrumentType type, BankMTPpsInstrumnetDataModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        switch (type == null ? -1 : IxACKa.osx7Pl0E[type.ordinal()]) {
            case 1:
                return model.getUpi();
            case 2:
                return model.getUpiCC();
            case 3:
                return model.getUpiLite();
            case 4:
                return model.getWallet();
            case 5:
                return model.getImpsNeftXfer();
            case 6:
                return model.getCardPostpayEmiNB();
            case 7:
                return model.getPpblNetbanking();
            default:
                Objects.toString(type);
                return model.getUpi();
        }
    }

    public final String getLabel4AsPassed(BankPPSPostTransactionUIDataModel data) {
        BankPPSPostTxnAnalyticsDataModel analyticsDataModel;
        if (data == null || (analyticsDataModel = data.getAnalyticsDataModel()) == null) {
            return null;
        }
        return analyticsDataModel.getLabel4AsPassed();
    }

    public final String getLabel5AsPassed(BankPPSPostTransactionUIDataModel data) {
        BankPPSPostTxnAnalyticsDataModel analyticsDataModel;
        if (data == null || (analyticsDataModel = data.getAnalyticsDataModel()) == null) {
            return null;
        }
        return analyticsDataModel.getLabel5AsPassed();
    }

    public final String getLabel6AsPassed(BankPPSPostTransactionUIDataModel data) {
        BankPPSPostTxnAnalyticsDataModel analyticsDataModel;
        if (data == null || (analyticsDataModel = data.getAnalyticsDataModel()) == null) {
            return null;
        }
        return analyticsDataModel.getLabel6AsPassed();
    }

    public final String getLabel7AsPassed(BankPPSPostTransactionUIDataModel data) {
        if ((data != null ? data.getSource() : null) == BankPPSSourceVertical.P2M) {
            BankPPSPostTxnAnalyticsDataModel analyticsDataModel = data.getAnalyticsDataModel();
            if (analyticsDataModel != null) {
                return analyticsDataModel.getLabel7AsPassed();
            }
            return null;
        }
        BankPPSTxnStatus bankPPSTxnStatus = data != null ? data.getBankPPSTxnStatus() : null;
        int i10 = bankPPSTxnStatus == null ? -1 : IxACKa.aXYSYCVY[bankPPSTxnStatus.ordinal()];
        if (i10 == 1) {
            return (String) NZ3tK.eszJ2B0a.getValue();
        }
        if (i10 == 2) {
            BankPPSTxnMeta bankPPSTxnMeta = data.getBankPPSTxnMeta();
            return (bankPPSTxnMeta != null ? bankPPSTxnMeta.getBankPPSUITheme() : null) == BankPPSUITheme.MINIMILISTIC ? (String) NZ3tK.eLbhX59K.getValue() : (String) NZ3tK.aXYSYCVY.getValue();
        }
        if (i10 == 3) {
            return (String) NZ3tK.zDWsfFRp.getValue();
        }
        if (i10 != 4) {
            return i10 != 5 ? (String) NZ3tK.dUI84.getValue() : (String) NZ3tK.ivfTYNl.getValue();
        }
        return (String) NZ3tK.osx7Pl0E.getValue();
    }

    public final ArrayList<String> getLabels(String label1, String label2, String label3, String label4) {
        ArrayList<String> arrayList = new ArrayList<>();
        if (label1 != null) {
            arrayList.add(label1);
        }
        if (label2 != null) {
            arrayList.add(label2);
        }
        if (label3 != null) {
            arrayList.add(label3);
        }
        if (label4 != null) {
            arrayList.add(label4);
        }
        return arrayList;
    }

    public final String getLastFiveDigitWithTwoX(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        int length = value.length();
        if (length <= 4) {
            return value;
        }
        String strSubstring = value.substring(length - 4, length);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return "XX " + strSubstring;
    }

    public final UvR31Td getLogoUrlFromBottomLogoType(BanKPPSBottomLogoType banKPPSBottomLogoType) {
        Intrinsics.checkNotNullParameter(banKPPSBottomLogoType, "banKPPSBottomLogoType");
        int i10 = IxACKa.ivfTYNl[banKPPSBottomLogoType.ordinal()];
        if (i10 == 1) {
            return UvR31Td.PPBL;
        }
        if (i10 != 2) {
            return i10 != 3 ? UvR31Td.PPBL : UvR31Td.PPBL_UPI_RUPAY;
        }
        return UvR31Td.PPBL_UPI;
    }

    public final String getMessagePostPaymentRocketAnimation(long tranxProcessTimeInMs, Context context, int maxSeconds) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (0 <= tranxProcessTimeInMs && tranxProcessTimeInMs <= maxSeconds) {
            double d10 = tranxProcessTimeInMs;
            String str = new DecimalFormat("0.##", new DecimalFormatSymbols(Locale.ENGLISH)).format(d10 / 1000.0d);
            int i10 = (int) (d10 / ((double) 1000));
            double d11 = i10;
            if (d11 < 1.0d) {
                String string = context.getResources().getString(DfHk7.bank_pps_success_rocket_text_one_sec, "2");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }
            Intrinsics.checkNotNull(str);
            if (Double.parseDouble(str) == d11 && Double.parseDouble(str) == 1.0d) {
                String string2 = context.getResources().getString(DfHk7.bank_pps_success_rocket_text_one_sec, String.valueOf(i10));
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                return string2;
            }
            if (Double.parseDouble(str) == d11) {
                String string3 = context.getString(DfHk7.bank_pps_success_rocket_text, String.valueOf(i10));
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                return string3;
            }
            if (Double.parseDouble(str) <= d11 + 1.0d) {
                String string4 = context.getResources().getString(DfHk7.bank_pps_success_rocket_text, String.valueOf(i10 + 1));
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                return string4;
            }
        }
        return "";
    }

    public final String getMetaInfoCTAs(BankPPSPostTransactionUIDataModel data) {
        BankPPSTxnMeta bankPPSTxnMeta;
        ArrayList<BankPPPSMetaInfo> bankPPPSMetaInfo;
        if (data == null || (bankPPSTxnMeta = data.getBankPPSTxnMeta()) == null || (bankPPPSMetaInfo = bankPPSTxnMeta.getBankPPPSMetaInfo()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int size = bankPPPSMetaInfo.size();
        int i10 = 0;
        while (i10 < size) {
            BankPPPSMetaInfo bankPPPSMetaInfo2 = bankPPPSMetaInfo.get(i10);
            i10++;
            if (bankPPPSMetaInfo2.getBankPPSCTA() != null) {
                arrayList.add(bankPPPSMetaInfo2);
            }
        }
        return CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, new Function1() { // from class: O8.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BankMTPpsUtils.getMetaInfoCTAs$lambda$15((BankPPPSMetaInfo) obj);
            }
        }, 31, null);
    }

    public final String getMetaInfoLabels(BankPPSPostTransactionUIDataModel data) {
        BankPPSTxnMeta bankPPSTxnMeta;
        ArrayList<BankPPPSMetaInfo> bankPPPSMetaInfo;
        if (data == null || (bankPPSTxnMeta = data.getBankPPSTxnMeta()) == null || (bankPPPSMetaInfo = bankPPSTxnMeta.getBankPPPSMetaInfo()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int size = bankPPPSMetaInfo.size();
        int i10 = 0;
        while (i10 < size) {
            BankPPPSMetaInfo bankPPPSMetaInfo2 = bankPPPSMetaInfo.get(i10);
            i10++;
            String label = bankPPPSMetaInfo2.getLabel();
            if (label != null && label.length() != 0) {
                arrayList.add(bankPPPSMetaInfo2);
            }
        }
        return CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, new Function1() { // from class: O8.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BankMTPpsUtils.getMetaInfoLabels$lambda$13((BankPPPSMetaInfo) obj);
            }
        }, 31, null);
    }

    /* JADX WARN: Code duplicated, block: B:126:0x0149 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:0x0146 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x0144 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x0142 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x014b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x0072  */
    /* JADX WARN: Code duplicated, block: B:30:0x0075 A[Catch: Exception -> 0x01a9, TryCatch #0 {Exception -> 0x01a9, blocks: (B:25:0x005e, B:27:0x0066, B:78:0x0167, B:83:0x0175, B:90:0x0188, B:93:0x018e, B:94:0x0191, B:30:0x0075, B:32:0x0080, B:34:0x0086, B:36:0x0091, B:39:0x00ac, B:41:0x00b6, B:43:0x00cf, B:49:0x00df, B:51:0x00e9, B:53:0x00f3, B:55:0x00fd, B:60:0x0125, B:65:0x0133, B:72:0x0146, B:75:0x014c, B:76:0x014f, B:56:0x0115, B:58:0x011b, B:46:0x00d8), top: B:115:0x005e }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0091 A[Catch: Exception -> 0x01a9, TryCatch #0 {Exception -> 0x01a9, blocks: (B:25:0x005e, B:27:0x0066, B:78:0x0167, B:83:0x0175, B:90:0x0188, B:93:0x018e, B:94:0x0191, B:30:0x0075, B:32:0x0080, B:34:0x0086, B:36:0x0091, B:39:0x00ac, B:41:0x00b6, B:43:0x00cf, B:49:0x00df, B:51:0x00e9, B:53:0x00f3, B:55:0x00fd, B:60:0x0125, B:65:0x0133, B:72:0x0146, B:75:0x014c, B:76:0x014f, B:56:0x0115, B:58:0x011b, B:46:0x00d8), top: B:115:0x005e }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b6 A[Catch: Exception -> 0x01a9, TryCatch #0 {Exception -> 0x01a9, blocks: (B:25:0x005e, B:27:0x0066, B:78:0x0167, B:83:0x0175, B:90:0x0188, B:93:0x018e, B:94:0x0191, B:30:0x0075, B:32:0x0080, B:34:0x0086, B:36:0x0091, B:39:0x00ac, B:41:0x00b6, B:43:0x00cf, B:49:0x00df, B:51:0x00e9, B:53:0x00f3, B:55:0x00fd, B:60:0x0125, B:65:0x0133, B:72:0x0146, B:75:0x014c, B:76:0x014f, B:56:0x0115, B:58:0x011b, B:46:0x00d8), top: B:115:0x005e }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d8 A[Catch: Exception -> 0x01a9, TryCatch #0 {Exception -> 0x01a9, blocks: (B:25:0x005e, B:27:0x0066, B:78:0x0167, B:83:0x0175, B:90:0x0188, B:93:0x018e, B:94:0x0191, B:30:0x0075, B:32:0x0080, B:34:0x0086, B:36:0x0091, B:39:0x00ac, B:41:0x00b6, B:43:0x00cf, B:49:0x00df, B:51:0x00e9, B:53:0x00f3, B:55:0x00fd, B:60:0x0125, B:65:0x0133, B:72:0x0146, B:75:0x014c, B:76:0x014f, B:56:0x0115, B:58:0x011b, B:46:0x00d8), top: B:115:0x005e }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00de  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e9 A[Catch: Exception -> 0x01a9, TryCatch #0 {Exception -> 0x01a9, blocks: (B:25:0x005e, B:27:0x0066, B:78:0x0167, B:83:0x0175, B:90:0x0188, B:93:0x018e, B:94:0x0191, B:30:0x0075, B:32:0x0080, B:34:0x0086, B:36:0x0091, B:39:0x00ac, B:41:0x00b6, B:43:0x00cf, B:49:0x00df, B:51:0x00e9, B:53:0x00f3, B:55:0x00fd, B:60:0x0125, B:65:0x0133, B:72:0x0146, B:75:0x014c, B:76:0x014f, B:56:0x0115, B:58:0x011b, B:46:0x00d8), top: B:115:0x005e }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0115 A[Catch: Exception -> 0x01a9, TryCatch #0 {Exception -> 0x01a9, blocks: (B:25:0x005e, B:27:0x0066, B:78:0x0167, B:83:0x0175, B:90:0x0188, B:93:0x018e, B:94:0x0191, B:30:0x0075, B:32:0x0080, B:34:0x0086, B:36:0x0091, B:39:0x00ac, B:41:0x00b6, B:43:0x00cf, B:49:0x00df, B:51:0x00e9, B:53:0x00f3, B:55:0x00fd, B:60:0x0125, B:65:0x0133, B:72:0x0146, B:75:0x014c, B:76:0x014f, B:56:0x0115, B:58:0x011b, B:46:0x00d8), top: B:115:0x005e }] */
    /* JADX WARN: Code duplicated, block: B:58:0x011b A[Catch: Exception -> 0x01a9, TryCatch #0 {Exception -> 0x01a9, blocks: (B:25:0x005e, B:27:0x0066, B:78:0x0167, B:83:0x0175, B:90:0x0188, B:93:0x018e, B:94:0x0191, B:30:0x0075, B:32:0x0080, B:34:0x0086, B:36:0x0091, B:39:0x00ac, B:41:0x00b6, B:43:0x00cf, B:49:0x00df, B:51:0x00e9, B:53:0x00f3, B:55:0x00fd, B:60:0x0125, B:65:0x0133, B:72:0x0146, B:75:0x014c, B:76:0x014f, B:56:0x0115, B:58:0x011b, B:46:0x00d8), top: B:115:0x005e }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0124  */
    /* JADX WARN: Code duplicated, block: B:62:0x012e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x0130  */
    /* JADX WARN: Code duplicated, block: B:64:0x0132  */
    /* JADX WARN: Code duplicated, block: B:67:0x013d  */
    /* JADX WARN: Code duplicated, block: B:68:0x013f  */
    /* JADX WARN: Code duplicated, block: B:75:0x014c A[Catch: Exception -> 0x01a9, TryCatch #0 {Exception -> 0x01a9, blocks: (B:25:0x005e, B:27:0x0066, B:78:0x0167, B:83:0x0175, B:90:0x0188, B:93:0x018e, B:94:0x0191, B:30:0x0075, B:32:0x0080, B:34:0x0086, B:36:0x0091, B:39:0x00ac, B:41:0x00b6, B:43:0x00cf, B:49:0x00df, B:51:0x00e9, B:53:0x00f3, B:55:0x00fd, B:60:0x0125, B:65:0x0133, B:72:0x0146, B:75:0x014c, B:76:0x014f, B:56:0x0115, B:58:0x011b, B:46:0x00d8), top: B:115:0x005e }] */
    /* JADX WARN: Instruction removed from duplicated block: B:36:0x0091, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:41:0x00b6, please report this as an issue */
    public final String getNameInitials(String rawName) {
        String str;
        int i10;
        String str2;
        String str3;
        int i11;
        int i12;
        String str4;
        int i13;
        String str5;
        String wordNotStartFromNumericList;
        int length;
        int i14;
        boolean z10;
        int i15;
        boolean z11;
        String strValueOf = "";
        if (rawName == null || rawName.length() <= 0) {
            return "";
        }
        int length2 = rawName.length() - 1;
        int i16 = 0;
        boolean z12 = false;
        while (i16 <= length2) {
            boolean z13 = Intrinsics.compare((int) rawName.charAt(!z12 ? i16 : length2), 32) <= 0;
            if (z12) {
                if (!z13) {
                    break;
                }
                length2--;
            } else if (z13) {
                i16++;
            } else {
                z12 = true;
            }
        }
        String string = rawName.subSequence(i16, length2 + 1).toString();
        String[] strArr = (String[]) new Regex("\\s+").split(string, 0).toArray(new String[0]);
        int length3 = strArr.length;
        if (length3 == 1) {
            try {
                if (strArr[0].length() > 0) {
                    strValueOf = String.valueOf(strArr[0].charAt(0));
                } else if (length3 >= 2) {
                    str = strArr[0];
                    i10 = length3 - 1;
                    str2 = strArr[i10];
                    if (str.length() > 0 && str2.length() > 0) {
                        if (Character.isLetter(str.charAt(0))) {
                            str3 = "" + str.charAt(0);
                            i12 = 0;
                            i11 = -1;
                        } else {
                            str3 = "";
                            i11 = -1;
                            i12 = -1;
                        }
                        str4 = str3;
                        if (Character.isLetter(str2.charAt(0))) {
                            strValueOf = str3 + str2.charAt(0);
                            str5 = strValueOf;
                            i13 = i10;
                        } else {
                            i13 = i11;
                            str5 = "";
                            strValueOf = str3;
                        }
                        if (str4.length() != 0) {
                            if (str5.length() == 0) {
                            }
                        }
                        wordNotStartFromNumericList = getWordNotStartFromNumericList(strArr, str4, str5, i12, i13);
                        if (wordNotStartFromNumericList.length() == 0) {
                            strValueOf = wordNotStartFromNumericList;
                        } else if (!Character.isDigit(str.charAt(0)) && Character.isDigit(str2.charAt(0))) {
                            char cCharAt = str.charAt(0);
                            char cCharAt2 = str2.charAt(0);
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(cCharAt);
                            sb2.append(cCharAt2);
                            strValueOf = sb2.toString();
                        } else if (strValueOf.length() == 0) {
                            strValueOf = String.valueOf(str.charAt(0));
                        }
                        length = strValueOf.length() - 1;
                        i14 = 0;
                        z10 = false;
                        while (i14 <= length) {
                            if (z10) {
                                i15 = length;
                            } else {
                                i15 = i14;
                            }
                            if (Intrinsics.compare((int) strValueOf.charAt(i15), 32) <= 0) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (z10) {
                                if (!z11) {
                                    break;
                                }
                                length--;
                            } else if (z11) {
                                i14++;
                            } else {
                                z10 = true;
                            }
                        }
                        String string2 = strValueOf.subSequence(i14, length + 1).toString();
                        Locale locale = Locale.getDefault();
                        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                        String upperCase = string2.toUpperCase(locale);
                        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                        return upperCase;
                    }
                }
            } catch (Exception unused) {
                String strValueOf2 = String.valueOf(string.charAt(0));
                int length4 = strValueOf2.length() - 1;
                int i17 = 0;
                boolean z14 = false;
                while (i17 <= length4) {
                    boolean z15 = Intrinsics.compare((int) strValueOf2.charAt(!z14 ? i17 : length4), 32) <= 0;
                    if (z14) {
                        if (!z15) {
                            break;
                        }
                        length4--;
                    } else if (z15) {
                        i17++;
                    } else {
                        z14 = true;
                    }
                }
                String string3 = strValueOf2.subSequence(i17, length4 + 1).toString();
                Locale locale2 = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
                String upperCase2 = string3.toUpperCase(locale2);
                Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                return upperCase2;
            }
        } else if (length3 >= 2) {
            str = strArr[0];
            i10 = length3 - 1;
            str2 = strArr[i10];
            if (str.length() > 0) {
                if (Character.isLetter(str.charAt(0))) {
                    str3 = "" + str.charAt(0);
                    i12 = 0;
                    i11 = -1;
                } else {
                    str3 = "";
                    i11 = -1;
                    i12 = -1;
                }
                str4 = str3;
                if (Character.isLetter(str2.charAt(0))) {
                    strValueOf = str3 + str2.charAt(0);
                    str5 = strValueOf;
                    i13 = i10;
                } else {
                    i13 = i11;
                    str5 = "";
                    strValueOf = str3;
                }
                if (str4.length() != 0) {
                    if (str5.length() == 0) {
                    }
                }
                wordNotStartFromNumericList = getWordNotStartFromNumericList(strArr, str4, str5, i12, i13);
                if (wordNotStartFromNumericList.length() == 0) {
                    strValueOf = wordNotStartFromNumericList;
                } else if (!Character.isDigit(str.charAt(0))) {
                    if (strValueOf.length() == 0) {
                        strValueOf = String.valueOf(str.charAt(0));
                    }
                } else if (strValueOf.length() == 0) {
                    strValueOf = String.valueOf(str.charAt(0));
                }
                length = strValueOf.length() - 1;
                i14 = 0;
                z10 = false;
                while (i14 <= length) {
                    if (z10) {
                        i15 = i14;
                    } else {
                        i15 = length;
                    }
                    if (Intrinsics.compare((int) strValueOf.charAt(i15), 32) <= 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z10) {
                        if (z11) {
                            z10 = true;
                        } else {
                            i14++;
                        }
                    } else {
                        if (!z11) {
                            break;
                            break;
                        }
                        length--;
                    }
                }
                String string4 = strValueOf.subSequence(i14, length + 1).toString();
                Locale locale3 = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale3, "getDefault(...)");
                String upperCase3 = string4.toUpperCase(locale3);
                Intrinsics.checkNotNullExpressionValue(upperCase3, "toUpperCase(...)");
                return upperCase3;
            }
        }
        int length5 = strValueOf.length() - 1;
        int i18 = 0;
        boolean z16 = false;
        while (i18 <= length5) {
            boolean z17 = Intrinsics.compare((int) strValueOf.charAt(!z16 ? i18 : length5), 32) <= 0;
            if (z16) {
                if (!z17) {
                    break;
                }
                length5--;
            } else if (z17) {
                i18++;
            } else {
                z16 = true;
            }
        }
        String string5 = strValueOf.subSequence(i18, length5 + 1).toString();
        Locale locale4 = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale4, "getDefault(...)");
        String upperCase4 = string5.toUpperCase(locale4);
        Intrinsics.checkNotNullExpressionValue(upperCase4, "toUpperCase(...)");
        return upperCase4;
    }

    public final String getPaymentCategory(BankPPSPostTransactionUIDataModel data) {
        BankPPSPostTxnAnalyticsDataModel analyticsDataModel;
        String labelTxnCategory;
        if (data == null || (analyticsDataModel = data.getAnalyticsDataModel()) == null || (labelTxnCategory = analyticsDataModel.getLabelTxnCategory()) == null) {
            return String.valueOf(data != null ? data.getSource() : null);
        }
        return labelTxnCategory;
    }

    public final String getPaymentMode(BankPPSPostTransactionUIDataModel data) {
        BankPPSPostTxnAnalyticsDataModel analyticsDataModel;
        String labelPaymentMode;
        if (data == null || (analyticsDataModel = data.getAnalyticsDataModel()) == null || (labelPaymentMode = analyticsDataModel.getLabelPaymentMode()) == null) {
            return null;
        }
        String upperCase = labelPaymentMode.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    public final String getPaymentStatus(BankPPSPostTransactionUIDataModel data) {
        BankPPSTxnStatus bankPPSTxnStatus = data != null ? data.getBankPPSTxnStatus() : null;
        int i10 = bankPPSTxnStatus == null ? -1 : IxACKa.aXYSYCVY[bankPPSTxnStatus.ordinal()];
        if (i10 == 1) {
            String upperCase = ((String) U080F.eszJ2B0a.getValue()).toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            return upperCase;
        }
        if (i10 == 2) {
            String upperCase2 = ((String) U080F.aXYSYCVY.getValue()).toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
            return upperCase2;
        }
        if (i10 == 3) {
            String upperCase3 = ((String) U080F.zDWsfFRp.getValue()).toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase3, "toUpperCase(...)");
            return upperCase3;
        }
        if (i10 == 4) {
            String upperCase4 = ((String) U080F.eLbhX59K.getValue()).toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase4, "toUpperCase(...)");
            return upperCase4;
        }
        if (i10 != 5) {
            return "";
        }
        String upperCase5 = ((String) U080F.ivfTYNl.getValue()).toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase5, "toUpperCase(...)");
        return upperCase5;
    }

    public final Pair<String, String> getPaymentStatusAndRc(BankPPSPostTransactionUIDataModel data) {
        return data == null ? new Pair<>("", "") : new Pair<>(data.getBankPPSTxnStatus().name(), data.getBankPPSTxnStatus().name());
    }

    public final String getPpblOrNonPpbl(BankPPSPostTransactionUIDataModel data) {
        BankPPSPostTxnAnalyticsDataModel analyticsDataModel;
        String ppblOrNonPpbl;
        if (data == null || (analyticsDataModel = data.getAnalyticsDataModel()) == null || (ppblOrNonPpbl = analyticsDataModel.getPpblOrNonPpbl()) == null) {
            return null;
        }
        String upperCase = ppblOrNonPpbl.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    public final Pair<String, String> getPrimaryAndSecondaryTxnStatus(Context context, BankPPSTxnStatus status) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(status, "status");
        int i10 = IxACKa.aXYSYCVY[status.ordinal()];
        if (i10 == 1) {
            return new Pair<>(context.getString(DfHk7.bank_mt_pps_payment_status_success), context.getString(DfHk7.bank_pps_payment_details_txt));
        }
        if (i10 == 2) {
            return new Pair<>(context.getString(DfHk7.bank_pps_payment_status_failed), context.getString(DfHk7.bank_pps_txn_status_failed));
        }
        if (i10 == 3 || i10 == 4) {
            return new Pair<>(context.getString(DfHk7.bank_pps_payment_status_pending), context.getString(DfHk7.bank_pps_txn_status_pending));
        }
        if (i10 != 5) {
            throw new NoWhenBranchMatchedException();
        }
        int i11 = DfHk7.bank_pps_payment_status_processing;
        return new Pair<>(context.getString(i11), context.getString(i11));
    }

    public final C2 getShareMediaFlowModel(BankPPSPostTransactionUIDataModel data, View view, BankPPSShareReceipt bankPPSShareReceipt) {
        String receiverMobile;
        String receiversName;
        Intrinsics.checkNotNullParameter(view, "view");
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
        Pair pairEszJ2B0a = OTtpwH.eszJ2B0a(view);
        String camelCase = (data == null || (receiversName = data.getReceiversName()) == null) ? null : BankPpsExtensions.INSTANCE.toCamelCase(receiversName);
        if (bankPPSShareReceipt == null || (receiverMobile = bankPPSShareReceipt.getReceiverMobile()) == null) {
            receiverMobile = "";
        }
        String str = receiverMobile;
        String receiversImage = data != null ? data.getReceiversImage() : null;
        Uri uri = pairEszJ2B0a != null ? (Uri) pairEszJ2B0a.getFirst() : null;
        Uri uri2 = pairEszJ2B0a != null ? (Uri) pairEszJ2B0a.getSecond() : null;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C2(camelCase, str, uri, uri2, receiversImage, null, getShareMessage(context, data != null ? data.getReferOnPaytm() : false), "Share Transaction", "", bankPPSShareReceipt != null ? bankPPSShareReceipt.isSelfTransfer() : false, false, null, data != null ? data.getSource() : null);
    }

    public final String getShareMessage(Context context, boolean refer) {
        Intrinsics.checkNotNullParameter(context, "context");
        BankPPSMtPPSGTMHelper.INSTANCE.getShareTextAmount();
        return "";
    }

    public final String getSourcePosition(BankPPSPostTransactionUIDataModel data) {
        BankPPSPostTxnAnalyticsDataModel analyticsDataModel;
        String labelSourcePosition;
        if (data == null || (analyticsDataModel = data.getAnalyticsDataModel()) == null || (labelSourcePosition = analyticsDataModel.getLabelSourcePosition()) == null) {
            return BankMTPpsConstants.BANK_PPS_SOURCE_POSITION;
        }
        String upperCase = labelSourcePosition.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase == null ? BankMTPpsConstants.BANK_PPS_SOURCE_POSITION : upperCase;
    }

    public final int getStatusNodeStatusDrawable(BankPPSTimeLineNodeStatus nodeStatus) {
        int i10 = nodeStatus == null ? -1 : IxACKa.eszJ2B0a[nodeStatus.ordinal()];
        if (i10 == 1) {
            return S9Hj6Bxi.bank_pps_ic_tick_pps;
        }
        if (i10 == 2) {
            return S9Hj6Bxi.bank_pps_ic_bank_pps_timeline_status_failed;
        }
        if (i10 != 3) {
            return i10 != 4 ? S9Hj6Bxi.bank_pps_ic_pps_timeline_pending : S9Hj6Bxi.bank_pps_ic_pps_timeline_future;
        }
        return S9Hj6Bxi.bank_pps_ic_pps_timeline_pending;
    }

    public final String getTxnType(BankPPSPostTransactionUIDataModel data) {
        BankPPSPostTxnAnalyticsDataModel analyticsDataModel;
        if (data == null || (analyticsDataModel = data.getAnalyticsDataModel()) == null) {
            return null;
        }
        return analyticsDataModel.getLabelTxnType();
    }

    public final PBCommonNetworkCall.VerticalId getVerticalID(BankPPSSourceVertical source) {
        int i10 = source == null ? -1 : IxACKa.eLbhX59K[source.ordinal()];
        if (i10 != 1) {
            return i10 != 2 ? PBCommonNetworkCall.VerticalId.PB_POST_PAYMENT : PBCommonNetworkCall.VerticalId.PB_POST_PAYMENT;
        }
        return PBCommonNetworkCall.VerticalId.PB_POST_PAYMENT;
    }

    public final boolean isAppInstalled(Context context, String packageName) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (packageName == null) {
            return true;
        }
        try {
            context.getPackageManager().getApplicationInfo(packageName, 0);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public final boolean isUrlOrDeeplink(String url) {
        if (url == null || url.length() == 0) {
            return false;
        }
        return StringsKt.startsWith$default(url, "paytmmp://", false, 2, (Object) null) || StringsKt.startsWith$default(url, "http", false, 2, (Object) null) || StringsKt.startsWith$default(url, "www", false, 2, (Object) null);
    }

    public final boolean isValidCTA(String deeplink, boolean isFlowWithExistingTxnId) {
        if (TextUtils.isEmpty(deeplink)) {
            return false;
        }
        if (isUrlOrDeeplink(deeplink)) {
            return true;
        }
        if (isFlowWithExistingTxnId && CollectionsKt.contains(BankMTPpsConstants.BANK_PPS_INVALID_POST_TXN_CTAS_WHEN_EXISTING_TXN_ID, deeplink)) {
            return false;
        }
        return CollectionsKt.contains(BankMTPpsConstants.BANK_PPS_POST_TXN_CTA_ACTIONS, deeplink);
    }

    public final RFQ3AA8 loadBottomSheetFragment(BankPPSPostTransactionUIDataModel ppsModel, String tag, String formattedDate, FragmentManager fragmentManager, boolean isCancelable) {
        Intrinsics.checkNotNullParameter(ppsModel, "ppsModel");
        if (fragmentManager == null) {
            return null;
        }
        Fragment fragmentIQPti = fragmentManager.iQPti(tag);
        if (fragmentIQPti != null && fragmentIQPti.isAdded()) {
            return null;
        }
        BankPPSTxnMeta bankPPSTxnMeta = ppsModel.getBankPPSTxnMeta();
        BankPPSMinimalisticBottomSheetDialogFragment bankPPSMinimalisticBottomSheetDialogFragmentNewInstance = bankPPSTxnMeta != null ? BankPPSMinimalisticBottomSheetDialogFragment.INSTANCE.newInstance(formattedDate, bankPPSTxnMeta, isCancelable, ppsModel) : null;
        if (bankPPSMinimalisticBottomSheetDialogFragmentNewInstance != null) {
            fragmentManager.rtsRj().ivfTYNl(bankPPSMinimalisticBottomSheetDialogFragmentNewInstance, tag).qLLw0g();
        }
        return bankPPSMinimalisticBottomSheetDialogFragmentNewInstance;
    }

    public final void loadFragmentWithFade(int containerViewId, Fragment fragment, String tag, FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (fragmentManager == null) {
            return;
        }
        androidx.fragment.app.UvR31Td uvR31TdRtsRj = fragmentManager.rtsRj();
        int i10 = GAJbYy.bank_pps_fade_in;
        int i11 = GAJbYy.bank_pps_fade_out;
        uvR31TdRtsRj.c1pvtY(i10, i11, i10, i11).aXYSYCVY(containerViewId, fragment).oZ7qYn(tag).zPJpxWz();
    }

    public final void loadImage(String url, ImageView imageView) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
        Context context = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), url, null, 2, null), imageView, null, 2, null);
    }

    public final void loadImagewithErrorIcon(String url, ImageView imageView, int errorIcon) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
        Context context = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), url, null, 2, null).zPJpxWz(Integer.valueOf(errorIcon)), imageView, null, 2, null);
    }

    public final void loadPostTxnFragment(Context activity, int containerViewId, String tag, FragmentManager fragmentManager) {
        if (fragmentManager == null) {
            return;
        }
        Fragment fragmentIQPti = fragmentManager.iQPti(tag);
        if ((fragmentIQPti == null || !fragmentIQPti.isAdded()) && activity != null) {
            androidx.fragment.app.UvR31Td uvR31TdRtsRj = fragmentManager.rtsRj();
            int i10 = GAJbYy.bank_pps_fade_in;
            int i11 = GAJbYy.bank_pps_fade_out;
            androidx.fragment.app.UvR31Td uvR31TdC1pvtY = uvR31TdRtsRj.c1pvtY(i10, i11, i10, i11);
            VxC6IxVA vxC6IxVA = new VxC6IxVA();
            Bundle bundle = new Bundle();
            bundle.putParcelable("post_txn_uimodel", vxC6IxVA.gmzPK);
            vxC6IxVA.setArguments(bundle);
            uvR31TdC1pvtY.aXYSYCVY(containerViewId, vxC6IxVA).oZ7qYn(tag).qLLw0g();
        }
    }

    public final void loadProfileImage(ImageView iv, String imgUrl, Drawable placeHolder, Drawable error, TextView nameInitialTv, String name, String bgColor, B7.RFQ3AA8 listener) {
        Intrinsics.checkNotNullParameter(iv, "iv");
        Intrinsics.checkNotNullParameter(nameInitialTv, "nameInitialTv");
        if (TextUtils.isEmpty(imgUrl) && TextUtils.isEmpty(name)) {
            BankPpsExtensions bankPpsExtensions = BankPpsExtensions.INSTANCE;
            bankPpsExtensions.gone(iv);
            bankPpsExtensions.gone(nameInitialTv);
            return;
        }
        if (!TextUtils.isEmpty(imgUrl)) {
            BankPpsExtensions.INSTANCE.gone(nameInitialTv);
            VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
            Context context = iv.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), imgUrl, null, 2, null).aB0u11(placeHolder).zPJpxWz(error).oZ7qYn().gbFHS2(iv, listener);
            return;
        }
        Resources resources = iv.getResources();
        int i10 = KPH7ZX6.dimen_64dp;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(MathKt.roundToInt(resources.getDimension(i10)), MathKt.roundToInt(iv.getResources().getDimension(i10)), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        String string = bgColor != null ? StringsKt.trim((CharSequence) bgColor).toString() : null;
        if (string == null || string.length() == 0) {
            canvas.drawColor(Color.parseColor(getColorArray()[Random.INSTANCE.nextInt(getColorArray().length)]));
        } else {
            canvas.drawColor(Color.parseColor(bgColor));
        }
        LNd998w lNd998wEszJ2B0a = N1vNRFSd.eszJ2B0a(iv.getResources(), bitmapCreateBitmap);
        Intrinsics.checkNotNullExpressionValue(lNd998wEszJ2B0a, "create(...)");
        lNd998wEszJ2B0a.ivfTYNl(true);
        iv.setImageDrawable(lNd998wEszJ2B0a);
        BankPpsExtensions bankPpsExtensions2 = BankPpsExtensions.INSTANCE;
        bankPpsExtensions2.show(nameInitialTv);
        nameInitialTv.setText(getNameInitials(bankPpsExtensions2.toCamelCase(name)));
        nameInitialTv.setElevation(iv.getContext().getResources().getDimension(KPH7ZX6.dimen_8dp));
    }

    public final String priceToString(String priceStr) {
        Intrinsics.checkNotNullParameter(priceStr, "priceStr");
        try {
            return priceToString(Double.parseDouble(priceStr));
        } catch (NumberFormatException | Exception unused) {
            return "";
        }
    }

    public final String priceWithDecimal(double price) {
        return new DecimalFormat("##,##,##,##,###.00", DecimalFormatSymbols.getInstance(Locale.ENGLISH)).format(price);
    }

    public final String priceWithoutDecimal(double price) {
        return new DecimalFormat("##,##,##,##,###.##", DecimalFormatSymbols.getInstance(Locale.ENGLISH)).format(price);
    }

    public final void renderImageViewfromUrl(Context context, String logoUrl, ImageView imageView, Drawable fallbackImageView, B7.RFQ3AA8 callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(logoUrl, "logoUrl");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(fallbackImageView, "fallbackImageView");
        VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.dhljW.eszJ2B0a(context), logoUrl, null, 2, null).ivfTYNl(AAnYcst.ALL).gbFHS2(null, new XLs0bX(imageView, fallbackImageView, callback));
    }

    public final void renderLogofromUrl(Context context, UvR31Td logo, ImageView imageView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(logo, "logo");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        AfGFIA.aXYSYCVY(context, logo, new WU4rYI(imageView));
    }

    public final Bitmap scrollViewToBitmap(ScrollView scrollView) {
        Intrinsics.checkNotNullParameter(scrollView, "scrollView");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(scrollView.getChildAt(0).getWidth(), scrollView.getChildAt(0).getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(-1);
        scrollView.draw(canvas);
        return bitmapCreateBitmap;
    }

    public final void setBankIconForReceipt(ImageView imageView, String ifscCode, Context context, String screenName) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(ifscCode, "ifscCode");
        Intrinsics.checkNotNullParameter(context, "context");
        if (ifscCode.length() > 0 && StringsKt.contains$default((CharSequence) ifscCode, (CharSequence) "ICIC", false, 2, (Object) null)) {
            imageView.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(context, S9Hj6Bxi.bank_pps_icici_bank_logo_pps));
            return;
        }
        if (ifscCode.length() > 0 && StringsKt.equals(ifscCode, "UPI", true)) {
            imageView.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(context, S9Hj6Bxi.bank_pps_ic_bhim_pps));
            return;
        }
        if (ifscCode.length() > 0 && StringsKt.equals(ifscCode, "UPI_LITE", true)) {
            imageView.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(context, S9Hj6Bxi.bank_pps_ic_upi_lite_pps));
            return;
        }
        if (ifscCode.length() > 0 && StringsKt.equals(ifscCode, "WALLET", true)) {
            imageView.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(context, S9Hj6Bxi.bank_pps_ic_wallet_pps));
            return;
        }
        if (URLUtil.isValidUrl(ifscCode)) {
            VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
            Context context2 = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i = VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context2).bJd1xA("wallet", screenName), ifscCode, null, 2, null);
            int i10 = S9Hj6Bxi.bank_pps_ic_mt_default_bank_pps;
            VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i.aB0u11(Integer.valueOf(i10)).zPJpxWz(Integer.valueOf(i10)), imageView, null, 2, null);
            return;
        }
        if (ifscCode.length() > 0) {
            VVpVRy.MY3jR mY3jR2 = VVpVRy.dhljW;
            Context context3 = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i2 = VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR2.eszJ2B0a(context3).bJd1xA("wallet", screenName), getBankIconUrl(ifscCode), null, 2, null);
            int i11 = S9Hj6Bxi.bank_pps_ic_mt_default_bank_pps;
            VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i2.aB0u11(Integer.valueOf(i11)).zPJpxWz(Integer.valueOf(i11)), imageView, null, 2, null);
        }
    }

    public final void setBottomNavigationBarColor(Activity activity, int color) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            Window window = activity.getWindow();
            if (window != null) {
                window.setSoftInputMode(16);
                View decorView = window.getDecorView();
                Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
                window.addFlags(Integer.MIN_VALUE);
                decorView.setSystemUiVisibility(8192);
                window.setNavigationBarColor(color);
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void showHeaderCardLogo(Context context, BankPPSPostTransactionUIDataModel data, ImageView imageView, Drawable fallbackImageView) {
        String headerLogoUrl;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(fallbackImageView, "fallbackImageView");
        BankPPSMTPaymentInstrumnetItem instrumentLogoModel = getInstrumentLogoModel(data);
        if (instrumentLogoModel != null) {
            instrumentLogoModel.getHeaderLogoUrl();
        }
        if ((instrumentLogoModel != null ? instrumentLogoModel.getHeaderVisibility() : null) == null) {
            BankPpsExtensions.INSTANCE.show(imageView);
            imageView.setImageDrawable(fallbackImageView);
            return;
        }
        if (!(instrumentLogoModel != null ? Intrinsics.areEqual(instrumentLogoModel.getHeaderVisibility(), Boolean.TRUE) : false)) {
            imageView.setVisibility(4);
            return;
        }
        BankPpsExtensions.INSTANCE.show(imageView);
        String headerLogoUrl2 = instrumentLogoModel != null ? instrumentLogoModel.getHeaderLogoUrl() : null;
        if (headerLogoUrl2 == null || StringsKt.isBlank(headerLogoUrl2)) {
            imageView.setImageDrawable(fallbackImageView);
        } else {
            if (instrumentLogoModel == null || (headerLogoUrl = instrumentLogoModel.getHeaderLogoUrl()) == null) {
                return;
            }
            INSTANCE.renderImageViewfromUrl(context, headerLogoUrl, imageView, fallbackImageView, null);
        }
    }

    public final void showPrimaryCardLogo(Context context, BankPPSPostTransactionUIDataModel data, ImageView imageView, Drawable fallbackImageView, B7.RFQ3AA8 callback) {
        String cardLogoUrl;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(fallbackImageView, "fallbackImageView");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BankPPSMTPaymentInstrumnetItem instrumentLogoModel = getInstrumentLogoModel(data);
        if (instrumentLogoModel != null) {
            instrumentLogoModel.getCardLogoUrl();
        }
        data.getBankPPSTxnStatus().name();
        if (!(instrumentLogoModel != null ? Intrinsics.areEqual(instrumentLogoModel.getCardVisibility(), Boolean.TRUE) : false)) {
            BankPpsExtensions.INSTANCE.gone(imageView);
            return;
        }
        BankPpsExtensions.INSTANCE.show(imageView);
        String cardLogoUrl2 = instrumentLogoModel != null ? instrumentLogoModel.getCardLogoUrl() : null;
        if (cardLogoUrl2 == null || StringsKt.isBlank(cardLogoUrl2)) {
            imageView.setImageDrawable(fallbackImageView);
        } else {
            if (instrumentLogoModel == null || (cardLogoUrl = instrumentLogoModel.getCardLogoUrl()) == null) {
                return;
            }
            INSTANCE.renderImageViewfromUrl(context, cardLogoUrl, imageView, fallbackImageView, callback);
        }
    }

    public final void startWalletLoader(LottieAnimationView view) {
        if (view != null) {
            view.setVisibility(0);
            view.setAnimation(JnxaAci.bank_pps_payments_loader);
            view.loop(true);
            view.playAnimation();
        }
    }

    public final void stopWalletLoader(LottieAnimationView view) {
        if (view != null) {
            view.cancelAnimation();
            view.setVisibility(8);
        }
    }

    public final Bitmap viewToBitmap(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(-1);
        view.draw(canvas);
        return bitmapCreateBitmap;
    }

    public final String priceToString(double price) {
        String strPriceWithoutDecimal = priceWithoutDecimal(price);
        if ((strPriceWithoutDecimal != null ? StringsKt.indexOf$default((CharSequence) strPriceWithoutDecimal, ".", 0, false, 6, (Object) null) : 0) > 0) {
            if (price < 1.0d && price > 0.0d) {
                return "0" + priceWithDecimal(price);
            }
            return priceWithDecimal(price);
        }
        if (price < 1.0d && price > 0.0d) {
            return "0" + priceWithoutDecimal(price);
        }
        return priceWithoutDecimal(price);
    }

    public final void loadImage(Integer resource, ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        if (resource != null) {
            VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
            Context context = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), resource, null, 2, null), imageView, null, 2, null);
        }
    }

    public final Ctz0A getEventBuilder(String eventAction, String category, String sourceVertical) {
        Intrinsics.checkNotNullParameter(eventAction, "eventAction");
        Intrinsics.checkNotNullParameter(category, "category");
        return new Ctz0A(eventAction).eLbhX59K("event_category", category).eLbhX59K("screenName", BankMTPpsConstants.BANK_PPS_SCREEN_NAME).eszJ2B0a(sourceVertical);
    }
}
