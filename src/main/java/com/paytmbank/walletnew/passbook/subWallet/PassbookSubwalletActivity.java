package com.paytmbank.walletnew.passbook.subWallet;

import Ac.HicDZW;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.D4KLUvX;
import androidx.core.view.PGzD6265;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.BalanceBreakupModel;
import com.paytmbank.walletnew.BcXKTU;
import com.paytmbank.walletnew.BdD6v;
import com.paytmbank.walletnew.C8KKcBO6;
import com.paytmbank.walletnew.CxQyMX;
import com.paytmbank.walletnew.F2eIDhA8;
import com.paytmbank.walletnew.FgkUs1;
import com.paytmbank.walletnew.FjpcyPCD;
import com.paytmbank.walletnew.GOEop;
import com.paytmbank.walletnew.HdNpBP;
import com.paytmbank.walletnew.HlXaNTZF;
import com.paytmbank.walletnew.IN53Wicu;
import com.paytmbank.walletnew.IXjeG;
import com.paytmbank.walletnew.JO7H6w;
import com.paytmbank.walletnew.KOcix7AQ;
import com.paytmbank.walletnew.LBjoN;
import com.paytmbank.walletnew.LV4CzgpJ;
import com.paytmbank.walletnew.LiQxZ8;
import com.paytmbank.walletnew.LzJQZf;
import com.paytmbank.walletnew.NKFpu;
import com.paytmbank.walletnew.NaInibRC;
import com.paytmbank.walletnew.Nk7OP;
import com.paytmbank.walletnew.OSWQdga;
import com.paytmbank.walletnew.Pjwub;
import com.paytmbank.walletnew.R4Fn7SA;
import com.paytmbank.walletnew.SbVH8J;
import com.paytmbank.walletnew.TEyEX;
import com.paytmbank.walletnew.UpCEL;
import com.paytmbank.walletnew.UyXz6Ev;
import com.paytmbank.walletnew.VxC6IxVA;
import com.paytmbank.walletnew.WhHljYR;
import com.paytmbank.walletnew.XrElQq;
import com.paytmbank.walletnew.YhLr06Ck;
import com.paytmbank.walletnew.ZTg5voY;
import com.paytmbank.walletnew.ZwLPSrZ;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.passbook.base.BaseActivity;
import com.paytmbank.walletnew.passbook.beans.CJRP2BStatus;
import com.paytmbank.walletnew.passbook.beans.CJRSubWallet;
import com.paytmbank.walletnew.passbook.giftVoucher.GiftVoucherRedeemActivity;
import com.paytmbank.walletnew.passbook.main.entity.MultiSubWallet;
import com.paytmbank.walletnew.passbook.mapping.IPassbookListener;
import com.paytmbank.walletnew.passbook.search.PassbookSearchActivity;
import com.paytmbank.walletnew.passbook.spendanalytics.activities.SpendAnalyticsMainActivity;
import com.paytmbank.walletnew.passbook.statementDownload.activity.StatementDownloadActivity;
import com.paytmbank.walletnew.passbook.subWallet.PassbookSubwalletActivity;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.passbook.utility.CirclePageIndicator;
import com.paytmbank.walletnew.passbook.utility.PassbookType;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.P2bListenerProvider;
import com.paytmbank.walletnew.utilitycommon.UtilsConstants;
import com.paytmbank.walletnew.utils.KYCInfoListener;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import g13xi.W7Cnq5;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.sequences.Sequence;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.provider.zRw.YiyAhAFssd;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.AliKj1I;
import p497q7.IJQvNt;
import p497q7.JmXmcSi;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import r0kc3.RR.HKdYpEQOaC;
import tggxc6x.FzJ.qYkcJkCHDCbfS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000¼\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\b\u0007\u0018\u0000 ±\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0002±\u0002B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0007J\u000f\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u0007J\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0007J1\u0010\u0012\u001a\u0004\u0018\u00010\r2\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0007J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u0007J\u0019\u0010\u001d\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001f\u0010\u0007J\u000f\u0010 \u001a\u00020\bH\u0002¢\u0006\u0004\b \u0010\u0007J\u000f\u0010!\u001a\u00020\bH\u0002¢\u0006\u0004\b!\u0010\u0007J+\u0010#\u001a\u00020\b2\u001a\u0010\"\u001a\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010\fj\n\u0012\u0004\u0012\u00020\r\u0018\u0001`\u000eH\u0002¢\u0006\u0004\b#\u0010$J'\u0010%\u001a\u00020\u00102\u0016\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000eH\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\bH\u0002¢\u0006\u0004\b'\u0010\u0007J\u0017\u0010)\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u0015H\u0002¢\u0006\u0004\b)\u0010*J)\u0010/\u001a\u00020\b2\u0006\u0010+\u001a\u00020\u00102\u0006\u0010,\u001a\u00020\u00102\b\u0010.\u001a\u0004\u0018\u00010-H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\bH\u0002¢\u0006\u0004\b1\u0010\u0007J\u000f\u00102\u001a\u00020\bH\u0002¢\u0006\u0004\b2\u0010\u0007J\u000f\u00103\u001a\u00020\bH\u0002¢\u0006\u0004\b3\u0010\u0007J\u000f\u00104\u001a\u00020\bH\u0002¢\u0006\u0004\b4\u0010\u0007J\u000f\u00105\u001a\u00020\bH\u0002¢\u0006\u0004\b5\u0010\u0007J\u0017\u00108\u001a\u00020\b2\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\bH\u0002¢\u0006\u0004\b:\u0010\u0007J\u000f\u0010;\u001a\u00020\bH\u0002¢\u0006\u0004\b;\u0010\u0007J\u000f\u0010<\u001a\u00020\bH\u0002¢\u0006\u0004\b<\u0010\u0007J\u000f\u0010=\u001a\u00020\bH\u0002¢\u0006\u0004\b=\u0010\u0007J\u000f\u0010>\u001a\u00020\bH\u0002¢\u0006\u0004\b>\u0010\u0007J\u000f\u0010?\u001a\u00020\bH\u0002¢\u0006\u0004\b?\u0010\u0007J\u0017\u0010:\u001a\u00020\b2\u0006\u0010@\u001a\u00020-H\u0002¢\u0006\u0004\b:\u0010AJ\u000f\u0010B\u001a\u00020\bH\u0002¢\u0006\u0004\bB\u0010\u0007J\u0019\u0010D\u001a\u00020\u00152\b\u0010C\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\bD\u0010EJ\u0017\u0010G\u001a\u00020\b2\u0006\u0010F\u001a\u00020\u0015H\u0002¢\u0006\u0004\bG\u0010*J\u000f\u0010H\u001a\u00020\bH\u0002¢\u0006\u0004\bH\u0010\u0007J\u000f\u0010I\u001a\u00020\bH\u0002¢\u0006\u0004\bI\u0010\u0007J\u001b\u0010M\u001a\u00020\b2\n\u0010L\u001a\u00060Jj\u0002`KH\u0002¢\u0006\u0004\bM\u0010NJ\u0019\u0010Q\u001a\u00020\b2\b\u0010P\u001a\u0004\u0018\u00010OH\u0014¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u00020\bH\u0016¢\u0006\u0004\bS\u0010\u0007J\u000f\u0010T\u001a\u00020\bH\u0016¢\u0006\u0004\bT\u0010\u0007J\u001f\u0010X\u001a\u00020\b2\u000e\u0010W\u001a\n\u0018\u00010Uj\u0004\u0018\u0001`VH\u0016¢\u0006\u0004\bX\u0010YJ\u0019\u0010[\u001a\u00020\b2\b\u0010L\u001a\u0004\u0018\u00010ZH\u0016¢\u0006\u0004\b[\u0010\\J\u001f\u0010]\u001a\u00020\b2\u000e\u0010W\u001a\n\u0018\u00010Uj\u0004\u0018\u0001`VH\u0016¢\u0006\u0004\b]\u0010YJ\u0019\u0010^\u001a\u00020\b2\b\u0010L\u001a\u0004\u0018\u00010ZH\u0016¢\u0006\u0004\b^\u0010\\J\u001f\u0010_\u001a\u00020\b2\u000e\u0010W\u001a\n\u0018\u00010Uj\u0004\u0018\u0001`VH\u0016¢\u0006\u0004\b_\u0010YJ\u001f\u0010`\u001a\u00020\b2\u000e\u0010W\u001a\n\u0018\u00010Uj\u0004\u0018\u0001`VH\u0016¢\u0006\u0004\b`\u0010YJ\u0019\u0010a\u001a\u00020\b2\b\u0010L\u001a\u0004\u0018\u00010ZH\u0016¢\u0006\u0004\ba\u0010\\J\u0019\u0010b\u001a\u00020\b2\b\u0010L\u001a\u0004\u0018\u00010ZH\u0016¢\u0006\u0004\bb\u0010\\J\u001f\u0010d\u001a\u00020\b2\u000e\u0010c\u001a\n\u0018\u00010Jj\u0004\u0018\u0001`KH\u0016¢\u0006\u0004\bd\u0010NJ\u000f\u0010e\u001a\u00020\bH\u0016¢\u0006\u0004\be\u0010\u0007J\u000f\u0010f\u001a\u00020\bH\u0016¢\u0006\u0004\bf\u0010\u0007J\u000f\u0010g\u001a\u00020\bH\u0016¢\u0006\u0004\bg\u0010\u0007J\u000f\u0010h\u001a\u00020\bH\u0016¢\u0006\u0004\bh\u0010\u0007J\u0019\u0010j\u001a\u00020\b2\b\u0010i\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\bj\u0010*J\u000f\u0010k\u001a\u00020\bH\u0016¢\u0006\u0004\bk\u0010\u0007J\r\u0010l\u001a\u00020\b¢\u0006\u0004\bl\u0010\u0007J\u000f\u0010m\u001a\u00020\bH\u0016¢\u0006\u0004\bm\u0010\u0007J\u001f\u0010q\u001a\u00020\b2\u0006\u0010o\u001a\u00020n2\u0006\u0010p\u001a\u00020\u0010H\u0016¢\u0006\u0004\bq\u0010rJ\u000f\u0010s\u001a\u00020\bH\u0016¢\u0006\u0004\bs\u0010\u0007J\u0017\u0010v\u001a\u00020\b2\u0006\u0010u\u001a\u00020tH\u0016¢\u0006\u0004\bv\u0010wJ)\u0010x\u001a\u00020\b2\u0006\u0010+\u001a\u00020\u00102\u0006\u0010,\u001a\u00020\u00102\b\u0010.\u001a\u0004\u0018\u00010-H\u0014¢\u0006\u0004\bx\u00100J\u0017\u0010{\u001a\u00020\u00172\u0006\u0010z\u001a\u00020yH\u0016¢\u0006\u0004\b{\u0010|J\u0018\u0010\u007f\u001a\u00020\u00172\u0006\u0010~\u001a\u00020}H\u0016¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u000f\u0010\u0081\u0001\u001a\u00020\b¢\u0006\u0005\b\u0081\u0001\u0010\u0007J%\u0010\u0085\u0001\u001a\u00020\b2\u0007\u0010\u0082\u0001\u001a\u00020\u00152\n\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0083\u0001¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u001c\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0083\u00012\u0007\u0010\u0082\u0001\u001a\u00020\u0015¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u0011\u0010\u0089\u0001\u001a\u00020\bH\u0014¢\u0006\u0005\b\u0089\u0001\u0010\u0007J!\u0010\u008a\u0001\u001a\u00020\b2\u000e\u0010W\u001a\n\u0018\u00010Uj\u0004\u0018\u0001`VH\u0016¢\u0006\u0005\b\u008a\u0001\u0010YJ0\u0010\u008f\u0001\u001a\u00020\b2\b\u0010\u008c\u0001\u001a\u00030\u008b\u00012\u0007\u0010\u008d\u0001\u001a\u00020\u00102\t\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u0015H\u0004¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u001a\u0010\u0092\u0001\u001a\u00020\b2\u0007\u0010\u0091\u0001\u001a\u00020\u0015H\u0016¢\u0006\u0005\b\u0092\u0001\u0010*J\u0019\u0010\u0093\u0001\u001a\u00020\b2\u0006\u0010L\u001a\u00020\u0015H\u0016¢\u0006\u0005\b\u0093\u0001\u0010*J\u0011\u0010\u0094\u0001\u001a\u00020\bH\u0016¢\u0006\u0005\b\u0094\u0001\u0010\u0007J\u0011\u0010\u0095\u0001\u001a\u00020\bH\u0016¢\u0006\u0005\b\u0095\u0001\u0010\u0007J\u000f\u0010\u0096\u0001\u001a\u00020\b¢\u0006\u0005\b\u0096\u0001\u0010\u0007J\u0011\u0010\u0097\u0001\u001a\u00020\bH\u0016¢\u0006\u0005\b\u0097\u0001\u0010\u0007J\u001c\u0010\u0099\u0001\u001a\u00020\b2\t\u0010\u0098\u0001\u001a\u0004\u0018\u00010ZH\u0016¢\u0006\u0005\b\u0099\u0001\u0010\\J\u001e\u0010\u009c\u0001\u001a\u00020\b2\n\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u009a\u0001H\u0016¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u001c\u0010\u009f\u0001\u001a\u00020\b2\b\u0010\u009e\u0001\u001a\u00030\u008b\u0001H\u0014¢\u0006\u0006\b\u009f\u0001\u0010 \u0001R0\u0010¢\u0001\u001a\t\u0012\u0004\u0012\u00020\u00150¡\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¢\u0001\u0010£\u0001\u001a\u0006\b¤\u0001\u0010¥\u0001\"\u0006\b¦\u0001\u0010§\u0001R\u001c\u0010©\u0001\u001a\u0005\u0018\u00010¨\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0001\u0010ª\u0001R\u001c\u0010«\u0001\u001a\u0005\u0018\u00010\u008b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R\u001b\u0010\u00ad\u0001\u001a\u0004\u0018\u00010y8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u00ad\u0001\u0010®\u0001R\u001c\u0010°\u0001\u001a\u0005\u0018\u00010¯\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001R\u001c\u0010³\u0001\u001a\u0005\u0018\u00010²\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0001\u0010´\u0001R\u001a\u0010µ\u0001\u001a\u0005\u0018\u00010²\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bµ\u0001\u0010´\u0001R\u001c\u0010¶\u0001\u001a\u0005\u0018\u00010²\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010´\u0001R\u001b\u0010·\u0001\u001a\u0004\u0018\u00010}8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b·\u0001\u0010¸\u0001R\u001b\u0010¹\u0001\u001a\u0004\u0018\u00010}8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¹\u0001\u0010¸\u0001R\u001b\u0010º\u0001\u001a\u0004\u0018\u00010}8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bº\u0001\u0010¸\u0001R\u001c\u0010¼\u0001\u001a\u0005\u0018\u00010»\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010½\u0001R\u0019\u0010¾\u0001\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¾\u0001\u0010¿\u0001R\u001b\u0010À\u0001\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÀ\u0001\u0010¿\u0001R\u001c\u0010Á\u0001\u001a\u0005\u0018\u00010²\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÁ\u0001\u0010´\u0001R\u001c\u0010Â\u0001\u001a\u0005\u0018\u00010²\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÂ\u0001\u0010´\u0001R\u001c\u0010Ã\u0001\u001a\u0005\u0018\u00010²\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÃ\u0001\u0010´\u0001R\u001c\u0010Ä\u0001\u001a\u0005\u0018\u00010²\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0001\u0010´\u0001R\u001c\u0010Å\u0001\u001a\u0005\u0018\u00010²\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÅ\u0001\u0010´\u0001R\u001c\u0010Æ\u0001\u001a\u0005\u0018\u00010²\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010´\u0001R\u001b\u0010Ç\u0001\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÇ\u0001\u0010¿\u0001R\u001b\u0010È\u0001\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010¿\u0001R*\u0010É\u0001\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÉ\u0001\u0010¿\u0001\u001a\u0006\bÊ\u0001\u0010Ë\u0001\"\u0005\bÌ\u0001\u0010*R\u001c\u0010Î\u0001\u001a\u0005\u0018\u00010Í\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÎ\u0001\u0010Ï\u0001R\u001c\u0010Ð\u0001\u001a\u0005\u0018\u00010Í\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÐ\u0001\u0010Ï\u0001R\u001c\u0010Ñ\u0001\u001a\u0005\u0018\u00010Í\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÑ\u0001\u0010Ï\u0001R\u001c\u0010Ò\u0001\u001a\u0005\u0018\u00010Í\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÒ\u0001\u0010Ï\u0001R\u001c\u0010Ó\u0001\u001a\u0005\u0018\u00010Í\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÓ\u0001\u0010Ï\u0001R\u001c\u0010Ô\u0001\u001a\u0005\u0018\u00010Í\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÔ\u0001\u0010Ï\u0001R\u001c\u0010Õ\u0001\u001a\u0005\u0018\u00010Í\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÕ\u0001\u0010Ï\u0001R\u001c\u0010×\u0001\u001a\u0005\u0018\u00010Ö\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b×\u0001\u0010Ø\u0001R\u001c\u0010Ù\u0001\u001a\u0005\u0018\u00010Ö\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÙ\u0001\u0010Ø\u0001R\u001c\u0010Ú\u0001\u001a\u0005\u0018\u00010Ö\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÚ\u0001\u0010Ø\u0001R\u001c\u0010Û\u0001\u001a\u0005\u0018\u00010Ö\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÛ\u0001\u0010Ø\u0001R\u001c\u0010Ü\u0001\u001a\u0005\u0018\u00010Ö\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÜ\u0001\u0010Ø\u0001R\u001c\u0010Ý\u0001\u001a\u0005\u0018\u00010Ö\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÝ\u0001\u0010Ø\u0001R\u001c\u0010Þ\u0001\u001a\u0005\u0018\u00010Ö\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÞ\u0001\u0010Ø\u0001R\u001c\u0010ß\u0001\u001a\u0005\u0018\u00010Ö\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bß\u0001\u0010Ø\u0001R\u001c\u0010à\u0001\u001a\u0005\u0018\u00010Ö\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bà\u0001\u0010Ø\u0001R\u001c\u0010á\u0001\u001a\u0005\u0018\u00010Ö\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bá\u0001\u0010Ø\u0001R\u001b\u0010â\u0001\u001a\u0004\u0018\u00010t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bâ\u0001\u0010ã\u0001R\u001b\u0010ä\u0001\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bä\u0001\u0010å\u0001RA\u0010è\u0001\u001a*\u0012\u0004\u0012\u00020\u0015\u0012\u0007\u0012\u0005\u0018\u00010\u0083\u0001\u0018\u00010æ\u0001j\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0007\u0012\u0005\u0018\u00010\u0083\u0001\u0018\u0001`ç\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bè\u0001\u0010é\u0001R\u001c\u0010ë\u0001\u001a\u0005\u0018\u00010ê\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bë\u0001\u0010ì\u0001R\u0019\u0010í\u0001\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bí\u0001\u0010î\u0001R\u001c\u0010ï\u0001\u001a\u0005\u0018\u00010Í\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bï\u0001\u0010Ï\u0001R\u001c\u0010ð\u0001\u001a\u0005\u0018\u00010Í\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bð\u0001\u0010Ï\u0001R\u001c\u0010ò\u0001\u001a\u0005\u0018\u00010ñ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bò\u0001\u0010ó\u0001R\u001c\u0010ô\u0001\u001a\u0005\u0018\u00010ñ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bô\u0001\u0010ó\u0001R\u001c\u0010ö\u0001\u001a\u0005\u0018\u00010õ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bö\u0001\u0010÷\u0001R\u001c\u0010ø\u0001\u001a\u0005\u0018\u00010õ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bø\u0001\u0010÷\u0001R\u001c\u0010ù\u0001\u001a\u0005\u0018\u00010Ö\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bù\u0001\u0010Ø\u0001R\u001c\u0010ú\u0001\u001a\u0005\u0018\u00010²\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bú\u0001\u0010´\u0001R\u001b\u0010û\u0001\u001a\u0004\u0018\u00010t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bû\u0001\u0010ã\u0001R\u001b\u0010ü\u0001\u001a\u0004\u0018\u00010t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bü\u0001\u0010ã\u0001R\u001c\u0010ý\u0001\u001a\u0005\u0018\u00010Í\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bý\u0001\u0010Ï\u0001R-\u0010þ\u0001\u001a\u0016\u0012\u0004\u0012\u00020\u0015\u0018\u00010\fj\n\u0012\u0004\u0012\u00020\u0015\u0018\u0001`\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bþ\u0001\u0010ÿ\u0001R-\u0010\u0080\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0015\u0018\u00010\fj\n\u0012\u0004\u0012\u00020\u0015\u0018\u0001`\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0002\u0010ÿ\u0001R\u0019\u0010\u0081\u0002\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0002\u0010î\u0001R\u001c\u0010\u0082\u0002\u001a\u0005\u0018\u00010ñ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0002\u0010ó\u0001R\u001c\u0010\u0084\u0002\u001a\u0005\u0018\u00010\u0083\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0002\u0010\u0085\u0002R\u001b\u0010\u0086\u0002\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0002\u0010\u0087\u0002R\u001c\u0010\u0088\u0002\u001a\u0005\u0018\u00010²\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0002\u0010´\u0001R\u001c\u0010\u0089\u0002\u001a\u0005\u0018\u00010²\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0002\u0010´\u0001R\u001c\u0010\u008a\u0002\u001a\u0005\u0018\u00010²\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0002\u0010´\u0001R\u001c\u0010\u008c\u0002\u001a\u0005\u0018\u00010\u008b\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0002\u0010\u008d\u0002R\u001c\u0010\u008e\u0002\u001a\u0005\u0018\u00010Í\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0002\u0010Ï\u0001R\u001c\u0010\u008f\u0002\u001a\u0005\u0018\u00010Í\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0002\u0010Ï\u0001R\u001c\u0010\u0091\u0002\u001a\u0005\u0018\u00010\u0090\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0002\u0010\u0092\u0002R\u001c\u0010\u0094\u0002\u001a\u0005\u0018\u00010\u0093\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0002\u0010\u0095\u0002R\u001b\u0010\u0096\u0002\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0002\u0010¿\u0001R\u0019\u0010\u0097\u0002\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0002\u0010\u0098\u0002R\u001c\u0010\u0099\u0002\u001a\u0005\u0018\u00010Í\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0002\u0010Ï\u0001R\u0019\u0010\u009a\u0002\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0002\u0010î\u0001R\u0019\u0010\u009b\u0002\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0002\u0010\u0098\u0002R\u0019\u0010\u009c\u0002\u001a\u0004\u0018\u00010\u001b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0002\u0010\u0087\u0002R\u0019\u0010\u009d\u0002\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0002\u0010î\u0001R\u001c\u0010\u009e\u0002\u001a\u0005\u0018\u00010²\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0002\u0010´\u0001R,\u0010\u009f\u0002\u001a\u0005\u0018\u00010Í\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009f\u0002\u0010Ï\u0001\u001a\u0006\b \u0002\u0010¡\u0002\"\u0006\b¢\u0002\u0010£\u0002R\u001b\u0010¤\u0002\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0002\u0010¿\u0001R\u001b\u0010¥\u0002\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0002\u0010¦\u0002R\u0017\u0010¨\u0002\u001a\u00020\u00158BX\u0082\u0004¢\u0006\b\u001a\u0006\b§\u0002\u0010Ë\u0001R\u0017\u0010©\u0002\u001a\u00020\u00158BX\u0082\u0004¢\u0006\b\u001a\u0006\b©\u0002\u0010Ë\u0001R\u0017\u0010ª\u0002\u001a\u00020\u00178BX\u0082\u0004¢\u0006\b\u001a\u0006\bª\u0002\u0010«\u0002R\u001e\u0010\u00ad\u0002\u001a\t\u0012\u0004\u0012\u00020\u00150¡\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b¬\u0002\u0010¥\u0001R\u001e\u0010¯\u0002\u001a\t\u0012\u0004\u0012\u00020\u00150¡\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b®\u0002\u0010¥\u0001R\u0014\u0010°\u0002\u001a\u00020\u00178F¢\u0006\b\u001a\u0006\b°\u0002\u0010«\u0002¨\u0006²\u0002"}, d2 = {"Lcom/paytmbank/walletnew/passbook/subWallet/PassbookSubwalletActivity;", "Lcom/paytmbank/walletnew/passbook/base/BaseActivity;", "Lcom/paytmbank/walletnew/BcXKTU;", "Landroid/view/View$OnClickListener;", "Lcom/google/android/material/appbar/AppBarLayout$N1vNRFSd;", "Lcom/paytmbank/walletnew/passbook/subWallet/IJRAddMoneyHelperListener;", "<init>", "()V", "", "logPulseViewEvent", "RequestFetchbalanceApi", "updateGVCount", "Ljava/util/ArrayList;", "Lcom/paytmbank/walletnew/passbook/beans/CJRSubWallet;", "Lkotlin/collections/ArrayList;", "subWalletList", "", "type", "getSubWalletDataFromList", "(Ljava/util/ArrayList;I)Lcom/paytmbank/walletnew/passbook/beans/CJRSubWallet;", "checkToDisableSpendAnalytics", "", "walletGrade", "", "isGvPurchaseEnable", "(Ljava/lang/String;)Z", "checkToDisableAddMoney", "Lcom/paytmbank/walletnew/WhHljYR;", "mUserProfileDataModel", "setPostPaidData", "(Lcom/paytmbank/walletnew/WhHljYR;)V", "handlePpbBalanceInfoIcon", "updateIssuermetadataForNewPassbook", "updateIssuerMetaData", "cjrSubWallets", "sortListData", "(Ljava/util/ArrayList;)V", "getDefaultSelection", "(Ljava/util/ArrayList;)I", "openManageFastag", "tabName", "gaTrackingForGV", "(Ljava/lang/String;)V", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "updateBankBalanceIfPasscodeAsked", "(IILandroid/content/Intent;)V", "sendPassbookSearchClickEvent", "sendPassbookSearchClickNewEvent", "sendWalletPassbookDateSelectorClicked", "sendNewWalletPassbookDateSelectorClicked", "handleP2BStatusResponse", "Landroid/text/Spanned;", "message", "openTutorialMessageDialog", "(Landroid/text/Spanned;)V", "handleTransferToBankClick", "openP2BScreen", "addMoneyClickedEvent", "sendMoneyClickedEvent", "manageTollEvent", "learnMoreClickedEvent", SDKConstants.PUSH_FROM_INTENT, "(Landroid/content/Intent;)V", "checkDeepLinking", "kycstate", "getKycStateMapping", "(Ljava/lang/String;)Ljava/lang/String;", "filterName", "sendFilterSelectedGAEvent", "setFilterGaEvent", "sendPassbookSearchGAEvent", "Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;", "Lcom/paytmbank/walletnew/walletlibalias/WalletNetworkCustomError;", AddMoneyConstants.THIRD_PARTY_ERROR, "handleException", "(Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onStop", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/walletnew/walletlibalias/WalletIJRPaytmBankDataModel;", "ijrPaytmDataModel", "onRedeemGvResponse", "(Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;)V", "", "onRedeemGvResponseEroor", "(Ljava/lang/Throwable;)V", "onCashWalletApiResponse", "onCashApiResponseEroor", "onBankSummryApiResponse", "onPostPaidApiResponse", "onBankSummryResponseEroor", "onPostPaidResponseEroor", "networkError", "onSSOTokenError", "showLoader", "hideLoader", "showSendMoneyLoader", "hideSendMoneyLoader", "accountNumber", "onSetBalanceCheck", "onSavingAccountNotIssued", "init", "onSetToolbar", "Lcom/google/android/material/appbar/AppBarLayout;", "appBarLayout", "offset", "onOffsetChanged", "(Lcom/google/android/material/appbar/AppBarLayout;I)V", "loadWalletFragment", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", "onActivityResult", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "Landroid/view/MenuItem;", TooltipItemAddressModel.TYPE_ITEM, "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "closeSearchView", "txntype", "Landroid/graphics/drawable/Drawable;", "txnTypeBMP", "setsendReceiveDrawableMap", "(Ljava/lang/String;Landroid/graphics/drawable/Drawable;)V", "getSendReceiveDrawableMap", "(Ljava/lang/String;)Landroid/graphics/drawable/Drawable;", "onDestroy", "onP2BStatusREsponse", "Landroid/content/Context;", "context", "subWalletType", "displayName", "showKnowMoreDialog", "(Landroid/content/Context;ILjava/lang/String;)V", "appliedPromoCode", "onAddMoneyVerifyResponse", "onAddMoneyInvalidAmountEntered", "onAddMoneyRequestStart", "onAddMoneyRequestComplete", "onPostPaidLocalResponse", "onBackPressed", "error1", "onP2BStatusResponseError", "Lcom/paytmbank/walletnew/TEyEX$MY3jR;", "accountFreezeDescription", "updateSavingAccBlockView", "(Lcom/paytmbank/walletnew/TEyEX$MY3jR;)V", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "", "walletTabString", "[Ljava/lang/String;", "getWalletTabString", "()[Ljava/lang/String;", "setWalletTabString", "([Ljava/lang/String;)V", "Lcom/paytmbank/walletnew/FjpcyPCD;", "mPresenter", "Lcom/paytmbank/walletnew/FjpcyPCD;", "mContext", "Landroid/content/Context;", "mMenu", "Landroid/view/Menu;", "Landroidx/appcompat/widget/Toolbar;", "mToolbar", "Landroidx/appcompat/widget/Toolbar;", "Landroid/widget/TextView;", "mTvToolbarTitle", "Landroid/widget/TextView;", "mTvToolbarTitleTotalBalance", "mTvToolbarTotalBalance", "mSearchMenuItem", "Landroid/view/MenuItem;", "mHelpMenuItem", "mHowItWorkdBsInfo", "Landroidx/appcompat/widget/SearchView;", "mSearchView", "Landroidx/appcompat/widget/SearchView;", "activityTitle", "Ljava/lang/String;", UtilsConstants.WALLET_BALANCE, "mTvWalletBalance", "tvTitleText", "tvIssuedBy", "tvRequestExpires", "tvNextTollBalance", "toolbarHeaderTitle", "mDisplayName", "mDisplayAmount", "mAccountNumber", "getMAccountNumber", "()Ljava/lang/String;", "setMAccountNumber", "Landroid/widget/LinearLayout;", "subWalletHeaderLayout", "Landroid/widget/LinearLayout;", "savingAccountHeaderLayout", "foodwalletHeaderLayout", "giftVoucherHeaderLayout", "tollHeaderLayout", "mLoaderLl", "send_money_loader_ll", "Landroid/widget/RelativeLayout;", "rlDownloadStatement", "Landroid/widget/RelativeLayout;", "rlDownloadStatementToll", "rlBuyGiftVoucher", "rlSendMoneyLayout", "rlAddMoneyLayout", "rlMoneyTransferLayout", "rlAddMoneyAavingAccountLayout", "rlManageTollTags", "rlRedeemGVLayout", "rlViewSpendAnalytics", "mSpendAnalyticsDividerView", "Landroid/view/View;", "mSubWalletData", "Lcom/paytmbank/walletnew/passbook/beans/CJRSubWallet;", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "mMapSendReceiveBitmap", "Ljava/util/LinkedHashMap;", "Lcom/paytmbank/walletnew/passbook/beans/CJRP2BStatus;", "mP2BStatus", "Lcom/paytmbank/walletnew/passbook/beans/CJRP2BStatus;", "mWalletType", "I", "llToolbarBalance", "llToolbarHeader", "Landroid/widget/ImageView;", "ivIssuerImage", "Landroid/widget/ImageView;", "mHeaderLogo", "Lcom/airbnb/lottie/LottieAnimationView;", "mWalletLoaderView", "Lcom/airbnb/lottie/LottieAnimationView;", "mSendMoneyLoader", "rlDownloadSavingAccountStatement", "mFilterTitleTv", "mFilterView", "mDivider", "filterLayout", "mTabList", "Ljava/util/ArrayList;", "mWalletTabList", "filterSelectedPostion", "mFilterActiveImv", "Lcom/paytmbank/walletnew/SbVH8J;", "mPostPaidAccountObject", "Lcom/paytmbank/walletnew/SbVH8J;", "userProfileDataModel", "Lcom/paytmbank/walletnew/WhHljYR;", "tvWalletDownloadStatement", "tvSavingAccountDownload", "tvFastagDownloadStatement", "Lcom/paytmbank/walletnew/HlXaNTZF;", "layoutSlideAnimationUtil", "Lcom/paytmbank/walletnew/HlXaNTZF;", "singleSubWalletLayout", "multipleSubWalletLayout", "Landroidx/viewpager/widget/ViewPager;", "multipleSubWalletPager", "Landroidx/viewpager/widget/ViewPager;", "Lcom/paytmbank/walletnew/passbook/utility/CirclePageIndicator;", "indicator", "Lcom/paytmbank/walletnew/passbook/utility/CirclePageIndicator;", SFMiYa.KEY_KYC_STATE, "isFromCST", "Z", "topHeaderLayout", "gtmKeyFrom", "isPasscodeAsked", "serializableExtra", "giftVoucherCount", "tvGiftVoucherCount", "mTagSavedLl", "getMTagSavedLl", "()Landroid/widget/LinearLayout;", "setMTagSavedLl", "(Landroid/widget/LinearLayout;)V", "selectedFilter", "isKycExpired", "Ljava/lang/Integer;", "getLabel", "label", "isSavingAccountHelpVisible", "isMoneyTransferFlowInvoked", "()Z", "getFilterTabArrays", "filterTabArrays", "getFilterTabArraysNonTranslated", "filterTabArraysNonTranslated", "isSearchActivity", "Companion", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PassbookSubwalletActivity extends BaseActivity implements BcXKTU, View.OnClickListener, AppBarLayout.N1vNRFSd, IJRAddMoneyHelperListener {
    private static final String BACK_STACK_POSTPAID_TAG = "postpaid_fragment";
    public static final String CLICKED_WALLET_ID = "clicked_wallet_id";
    public static final String EXTRA_SEND_TO_BANK = "extra_send_to_bank";
    public static final String EXTRA_TYPE = "extra_wallet_type";
    public static final String FORMATTER_TOTAL_AMOUNT = "##,##,##,##,##,##,##0.00";
    public static final String FRAG_DISPLAY_AMOUNT = "display_amount";
    public static final String FRAG_DISPLAY_NAME = "display_name";
    public static final String FRAG_POST_PAID_ITEM = "post_paid_item";
    public static final String FRAG_SUBWALLET_LIST = "subwallet-list";
    public static final String FRAG_UPI_DATA = "upi_data";
    private static final int KEY_ENTER_PASSCODE_FOR_SAVING_ACCOUNT = 101;
    private static final int KEY_SET_PASSCODE_FOR_SAVING_ACCOUNT = 102;
    private static final int REQUEST_CODE_SAVING_ACCOUNT_ADD_MONEY = 203;
    public static final String SCREEN_PASSBOOK = "/net/one97/paytm/passbook";
    private LinearLayout filterLayout;
    private int filterSelectedPostion;
    private LinearLayout foodwalletHeaderLayout;
    private int giftVoucherCount;
    private LinearLayout giftVoucherHeaderLayout;
    private int gtmKeyFrom;
    private CirclePageIndicator indicator;
    private boolean isFromCST;
    private Integer isKycExpired;
    private boolean isPasscodeAsked;
    private ImageView ivIssuerImage;
    private String kycState;
    private HlXaNTZF layoutSlideAnimationUtil;
    private LinearLayout llToolbarBalance;
    private LinearLayout llToolbarHeader;
    private String mAccountNumber;
    private Context mContext;
    private String mDisplayAmount;
    private String mDisplayName;
    private View mDivider;
    private ImageView mFilterActiveImv;
    private TextView mFilterTitleTv;
    private View mFilterView;
    private ImageView mHeaderLogo;
    private MenuItem mHelpMenuItem;
    private MenuItem mHowItWorkdBsInfo;
    private LinearLayout mLoaderLl;
    private Menu mMenu;
    private CJRP2BStatus mP2BStatus;
    private SbVH8J mPostPaidAccountObject;
    private FjpcyPCD mPresenter;
    private MenuItem mSearchMenuItem;
    private SearchView mSearchView;
    private LottieAnimationView mSendMoneyLoader;
    private View mSpendAnalyticsDividerView;
    private ArrayList<String> mTabList;
    private LinearLayout mTagSavedLl;
    private Toolbar mToolbar;
    private TextView mTvToolbarTitle;
    private final TextView mTvToolbarTitleTotalBalance;
    private TextView mTvToolbarTotalBalance;
    private TextView mTvWalletBalance;
    private LottieAnimationView mWalletLoaderView;
    private ArrayList<String> mWalletTabList;
    private int mWalletType;
    private LinearLayout multipleSubWalletLayout;
    private ViewPager multipleSubWalletPager;
    private RelativeLayout rlAddMoneyAavingAccountLayout;
    private RelativeLayout rlAddMoneyLayout;
    private RelativeLayout rlBuyGiftVoucher;
    private RelativeLayout rlDownloadSavingAccountStatement;
    private RelativeLayout rlDownloadStatement;
    private RelativeLayout rlDownloadStatementToll;
    private RelativeLayout rlManageTollTags;
    private RelativeLayout rlMoneyTransferLayout;
    private RelativeLayout rlRedeemGVLayout;
    private RelativeLayout rlSendMoneyLayout;
    private RelativeLayout rlViewSpendAnalytics;
    private LinearLayout savingAccountHeaderLayout;
    private String selectedFilter;
    private LinearLayout send_money_loader_ll;
    private final WhHljYR serializableExtra;
    private LinearLayout singleSubWalletLayout;
    private LinearLayout subWalletHeaderLayout;
    private LinearLayout tollHeaderLayout;
    private TextView toolbarHeaderTitle;
    private LinearLayout topHeaderLayout;
    private TextView tvFastagDownloadStatement;
    private TextView tvGiftVoucherCount;
    private TextView tvIssuedBy;
    private TextView tvNextTollBalance;
    private TextView tvRequestExpires;
    private TextView tvSavingAccountDownload;
    private TextView tvTitleText;
    private TextView tvWalletDownloadStatement;
    private WhHljYR userProfileDataModel;
    private String walletBalance;
    private String[] walletTabString = {SFMiYa.YOUR_ORDERS_ALL_LIST, "Paid", "Received", "Added", CJRConstants.TAB_ONHOLD};
    private String activityTitle = "";
    private CJRSubWallet mSubWalletData = new CJRSubWallet();
    private LinkedHashMap<String, Drawable> mMapSendReceiveBitmap = new LinkedHashMap<>();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements ZwLPSrZ.N1vNRFSd {
        public AAnYcst() {
        }

        @Override // com.paytmbank.walletnew.ZwLPSrZ.N1vNRFSd
        public void a(int i10) {
            String string;
            Nk7OP nk7OPEszJ2B0a;
            PassbookSubwalletActivity passbookSubwalletActivity = PassbookSubwalletActivity.this;
            ArrayList arrayList = passbookSubwalletActivity.mTabList;
            Intrinsics.checkNotNull(arrayList);
            Object obj = arrayList.get(i10);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            passbookSubwalletActivity.sendFilterSelectedGAEvent((String) obj);
            if (PassbookSubwalletActivity.this.getFilterTabArraysNonTranslated().length < i10 + 1) {
                return;
            }
            String str = PassbookSubwalletActivity.this.getFilterTabArraysNonTranslated()[i10];
            PassbookSubwalletActivity passbookSubwalletActivity2 = PassbookSubwalletActivity.this;
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String upperCase = str.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            passbookSubwalletActivity2.selectedFilter = StringsKt.replace$default(upperCase, " ", "_", false, 4, (Object) null);
            int i11 = PassbookSubwalletActivity.this.mWalletType;
            PassbookType passbookType = PassbookType.GIFT_VOUCHER;
            if (i11 == passbookType.getValue() && StringsKt.equals(PassbookSubwalletActivity.this.selectedFilter, "Purchased", true)) {
                PassbookSubwalletActivity.this.selectedFilter = SFMiYa.TYPE_DIGITAL_GOLD_ADDED;
            }
            int i12 = PassbookSubwalletActivity.this.mWalletType;
            PassbookType passbookType2 = PassbookType.SAVINGS_ACCOUNT;
            if (i12 != passbookType2.getValue()) {
                PassbookSubwalletActivity.this.loadWalletFragment();
            }
            if (i10 == 0) {
                string = PassbookSubwalletActivity.this.getString(KOcix7AQ.wallet_passbook_wallet_recent);
                Intrinsics.checkNotNull(string);
            } else {
                String string2 = PassbookSubwalletActivity.this.getString(KOcix7AQ.wallet_passbook_recently);
                ArrayList arrayList2 = PassbookSubwalletActivity.this.mTabList;
                Intrinsics.checkNotNull(arrayList2);
                string = string2 + " " + arrayList2.get(i10);
            }
            PassbookSubwalletActivity.this.filterSelectedPostion = i10;
            PassbookSubwalletActivity passbookSubwalletActivity3 = PassbookSubwalletActivity.this;
            new HdNpBP(passbookSubwalletActivity3, passbookSubwalletActivity3.mFilterTitleTv).eszJ2B0a(string);
            if (PassbookSubwalletActivity.this.mWalletType != passbookType2.getValue()) {
                Nk7OP.Companion mY3jR = Nk7OP.INSTANCE;
                if (mY3jR.eszJ2B0a() != null && (nk7OPEszJ2B0a = mY3jR.eszJ2B0a()) != null) {
                    ArrayList arrayList3 = PassbookSubwalletActivity.this.mWalletTabList;
                    Intrinsics.checkNotNull(arrayList3);
                    nk7OPEszJ2B0a.wPmIc((String) arrayList3.get(i10));
                }
            }
            ImageView imageView = PassbookSubwalletActivity.this.mFilterActiveImv;
            Intrinsics.checkNotNull(imageView);
            imageView.setVisibility(i10 == 0 ? 8 : 0);
            if (PassbookSubwalletActivity.this.mWalletType == passbookType.getValue()) {
                PassbookSubwalletActivity passbookSubwalletActivity4 = PassbookSubwalletActivity.this;
                ArrayList arrayList4 = passbookSubwalletActivity4.mTabList;
                Intrinsics.checkNotNull(arrayList4);
                Object obj2 = arrayList4.get(i10);
                Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                passbookSubwalletActivity4.gaTrackingForGV((String) obj2);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements DialogInterface.OnShowListener {
        @Override // android.content.DialogInterface.OnShowListener
        public void onShow(DialogInterface dialogInterface) {
            Intrinsics.checkNotNullParameter(dialogInterface, YiyAhAFssd.AIXU);
            View viewFindViewById = ((BottomSheetDialog) dialogInterface).findViewById(W7Cnq5.design_bottom_sheet);
            Intrinsics.checkNotNull(viewFindViewById);
            BottomSheetBehavior.from((FrameLayout) viewFindViewById).setState(3);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements KYCInfoListener {
        public MY3jR() {
        }

        @Override // com.paytmbank.walletnew.utils.KYCInfoListener
        public void getIsKycExpired(Integer num) {
            PassbookSubwalletActivity.this.isKycExpired = num;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements DialogInterface.OnDismissListener {
        public final /* synthetic */ BottomSheetBehavior njNibPNp;

        public N1vNRFSd(BottomSheetBehavior bottomSheetBehavior) {
            this.njNibPNp = bottomSheetBehavior;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            this.njNibPNp.setState(4);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements DialogInterface.OnDismissListener {
        public final /* synthetic */ BottomSheetBehavior njNibPNp;

        public RFQ3AA8(BottomSheetBehavior bottomSheetBehavior) {
            this.njNibPNp = bottomSheetBehavior;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            this.njNibPNp.setState(4);
        }
    }

    private final void RequestFetchbalanceApi() {
        FjpcyPCD fjpcyPCD;
        if (this.mWalletType == PassbookType.SAVINGS_ACCOUNT.getValue()) {
            FjpcyPCD fjpcyPCD2 = this.mPresenter;
            if (fjpcyPCD2 != null) {
                fjpcyPCD2.aXYSYCVY();
                return;
            }
            return;
        }
        if (this.mWalletType != PassbookType.PAYTM_POSTPAID.getValue()) {
            if (this.isFromCST || (fjpcyPCD = this.mPresenter) == null) {
                return;
            }
            fjpcyPCD.uTIfLNK0();
            return;
        }
        if (this.userProfileDataModel != null) {
            onPostPaidLocalResponse();
            return;
        }
        FjpcyPCD fjpcyPCD3 = this.mPresenter;
        if (fjpcyPCD3 != null) {
            fjpcyPCD3.uYRSwDm();
        }
    }

    private final void addMoneyClickedEvent() {
        F2eIDhA8.ivfTYNl(this, "passbook_wallet", "passbook_wallet_add_money_clicked", null, null, "/passbook/wallet/");
    }

    private final void checkDeepLinking() {
        RelativeLayout relativeLayout;
        try {
            if (getIntent().getSerializableExtra("extra_home_data") != null) {
                Object objEszJ2B0a = F2eIDhA8.eszJ2B0a(getIntent().getSerializableExtra("extra_home_data"), CJRHomePageItem.class);
                Intrinsics.checkNotNullExpressionValue(objEszJ2B0a, "convertObject(...)");
                if (!TextUtils.isEmpty(XrElQq.rtsRj.vZVj6pRS(((CJRHomePageItem) objEszJ2B0a).getPushFeatureType()))) {
                    Intent intent = getIntent();
                    Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
                    handleTransferToBankClick(intent);
                }
            }
        } catch (Exception unused) {
        }
        if (this.mWalletType == PassbookType.PAYTM_WALLET.getValue() && getIntent().getBooleanExtra(EXTRA_SEND_TO_BANK, false) && (relativeLayout = this.rlSendMoneyLayout) != null) {
            relativeLayout.performClick();
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005b  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:71:? A[RETURN, SYNTHETIC] */
    private final void checkToDisableAddMoney() {
        String[] strArr;
        RelativeLayout relativeLayout;
        List<String> listSplit;
        List listEmptyList;
        String addMoneyPassbookHide = PassbookHelper.getImplListener().getAddMoneyPassbookHide(this);
        if (IJQvNt.aXYSYCVY(addMoneyPassbookHide)) {
            return;
        }
        if (addMoneyPassbookHide == null || (listSplit = new Regex(",").split(addMoneyPassbookHide, 0)) == null) {
            strArr = null;
        } else {
            if (listSplit.isEmpty()) {
                listEmptyList = CollectionsKt.emptyList();
                break;
            }
            ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    if (listIterator.previous().length() != 0) {
                        listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                        break;
                    }
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                    break;
                }
            }
            if (listEmptyList != null) {
                strArr = (String[]) listEmptyList.toArray(new String[0]);
            } else {
                strArr = null;
            }
        }
        Intrinsics.checkNotNull(strArr);
        for (String str : strArr) {
            if (!Intrinsics.areEqual("no_kyc", str)) {
                if (Intrinsics.areEqual("min_kyc", str)) {
                    if (PassbookHelper.getImplListener().getKYCUserStatus(this) != 0 || !PassbookHelper.getImplListener().getIsMinKyc(this)) {
                        return;
                    }
                } else if (Intrinsics.areEqual("no_kyc_expired", str)) {
                    Integer num = this.isKycExpired;
                    if (num == null || num.intValue() != 1) {
                    }
                } else if (!Intrinsics.areEqual("full_kyc", str) || PassbookHelper.getImplListener().getKYCUserStatus(this) != 1) {
                }
                relativeLayout = this.rlAddMoneyLayout;
                if (relativeLayout != null) {
                    relativeLayout.setVisibility(8);
                    return;
                }
                return;
            }
            if (PassbookHelper.getImplListener().getKYCUserStatus(this) == 0 && !PassbookHelper.getImplListener().getIsMinKyc(this)) {
                relativeLayout = this.rlAddMoneyLayout;
                if (relativeLayout != null) {
                    relativeLayout.setVisibility(8);
                    return;
                }
                return;
            }
        }
    }

    private final void checkToDisableSpendAnalytics() {
        if (PassbookHelper.getImplListener().getBooleanFromGTM(CJRConstants.PASS_GTM_KEY_SPEND_ANALYTICS_ENABLED_NEW, true)) {
            View view = this.mSpendAnalyticsDividerView;
            Intrinsics.checkNotNull(view);
            view.setVisibility(0);
            RelativeLayout relativeLayout = this.rlViewSpendAnalytics;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
                return;
            }
            return;
        }
        View view2 = this.mSpendAnalyticsDividerView;
        Intrinsics.checkNotNull(view2);
        view2.setVisibility(8);
        RelativeLayout relativeLayout2 = this.rlViewSpendAnalytics;
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void gaTrackingForGV(String tabName) {
        F2eIDhA8.zDWsfFRp(this, "gift_voucher", "passbook_gv_filter_selected", tabName, null, null, "/passbook/gift-voucher", "WALLET");
    }

    private final int getDefaultSelection(ArrayList<CJRSubWallet> cjrSubWallets) {
        int intExtra = getIntent().getIntExtra("clicked_wallet_id", -1);
        int size = cjrSubWallets.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (cjrSubWallets.get(i10).getMId() == intExtra) {
                return i10;
            }
        }
        return 0;
    }

    private final String[] getFilterTabArrays() {
        if (this.mWalletType == PassbookType.GIFT_VOUCHER.getValue()) {
            String[] stringArray = getResources().getStringArray(OSWQdga.wallet_passbook_tabs_gift_voucher);
            Intrinsics.checkNotNull(stringArray);
            return stringArray;
        }
        if (this.mWalletType == PassbookType.SAVINGS_ACCOUNT.getValue()) {
            String[] stringArray2 = getResources().getStringArray(OSWQdga.wallet_passbook_saving_account_tabs);
            Intrinsics.checkNotNull(stringArray2);
            return stringArray2;
        }
        String[] stringArray3 = getResources().getStringArray(OSWQdga.wallet_passbook_tabs);
        Intrinsics.checkNotNull(stringArray3);
        return stringArray3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String[] getFilterTabArraysNonTranslated() {
        if (this.mWalletType == PassbookType.GIFT_VOUCHER.getValue()) {
            String[] stringArray = getApplication().getResources().getStringArray(OSWQdga.wallet_passbook_tabs_gift_voucher);
            Intrinsics.checkNotNull(stringArray);
            return stringArray;
        }
        if (this.mWalletType == PassbookType.SAVINGS_ACCOUNT.getValue()) {
            String[] stringArray2 = getApplication().getResources().getStringArray(OSWQdga.wallet_passbook_saving_account_tabs);
            Intrinsics.checkNotNull(stringArray2);
            return stringArray2;
        }
        String[] stringArray3 = getApplication().getResources().getStringArray(OSWQdga.wallet_passbook_tabs);
        Intrinsics.checkNotNull(stringArray3);
        return stringArray3;
    }

    private final String getKycStateMapping(String kycstate) {
        for (CJRConstants.MY3jR mY3jR : CJRConstants.MY3jR.values()) {
            if (kycstate != null) {
                throw null;
            }
        }
        return "";
    }

    private final CJRSubWallet getSubWalletDataFromList(ArrayList<CJRSubWallet> subWalletList, int type) {
        HashMap map = new HashMap();
        int size = subWalletList.size();
        for (int i10 = 0; i10 < size; i10++) {
            CJRSubWallet cJRSubWallet = subWalletList.get(i10);
            Intrinsics.checkNotNullExpressionValue(cJRSubWallet, "get(...)");
            CJRSubWallet cJRSubWallet2 = cJRSubWallet;
            MultiSubWallet multiSubWallet = map.containsKey(Integer.valueOf(cJRSubWallet2.getMSubWalletType())) ? (MultiSubWallet) map.get(Integer.valueOf(cJRSubWallet2.getMSubWalletType())) : new MultiSubWallet(cJRSubWallet2.getMSubWalletType(), false);
            if (multiSubWallet != null) {
                multiSubWallet.addSubWallet(cJRSubWallet2);
            }
            map.put(Integer.valueOf(cJRSubWallet2.getMSubWalletType()), multiSubWallet);
        }
        return (MultiSubWallet) map.get(Integer.valueOf(type));
    }

    private final void handleException(PBNetworkCustomError error) {
        try {
            if (isFinishing()) {
                return;
            }
            if (error.getStatusCode() == 404 || error.getStatusCode() == 400 || error.getStatusCode() == 503) {
                String string = getResources().getString(KOcix7AQ.wallet_passbook_message_400);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = getResources().getString(KOcix7AQ.wallet_passbook_title_400);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                Lx1jI.vX83xAS8(this, string2, string);
            }
        } catch (Exception unused) {
        }
    }

    private final void handleP2BStatusResponse() {
        if (isFinishing()) {
            return;
        }
        CJRP2BStatus cJRP2BStatus = this.mP2BStatus;
        if (cJRP2BStatus != null) {
            Intrinsics.checkNotNull(cJRP2BStatus);
            if (cJRP2BStatus.getResponse() != null) {
                CJRP2BStatus cJRP2BStatus2 = this.mP2BStatus;
                Intrinsics.checkNotNull(cJRP2BStatus2);
                if (cJRP2BStatus2.getResponse().a()) {
                    handleTransferToBankClick();
                    return;
                }
            }
        }
        String cSTHelpineCallingNumber = PassbookHelper.getImplListener().getCSTHelpineCallingNumber(this);
        if (TextUtils.isEmpty(cSTHelpineCallingNumber)) {
            cSTHelpineCallingNumber = "0120 3888 388";
        }
        String str = cSTHelpineCallingNumber;
        String string = getString(KOcix7AQ.wallet_passbook_help_text_send_to_bnk_err, str != null ? StringsKt.replace$default(str, " ", "", false, 4, (Object) null) : null, str);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Spanned spannedFromHtml = Html.fromHtml(string);
        Intrinsics.checkNotNullExpressionValue(spannedFromHtml, "fromHtml(...)");
        openTutorialMessageDialog(spannedFromHtml);
    }

    private final void handlePpbBalanceInfoIcon() {
        if (getIntent().getStringExtra(CJRConstants.EXTRA_TOTAL_BALANCE) != null) {
            TextView textView = this.tvTitleText;
            if (textView != null) {
                textView.setCompoundDrawablesWithIntrinsicBounds(0, 0, VxC6IxVA.wallet_pass_info, 0);
            }
            TextView textView2 = this.tvTitleText;
            if (textView2 != null) {
                textView2.setCompoundDrawablePadding(10);
            }
            TextView textView3 = this.tvTitleText;
            if (textView3 != null) {
                textView3.setOnClickListener(this);
            }
        }
    }

    private final void handleTransferToBankClick() {
        if (!Lx1jI.eGN7m5(this)) {
            Toast.makeText(this, getResources().getString(KOcix7AQ.wallet_passbook_err_nonetwork_msg), 1).show();
            return;
        }
        try {
            if (getIntent().getSerializableExtra("extra_home_data") != null) {
                Object objEszJ2B0a = F2eIDhA8.eszJ2B0a(getIntent().getSerializableExtra("extra_home_data"), CJRHomePageItem.class);
                Intrinsics.checkNotNullExpressionValue(objEszJ2B0a, "convertObject(...)");
                CJRHomePageItem cJRHomePageItem = (CJRHomePageItem) objEszJ2B0a;
                if (Intrinsics.areEqual("wallet_to_ppb", cJRHomePageItem.getPushFeatureType())) {
                    openP2BScreen();
                    return;
                } else if (Intrinsics.areEqual("cash_ledger", cJRHomePageItem.getPushFeatureType())) {
                    return;
                }
            }
        } catch (Exception unused) {
        }
        openP2BScreen();
    }

    private final boolean isGvPurchaseEnable(String walletGrade) {
        List listEmptyList;
        String giftVoucherPurchaseEnable = PassbookHelper.getImplListener().getGiftVoucherPurchaseEnable(this);
        if (giftVoucherPurchaseEnable == null) {
            giftVoucherPurchaseEnable = "";
        }
        if (IJQvNt.aXYSYCVY(giftVoucherPurchaseEnable)) {
            return false;
        }
        List<String> listSplit = new Regex(",").split(giftVoucherPurchaseEnable, 0);
        if (listSplit.isEmpty()) {
            listEmptyList = CollectionsKt.emptyList();
            break;
        }
        ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                listEmptyList = CollectionsKt.emptyList();
                break;
            }
            if (listIterator.previous().length() != 0) {
                listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                break;
            }
        }
        for (String str : (String[]) listEmptyList.toArray(new String[0])) {
            if (StringsKt.equals(str, walletGrade, true)) {
                return true;
            }
        }
        return false;
    }

    private final boolean isMoneyTransferFlowInvoked() {
        try {
            return PassbookHelper.getImplListener().getP2BMoneyTransferStatus(this);
        } catch (Exception unused) {
            return false;
        }
    }

    private final String isSavingAccountHelpVisible() {
        try {
            String savingAccountHelpVisible = PassbookHelper.getImplListener().getSavingAccountHelpVisible(this);
            return savingAccountHelpVisible == null ? "" : savingAccountHelpVisible;
        } catch (Exception unused) {
            return "";
        }
    }

    private final void learnMoreClickedEvent() {
        try {
            HashMap map = new HashMap();
            map.put("new_wallet_screen_type", CJRConstants.GTM_EVENT_NEW_PASSBOOK_SCREEN);
            map.put("vertical_name", "WALLET");
            LzJQZf.aXYSYCVY("new_wallet_passbook_learn_more_clicked", map, this);
        } catch (Exception unused) {
            String str = Lx1jI.eszJ2B0a;
        }
    }

    private final void logPulseViewEvent() {
        String str;
        if (StringsKt.equals(this.mDisplayName, "fastag", true)) {
            str = "/uth_passbook_myaccounts/fastag_wallet";
        } else {
            String str2 = this.mDisplayName;
            Intrinsics.checkNotNull(str2);
            String strReplace$default = StringsKt.replace$default(StringsKt.replace$default(str2, " ", "_", false, 4, (Object) null), Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, "_", false, 4, (Object) null);
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = strReplace$default.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            str = "/uth_passbook_myaccounts/" + lowerCase;
        }
        PassbookHelper.getImplListener().sendOpenScreenWithDeviceInfoWST(str, "WALLET", this);
    }

    private final void manageTollEvent() {
        HashMap map = new HashMap();
        map.put("event_category", "wallet_passbook_toll");
        map.put("event_action", "manage_toll_tags_clicked");
        map.put("screenName", "passbook screen");
        map.put("vertical_name", "WALLET");
        PassbookHelper.getImplListener().sendCustomEventWithMap("custom_event", map, getApplicationContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBankSummryResponseEroor$lambda$1(PassbookSubwalletActivity passbookSubwalletActivity, DialogInterface dialogInterface, int i10) {
        FjpcyPCD fjpcyPCD = passbookSubwalletActivity.mPresenter;
        if (fjpcyPCD != null) {
            fjpcyPCD.osx7Pl0E(passbookSubwalletActivity.mAccountNumber);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(PassbookSubwalletActivity passbookSubwalletActivity, View view) {
        LinearLayout linearLayout = passbookSubwalletActivity.mTagSavedLl;
        Intrinsics.checkNotNull(linearLayout);
        linearLayout.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPostPaidResponseEroor$lambda$2(PassbookSubwalletActivity passbookSubwalletActivity, DialogInterface dialogInterface, int i10) {
        FjpcyPCD fjpcyPCD = passbookSubwalletActivity.mPresenter;
        if (fjpcyPCD != null) {
            fjpcyPCD.uYRSwDm();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSetToolbar$lambda$8(PassbookSubwalletActivity passbookSubwalletActivity) {
        View view;
        Sequence sequenceAXYSYCVY;
        Object next;
        Toolbar toolbar = passbookSubwalletActivity.mToolbar;
        if (toolbar == null || (sequenceAXYSYCVY = D4KLUvX.aXYSYCVY(toolbar)) == null) {
            view = null;
        } else {
            Iterator it2 = sequenceAXYSYCVY.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!(((View) next) instanceof ImageButton));
            view = (View) next;
        }
        ImageButton imageButton = view instanceof ImageButton ? (ImageButton) view : null;
        if (imageButton != null) {
            UyXz6Ev.eszJ2B0a(imageButton, passbookSubwalletActivity.getString(KOcix7AQ.pb_wallet_accessibility_wallet_landing_back_button_desc), passbookSubwalletActivity.getString(KOcix7AQ.pb_wallet_accessibility_wallet_landing_back_button_action));
        }
    }

    private final void openManageFastag() {
        String stringFromGTM = PassbookHelper.getImplListener().getStringFromGTM(CJRConstants.PASS_MANAGE_FASTAG_DEEPLINK_KEY);
        if (TextUtils.isEmpty(stringFromGTM)) {
            return;
        }
        PassbookHelper.getImplListener().fireDeeplink(stringFromGTM, this);
    }

    private final void openP2BScreen() {
        Intent intentOpenAJRTransferToBankActivityClass = PassbookHelper.getImplListener().openAJRTransferToBankActivityClass(this, this.mP2BStatus);
        if (isFinishing() || intentOpenAJRTransferToBankActivityClass == null) {
            return;
        }
        startActivityForResult(intentOpenAJRTransferToBankActivityClass, 127);
    }

    private final void openTutorialMessageDialog(Spanned message) {
        View viewInflate = getLayoutInflater().inflate(UpCEL.wallet_pass_layout_passbook_preauth_overlay, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        final BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(this);
        bottomSheetDialog.setContentView(viewInflate);
        Object parent = viewInflate.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from((View) parent);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
        bottomSheetDialog.setOnDismissListener(new RFQ3AA8(bottomSheetBehaviorFrom));
        bottomSheetBehaviorFrom.setState(3);
        bottomSheetDialog.show();
        View viewFindViewById = viewInflate.findViewById(IN53Wicu.added_msg);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        textView.setText(message);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        viewInflate.findViewById(IN53Wicu.passbooksendtobank_okgotit_tv).setOnClickListener(new View.OnClickListener() { // from class: h9.U080F
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                bottomSheetDialog.dismiss();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendFilterSelectedGAEvent(String filterName) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        int i10 = this.mWalletType;
        if (i10 == -1) {
            return;
        }
        if (i10 == PassbookType.TOLL.getValue()) {
            str4 = "passbook_fastag_wallet";
            str5 = "fastag_wallet_passbook_filter_applied";
            str6 = "/passbook/fastag-wallet";
        } else if (this.mWalletType == PassbookType.FOOD_WALLET.getValue()) {
            str4 = "passbook_food_wallet";
            str5 = "food_wallet_passbook_filter_applied";
            str6 = "/passbook/food-wallet";
        } else if (this.mWalletType == PassbookType.GIFT_CARDS.getValue()) {
            str4 = "passbook_gift_wallet";
            str5 = "gift_wallet_passbook_filter_applied";
            str6 = "/passbook/gift-wallet";
        } else {
            if (this.mWalletType != PassbookType.SAVINGS_ACCOUNT.getValue()) {
                if (this.mWalletType == PassbookType.PAYTM_WALLET.getValue()) {
                    str4 = "passbook_wallet";
                    str5 = "wallet_passbook_applied";
                    str6 = "/passbook/wallet";
                } else {
                    str = null;
                    str2 = null;
                    str3 = null;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(filterName);
                F2eIDhA8.ivfTYNl(this, str, str2, arrayList, null, str3);
            }
            str4 = "passbook_ppb";
            str5 = "ppb_passbook_filter_applied";
            str6 = "/passbook/ppb";
        }
        str2 = str5;
        str3 = str6;
        str = str4;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(filterName);
        F2eIDhA8.ivfTYNl(this, str, str2, arrayList2, null, str3);
    }

    private final void sendMoneyClickedEvent() {
        F2eIDhA8.ivfTYNl(this, "passbook_wallet", "passbook_wallet_send_money_clicked", null, null, "/passbook/wallet/");
    }

    private final void sendNewWalletPassbookDateSelectorClicked() {
        try {
            HashMap map = new HashMap();
            map.put("new_wallet_screen_type", CJRConstants.GTM_EVENT_NEW_PASSBOOK_SCREEN);
            map.put("vertical_name", "WALLET");
            LzJQZf.aXYSYCVY("new_wallet_passbook_date_selector_clicked", map, this);
        } catch (Exception unused) {
        }
    }

    private final void sendPassbookSearchClickEvent() {
        try {
            HashMap map = new HashMap();
            map.put("screenName", SCREEN_PASSBOOK);
            map.put("vertical_name", "WALLET");
            LzJQZf.aXYSYCVY("wallet_passbook_search_clicked", map, this);
        } catch (Exception unused) {
        }
    }

    private final void sendPassbookSearchClickNewEvent() {
        try {
            HashMap map = new HashMap();
            map.put("new_wallet_screen_type", CJRConstants.GTM_EVENT_NEW_PASSBOOK_SCREEN);
            map.put("vertical_name", "WALLET");
            LzJQZf.aXYSYCVY("new_wallet_passbook_search_clicked", map, this);
        } catch (Exception unused) {
        }
    }

    private final void sendPassbookSearchGAEvent() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        if (this.mWalletType == PassbookType.TOLL.getValue()) {
            str4 = "passbook_fastag_wallet";
            str5 = "fastag_wallet_passbook_search_clicked";
            str6 = "/passbook/fastag-wallet";
        } else if (this.mWalletType == PassbookType.FOOD_WALLET.getValue()) {
            str4 = "passbook_food_wallet";
            str5 = "food_wallet_passbook_search_clicked";
            str6 = "/passbook/food-wallet";
        } else {
            if (this.mWalletType != PassbookType.GIFT_CARDS.getValue()) {
                if (this.mWalletType == PassbookType.PAYTM_WALLET.getValue()) {
                    str4 = "passbook_wallet";
                    str5 = "wallet_passbook_search_clicked";
                    str6 = "/passbook/wallet";
                } else {
                    str = null;
                    str2 = null;
                    str3 = null;
                }
                F2eIDhA8.ivfTYNl(this, str, str2, null, null, str3);
            }
            str4 = "passbook_gift_wallet";
            str5 = "gift_wallet_passbook_search_clicked";
            str6 = "/passbook/gift-wallet";
        }
        str2 = str5;
        str3 = str6;
        str = str4;
        F2eIDhA8.ivfTYNl(this, str, str2, null, null, str3);
    }

    private final void sendWalletPassbookDateSelectorClicked() {
        try {
            HashMap map = new HashMap();
            map.put("screenName", SCREEN_PASSBOOK);
            map.put("vertical_name", "WALLET");
            LzJQZf.aXYSYCVY("wallet_passbook_date_selector_clicked", map, this);
        } catch (Exception unused) {
        }
    }

    private final void setFilterGaEvent() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        int i10 = this.mWalletType;
        if (i10 == -1) {
            return;
        }
        if (i10 != PassbookType.TOLL.getValue()) {
            if (this.mWalletType != PassbookType.FOOD_WALLET.getValue()) {
                if (this.mWalletType == PassbookType.GIFT_CARDS.getValue()) {
                    str3 = "gift wallet";
                    str4 = "/passbook/gift-wallet";
                    str = "passbook";
                    str2 = str;
                } else if (this.mWalletType == PassbookType.SAVINGS_ACCOUNT.getValue()) {
                    str7 = "passbook_ppb";
                    str8 = "ppb_passbook_filter_clicked";
                    str9 = "/passbook/ppb";
                } else if (this.mWalletType == PassbookType.PAYTM_WALLET.getValue()) {
                    str7 = "passbook_wallet";
                    str8 = "wallet_passbook_filter_clicked";
                    str9 = "/passbook/wallet";
                } else if (this.mWalletType == PassbookType.GIFT_VOUCHER.getValue()) {
                    str5 = "/passbook/gift-voucher";
                    str6 = "gift voucher";
                } else if (this.mWalletType == PassbookType.ALLOWALANCE_WALLET.getValue()) {
                    str5 = "/passbook/allowance-wallet";
                    str6 = "allowance wallet";
                } else {
                    str = null;
                    str2 = null;
                    str3 = null;
                    str4 = null;
                }
                PassbookHelper.getImplListener().sendCustomGTMEvents(this, str, str2, str3, "", str4, "WALLET");
            }
            str5 = "/passbook/food-wallet";
            str6 = "food wallet";
            str3 = str6;
            str4 = str5;
            str2 = "filter_clicked";
            str = "passbook";
            PassbookHelper.getImplListener().sendCustomGTMEvents(this, str, str2, str3, "", str4, "WALLET");
        }
        str7 = "passbook_fastag_wallet";
        str8 = "_fastag_wallet_passbook_filter_clicked";
        str9 = "/passbook/fastag-wallet";
        str = str7;
        str2 = str8;
        str3 = null;
        str4 = str9;
        PassbookHelper.getImplListener().sendCustomGTMEvents(this, str, str2, str3, "", str4, "WALLET");
    }

    private final void setPostPaidData(WhHljYR mUserProfileDataModel) {
        if (mUserProfileDataModel == null || mUserProfileDataModel.getAccounts() == null) {
            return;
        }
        SbVH8J[] accounts = mUserProfileDataModel.getAccounts();
        Intrinsics.checkNotNull(accounts);
        if (accounts.length > 0) {
            SbVH8J[] accounts2 = mUserProfileDataModel.getAccounts();
            Intrinsics.checkNotNull(accounts2);
            int length = accounts2.length;
            for (int i10 = 0; i10 < length; i10++) {
                SbVH8J[] accounts3 = mUserProfileDataModel.getAccounts();
                Intrinsics.checkNotNull(accounts3);
                if (accounts3[i10].getIsUserEligible()) {
                    SbVH8J[] accounts4 = mUserProfileDataModel.getAccounts();
                    Intrinsics.checkNotNull(accounts4);
                    this.mPostPaidAccountObject = accounts4[i10];
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showKnowMoreDialog$lambda$14(Context context, View view) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(P2bListenerProvider.INSTANCE.getP2bInteractionListener().getFastTagURL()));
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showKnowMoreDialog$lambda$16(BottomSheetDialog bottomSheetDialog, PassbookSubwalletActivity passbookSubwalletActivity, int i10, Context context, View view) {
        String fastTagURL;
        bottomSheetDialog.cancel();
        passbookSubwalletActivity.learnMoreClickedEvent();
        if (i10 != PassbookType.FIXED_DEPOSIT.getValue() ? !(i10 != PassbookType.FOOD_WALLET.getValue() ? i10 != PassbookType.GIFT_VOUCHER.getValue() ? i10 != PassbookType.LOYALTY_WALLET.getValue() ? i10 != PassbookType.GIFT_CARDS.getValue() && i10 == PassbookType.TOLL.getValue() && (fastTagURL = P2bListenerProvider.INSTANCE.getP2bInteractionListener().getFastTagURL()) != null : (fastTagURL = P2bListenerProvider.INSTANCE.getP2bInteractionListener().getAboutLoyaltyPointURL()) != null : (fastTagURL = P2bListenerProvider.INSTANCE.getP2bInteractionListener().getAboutGiftVouchers()) != null : (fastTagURL = P2bListenerProvider.INSTANCE.getP2bInteractionListener().getFoodWalletURL()) != null) : (fastTagURL = P2bListenerProvider.INSTANCE.getP2bInteractionListener().getKnowMoreFixedURL()) == null) {
            fastTagURL = "";
        }
        PassbookHelper.getImplListener().openWebViewActivity(context, fastTagURL, "");
    }

    private final void sortListData(ArrayList<CJRSubWallet> cjrSubWallets) {
        final Function2 function2 = new Function2() { // from class: h9.JQAVH
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(PassbookSubwalletActivity.sortListData$lambda$9((CJRSubWallet) obj, (CJRSubWallet) obj2));
            }
        };
        Collections.sort(cjrSubWallets, new Comparator() { // from class: h9.Lx1jI
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return PassbookSubwalletActivity.sortListData$lambda$10(function2, obj, obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int sortListData$lambda$10(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int sortListData$lambda$9(CJRSubWallet o10, CJRSubWallet o11) {
        Intrinsics.checkNotNullParameter(o10, "o1");
        Intrinsics.checkNotNullParameter(o11, "o2");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-MM-yyy", Locale.US);
        try {
            return (int) (simpleDateFormat.parse(o11.getMExpiry()).getTime() - simpleDateFormat.parse(o10.getMExpiry()).getTime());
        } catch (Exception unused) {
            return 0;
        }
    }

    private final void updateBankBalanceIfPasscodeAsked(int requestCode, int resultCode, Intent data) {
        if (this.isPasscodeAsked) {
            if (TextUtils.isEmpty(this.mAccountNumber)) {
                FjpcyPCD fjpcyPCD = this.mPresenter;
                if (fjpcyPCD != null) {
                    fjpcyPCD.aXYSYCVY();
                }
            } else {
                FjpcyPCD fjpcyPCD2 = this.mPresenter;
                if (fjpcyPCD2 != null) {
                    fjpcyPCD2.osx7Pl0E(this.mAccountNumber);
                }
            }
        }
        Fragment fragmentYRhi0ouT = getSupportFragmentManager().yRhi0ouT(IN53Wicu.sub_wallet_container);
        if (fragmentYRhi0ouT != null) {
            fragmentYRhi0ouT.onActivityResult(requestCode, resultCode, data);
        }
    }

    private final void updateGVCount() {
        if (this.giftVoucherCount <= 0) {
            TextView textView = this.tvGiftVoucherCount;
            if (textView != null) {
                textView.setVisibility(8);
            }
            RelativeLayout relativeLayout = this.rlRedeemGVLayout;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
            }
            View view = this.mDivider;
            Intrinsics.checkNotNull(view);
            view.setVisibility(8);
            return;
        }
        TextView textView2 = this.tvGiftVoucherCount;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        TextView textView3 = this.tvGiftVoucherCount;
        if (textView3 != null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = getString(KOcix7AQ.wallet_passbook_gv_count);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            int i10 = this.giftVoucherCount;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(i10);
            String str = String.format(string, Arrays.copyOf(new Object[]{sb2.toString()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView3.setText(str);
        }
        RelativeLayout relativeLayout2 = this.rlRedeemGVLayout;
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(0);
        }
        RelativeLayout relativeLayout3 = this.rlBuyGiftVoucher;
        if (relativeLayout3 == null || relativeLayout3.getVisibility() != 0) {
            return;
        }
        View view2 = this.mDivider;
        Intrinsics.checkNotNull(view2);
        view2.setVisibility(0);
    }

    private final void updateIssuerMetaData() {
        ArrayList<CJRSubWallet> subWalletList;
        if (getIntent().getBooleanExtra("isOpenFromNewPassbook", false)) {
            updateIssuermetadataForNewPassbook();
            return;
        }
        CJRSubWallet cJRSubWallet = this.mSubWalletData;
        if (cJRSubWallet instanceof MultiSubWallet) {
            MultiSubWallet multiSubWallet = (MultiSubWallet) cJRSubWallet;
            if ((multiSubWallet != null ? multiSubWallet.getSubWalletList() : null) != null) {
                MultiSubWallet multiSubWallet2 = (MultiSubWallet) this.mSubWalletData;
                Integer numValueOf = (multiSubWallet2 == null || (subWalletList = multiSubWallet2.getSubWalletList()) == null) ? null : Integer.valueOf(subWalletList.size());
                Intrinsics.checkNotNull(numValueOf);
                if (numValueOf.intValue() > 1) {
                    LinearLayout linearLayout = this.singleSubWalletLayout;
                    if (linearLayout != null) {
                        linearLayout.setVisibility(8);
                    }
                    LinearLayout linearLayout2 = this.multipleSubWalletLayout;
                    if (linearLayout2 != null) {
                        linearLayout2.setVisibility(0);
                    }
                    MultiSubWallet multiSubWallet3 = (MultiSubWallet) this.mSubWalletData;
                    ArrayList<CJRSubWallet> subWalletList2 = multiSubWallet3 != null ? multiSubWallet3.getSubWalletList() : null;
                    sortListData(subWalletList2);
                    Pjwub pjwub = new Pjwub(this, subWalletList2);
                    ViewPager viewPager = this.multipleSubWalletPager;
                    if (viewPager != null) {
                        viewPager.setAdapter(pjwub);
                    }
                    CirclePageIndicator circlePageIndicator = this.indicator;
                    Intrinsics.checkNotNull(circlePageIndicator);
                    circlePageIndicator.setViewPager(this.multipleSubWalletPager);
                    Intrinsics.checkNotNull(subWalletList2);
                    int defaultSelection = getDefaultSelection(subWalletList2);
                    ViewPager viewPager2 = this.multipleSubWalletPager;
                    if (viewPager2 != null) {
                        viewPager2.setCurrentItem(defaultSelection, true);
                    }
                    MultiSubWallet multiSubWallet4 = (MultiSubWallet) this.mSubWalletData;
                    Intrinsics.checkNotNull(multiSubWallet4);
                    DecimalFormat decimalFormat = new DecimalFormat(F2eIDhA8.aXYSYCVY(multiSubWallet4.getMBalance()), DecimalFormatSymbols.getInstance(Locale.ENGLISH));
                    MultiSubWallet multiSubWallet5 = (MultiSubWallet) this.mSubWalletData;
                    String str = decimalFormat.format(multiSubWallet5 != null ? Double.valueOf(multiSubWallet5.getMBalance()) : null);
                    this.walletBalance = str;
                    XrElQq xrElQq = XrElQq.rtsRj;
                    Intrinsics.checkNotNull(str);
                    TextView textView = this.mTvWalletBalance;
                    Intrinsics.checkNotNull(textView);
                    xrElQq.p7HVIC(str, textView);
                    String str2 = getString(KOcix7AQ.wallet_passbook_rs) + " " + this.walletBalance;
                    TextView textView2 = this.mTvToolbarTotalBalance;
                    Intrinsics.checkNotNull(textView2);
                    xrElQq.p7HVIC(str2, textView2);
                    return;
                }
            }
        }
        LinearLayout linearLayout3 = this.singleSubWalletLayout;
        if (linearLayout3 != null) {
            linearLayout3.setVisibility(0);
        }
        LinearLayout linearLayout4 = this.multipleSubWalletLayout;
        if (linearLayout4 != null) {
            linearLayout4.setVisibility(8);
        }
        CJRSubWallet cJRSubWallet2 = this.mSubWalletData;
        if (cJRSubWallet2 == null || !(cJRSubWallet2 instanceof MultiSubWallet)) {
            TextView textView3 = this.tvIssuedBy;
            if (textView3 != null) {
                textView3.setVisibility(8);
                return;
            }
            return;
        }
        Intrinsics.checkNotNull(cJRSubWallet2, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.main.entity.MultiSubWallet");
        ArrayList<CJRSubWallet> subWalletList3 = ((MultiSubWallet) cJRSubWallet2).getSubWalletList();
        Intrinsics.checkNotNullExpressionValue(subWalletList3, "getSubWalletList(...)");
        if (subWalletList3.size() > 0 && !IJQvNt.aXYSYCVY(subWalletList3.get(0).getMIssuerMetadata())) {
            TextView textView4 = this.tvIssuedBy;
            if (textView4 != null) {
                CJRSubWallet cJRSubWallet3 = this.mSubWalletData;
                Intrinsics.checkNotNull(cJRSubWallet3, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.main.entity.MultiSubWallet");
                textView4.setText(((MultiSubWallet) cJRSubWallet3).getSubWalletList().get(0).getMIssuerMetadata());
            }
            TextView textView5 = this.tvIssuedBy;
            if (textView5 != null) {
                textView5.setVisibility(0);
            }
        }
        if (subWalletList3.size() <= 0 || IJQvNt.aXYSYCVY(subWalletList3.get(0).getMExpiry())) {
            return;
        }
        TextView textView6 = this.tvRequestExpires;
        if (textView6 != null) {
            textView6.setVisibility(0);
        }
        TextView textView7 = this.tvRequestExpires;
        if (textView7 != null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = getResources().getString(KOcix7AQ.wallet_passbook_food_wallet_expires);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            com.paytmbank.walletnew.RFQ3AA8 rfq3aa8 = com.paytmbank.walletnew.RFQ3AA8.rtsRj;
            CJRSubWallet cJRSubWallet4 = this.mSubWalletData;
            Intrinsics.checkNotNull(cJRSubWallet4, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.main.entity.MultiSubWallet");
            String str3 = String.format(string, Arrays.copyOf(new Object[]{rfq3aa8.jbLylZb7(((MultiSubWallet) cJRSubWallet4).getSubWalletList().get(0).getMExpiry())}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            textView7.setText(str3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateSavingAccBlockView$lambda$17(JSONObject jSONObject, PassbookSubwalletActivity passbookSubwalletActivity, View view) {
        PassbookHelper.getImplListener().fireDeeplink(jSONObject.optString("deeplink"), passbookSubwalletActivity);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        ContextWrapper wrapedContextWithRestring = PassbookHelper.getImplListener().getWrapedContextWithRestring(newBase);
        Intrinsics.checkNotNull(wrapedContextWithRestring);
        super.attachBaseContext(wrapedContextWithRestring);
    }

    public final void closeSearchView() {
        SearchView searchView = this.mSearchView;
        if (searchView != null) {
            Intrinsics.checkNotNull(searchView);
            searchView.setIconified(true);
        }
        MenuItem menuItem = this.mSearchMenuItem;
        if (menuItem != null) {
            menuItem.setActionView((View) null);
        }
    }

    public final String getMAccountNumber() {
        return this.mAccountNumber;
    }

    public final LinearLayout getMTagSavedLl() {
        return this.mTagSavedLl;
    }

    public final Drawable getSendReceiveDrawableMap(String txntype) {
        Intrinsics.checkNotNullParameter(txntype, "txntype");
        LinkedHashMap<String, Drawable> linkedHashMap = this.mMapSendReceiveBitmap;
        Intrinsics.checkNotNull(linkedHashMap);
        Drawable drawable = linkedHashMap.get(txntype);
        if (drawable == null) {
            if (StringsKt.equals(txntype, "CR", true)) {
                drawable = getResources().getDrawable(VxC6IxVA.wallet_pass_money_received);
            } else if (StringsKt.equals(txntype, "DR", true)) {
                drawable = getResources().getDrawable(VxC6IxVA.wallet_pass_money_sent);
            } else if (StringsKt.equals(txntype, CJRConstants.CREDIT_ADDED, true)) {
                drawable = getResources().getDrawable(VxC6IxVA.wallet_pass_money_received);
            }
            setsendReceiveDrawableMap(txntype, drawable);
        }
        return drawable;
    }

    public final String[] getWalletTabString() {
        return this.walletTabString;
    }

    @Override // com.paytmbank.walletnew.BcXKTU
    public void hideLoader() {
        LinearLayout linearLayout = this.mLoaderLl;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        IXjeG.eszJ2B0a.ivfTYNl(this.mWalletLoaderView);
    }

    @Override // com.paytmbank.walletnew.BcXKTU
    public void hideSendMoneyLoader() {
        LinearLayout linearLayout = this.send_money_loader_ll;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        IXjeG.eszJ2B0a.ivfTYNl(this.mSendMoneyLoader);
    }

    public final void init() {
        LinearLayout linearLayout;
        Nk7OP nk7OPEszJ2B0a;
        this.mContext = this;
        LinearLayout linearLayout2 = (LinearLayout) findViewById(IN53Wicu.topHeaderLayout);
        this.topHeaderLayout = linearLayout2;
        if (this.isFromCST && linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        PassbookHelper.getImplListener().getIsKycExpired(this.mContext, new MY3jR());
        this.singleSubWalletLayout = (LinearLayout) findViewById(IN53Wicu.single_sub_wallet_layout);
        this.multipleSubWalletLayout = (LinearLayout) findViewById(IN53Wicu.multiple_sub_wallet_layout);
        this.multipleSubWalletPager = (ViewPager) findViewById(IN53Wicu.multiple_sub_wallet_pager);
        this.indicator = (CirclePageIndicator) findViewById(IN53Wicu.page_indicator);
        this.mFilterActiveImv = (ImageView) findViewById(IN53Wicu.active_imv);
        this.filterLayout = (LinearLayout) findViewById(IN53Wicu.filter_layout_ll);
        this.mFilterTitleTv = (TextView) findViewById(IN53Wicu.filter_title_tv);
        View viewFindViewById = findViewById(IN53Wicu.wallet_filter_text);
        this.mFilterView = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(this);
        }
        if ((this.mWalletType == PassbookType.PAYTM_POSTPAID.getValue() || this.mWalletType == PassbookType.TOLL.getValue()) && (linearLayout = this.filterLayout) != null) {
            linearLayout.setVisibility(8);
        }
        this.mLoaderLl = (LinearLayout) findViewById(IN53Wicu.loader_ll);
        this.mWalletLoaderView = (LottieAnimationView) findViewById(IN53Wicu.wallet_loader);
        this.send_money_loader_ll = (LinearLayout) findViewById(IN53Wicu.send_money_loader_ll);
        this.mSendMoneyLoader = (LottieAnimationView) findViewById(IN53Wicu.send_money_loader);
        this.mHeaderLogo = (ImageView) findViewById(IN53Wicu.logo);
        this.mTvWalletBalance = (TextView) findViewById(IN53Wicu.tv_wallet_balance);
        if (!TextUtils.isEmpty(this.walletBalance)) {
            XrElQq xrElQq = XrElQq.rtsRj;
            String str = this.walletBalance;
            Intrinsics.checkNotNull(str);
            TextView textView = this.mTvWalletBalance;
            Intrinsics.checkNotNull(textView);
            xrElQq.p7HVIC(str, textView);
        }
        this.tvGiftVoucherCount = (TextView) findViewById(IN53Wicu.tvGiftVoucherCount);
        this.tvTitleText = (TextView) findViewById(IN53Wicu.tv_title_text);
        this.tvIssuedBy = (TextView) findViewById(IN53Wicu.tv_issued_by);
        this.ivIssuerImage = (ImageView) findViewById(IN53Wicu.iv_issuer_image);
        this.tvRequestExpires = (TextView) findViewById(IN53Wicu.tv_request_expires);
        this.subWalletHeaderLayout = (LinearLayout) findViewById(IN53Wicu.sub_wallet_header_layout);
        this.savingAccountHeaderLayout = (LinearLayout) findViewById(IN53Wicu.saving_account_header_layout);
        this.foodwalletHeaderLayout = (LinearLayout) findViewById(IN53Wicu.foodwallet_header_layout);
        this.giftVoucherHeaderLayout = (LinearLayout) findViewById(IN53Wicu.gift_voucher_header_layout);
        this.tollHeaderLayout = (LinearLayout) findViewById(IN53Wicu.toll_header_layout);
        this.tvNextTollBalance = (TextView) findViewById(IN53Wicu.tv_next_toll_balance);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(IN53Wicu.rl_view_spend_analytics);
        this.rlViewSpendAnalytics = relativeLayout;
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(this);
        }
        this.mSpendAnalyticsDividerView = findViewById(IN53Wicu.view_SA_divider);
        RelativeLayout relativeLayout2 = (RelativeLayout) findViewById(IN53Wicu.rl_download_statement);
        this.rlDownloadStatement = relativeLayout2;
        if (relativeLayout2 != null) {
            relativeLayout2.setOnClickListener(this);
        }
        RelativeLayout relativeLayout3 = (RelativeLayout) findViewById(IN53Wicu.rl_send_money_layout);
        this.rlSendMoneyLayout = relativeLayout3;
        if (relativeLayout3 != null) {
            relativeLayout3.setOnClickListener(this);
        }
        RelativeLayout relativeLayout4 = (RelativeLayout) findViewById(IN53Wicu.rl_add_money_layout);
        this.rlAddMoneyLayout = relativeLayout4;
        if (relativeLayout4 != null) {
            relativeLayout4.setOnClickListener(this);
        }
        RelativeLayout relativeLayout5 = (RelativeLayout) findViewById(IN53Wicu.rl_buy_gift_voucher);
        this.rlBuyGiftVoucher = relativeLayout5;
        if (relativeLayout5 != null) {
            relativeLayout5.setOnClickListener(this);
        }
        this.mDivider = findViewById(IN53Wicu.v_divider);
        XrElQq xrElQq2 = XrElQq.rtsRj;
        if (isGvPurchaseEnable(xrElQq2.cD2sVQK(this.mContext))) {
            RelativeLayout relativeLayout6 = this.rlBuyGiftVoucher;
            if (relativeLayout6 != null) {
                relativeLayout6.setVisibility(0);
            }
            View view = this.mDivider;
            if (view != null) {
                view.setVisibility(0);
            }
        } else {
            RelativeLayout relativeLayout7 = this.rlBuyGiftVoucher;
            if (relativeLayout7 != null) {
                relativeLayout7.setVisibility(8);
            }
            View view2 = this.mDivider;
            if (view2 != null) {
                view2.setVisibility(8);
            }
        }
        RelativeLayout relativeLayout8 = (RelativeLayout) findViewById(IN53Wicu.rl_redeem_gv);
        this.rlRedeemGVLayout = relativeLayout8;
        if (relativeLayout8 != null) {
            relativeLayout8.setOnClickListener(this);
        }
        RelativeLayout relativeLayout9 = (RelativeLayout) findViewById(IN53Wicu.rl_money_transfer_layout);
        this.rlMoneyTransferLayout = relativeLayout9;
        if (relativeLayout9 != null) {
            relativeLayout9.setOnClickListener(this);
        }
        RelativeLayout relativeLayout10 = (RelativeLayout) findViewById(IN53Wicu.rl_download_saving_account_statement);
        this.rlDownloadSavingAccountStatement = relativeLayout10;
        if (relativeLayout10 != null) {
            relativeLayout10.setOnClickListener(this);
        }
        RelativeLayout relativeLayout11 = (RelativeLayout) findViewById(IN53Wicu.rl_add_money_saving_account_layout);
        this.rlAddMoneyAavingAccountLayout = relativeLayout11;
        if (relativeLayout11 != null) {
            relativeLayout11.setOnClickListener(this);
        }
        RelativeLayout relativeLayout12 = (RelativeLayout) findViewById(IN53Wicu.rl_manage_toll_tags);
        this.rlManageTollTags = relativeLayout12;
        if (relativeLayout12 != null) {
            relativeLayout12.setOnClickListener(this);
        }
        RelativeLayout relativeLayout13 = (RelativeLayout) findViewById(IN53Wicu.rl_download_statement_toll_tags);
        this.rlDownloadStatementToll = relativeLayout13;
        if (relativeLayout13 != null) {
            relativeLayout13.setOnClickListener(this);
        }
        this.tvWalletDownloadStatement = (TextView) findViewById(IN53Wicu.tv_download_statement);
        this.tvSavingAccountDownload = (TextView) findViewById(IN53Wicu.tv_saving_account_download);
        this.tvFastagDownloadStatement = (TextView) findViewById(IN53Wicu.tv_fastag_download_statement);
        this.kycState = getKycStateMapping(xrElQq2.cD2sVQK(PassbookHelper.getImplListener().getApplicationContext()));
        View viewFindViewById2 = findViewById(IN53Wicu.appbar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        ((AppBarLayout) viewFindViewById2).zDWsfFRp(this);
        setPostPaidData(this.userProfileDataModel);
        this.mTabList = CxQyMX.eszJ2B0a().aXYSYCVY(getFilterTabArrays());
        String[] strArr = this.walletTabString;
        this.mWalletTabList = new ArrayList<>(Arrays.asList(Arrays.copyOf(strArr, strArr.length)));
        TextView textView2 = this.mFilterTitleTv;
        if (textView2 != null) {
            textView2.setText(getString(KOcix7AQ.wallet_passbook_wallet_recent));
        }
        if (this.mWalletType != PassbookType.SAVINGS_ACCOUNT.getValue()) {
            Nk7OP.Companion mY3jR = Nk7OP.INSTANCE;
            if (mY3jR.eszJ2B0a() != null && (nk7OPEszJ2B0a = mY3jR.eszJ2B0a()) != null) {
                ArrayList<String> arrayList = this.mWalletTabList;
                Intrinsics.checkNotNull(arrayList);
                nk7OPEszJ2B0a.wPmIc(arrayList.get(this.filterSelectedPostion));
            }
        }
        if (PassbookHelper.getImplListener().getisAddMoneyToPpb2Enabled(this)) {
            RelativeLayout relativeLayout14 = this.rlAddMoneyAavingAccountLayout;
            if (relativeLayout14 != null) {
                relativeLayout14.setVisibility(0);
            }
            findViewById(IN53Wicu.add_money_to_sa_divider).setVisibility(0);
        } else {
            RelativeLayout relativeLayout15 = this.rlAddMoneyAavingAccountLayout;
            if (relativeLayout15 != null) {
                relativeLayout15.setVisibility(8);
            }
            findViewById(IN53Wicu.add_money_to_sa_divider).setVisibility(8);
        }
        checkToDisableAddMoney();
        checkToDisableSpendAnalytics();
    }

    public final boolean isSearchActivity() {
        return false;
    }

    @Override // com.paytmbank.walletnew.BcXKTU
    public void loadWalletFragment() {
        if (isFinishing()) {
            return;
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        Bundle bundle = new Bundle();
        bundle.putString("walletType", this.mDisplayName);
        bundle.putInt("sub_wallet_type", this.mWalletType);
        if (!TextUtils.isEmpty(this.selectedFilter)) {
            bundle.putString("walletTransactiontype", this.selectedFilter);
        }
        ImageView imageView = this.mHeaderLogo;
        Intrinsics.checkNotNull(imageView);
        imageView.setImageResource(VxC6IxVA.wallet_pass_payments_bank_logo);
        if (this.mWalletType == PassbookType.PAYTM_WALLET.getValue()) {
            TextView textView = this.toolbarHeaderTitle;
            if (textView != null) {
                textView.setText(getString(KOcix7AQ.wallet_passbook_paytm_balance));
            }
            LinearLayout linearLayout = this.subWalletHeaderLayout;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            Nk7OP nk7OP = new Nk7OP();
            bundle.putSerializable("subwallet-list", this.mSubWalletData);
            bundle.putBoolean("is_from_cst", this.isFromCST);
            nk7OP.setArguments(bundle);
            supportFragmentManager.rtsRj().oyaOvpOs(IN53Wicu.sub_wallet_container, nk7OP).qLLw0g();
        } else if (this.mWalletType == PassbookType.FOOD_WALLET.getValue()) {
            LinearLayout linearLayout2 = this.foodwalletHeaderLayout;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(0);
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = getString(KOcix7AQ.wallet_passbook_sub_wallet_balance);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{this.mDisplayName}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            this.activityTitle = str;
            TextView textView2 = this.mTvToolbarTitle;
            if (textView2 != null) {
                textView2.setText(str);
            }
            TextView textView3 = this.toolbarHeaderTitle;
            if (textView3 != null) {
                textView3.setText(this.mDisplayName);
            }
            Nk7OP nk7OP2 = new Nk7OP();
            bundle.putString("walletType", this.mDisplayName);
            bundle.putSerializable("subwallet-list", this.mSubWalletData);
            nk7OP2.setArguments(bundle);
            supportFragmentManager.rtsRj().oyaOvpOs(IN53Wicu.sub_wallet_container, nk7OP2).qLLw0g();
            PassbookHelper.getImplListener().sendOpenScreenWithDeviceInfoWST("/passbook/food-wallet", "WALLET", this);
        } else if (this.mWalletType == PassbookType.TOLL.getValue()) {
            TextView textView4 = this.tvNextTollBalance;
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
            LinearLayout linearLayout3 = this.tollHeaderLayout;
            if (linearLayout3 != null) {
                linearLayout3.setVisibility(0);
            }
            TextView textView5 = this.mTvToolbarTitle;
            if (textView5 != null) {
                textView5.setText(getString(KOcix7AQ.wallet_passbook_toll_title));
            }
            TextView textView6 = this.toolbarHeaderTitle;
            if (textView6 != null) {
                textView6.setText(getString(KOcix7AQ.wallet_passbook_fastag));
            }
            TextView textView7 = this.toolbarHeaderTitle;
            if (textView7 != null) {
                textView7.setAllCaps(true);
            }
            JO7H6w jO7H6w = new JO7H6w();
            Bundle bundle2 = new Bundle();
            Context context = this.mContext;
            Intrinsics.checkNotNull(context);
            bundle2.putString("wallet card type", context.getString(KOcix7AQ.wallet_passbook_paytm_toll));
            jO7H6w.setArguments(bundle2);
            supportFragmentManager.rtsRj().oyaOvpOs(IN53Wicu.sub_wallet_container, jO7H6w).qLLw0g();
        } else if (this.mWalletType == PassbookType.GIFT_CARDS.getValue()) {
            LinearLayout linearLayout4 = this.foodwalletHeaderLayout;
            if (linearLayout4 != null) {
                linearLayout4.setVisibility(0);
            }
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String string2 = getString(KOcix7AQ.wallet_passbook_sub_wallet_balance);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String str2 = String.format(string2, Arrays.copyOf(new Object[]{this.mDisplayName}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            this.activityTitle = str2;
            TextView textView8 = this.mTvToolbarTitle;
            if (textView8 != null) {
                textView8.setText(str2);
            }
            TextView textView9 = this.toolbarHeaderTitle;
            if (textView9 != null) {
                textView9.setText(this.mDisplayName);
            }
            Nk7OP nk7OP3 = new Nk7OP();
            bundle.putString("walletType", this.mDisplayName);
            bundle.putSerializable("subwallet-list", this.mSubWalletData);
            nk7OP3.setArguments(bundle);
            supportFragmentManager.rtsRj().oyaOvpOs(IN53Wicu.sub_wallet_container, nk7OP3).qLLw0g();
            PassbookHelper.getImplListener().sendOpenScreenWithDeviceInfoWST("/passbook/gift-wallet", "WALLET", this);
        } else if (this.mWalletType == PassbookType.LOYALTY_WALLET.getValue()) {
            LinearLayout linearLayout5 = this.foodwalletHeaderLayout;
            if (linearLayout5 != null) {
                linearLayout5.setVisibility(0);
            }
            StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
            String string3 = getString(KOcix7AQ.wallet_passbook_sub_wallet_balance);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            String str3 = String.format(string3, Arrays.copyOf(new Object[]{this.mDisplayName}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            this.activityTitle = str3;
            TextView textView10 = this.mTvToolbarTitle;
            if (textView10 != null) {
                textView10.setText(str3);
            }
            TextView textView11 = this.toolbarHeaderTitle;
            if (textView11 != null) {
                textView11.setText(this.mDisplayName);
            }
            Nk7OP nk7OP4 = new Nk7OP();
            bundle.putString("walletType", this.mDisplayName);
            bundle.putSerializable("subwallet-list", this.mSubWalletData);
            nk7OP4.setArguments(bundle);
            supportFragmentManager.rtsRj().oyaOvpOs(IN53Wicu.sub_wallet_container, nk7OP4).qLLw0g();
        } else if (this.mWalletType == PassbookType.GIFT_VOUCHER.getValue()) {
            LinearLayout linearLayout6 = this.giftVoucherHeaderLayout;
            if (linearLayout6 != null) {
                linearLayout6.setVisibility(0);
            }
            String string4 = getString(KOcix7AQ.wallet_passbook_pass_gift_voucher);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            StringCompanionObject stringCompanionObject4 = StringCompanionObject.INSTANCE;
            String string5 = getString(KOcix7AQ.wallet_passbook_sub_wallet_balance);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            String str4 = String.format(string5, Arrays.copyOf(new Object[]{string4}, 1));
            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
            this.activityTitle = str4;
            TextView textView12 = this.mTvToolbarTitle;
            if (textView12 != null) {
                textView12.setText(str4);
            }
            TextView textView13 = this.toolbarHeaderTitle;
            if (textView13 != null) {
                textView13.setText(string4);
            }
            View viewFindViewById = findViewById(IN53Wicu.gift_voucher_header_buy_title);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
            ((TextView) viewFindViewById).setText(getString(KOcix7AQ.wallet_passbook_buy) + " " + string4);
            View viewFindViewById2 = findViewById(IN53Wicu.gift_voucher_header_redeem_title);
            Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
            ((TextView) viewFindViewById2).setText(getString(KOcix7AQ.wallet_passbook_redeem_gv) + " " + string4);
            Nk7OP nk7OP5 = new Nk7OP();
            bundle.putString("walletType", this.mDisplayName);
            bundle.putSerializable("subwallet-list", this.mSubWalletData);
            nk7OP5.setArguments(bundle);
            supportFragmentManager.rtsRj().oyaOvpOs(IN53Wicu.sub_wallet_container, nk7OP5).qLLw0g();
            PassbookHelper.getImplListener().sendOpenScreenWithDeviceInfoWST("/passbook/gift-voucher", "WALLET", this);
        } else {
            LinearLayout linearLayout7 = this.foodwalletHeaderLayout;
            if (linearLayout7 != null) {
                linearLayout7.setVisibility(0);
            }
            StringCompanionObject stringCompanionObject5 = StringCompanionObject.INSTANCE;
            String string6 = getString(KOcix7AQ.wallet_passbook_sub_wallet_balance);
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            String str5 = String.format(string6, Arrays.copyOf(new Object[]{this.mDisplayName}, 1));
            Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
            this.activityTitle = str5;
            TextView textView14 = this.mTvToolbarTitle;
            if (textView14 != null) {
                textView14.setText(str5);
            }
            TextView textView15 = this.toolbarHeaderTitle;
            if (textView15 != null) {
                textView15.setText(this.mDisplayName);
            }
            Nk7OP nk7OP6 = new Nk7OP();
            bundle.putString("walletType", this.mDisplayName);
            bundle.putSerializable("subwallet-list", this.mSubWalletData);
            nk7OP6.setArguments(bundle);
            supportFragmentManager.rtsRj().oyaOvpOs(IN53Wicu.sub_wallet_container, nk7OP6).qLLw0g();
            IPassbookListener implListener = PassbookHelper.getImplListener();
            String str6 = this.mDisplayName;
            Intrinsics.checkNotNull(str6);
            String strReplace$default = StringsKt.replace$default(str6, " ", Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, false, 4, (Object) null);
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = strReplace$default.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            implListener.sendOpenScreenWithDeviceInfoWST("/passbook/" + lowerCase, "WALLET", this);
        }
        updateIssuerMetaData();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Fragment fragmentYRhi0ouT;
        FjpcyPCD fjpcyPCD;
        FjpcyPCD fjpcyPCD2;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != 104) {
            if (requestCode != 203) {
                if (requestCode != 345) {
                    switch (requestCode) {
                        case 125:
                            if (this.mWalletType == PassbookType.PAYTM_POSTPAID.getValue()) {
                                if (this.userProfileDataModel == null) {
                                    FjpcyPCD fjpcyPCD3 = this.mPresenter;
                                    if (fjpcyPCD3 != null) {
                                        fjpcyPCD3.uYRSwDm();
                                    }
                                } else {
                                    onPostPaidLocalResponse();
                                }
                                Fragment fragmentYRhi0ouT2 = getSupportFragmentManager().yRhi0ouT(IN53Wicu.sub_wallet_container);
                                if (fragmentYRhi0ouT2 != null) {
                                    fragmentYRhi0ouT2.onActivityResult(requestCode, resultCode, data);
                                }
                            }
                            break;
                        case 126:
                            if (this.mWalletType == PassbookType.SAVINGS_ACCOUNT.getValue()) {
                                updateBankBalanceIfPasscodeAsked(requestCode, resultCode, data);
                            }
                            break;
                        case 127:
                        case 128:
                            FjpcyPCD fjpcyPCD4 = this.mPresenter;
                            if (fjpcyPCD4 != null) {
                                fjpcyPCD4.uTIfLNK0();
                            }
                            Fragment fragmentYRhi0ouT3 = getSupportFragmentManager().yRhi0ouT(IN53Wicu.sub_wallet_container);
                            if (fragmentYRhi0ouT3 != null) {
                                fragmentYRhi0ouT3.onActivityResult(requestCode, resultCode, data);
                            }
                            break;
                        case 129:
                            FjpcyPCD fjpcyPCD5 = this.mPresenter;
                            if (fjpcyPCD5 != null) {
                                fjpcyPCD5.uTIfLNK0();
                            }
                            Fragment fragmentYRhi0ouT4 = getSupportFragmentManager().yRhi0ouT(IN53Wicu.sub_wallet_container);
                            if (fragmentYRhi0ouT4 != null) {
                                fragmentYRhi0ouT4.onActivityResult(requestCode, resultCode, data);
                            }
                            break;
                        case 130:
                            FjpcyPCD fjpcyPCD6 = this.mPresenter;
                            if (fjpcyPCD6 != null) {
                                fjpcyPCD6.uTIfLNK0();
                            }
                            Fragment fragmentYRhi0ouT5 = getSupportFragmentManager().yRhi0ouT(IN53Wicu.sub_wallet_container);
                            if (fragmentYRhi0ouT5 != null) {
                                fragmentYRhi0ouT5.onActivityResult(requestCode, resultCode, data);
                            }
                            break;
                        case 131:
                            if (data != null && data.getBooleanExtra("finish_activity", false)) {
                                finish();
                            }
                            break;
                    }
                } else {
                    FjpcyPCD fjpcyPCD7 = this.mPresenter;
                    if (fjpcyPCD7 != null) {
                        fjpcyPCD7.uTIfLNK0();
                    }
                    FjpcyPCD fjpcyPCD8 = this.mPresenter;
                    if (fjpcyPCD8 != null) {
                        fjpcyPCD8.dUI84();
                    }
                    Fragment fragmentYRhi0ouT6 = getSupportFragmentManager().yRhi0ouT(IN53Wicu.sub_wallet_container);
                    if (fragmentYRhi0ouT6 != null) {
                        fragmentYRhi0ouT6.onActivityResult(requestCode, resultCode, data);
                    }
                }
            } else if (this.mWalletType == PassbookType.SAVINGS_ACCOUNT.getValue()) {
                updateBankBalanceIfPasscodeAsked(requestCode, resultCode, data);
            }
        } else if (data != null) {
            String stringExtra = data.getStringExtra("intent_extra_wallet_order_id");
            boolean booleanExtra = data.getBooleanExtra("intent_extra_wallet_is_payment_cancelled", false);
            String stringExtra2 = data.getStringExtra("pg_screen");
            if ((!booleanExtra || !StringsKt.equals("2", stringExtra2, true)) && !booleanExtra) {
                Intent intentPutExtra = new Intent(this, PassbookHelper.getImplListener().getAJROrderSummaryActivityClass()).putExtra("order_id", stringExtra).putExtra("From", "Order_history");
                Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
                startActivityForResult(intentPutExtra, 125);
            }
        }
        if (requestCode == 102) {
            if (resultCode != -1) {
                finish();
            } else {
                Intent intent = new Intent();
                intent.putExtra("ENTER_HEADER", "paytm_saving_account_confirm");
                PassbookHelper.getImplListener().verifyPasscodeActivity(this, intent);
                startActivityForResult(intent, 101);
            }
        }
        if (requestCode == 101 && Lx1jI.eGN7m5(this)) {
            if (resultCode != -1) {
                finish();
            } else {
                FjpcyPCD fjpcyPCD9 = this.mPresenter;
                if (fjpcyPCD9 != null) {
                    fjpcyPCD9.qLLw0g();
                }
                if (!this.isFromCST && (fjpcyPCD2 = this.mPresenter) != null) {
                    fjpcyPCD2.osx7Pl0E(this.mAccountNumber);
                }
                this.isPasscodeAsked = true;
            }
        }
        if (requestCode == 3 && resultCode == -1) {
            FjpcyPCD fjpcyPCD10 = this.mPresenter;
            if (fjpcyPCD10 != null) {
                fjpcyPCD10.qLLw0g();
            }
            if (this.mWalletType == PassbookType.GIFT_VOUCHER.getValue() && (fjpcyPCD = this.mPresenter) != null) {
                fjpcyPCD.dUI84();
            }
        }
        if (requestCode == 1234) {
            FjpcyPCD fjpcyPCD11 = this.mPresenter;
            if (fjpcyPCD11 != null) {
                fjpcyPCD11.qLLw0g();
            }
            FjpcyPCD fjpcyPCD12 = this.mPresenter;
            if (fjpcyPCD12 != null) {
                fjpcyPCD12.uTIfLNK0();
            }
            if (this.mWalletType != PassbookType.TOLL.getValue() || (fragmentYRhi0ouT = getSupportFragmentManager().yRhi0ouT(IN53Wicu.sub_wallet_container)) == null) {
                return;
            }
            fragmentYRhi0ouT.onActivityResult(requestCode, resultCode, data);
        }
    }

    @Override // com.paytmbank.walletnew.passbook.subWallet.IJRAddMoneyHelperListener
    public void onAddMoneyInvalidAmountEntered(String error) {
        Intrinsics.checkNotNullParameter(error, "error");
    }

    @Override // com.paytmbank.walletnew.passbook.subWallet.IJRAddMoneyHelperListener
    public void onAddMoneyVerifyResponse(String appliedPromoCode) {
        Intrinsics.checkNotNullParameter(appliedPromoCode, "appliedPromoCode");
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        BaseActivity.Companion mY3jR = BaseActivity.INSTANCE;
        if (mY3jR.eszJ2B0a() == 1 || mY3jR.eszJ2B0a() == 0) {
            showLogoutDialog();
        } else {
            finish();
        }
    }

    @Override // com.paytmbank.walletnew.BcXKTU
    public void onBankSummryApiResponse(PBNetworkDataModel ijrPaytmDataModel) {
        NKFpu nKFpu;
        if (isFinishing() || (nKFpu = (NKFpu) ijrPaytmDataModel) == null || nKFpu.b() == null || !StringsKt.equals(nKFpu.b(), "success", true)) {
            return;
        }
        C8KKcBO6 c8KKcBO6 = (C8KKcBO6) nKFpu.a().get(0);
        if (c8KKcBO6.a() >= 0.0d) {
            this.walletBalance = new DecimalFormat(F2eIDhA8.aXYSYCVY(c8KKcBO6.a()), DecimalFormatSymbols.getInstance(Locale.ENGLISH)).format(c8KKcBO6.a());
        }
        XrElQq xrElQq = XrElQq.rtsRj;
        String str = this.walletBalance;
        Intrinsics.checkNotNull(str);
        TextView textView = this.mTvWalletBalance;
        Intrinsics.checkNotNull(textView);
        xrElQq.p7HVIC(str, textView);
        String str2 = getString(KOcix7AQ.wallet_passbook_rs) + " " + this.walletBalance;
        TextView textView2 = this.mTvToolbarTotalBalance;
        Intrinsics.checkNotNull(textView2);
        xrElQq.p7HVIC(str2, textView2);
    }

    @Override // com.paytmbank.walletnew.BcXKTU
    public void onBankSummryResponseEroor(Throwable error) {
        if (isFinishing()) {
            return;
        }
        XrElQq xrElQq = XrElQq.rtsRj;
        String str = this.walletBalance;
        Intrinsics.checkNotNull(str);
        TextView textView = this.mTvWalletBalance;
        Intrinsics.checkNotNull(textView);
        xrElQq.p7HVIC(str, textView);
        String str2 = getString(KOcix7AQ.wallet_passbook_rs) + " " + this.walletBalance;
        TextView textView2 = this.mTvToolbarTotalBalance;
        Intrinsics.checkNotNull(textView2);
        xrElQq.p7HVIC(str2, textView2);
        if (this.isFromCST) {
            return;
        }
        showNetworkDialog(new DialogInterface.OnClickListener() { // from class: h9.N1vNRFSd
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                PassbookSubwalletActivity.onBankSummryResponseEroor$lambda$1(this.njNibPNp, dialogInterface, i10);
            }
        });
    }

    @Override // com.paytmbank.walletnew.BcXKTU
    public void onCashApiResponseEroor(Throwable error) {
        if (isFinishing()) {
            return;
        }
        if (!TextUtils.isEmpty(this.mDisplayAmount)) {
            String str = this.mDisplayAmount;
            Intrinsics.checkNotNull(str);
            if (Double.parseDouble(str) >= 0.0d) {
                this.walletBalance = this.mDisplayAmount;
                String str2 = this.walletBalance;
                Intrinsics.checkNotNull(str2);
                DecimalFormat decimalFormat = new DecimalFormat(F2eIDhA8.aXYSYCVY(Double.parseDouble(str2)), DecimalFormatSymbols.getInstance(Locale.ENGLISH));
                String str3 = this.walletBalance;
                Intrinsics.checkNotNull(str3);
                this.walletBalance = decimalFormat.format(Double.parseDouble(str3));
            }
        }
        XrElQq xrElQq = XrElQq.rtsRj;
        String str4 = this.walletBalance;
        Intrinsics.checkNotNull(str4);
        TextView textView = this.mTvWalletBalance;
        Intrinsics.checkNotNull(textView);
        xrElQq.p7HVIC(str4, textView);
        String str5 = getString(KOcix7AQ.wallet_passbook_rs) + " " + this.walletBalance;
        TextView textView2 = this.mTvToolbarTotalBalance;
        Intrinsics.checkNotNull(textView2);
        xrElQq.p7HVIC(str5, textView2);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00c9 A[Catch: Exception -> 0x0066, TryCatch #0 {Exception -> 0x0066, blocks: (B:2:0x0000, B:5:0x0008, B:7:0x0015, B:9:0x002c, B:12:0x0068, B:14:0x00a5, B:16:0x00b8, B:18:0x00bd, B:19:0x00c0, B:24:0x00da, B:20:0x00c9, B:22:0x00cf, B:23:0x00d2), top: B:28:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x00cf A[Catch: Exception -> 0x0066, TryCatch #0 {Exception -> 0x0066, blocks: (B:2:0x0000, B:5:0x0008, B:7:0x0015, B:9:0x002c, B:12:0x0068, B:14:0x00a5, B:16:0x00b8, B:18:0x00bd, B:19:0x00c0, B:24:0x00da, B:20:0x00c9, B:22:0x00cf, B:23:0x00d2), top: B:28:0x0000 }] */
    @Override // com.paytmbank.walletnew.BcXKTU
    public void onCashWalletApiResponse(PBNetworkDataModel ijrPaytmDataModel) {
        RelativeLayout relativeLayout;
        try {
            if (isFinishing()) {
                return;
            }
            Intrinsics.checkNotNull(ijrPaytmDataModel, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.beans.CJRCashWallet");
            FgkUs1 fgkUs1 = (FgkUs1) ijrPaytmDataModel;
            if (fgkUs1.a() != null) {
                CJRSubWallet subWalletDataFromList = getSubWalletDataFromList(new ArrayList<>(fgkUs1.a().a()), this.mWalletType);
                this.mSubWalletData = subWalletDataFromList;
                if (subWalletDataFromList != null) {
                    XrElQq xrElQq = XrElQq.rtsRj;
                    com.paytmbank.walletnew.RFQ3AA8 rfq3aa8 = com.paytmbank.walletnew.RFQ3AA8.rtsRj;
                    Intrinsics.checkNotNull(subWalletDataFromList);
                    xrElQq.hvhb3(this, rfq3aa8.x2wCHV(subWalletDataFromList.getMBalance()));
                    CJRSubWallet cJRSubWallet = this.mSubWalletData;
                    Intrinsics.checkNotNull(cJRSubWallet);
                    DecimalFormat decimalFormat = new DecimalFormat(F2eIDhA8.aXYSYCVY(cJRSubWallet.getMBalance()), DecimalFormatSymbols.getInstance(Locale.ENGLISH));
                    CJRSubWallet cJRSubWallet2 = this.mSubWalletData;
                    Intrinsics.checkNotNull(cJRSubWallet2);
                    this.walletBalance = decimalFormat.format(cJRSubWallet2.getMBalance());
                }
                XrElQq xrElQq2 = XrElQq.rtsRj;
                String str = this.walletBalance;
                Intrinsics.checkNotNull(str);
                TextView textView = this.mTvWalletBalance;
                Intrinsics.checkNotNull(textView);
                xrElQq2.p7HVIC(str, textView);
                String str2 = getString(KOcix7AQ.wallet_passbook_rs) + " " + this.walletBalance;
                TextView textView2 = this.mTvToolbarTotalBalance;
                Intrinsics.checkNotNull(textView2);
                xrElQq2.p7HVIC(str2, textView2);
                if (PassbookHelper.getImplListener().isWalletBuySendGVCTAEnabled()) {
                    String strB = fgkUs1.a().b();
                    Intrinsics.checkNotNullExpressionValue(strB, "getWalletGrade(...)");
                    if (isGvPurchaseEnable(strB)) {
                        RelativeLayout relativeLayout2 = this.rlBuyGiftVoucher;
                        if (relativeLayout2 != null) {
                            relativeLayout2.setVisibility(0);
                        }
                        View view = this.mDivider;
                        Intrinsics.checkNotNull(view);
                        view.setVisibility(0);
                    } else {
                        relativeLayout = this.rlBuyGiftVoucher;
                        if (relativeLayout != null) {
                            relativeLayout.setVisibility(8);
                        }
                        View view2 = this.mDivider;
                        Intrinsics.checkNotNull(view2);
                        view2.setVisibility(8);
                    }
                } else {
                    relativeLayout = this.rlBuyGiftVoucher;
                    if (relativeLayout != null) {
                        relativeLayout.setVisibility(8);
                    }
                    View view3 = this.mDivider;
                    Intrinsics.checkNotNull(view3);
                    view3.setVisibility(8);
                }
                updateIssuerMetaData();
            }
        } catch (Exception e10) {
            HicDZW.zDWsfFRp(e10);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        double dA;
        double d10;
        List<String> listSplit;
        List listEmptyList;
        String[] strArr;
        Intrinsics.checkNotNullParameter(v10, "v");
        if (v10.getId() == IN53Wicu.back_arrow) {
            onBackPressed();
            return;
        }
        List listAsList = null;
        listAsList = null;
        listAsList = null;
        listAsList = null;
        listAsList = null;
        if (v10 == this.rlDownloadStatement) {
            if (this.gtmKeyFrom != 100) {
                PassbookHelper.getImplListener().sendCustomGTMEvents(this, "wallet_passbook", "paytm_wallet_list_item_clicked", "request_statement", "", "/passbook/wallet", "WALLET");
            }
            sendWalletPassbookDateSelectorClicked();
            sendNewWalletPassbookDateSelectorClicked();
            Intent intent = new Intent(this, (Class<?>) StatementDownloadActivity.class);
            TextView textView = this.tvWalletDownloadStatement;
            intent.putExtra("header_title", String.valueOf(textView != null ? textView.getText() : null));
            intent.putExtra("CallingFragment", StatementDownloadActivity.PASSBOOK_WALLET_FRAGMENT);
            startActivityForResult(intent, 131);
            return;
        }
        if (v10 == this.rlDownloadStatementToll) {
            Intent intent2 = new Intent(this, (Class<?>) StatementDownloadActivity.class);
            TextView textView2 = this.tvFastagDownloadStatement;
            intent2.putExtra("header_title", String.valueOf(textView2 != null ? textView2.getText() : null));
            intent2.putExtra("CallingFragment", StatementDownloadActivity.TRANSACTION_TOLL_PASSAGE_HISTORY_FRAGMENT);
            startActivityForResult(intent2, 131);
            return;
        }
        if (v10 == this.rlRedeemGVLayout) {
            PassbookHelper.getImplListener().sendNewCustomGTMEventsWithMultipleLabel(this, "passbook", "redeem_gift_voucher", null, null, "/passbook/gift-voucher", "WALLET");
            startActivityForResult(new Intent(this, (Class<?>) GiftVoucherRedeemActivity.class), 345);
            return;
        }
        if (v10 == this.rlBuyGiftVoucher) {
            PassbookHelper.getImplListener().sendNewCustomGTMEventsWithMultipleLabel(this, "passbook", "buy_gift_voucher", null, null, "/passbook/gift-voucher", "WALLET");
            Intent intent3 = new Intent(this, PassbookHelper.getImplListener().getAddMoneyToGVActivity());
            intent3.putExtra("add_money_tab", AddMoneyConstants.GIFT_VOUCHER);
            intent3.addFlags(67108864);
            startActivityForResult(intent3, 129);
            return;
        }
        if (v10 == this.rlSendMoneyLayout) {
            if (this.gtmKeyFrom != 100) {
                PassbookHelper.getImplListener().sendCustomGTMEvents(this, "wallet_passbook", "paytm_wallet_list_item_clicked", "send_money_to_bank", "", "/passbook/wallet", "WALLET");
            }
            if (!Lx1jI.eGN7m5(this)) {
                XrElQq.rtsRj.adXMZ(this);
                return;
            }
            String p2BBlockedStateStatus = PassbookHelper.getImplListener().getP2BBlockedStateStatus(this);
            if (!TextUtils.isEmpty(p2BBlockedStateStatus) && p2BBlockedStateStatus != null && (listSplit = new Regex("\\s*,\\s*").split(p2BBlockedStateStatus, 0)) != null) {
                if (!listSplit.isEmpty()) {
                    ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                    while (true) {
                        if (!listIterator.hasPrevious()) {
                            listEmptyList = CollectionsKt.emptyList();
                            break;
                        } else if (listIterator.previous().length() != 0) {
                            listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                            break;
                        }
                    }
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                    break;
                }
                if (listEmptyList != null && (strArr = (String[]) listEmptyList.toArray(new String[0])) != null) {
                    listAsList = Arrays.asList(Arrays.copyOf(strArr, strArr.length));
                }
            }
            if (listAsList != null && listAsList.contains(this.kycState)) {
                PassbookHelper.getImplListener().fireDeeplink(PassbookHelper.getImplListener().getStringFromGTM("pbUpgradeWalletDeeplink", "paytmmp://upgrade_wallet"), this);
                return;
            }
            FjpcyPCD fjpcyPCD = this.mPresenter;
            if (fjpcyPCD != null) {
                fjpcyPCD.rjljd6i();
            }
            sendMoneyClickedEvent();
            return;
        }
        if (v10 == this.rlAddMoneyLayout) {
            if (this.gtmKeyFrom != 100) {
                PassbookHelper.getImplListener().sendCustomGTMEvents(this, "wallet_passbook", "paytm_wallet_list_item_clicked", "add_money_to_wallet", "", "/passbook/wallet", "WALLET");
            }
            CxQyMX.eszJ2B0a().eLbhX59K(this);
            addMoneyClickedEvent();
            return;
        }
        if (v10 == this.rlMoneyTransferLayout) {
            if (this.gtmKeyFrom != 100) {
                PassbookHelper.getImplListener().sendCustomGTMEvents(this, "wallet_passbook", "savings_account_list_item_clicked", "bank_transfer", "", "/passbook/savings-account", "WALLET");
            }
            F2eIDhA8.ivfTYNl(this, "passbook_ppb", "money_transfer_ppb_passbook_clicked", null, null, "/passbook/ppb");
            if (Lx1jI.ywA25jds(this)) {
                Intent intent4 = new Intent(this, PassbookHelper.getImplListener().getMoneyTransferV3Activity());
                if (PassbookHelper.getImplListener().isPaytmBank()) {
                    intent4.putExtra(CJRConstants.EXTRA_MONEY_TRANSFER_PAYMENT_OPTION, CJRConstants.AAnYcst.IMPS);
                }
                intent4.putExtra("send money to bank from passbbok", true);
                startActivityForResult(intent4, 126);
                return;
            }
            return;
        }
        if (v10 == this.rlAddMoneyAavingAccountLayout) {
            if (this.gtmKeyFrom != 100) {
                PassbookHelper.getImplListener().sendCustomGTMEvents(this, "wallet_passbook", "savings_account_list_item_clicked", "add_money_to_savings_account", "", "/passbook/savings-account", "WALLET");
            }
            F2eIDhA8.ivfTYNl(this, "passbook_ppb", "add_money_ppb_passbook_clicked", null, null, "/passbook/ppb");
            if (!AliKj1I.eszJ2B0a()) {
                Intent intent5 = new Intent(this, PassbookHelper.getImplListener().getAddMoneyToPPBActivity());
                intent5.putExtra("destinationAddMoney", LBjoN.TO_PAYTM_BANK.b());
                startActivityForResult(intent5, 203);
                return;
            } else {
                Intent addMoneyBankActivityIntent = PassbookHelper.getImplListener().getAddMoneyBankActivityIntent(this);
                if (addMoneyBankActivityIntent != null) {
                    addMoneyBankActivityIntent.putExtra("ACCOUNT_NUMBER", this.mAccountNumber);
                }
                if (addMoneyBankActivityIntent != null) {
                    addMoneyBankActivityIntent.putExtra("extra_saving_balance", this.walletBalance);
                }
                startActivity(addMoneyBankActivityIntent);
                return;
            }
        }
        if (v10 == this.rlManageTollTags) {
            manageTollEvent();
            openManageFastag();
            return;
        }
        if (v10 == this.mFilterView) {
            setFilterGaEvent();
            ZwLPSrZ zwLPSrZ = new ZwLPSrZ(getString(KOcix7AQ.wallet_passbook_wallet_filter_tran), this.mTabList, this.filterSelectedPostion);
            zwLPSrZ.show(getSupportFragmentManager(), zwLPSrZ.getTag());
            zwLPSrZ.wPmIc(new AAnYcst());
            return;
        }
        if (v10 == this.rlViewSpendAnalytics) {
            startActivity(new Intent(this, (Class<?>) SpendAnalyticsMainActivity.class));
            return;
        }
        if (v10 == this.tvTitleText) {
            try {
                CJRSubWallet cJRSubWallet = this.mSubWalletData;
                if (cJRSubWallet == null) {
                    d10 = 0.0d;
                    try {
                        String str = this.mDisplayAmount;
                        Intrinsics.checkNotNull(str);
                        dA = Double.parseDouble(str);
                        try {
                            String stringExtra = getIntent().getStringExtra(CJRConstants.EXTRA_TOTAL_BALANCE);
                            Intrinsics.checkNotNull(stringExtra);
                            d10 = Double.parseDouble(stringExtra);
                        } catch (Exception unused) {
                        }
                    } catch (Exception unused2) {
                        dA = 0.0d;
                    }
                } else {
                    Intrinsics.checkNotNull(cJRSubWallet, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.beans.AccountBalanceModel");
                    dA = ((C8KKcBO6) cJRSubWallet).a();
                    CJRSubWallet cJRSubWallet2 = this.mSubWalletData;
                    Intrinsics.checkNotNull(cJRSubWallet2, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.beans.AccountBalanceModel");
                    String strB = ((C8KKcBO6) cJRSubWallet2).b();
                    Intrinsics.checkNotNullExpressionValue(strB, "getmTotalBalance(...)");
                    d10 = Double.parseDouble(strB);
                }
                double d11 = d10;
                double d12 = dA;
                BalanceBreakupModel balanceBreakupModel = new BalanceBreakupModel(d12, d11 - d12, d11);
                Bundle bundle = new Bundle();
                bundle.putSerializable(getString(KOcix7AQ.wallet_passbook_balance_breakup), balanceBreakupModel);
                YhLr06Ck yhLr06Ck = new YhLr06Ck();
                yhLr06Ck.setArguments(bundle);
                yhLr06Ck.show(getSupportFragmentManager(), PassbookSubwalletActivity.class.getName());
            } catch (Exception unused3) {
                Toast.makeText(this, "Please wait", 0).show();
            }
        }
    }

    @Override // com.paytmbank.walletnew.passbook.base.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        FjpcyPCD fjpcyPCD;
        super.onCreate(savedInstanceState);
        setContentView(UpCEL.wallet_pass_activity_subwallet);
        R4Fn7SA.eszJ2B0a.aXYSYCVY(this, fc6oya3h.RFQ3AA8.eLbhX59K(this, GOEop.app_theme_color), true);
        this.mTagSavedLl = (LinearLayout) findViewById(IN53Wicu.tagSavedLl);
        findViewById(IN53Wicu.okTv).setOnClickListener(new View.OnClickListener() { // from class: h9.Bv3FS
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PassbookSubwalletActivity.onCreate$lambda$0(this.njNibPNp, view);
            }
        });
        this.mPresenter = new FjpcyPCD(this, this);
        PassbookHelper.getImplListener().initializeAddMoneyHelper();
        this.mWalletType = getIntent().getIntExtra("sub_wallet_type", -1);
        this.mDisplayName = getIntent().getStringExtra("display_name");
        this.mDisplayAmount = getIntent().getStringExtra(FRAG_DISPLAY_AMOUNT);
        CJRSubWallet cJRSubWallet = (CJRSubWallet) getIntent().getSerializableExtra("subwallet-list");
        this.mSubWalletData = cJRSubWallet;
        if (cJRSubWallet instanceof MultiSubWallet) {
            Intrinsics.checkNotNull(cJRSubWallet);
            double mBalance = cJRSubWallet.getMBalance();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(mBalance);
            this.mDisplayAmount = sb2.toString();
        }
        this.userProfileDataModel = this.serializableExtra;
        this.mAccountNumber = getIntent().getStringExtra("ACCOUNT_NUMBER");
        this.isFromCST = getIntent().getBooleanExtra("is_from_cst", false);
        this.gtmKeyFrom = getIntent().getIntExtra("From", 0);
        this.activityTitle = getString(KOcix7AQ.wallet_passbook_paytm_balance);
        init();
        setSupportActionBar((Toolbar) findViewById(IN53Wicu.toolbar));
        FjpcyPCD fjpcyPCD2 = this.mPresenter;
        if (fjpcyPCD2 != null) {
            fjpcyPCD2.yxejkub();
        }
        FjpcyPCD fjpcyPCD3 = this.mPresenter;
        if (fjpcyPCD3 != null) {
            fjpcyPCD3.qLLw0g();
        }
        if (this.mWalletType == PassbookType.GIFT_VOUCHER.getValue() && (fjpcyPCD = this.mPresenter) != null) {
            fjpcyPCD.dUI84();
        }
        PassbookHelper.getImplListener().getOnAttachToFragment(this, this);
        if (this.gtmKeyFrom != 100) {
            if (this.mWalletType == PassbookType.SAVINGS_ACCOUNT.getValue()) {
                PassbookHelper.getImplListener().sendOpenScreenWithDeviceInfo("/passbook/savings-account", "WALLET", this);
            } else if (this.mWalletType == PassbookType.PAYTM_WALLET.getValue()) {
                PassbookHelper.getImplListener().sendOpenScreenWithDeviceInfo("/passbook/wallet", "WALLET", this);
            }
        }
        checkDeepLinking();
        FjpcyPCD fjpcyPCD4 = this.mPresenter;
        if (fjpcyPCD4 != null) {
            fjpcyPCD4.eLbhX59K(this.mWalletType);
        }
        logPulseViewEvent();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuItem menuItem;
        MenuItem menuItem2;
        MenuItem menuItem3;
        MenuItem menuItem4;
        Intrinsics.checkNotNullParameter(menu, "menu");
        this.mMenu = menu;
        MenuInflater menuInflater = getMenuInflater();
        Intrinsics.checkNotNullExpressionValue(menuInflater, "getMenuInflater(...)");
        menuInflater.inflate(BdD6v.wallet_pass_passbookmenu, menu);
        this.mSearchMenuItem = menu.findItem(IN53Wicu.action_passbook_search);
        this.mHelpMenuItem = menu.findItem(IN53Wicu.action_savingacc_help);
        this.mHowItWorkdBsInfo = menu.findItem(IN53Wicu.action_how_it_works_bs_info);
        if (this.mWalletType != PassbookType.PAYTM_POSTPAID.getValue()) {
            if (this.mWalletType == PassbookType.LOYALTY_WALLET.getValue()) {
                MenuItem menuItem5 = this.mHelpMenuItem;
                if (menuItem5 != null) {
                    menuItem5.setVisible(false);
                }
            } else if (this.mWalletType == PassbookType.GIFT_VOUCHER.getValue()) {
                MenuItem menuItem6 = this.mHelpMenuItem;
                if (menuItem6 != null) {
                    menuItem6.setVisible(false);
                }
            } else if (this.mWalletType == PassbookType.SAVINGS_ACCOUNT.getValue() && (menuItem4 = this.mHelpMenuItem) != null) {
                menuItem4.setVisible(false);
            }
        }
        View viewAXYSYCVY = PGzD6265.aXYSYCVY(this.mSearchMenuItem);
        SearchView searchView = viewAXYSYCVY instanceof SearchView ? (SearchView) viewAXYSYCVY : null;
        this.mSearchView = searchView;
        Intrinsics.checkNotNull(searchView);
        searchView.setQueryHint(getResources().getString(KOcix7AQ.wallet_passbook_search));
        SearchView searchView2 = this.mSearchView;
        if (searchView2 != null) {
            UyXz6Ev.eszJ2B0a(searchView2, getString(KOcix7AQ.pb_wallet_accessibility_wallet_passbook_search_button_desc), getString(KOcix7AQ.pb_wallet_accessibility_wallet_passbook_search_button_action));
        }
        if (isSearchActivity() && (menuItem3 = this.mSearchMenuItem) != null) {
            Intrinsics.checkNotNull(menuItem3);
            menuItem3.setShowAsAction(2);
        }
        MenuItem menuItem7 = this.mSearchMenuItem;
        if (menuItem7 != null) {
            menuItem7.setVisible(false);
        }
        if (this.mWalletType == PassbookType.PAYTM_WALLET.getValue() && (menuItem2 = this.mSearchMenuItem) != null) {
            menuItem2.setVisible(true);
        }
        MenuItem menuItem8 = this.mHowItWorkdBsInfo;
        if (menuItem8 != null) {
            menuItem8.setVisible(false);
        }
        CJRSubWallet cJRSubWallet = this.mSubWalletData;
        if (cJRSubWallet != null) {
            LV4CzgpJ.Companion mY3jR = LV4CzgpJ.INSTANCE;
            Intrinsics.checkNotNull(cJRSubWallet);
            if (mY3jR.zDWsfFRp(cJRSubWallet) && (menuItem = this.mHowItWorkdBsInfo) != null) {
                menuItem.setVisible(true);
            }
        }
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.paytmbank.walletnew.passbook.base.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.mMapSendReceiveBitmap = null;
        PassbookHelper.getImplListener().getOnDetachFromFragment();
        System.gc();
    }

    @Override // com.google.android.material.appbar.AppBarLayout.AAnYcst
    public void onOffsetChanged(AppBarLayout appBarLayout, int offset) {
        TextView textView;
        TextView textView2;
        Intrinsics.checkNotNullParameter(appBarLayout, "appBarLayout");
        if (offset == 0 || offset >= -270) {
            LinearLayout linearLayout = this.llToolbarBalance;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            LinearLayout linearLayout2 = this.llToolbarHeader;
            if (linearLayout2 == null || linearLayout2.getVisibility() != 8) {
                return;
            }
            HlXaNTZF hlXaNTZF = this.layoutSlideAnimationUtil;
            if (hlXaNTZF != null) {
                hlXaNTZF.eLbhX59K();
            }
            HlXaNTZF hlXaNTZF2 = this.layoutSlideAnimationUtil;
            if (hlXaNTZF2 != null) {
                hlXaNTZF2.aXYSYCVY();
            }
            LinearLayout linearLayout3 = this.llToolbarHeader;
            if (linearLayout3 != null) {
                linearLayout3.setVisibility(0);
            }
            if (this.mWalletType != PassbookType.PAYTM_POSTPAID.getValue() || (textView = this.mTvToolbarTitle) == null) {
                return;
            }
            textView.setText(getString(KOcix7AQ.wallet_passbook_pp_header));
            return;
        }
        LinearLayout linearLayout4 = this.llToolbarHeader;
        if (linearLayout4 != null) {
            linearLayout4.setVisibility(8);
        }
        LinearLayout linearLayout5 = this.llToolbarBalance;
        if (linearLayout5 == null || linearLayout5.getVisibility() != 8) {
            return;
        }
        HlXaNTZF hlXaNTZF3 = this.layoutSlideAnimationUtil;
        if (hlXaNTZF3 != null) {
            hlXaNTZF3.zDWsfFRp();
        }
        HlXaNTZF hlXaNTZF4 = this.layoutSlideAnimationUtil;
        if (hlXaNTZF4 != null) {
            hlXaNTZF4.eszJ2B0a();
        }
        LinearLayout linearLayout6 = this.llToolbarBalance;
        if (linearLayout6 != null) {
            linearLayout6.setVisibility(0);
        }
        if (this.mWalletType != PassbookType.PAYTM_POSTPAID.getValue() || (textView2 = this.mTvToolbarTitle) == null) {
            return;
        }
        textView2.setText(getString(KOcix7AQ.wallet_passbook_paytm_postpaid));
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == IN53Wicu.home) {
            onBackPressed();
        } else {
            if (item.getItemId() == IN53Wicu.action_passbook_search) {
                if (!isSearchActivity()) {
                    closeSearchView();
                    if (this.gtmKeyFrom != 100) {
                        sendPassbookSearchClickEvent();
                        sendPassbookSearchClickNewEvent();
                        sendPassbookSearchGAEvent();
                    }
                    Intent intent = new Intent(this, (Class<?>) PassbookSearchActivity.class);
                    intent.putExtra("title", getResources().getString(KOcix7AQ.wallet_passbook_search));
                    intent.putExtra("issearch", true);
                    intent.putExtra("sub_wallet_type", this.mWalletType);
                    startActivityForResult(intent, 10);
                }
                return true;
            }
            if (item.getItemId() == IN53Wicu.action_savingacc_help) {
                if (this.mWalletType == PassbookType.LOYALTY_WALLET.getValue() || this.mWalletType == PassbookType.GIFT_VOUCHER.getValue()) {
                    showKnowMoreDialog(this, this.mWalletType, this.mDisplayName);
                } else if (this.mWalletType == PassbookType.SAVINGS_ACCOUNT.getValue()) {
                    PassbookHelper.getImplListener().openWebViewActivity(this, isSavingAccountHelpVisible(), "");
                }
            } else if (item.getItemId() == IN53Wicu.action_how_it_works_bs_info) {
                LV4CzgpJ.Companion mY3jR = LV4CzgpJ.INSTANCE;
                CJRSubWallet cJRSubWallet = this.mSubWalletData;
                Intrinsics.checkNotNull(cJRSubWallet);
                FragmentManager supportFragmentManager = getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                mY3jR.eLbhX59K(cJRSubWallet, supportFragmentManager);
            }
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // com.paytmbank.walletnew.BcXKTU
    public void onP2BStatusREsponse(PBNetworkDataModel ijrPaytmDataModel) {
        if (isFinishing()) {
            return;
        }
        this.mP2BStatus = ijrPaytmDataModel instanceof CJRP2BStatus ? (CJRP2BStatus) ijrPaytmDataModel : null;
        handleP2BStatusResponse();
    }

    @Override // com.paytmbank.walletnew.BcXKTU
    public void onP2BStatusResponseError(Throwable error1) {
        if (isFinishing()) {
            return;
        }
        LiQxZ8.eszJ2B0a.eLbhX59K(this, error1, PassbookSubwalletActivity.class.getName());
    }

    @Override // com.paytmbank.walletnew.BcXKTU
    public void onPostPaidApiResponse(PBNetworkDataModel ijrPaytmDataModel) {
        if (isFinishing()) {
            return;
        }
        Intrinsics.checkNotNull(ijrPaytmDataModel, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.beans.postpaid.CJRPPUserProfileKycTnc");
        WhHljYR whHljYR = (WhHljYR) ijrPaytmDataModel;
        if (whHljYR.getAccounts() != null) {
            SbVH8J[] accounts = whHljYR.getAccounts();
            Intrinsics.checkNotNull(accounts);
            if (accounts.length > 0) {
                SbVH8J[] accounts2 = whHljYR.getAccounts();
                Intrinsics.checkNotNull(accounts2);
                for (SbVH8J sbVH8J : accounts2) {
                    String applicationStatus = sbVH8J.getApplicationStatus();
                    if (!TextUtils.isEmpty(applicationStatus) && StringsKt.equals(applicationStatus, "APPLICATION_CONFIRMED", true)) {
                        this.userProfileDataModel = whHljYR;
                        setPostPaidData(whHljYR);
                        Double availableCreditLimit = sbVH8J.getAvailableCreditLimit();
                        Intrinsics.checkNotNull(availableCreditLimit);
                        String str = new DecimalFormat(F2eIDhA8.aXYSYCVY(availableCreditLimit.doubleValue()), DecimalFormatSymbols.getInstance(Locale.ENGLISH)).format(sbVH8J.getAvailableCreditLimit());
                        this.walletBalance = str;
                        XrElQq xrElQq = XrElQq.rtsRj;
                        Intrinsics.checkNotNull(str);
                        TextView textView = this.mTvWalletBalance;
                        Intrinsics.checkNotNull(textView);
                        xrElQq.p7HVIC(str, textView);
                        String str2 = getString(KOcix7AQ.wallet_passbook_rs) + " " + this.walletBalance;
                        TextView textView2 = this.mTvToolbarTotalBalance;
                        Intrinsics.checkNotNull(textView2);
                        xrElQq.p7HVIC(str2, textView2);
                    }
                }
            }
        }
    }

    public final void onPostPaidLocalResponse() {
        WhHljYR whHljYR = this.userProfileDataModel;
        Intrinsics.checkNotNull(whHljYR);
        if (whHljYR.getAccounts() != null) {
            WhHljYR whHljYR2 = this.userProfileDataModel;
            Intrinsics.checkNotNull(whHljYR2);
            SbVH8J[] accounts = whHljYR2.getAccounts();
            Intrinsics.checkNotNull(accounts);
            if (accounts.length > 0) {
                WhHljYR whHljYR3 = this.userProfileDataModel;
                Intrinsics.checkNotNull(whHljYR3);
                SbVH8J[] accounts2 = whHljYR3.getAccounts();
                Intrinsics.checkNotNull(accounts2);
                for (SbVH8J sbVH8J : accounts2) {
                    String applicationStatus = sbVH8J.getApplicationStatus();
                    if (!TextUtils.isEmpty(applicationStatus) && StringsKt.equals(applicationStatus, "APPLICATION_CONFIRMED", true)) {
                        setPostPaidData(this.userProfileDataModel);
                        Double availableCreditLimit = sbVH8J.getAvailableCreditLimit();
                        Intrinsics.checkNotNull(availableCreditLimit);
                        String str = new DecimalFormat(F2eIDhA8.aXYSYCVY(availableCreditLimit.doubleValue()), DecimalFormatSymbols.getInstance(Locale.ENGLISH)).format(sbVH8J.getAvailableCreditLimit());
                        this.walletBalance = str;
                        XrElQq xrElQq = XrElQq.rtsRj;
                        Intrinsics.checkNotNull(str);
                        TextView textView = this.mTvWalletBalance;
                        Intrinsics.checkNotNull(textView);
                        xrElQq.p7HVIC(str, textView);
                        String str2 = getString(KOcix7AQ.wallet_passbook_rs) + " " + this.walletBalance;
                        TextView textView2 = this.mTvToolbarTotalBalance;
                        Intrinsics.checkNotNull(textView2);
                        xrElQq.p7HVIC(str2, textView2);
                    }
                }
            }
        }
    }

    @Override // com.paytmbank.walletnew.BcXKTU
    public void onPostPaidResponseEroor(Throwable error) {
        if (isFinishing()) {
            return;
        }
        showNetworkDialog(new DialogInterface.OnClickListener() { // from class: h9.SFMiYa
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                PassbookSubwalletActivity.onPostPaidResponseEroor$lambda$2(this.njNibPNp, dialogInterface, i10);
            }
        });
    }

    @Override // com.paytmbank.walletnew.BcXKTU
    public void onRedeemGvResponse(PBNetworkDataModel ijrPaytmDataModel) {
        ZTg5voY zTg5voY;
        if (isFinishing() || (zTg5voY = (ZTg5voY) ijrPaytmDataModel) == null || zTg5voY.getStatusCode() == null || !StringsKt.equals(zTg5voY.getStatusCode(), "SUCCESS", true)) {
            return;
        }
        if (zTg5voY.a() == null || zTg5voY.a().a() == null) {
            this.giftVoucherCount = 0;
            updateGVCount();
        } else {
            ArrayList arrayListA = zTg5voY.a().a();
            Intrinsics.checkNotNullExpressionValue(arrayListA, "getSubwalletStatusResponseList(...)");
            this.giftVoucherCount = arrayListA.size();
            updateGVCount();
        }
    }

    @Override // com.paytmbank.walletnew.BcXKTU
    public void onRedeemGvResponseEroor(Throwable error) {
        isFinishing();
    }

    @Override // com.paytmbank.walletnew.BcXKTU
    public void onSSOTokenError(PBNetworkCustomError networkError) {
        LiQxZ8.eszJ2B0a.aXYSYCVY(this, PassbookSubwalletActivity.class.getName(), null, networkError, false, true);
    }

    @Override // com.paytmbank.walletnew.BcXKTU
    public void onSavingAccountNotIssued() {
        if (isFinishing()) {
            return;
        }
        JmXmcSi jmXmcSi = new JmXmcSi(this);
        jmXmcSi.setTitle(getResources().getString(KOcix7AQ.wallet_passbook_saving_acc_error));
        jmXmcSi.zDWsfFRp(getResources().getString(KOcix7AQ.wallet_passbook_saving_acc_issues));
        jmXmcSi.setCancelable(false);
        jmXmcSi.eLbhX59K(-3, getString(KOcix7AQ.wallet_passbook_ok), new View.OnClickListener() { // from class: h9.HicDZW
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.finish();
            }
        });
        jmXmcSi.show();
    }

    @Override // com.paytmbank.walletnew.BcXKTU
    public void onSetBalanceCheck(String accountNumber) {
        this.mAccountNumber = accountNumber;
        if (this.isPasscodeAsked) {
            FjpcyPCD fjpcyPCD = this.mPresenter;
            if (fjpcyPCD != null) {
                fjpcyPCD.qLLw0g();
            }
            FjpcyPCD fjpcyPCD2 = this.mPresenter;
            if (fjpcyPCD2 != null) {
                fjpcyPCD2.osx7Pl0E(this.mAccountNumber);
                return;
            }
            return;
        }
        if (!AliKj1I.eszJ2B0a()) {
            Intent intent = new Intent();
            intent.putExtra("ENTER_HEADER", "paytm_saving_account_confirm");
            PassbookHelper.getImplListener().verifyPasscodeActivity(this, intent);
            startActivityForResult(intent, 101);
            return;
        }
        FjpcyPCD fjpcyPCD3 = this.mPresenter;
        if (fjpcyPCD3 != null) {
            fjpcyPCD3.qLLw0g();
        }
        FjpcyPCD fjpcyPCD4 = this.mPresenter;
        if (fjpcyPCD4 != null) {
            fjpcyPCD4.osx7Pl0E(this.mAccountNumber);
        }
        this.isPasscodeAsked = true;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00c5  */
    @Override // com.paytmbank.walletnew.BcXKTU
    public void onSetToolbar() {
        String str;
        Toolbar toolbar = (Toolbar) findViewById(IN53Wicu.toolbar);
        this.mToolbar = toolbar;
        setSupportActionBar(toolbar);
        Toolbar toolbar2 = this.mToolbar;
        if (toolbar2 != null) {
            toolbar2.setNavigationIcon(VxC6IxVA.pb_wallet_arrow_with_tail_left);
        }
        ActionBar supportActionBar = getSupportActionBar();
        Intrinsics.checkNotNull(supportActionBar);
        supportActionBar.mK94T(false);
        Toolbar toolbar3 = this.mToolbar;
        this.mTvToolbarTitle = toolbar3 != null ? (TextView) toolbar3.findViewById(IN53Wicu.toolbar_title) : null;
        Toolbar toolbar4 = this.mToolbar;
        this.toolbarHeaderTitle = toolbar4 != null ? (TextView) toolbar4.findViewById(IN53Wicu.toolbar_header_title) : null;
        Toolbar toolbar5 = this.mToolbar;
        this.mTvToolbarTotalBalance = toolbar5 != null ? (TextView) toolbar5.findViewById(IN53Wicu.tv_toolbar_total_balance) : null;
        Lx1jI.eeLOeo0r(this, this.mTvToolbarTitle, 0);
        Toolbar toolbar6 = this.mToolbar;
        this.llToolbarBalance = toolbar6 != null ? (LinearLayout) toolbar6.findViewById(IN53Wicu.ll_toolbar_balance) : null;
        Toolbar toolbar7 = this.mToolbar;
        this.llToolbarHeader = toolbar7 != null ? (LinearLayout) toolbar7.findViewById(IN53Wicu.ll_toolbar_header) : null;
        TextView textView = this.mTvToolbarTitle;
        if (textView != null) {
            textView.setTextSize(19.0f);
        }
        Toolbar toolbar8 = this.mToolbar;
        if (toolbar8 != null) {
            toolbar8.setNavigationOnClickListener(new View.OnClickListener() { // from class: h9.W7Cnq5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.njNibPNp.onBackPressed();
                }
            });
        }
        Toolbar toolbar9 = this.mToolbar;
        if (toolbar9 != null) {
            toolbar9.post(new Runnable() { // from class: h9.GU39Hcg
                @Override // java.lang.Runnable
                public final void run() {
                    PassbookSubwalletActivity.onSetToolbar$lambda$8(this.njNibPNp);
                }
            });
        }
        this.layoutSlideAnimationUtil = new HlXaNTZF(this, this.llToolbarBalance, this.llToolbarHeader);
        TextView textView2 = this.mTvToolbarTitle;
        if (textView2 != null) {
            textView2.setText(this.activityTitle);
        }
        if (TextUtils.isEmpty(this.mDisplayAmount)) {
            str = "---";
        } else {
            String str2 = this.mDisplayAmount;
            Intrinsics.checkNotNull(str2);
            if (Double.parseDouble(str2) >= 0.0d) {
                str = this.mDisplayAmount;
            } else {
                str = "---";
            }
        }
        this.walletBalance = str;
        XrElQq xrElQq = XrElQq.rtsRj;
        String str3 = getString(KOcix7AQ.wallet_passbook_rs) + " " + this.walletBalance;
        TextView textView3 = this.mTvToolbarTotalBalance;
        Intrinsics.checkNotNull(textView3);
        xrElQq.p7HVIC(str3, textView3);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        FjpcyPCD fjpcyPCD = this.mPresenter;
        if (fjpcyPCD != null) {
            fjpcyPCD.mTWLV();
        }
        this.walletBalance = "---";
        findViewById(IN53Wicu.account_block_layout).setVisibility(8);
        if (TextUtils.isEmpty(this.mDisplayAmount)) {
            TextView textView = this.tvIssuedBy;
            if (textView != null) {
                textView.setVisibility(8);
            }
            RequestFetchbalanceApi();
            return;
        }
        int i10 = this.mWalletType;
        PassbookType passbookType = PassbookType.SAVINGS_ACCOUNT;
        if (i10 == passbookType.getValue()) {
            this.isPasscodeAsked = true;
        }
        String str = this.mDisplayAmount;
        Intrinsics.checkNotNull(str);
        if (Double.parseDouble(str) <= 0.0d && this.mWalletType == passbookType.getValue()) {
            RequestFetchbalanceApi();
            return;
        }
        XrElQq xrElQq = XrElQq.rtsRj;
        xrElQq.hvhb3(this, this.mDisplayAmount);
        String str2 = this.mDisplayAmount;
        Intrinsics.checkNotNull(str2);
        if (Double.parseDouble(str2) >= 0.0d) {
            this.walletBalance = this.mDisplayAmount;
            String str3 = this.walletBalance;
            Intrinsics.checkNotNull(str3);
            DecimalFormat decimalFormat = new DecimalFormat(F2eIDhA8.aXYSYCVY(Double.parseDouble(str3)), DecimalFormatSymbols.getInstance(Locale.ENGLISH));
            String str4 = this.walletBalance;
            Intrinsics.checkNotNull(str4);
            this.walletBalance = decimalFormat.format(Double.parseDouble(str4));
        }
        String str5 = this.walletBalance;
        Intrinsics.checkNotNull(str5);
        TextView textView2 = this.mTvWalletBalance;
        Intrinsics.checkNotNull(textView2);
        xrElQq.p7HVIC(str5, textView2);
        String str6 = getString(KOcix7AQ.wallet_passbook_rs) + " " + this.walletBalance;
        TextView textView3 = this.mTvToolbarTotalBalance;
        Intrinsics.checkNotNull(textView3);
        xrElQq.p7HVIC(str6, textView3);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        FjpcyPCD fjpcyPCD = this.mPresenter;
        if (fjpcyPCD != null) {
            fjpcyPCD.rJCQt16();
        }
    }

    public final void setMAccountNumber(String str) {
        this.mAccountNumber = str;
    }

    public final void setMTagSavedLl(LinearLayout linearLayout) {
        this.mTagSavedLl = linearLayout;
    }

    public final void setWalletTabString(String[] strArr) {
        Intrinsics.checkNotNullParameter(strArr, "<set-?>");
        this.walletTabString = strArr;
    }

    public final void setsendReceiveDrawableMap(String txntype, Drawable txnTypeBMP) {
        Intrinsics.checkNotNullParameter(txntype, "txntype");
        LinkedHashMap<String, Drawable> linkedHashMap = this.mMapSendReceiveBitmap;
        Intrinsics.checkNotNull(linkedHashMap);
        if (linkedHashMap.get(txntype) == null) {
            LinkedHashMap<String, Drawable> linkedHashMap2 = this.mMapSendReceiveBitmap;
            Intrinsics.checkNotNull(linkedHashMap2);
            linkedHashMap2.put(txntype, txnTypeBMP);
        }
    }

    public final void showKnowMoreDialog(final Context context, final int subWalletType, String displayName) {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(UpCEL.wallet_pass_dialog_sub_wallet_know_more, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        View viewFindViewById = viewInflate.findViewById(IN53Wicu.iv_know_more);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        AppCompatImageView appCompatImageView = (AppCompatImageView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(IN53Wicu.tv_know_more_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(IN53Wicu.tv_know_more_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(IN53Wicu.tv_know_more_info);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(IN53Wicu.tv_learn_more);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        TextView textView4 = (TextView) viewFindViewById5;
        ImageView imageView = (ImageView) viewInflate.findViewById(IN53Wicu.iv_close);
        imageView.setColorFilter(GOEop.wallet_black_300);
        textView4.setVisibility(8);
        if (subWalletType == PassbookType.FIXED_DEPOSIT.getValue()) {
            appCompatImageView.setImageResource(VxC6IxVA.wallet_pass_ic_fixed_deposit_graphic);
            textView.setText(context.getString(KOcix7AQ.wallet_passbook_fixed_deposit_title_know_more));
            textView2.setText(context.getString(KOcix7AQ.wallet_passbook_fixed_deposit_text_know_more));
            textView3.setText(context.getString(KOcix7AQ.wallet_passbook_fixed_deposit_info_know_more));
            textView4.setText(context.getString(KOcix7AQ.wallet_passbook_fixed_deposit_learn_more));
            textView4.setVisibility(0);
        } else if (subWalletType == PassbookType.FOOD_WALLET.getValue()) {
            appCompatImageView.setImageResource(VxC6IxVA.wallet_pass_ic_food_wallet_graphic);
            textView.setText(context.getString(KOcix7AQ.wallet_passbook_food_wallet_title_know_more));
            textView2.setText(context.getString(KOcix7AQ.wallet_passbook_food_wallet_text_know_more));
            textView3.setText(context.getString(KOcix7AQ.wallet_passbook_food_wallet_info_know_more));
            textView4.setText(context.getString(KOcix7AQ.wallet_passbook_food_wallet_learn_more));
            textView4.setVisibility(0);
        } else if (subWalletType == PassbookType.GIFT_CARDS.getValue()) {
            appCompatImageView.setImageResource(VxC6IxVA.wallet_pass_ic_gift_wallet_graphic);
            textView.setText(context.getString(KOcix7AQ.wallet_passbook_gift_wallet_title_know_more));
            textView2.setText(context.getString(KOcix7AQ.wallet_passbook_gift_wallet_text_know_more));
            textView3.setText(context.getString(KOcix7AQ.wallet_passbook_gift_wallet_info_know_more));
            textView4.setText(context.getString(KOcix7AQ.wallet_passbook_gift_wallet_learn_more));
        } else if (subWalletType == PassbookType.GIFT_VOUCHER.getValue()) {
            appCompatImageView.setImageResource(VxC6IxVA.wallet_pass_ic_gift_voucher);
            appCompatImageView.getLayoutParams().height = Lx1jI.fJF5ikJ(90, appCompatImageView.getContext());
            textView.setText(com.paytmbank.walletnew.RFQ3AA8.rtsRj.i79wcYC(this.mContext));
            textView2.setText(context.getString(KOcix7AQ.wallet_passbook_gift_voucher_issued));
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = context.getString(KOcix7AQ.wallet_passbook_gift_voucher_wallet_info_know_more);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{displayName}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView3.setText(str);
            textView4.setVisibility(0);
            String string2 = context.getString(KOcix7AQ.wallet_passbook_learn_more_paytm_gift_voucher);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String str2 = String.format(string2, Arrays.copyOf(new Object[]{displayName}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            textView4.setText(str2);
        } else if (subWalletType == PassbookType.LOYALTY_WALLET.getValue()) {
            appCompatImageView.setImageResource(VxC6IxVA.wallet_pass_ic_paytm_loyalty);
            appCompatImageView.getLayoutParams().height = Lx1jI.fJF5ikJ(90, appCompatImageView.getContext());
            textView.setText(NaInibRC.rjljd6i().uTIfLNK0());
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String string3 = context.getString(KOcix7AQ.wallet_passbook_loyalty_wallet_text_know_more);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            String str3 = String.format(string3, Arrays.copyOf(new Object[]{displayName, displayName, displayName}, 3));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            textView2.setText(str3);
            String string4 = context.getString(KOcix7AQ.wallet_passbook_loyalty_wallet_info_know_more);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            String str4 = String.format(string4, Arrays.copyOf(new Object[]{displayName}, 1));
            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
            textView3.setText(str4);
            String string5 = context.getString(KOcix7AQ.wallet_passbook_loyality_learn_more);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            String str5 = String.format(string5, Arrays.copyOf(new Object[]{displayName}, 1));
            Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
            textView4.setText(str5);
            textView4.setVisibility(0);
        } else if (subWalletType == PassbookType.TOLL.getValue()) {
            appCompatImageView.setImageResource(VxC6IxVA.wallet_pass_ic_toll_wallet_graphic);
            textView.setText(context.getString(KOcix7AQ.wallet_passbook_toll_wallet_title_know_more));
            textView2.setText(context.getString(KOcix7AQ.wallet_passbook_toll_wallet_text_know_more));
            textView3.setText(Html.fromHtml(context.getString(KOcix7AQ.wallet_passbook_toll_wallet_learn_more), 0));
            textView3.setTextColor(Color.parseColor("#00baf2"));
            textView3.setOnClickListener(new View.OnClickListener() { // from class: h9.VI3TfJlk
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PassbookSubwalletActivity.showKnowMoreDialog$lambda$14(context, view);
                }
            });
        }
        final BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(context);
        bottomSheetDialog.setContentView(viewInflate);
        bottomSheetDialog.setOnShowListener(new LNd998w());
        Object parent = viewInflate.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from((View) parent);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
        bottomSheetDialog.setOnDismissListener(new N1vNRFSd(bottomSheetBehaviorFrom));
        bottomSheetBehaviorFrom.setState(3);
        bottomSheetDialog.show();
        imageView.setOnClickListener(new View.OnClickListener() { // from class: h9.Gyx10a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                bottomSheetDialog.cancel();
            }
        });
        textView4.setOnClickListener(new View.OnClickListener() { // from class: h9.XbU7b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PassbookSubwalletActivity.showKnowMoreDialog$lambda$16(bottomSheetDialog, this, subWalletType, context, view);
            }
        });
    }

    @Override // com.paytmbank.walletnew.BcXKTU
    public void showLoader() {
        LinearLayout linearLayout = this.mLoaderLl;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        IXjeG.eszJ2B0a.eLbhX59K(this.mWalletLoaderView);
    }

    @Override // com.paytmbank.walletnew.BcXKTU
    public void showSendMoneyLoader() {
        LinearLayout linearLayout = this.send_money_loader_ll;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        IXjeG.eszJ2B0a.eLbhX59K(this.mSendMoneyLoader);
    }

    @Override // com.paytmbank.walletnew.BcXKTU
    public void updateSavingAccBlockView(TEyEX.MY3jR accountFreezeDescription) {
        if (this.mWalletType == PassbookType.SAVINGS_ACCOUNT.getValue()) {
            try {
                final JSONObject jSONObject = new JSONObject(accountFreezeDescription != null ? accountFreezeDescription.f3077d : null);
                View viewFindViewById = findViewById(IN53Wicu.sa_titleTv);
                Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
                ((TextView) viewFindViewById).setText(jSONObject.optString(SFMiYa.UTILITY_KEY_DESCRIPTION));
                View viewFindViewById2 = findViewById(IN53Wicu.sa_subtitleTv);
                Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
                ((TextView) viewFindViewById2).setText(jSONObject.optString("reason"));
                int i10 = IN53Wicu.sa_actionBtn;
                View viewFindViewById3 = findViewById(i10);
                Intrinsics.checkNotNull(viewFindViewById3, "null cannot be cast to non-null type android.widget.TextView");
                ((TextView) viewFindViewById3).setText(jSONObject.optString("action_text"));
                findViewById(i10).setOnClickListener(new View.OnClickListener() { // from class: h9.VVpVRy
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        PassbookSubwalletActivity.updateSavingAccBlockView$lambda$17(jSONObject, this, view);
                    }
                });
                findViewById(IN53Wicu.account_block_layout).setVisibility(0);
            } catch (JSONException unused) {
            }
        }
    }

    private final String getLabel() {
        return qYkcJkCHDCbfS.jsdm;
    }

    private final void updateIssuermetadataForNewPassbook() {
        ArrayList<CJRSubWallet> subWalletList;
        ArrayList<CJRSubWallet> subWalletList2;
        ArrayList<CJRSubWallet> subWalletList3;
        MultiSubWallet multiSubWallet = (MultiSubWallet) this.mSubWalletData;
        CJRSubWallet cJRSubWallet = (multiSubWallet == null || (subWalletList3 = multiSubWallet.getSubWalletList()) == null) ? null : subWalletList3.get(0);
        String str = HKdYpEQOaC.uiTeFnINksWSjLD;
        if (cJRSubWallet != null) {
            MultiSubWallet multiSubWallet2 = (MultiSubWallet) this.mSubWalletData;
            if (((multiSubWallet2 == null || (subWalletList2 = multiSubWallet2.getSubWalletList()) == null) ? null : subWalletList2.get(0)) instanceof MultiSubWallet) {
                LinearLayout linearLayout = this.singleSubWalletLayout;
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                }
                LinearLayout linearLayout2 = this.multipleSubWalletLayout;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(0);
                }
                MultiSubWallet multiSubWallet3 = (MultiSubWallet) this.mSubWalletData;
                CJRSubWallet cJRSubWallet2 = (multiSubWallet3 == null || (subWalletList = multiSubWallet3.getSubWalletList()) == null) ? null : subWalletList.get(0);
                Intrinsics.checkNotNull(cJRSubWallet2, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.main.entity.MultiSubWallet");
                ArrayList<CJRSubWallet> subWalletList4 = ((MultiSubWallet) cJRSubWallet2).getSubWalletList();
                Intrinsics.checkNotNullExpressionValue(subWalletList4, str);
                sortListData(subWalletList4);
                Pjwub pjwub = new Pjwub(this, subWalletList4);
                ViewPager viewPager = this.multipleSubWalletPager;
                if (viewPager != null) {
                    viewPager.setAdapter(pjwub);
                }
                CirclePageIndicator circlePageIndicator = this.indicator;
                Intrinsics.checkNotNull(circlePageIndicator);
                circlePageIndicator.setViewPager(this.multipleSubWalletPager);
                int defaultSelection = getDefaultSelection(subWalletList4);
                ViewPager viewPager2 = this.multipleSubWalletPager;
                if (viewPager2 != null) {
                    viewPager2.setCurrentItem(defaultSelection, true);
                }
                MultiSubWallet multiSubWallet4 = (MultiSubWallet) this.mSubWalletData;
                Intrinsics.checkNotNull(multiSubWallet4);
                DecimalFormat decimalFormat = new DecimalFormat(F2eIDhA8.aXYSYCVY(multiSubWallet4.getMBalance()), DecimalFormatSymbols.getInstance(Locale.ENGLISH));
                MultiSubWallet multiSubWallet5 = (MultiSubWallet) this.mSubWalletData;
                String str2 = decimalFormat.format(multiSubWallet5 != null ? Double.valueOf(multiSubWallet5.getMBalance()) : null);
                this.walletBalance = str2;
                XrElQq xrElQq = XrElQq.rtsRj;
                Intrinsics.checkNotNull(str2);
                TextView textView = this.mTvWalletBalance;
                Intrinsics.checkNotNull(textView);
                xrElQq.p7HVIC(str2, textView);
                String str3 = getString(KOcix7AQ.wallet_passbook_rs) + " " + this.walletBalance;
                TextView textView2 = this.mTvToolbarTotalBalance;
                Intrinsics.checkNotNull(textView2);
                xrElQq.p7HVIC(str3, textView2);
                return;
            }
        }
        LinearLayout linearLayout3 = this.singleSubWalletLayout;
        if (linearLayout3 != null) {
            linearLayout3.setVisibility(0);
        }
        LinearLayout linearLayout4 = this.multipleSubWalletLayout;
        if (linearLayout4 != null) {
            linearLayout4.setVisibility(8);
        }
        CJRSubWallet cJRSubWallet3 = this.mSubWalletData;
        if (cJRSubWallet3 == null || !(cJRSubWallet3 instanceof MultiSubWallet)) {
            TextView textView3 = this.tvIssuedBy;
            if (textView3 != null) {
                textView3.setVisibility(8);
                return;
            }
            return;
        }
        Intrinsics.checkNotNull(cJRSubWallet3, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.main.entity.MultiSubWallet");
        ArrayList<CJRSubWallet> subWalletList5 = ((MultiSubWallet) cJRSubWallet3).getSubWalletList();
        Intrinsics.checkNotNullExpressionValue(subWalletList5, str);
        if (subWalletList5.size() > 0 && !IJQvNt.aXYSYCVY(subWalletList5.get(0).getMIssuerMetadata())) {
            TextView textView4 = this.tvIssuedBy;
            if (textView4 != null) {
                CJRSubWallet cJRSubWallet4 = this.mSubWalletData;
                Intrinsics.checkNotNull(cJRSubWallet4, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.main.entity.MultiSubWallet");
                textView4.setText(((MultiSubWallet) cJRSubWallet4).getSubWalletList().get(0).getMIssuerMetadata());
            }
            TextView textView5 = this.tvIssuedBy;
            if (textView5 != null) {
                textView5.setVisibility(0);
            }
        }
        if (subWalletList5.size() <= 0 || IJQvNt.aXYSYCVY(subWalletList5.get(0).getMExpiry())) {
            return;
        }
        TextView textView6 = this.tvRequestExpires;
        if (textView6 != null) {
            textView6.setVisibility(0);
        }
        TextView textView7 = this.tvRequestExpires;
        if (textView7 != null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = getResources().getString(KOcix7AQ.wallet_passbook_food_wallet_expires);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            com.paytmbank.walletnew.RFQ3AA8 rfq3aa8 = com.paytmbank.walletnew.RFQ3AA8.rtsRj;
            CJRSubWallet cJRSubWallet5 = this.mSubWalletData;
            Intrinsics.checkNotNull(cJRSubWallet5, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.main.entity.MultiSubWallet");
            String str4 = String.format(string, Arrays.copyOf(new Object[]{rfq3aa8.jbLylZb7(((MultiSubWallet) cJRSubWallet5).getSubWalletList().get(0).getMExpiry())}, 1));
            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
            textView7.setText(str4);
        }
    }

    private final void handleTransferToBankClick(Intent intent) {
        if (Lx1jI.eGN7m5(this) && this.mP2BStatus != null) {
            PassbookHelper.getImplListener().openTransferToBankActivity(this, this.mP2BStatus, intent);
            return;
        }
        if (!Lx1jI.eGN7m5(this)) {
            Toast.makeText(this, getResources().getString(KOcix7AQ.wallet_passbook_err_nonetwork_msg), 1).show();
            return;
        }
        if (this.mP2BStatus == null) {
            Toast.makeText(this, getResources().getString(KOcix7AQ.wallet_passbook_please_wait_while_we_fetch_some_details), 1).show();
            FjpcyPCD fjpcyPCD = this.mPresenter;
            if (fjpcyPCD != null) {
                fjpcyPCD.rjljd6i();
            }
        }
    }

    @Override // com.paytmbank.walletnew.passbook.subWallet.IJRAddMoneyHelperListener
    public void onAddMoneyRequestComplete() {
    }

    @Override // com.paytmbank.walletnew.passbook.subWallet.IJRAddMoneyHelperListener
    public void onAddMoneyRequestStart() {
    }
}
