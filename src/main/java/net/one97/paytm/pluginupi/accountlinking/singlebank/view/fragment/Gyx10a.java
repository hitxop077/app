package net.one97.paytm.pluginupi.accountlinking.singlebank.view.fragment;

import Mj.UpiBankPspDetail;
import Mj.UpiSinglePspBankAccount;
import android.content.Context;
import android.content.Intent;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.UvR31Td;
import androidx.recyclerview.widget.LinearLayoutManager;
import easypay.manager.Constants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.eventflux.model.H5MapperUpiEventModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.accountlinking.singlebank.view.activity.SingleBankLinkingActivity;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.selectbank.view.activity.UpiPluginBankLAPActivity;
import net.one97.storefront.utils.SFConstants;
import p176fn.XDu.zkhTrzmEWKTQ;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 ©\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002ª\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0005J\u0019\u0010\u000e\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0005J\u000f\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0005J\u000f\u0010\u0012\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0005J\u000f\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0005J\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0005J\u000f\u0010\u0019\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\u0005J\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\nJ\u001f\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\bH\u0002¢\u0006\u0004\b \u0010\u0005J\u0017\u0010\"\u001a\u00020\b2\u0006\u0010!\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010\nJ\u000f\u0010#\u001a\u00020\bH\u0002¢\u0006\u0004\b#\u0010\u0005J\u000f\u0010$\u001a\u00020\bH\u0002¢\u0006\u0004\b$\u0010\u0005J\u000f\u0010%\u001a\u00020\bH\u0002¢\u0006\u0004\b%\u0010\u0005J\u000f\u0010&\u001a\u00020\bH\u0002¢\u0006\u0004\b&\u0010\u0005J\u000f\u0010'\u001a\u00020\bH\u0002¢\u0006\u0004\b'\u0010\u0005J\u000f\u0010(\u001a\u00020\bH\u0002¢\u0006\u0004\b(\u0010\u0005J\u000f\u0010)\u001a\u00020\bH\u0002¢\u0006\u0004\b)\u0010\u0005J\u0017\u0010+\u001a\u00020\b2\u0006\u0010*\u001a\u00020\u0006H\u0002¢\u0006\u0004\b+\u0010\nJ\u0017\u0010-\u001a\u00020,2\u0006\u0010!\u001a\u00020\u0006H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\b2\u0006\u0010/\u001a\u00020\u0006H\u0002¢\u0006\u0004\b0\u0010\nJ\u001f\u00102\u001a\u00020\b2\u0006\u0010/\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u0006H\u0002¢\u0006\u0004\b2\u0010\u001fJ\u001d\u00105\u001a\u00020\b2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u000603H\u0002¢\u0006\u0004\b5\u00106J\u0019\u00109\u001a\u00020\b2\b\u00108\u001a\u0004\u0018\u000107H\u0016¢\u0006\u0004\b9\u0010:J+\u0010@\u001a\u00020?2\u0006\u0010<\u001a\u00020;2\b\u0010>\u001a\u0004\u0018\u00010=2\b\u00108\u001a\u0004\u0018\u000107H\u0016¢\u0006\u0004\b@\u0010AJ\u0019\u0010D\u001a\u00020\b2\b\u0010C\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0004\bD\u0010EJ!\u0010G\u001a\u00020\b2\u0006\u0010F\u001a\u00020?2\b\u00108\u001a\u0004\u0018\u000107H\u0016¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\bH\u0016¢\u0006\u0004\bI\u0010\u0005J5\u0010N\u001a\u00020\b2\b\u0010J\u001a\u0004\u0018\u00010\u00062\b\u0010K\u001a\u0004\u0018\u00010\u00062\b\u0010L\u001a\u0004\u0018\u00010\u00062\u0006\u0010M\u001a\u00020\u0006H\u0016¢\u0006\u0004\bN\u0010OJ5\u0010P\u001a\u00020\b2\b\u0010J\u001a\u0004\u0018\u00010\u00062\b\u0010K\u001a\u0004\u0018\u00010\u00062\b\u0010L\u001a\u0004\u0018\u00010\u00062\u0006\u0010M\u001a\u00020\u0006H\u0016¢\u0006\u0004\bP\u0010OJ\u0019\u0010R\u001a\u00020\b2\b\u0010Q\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\bR\u0010\nJ#\u0010T\u001a\u00020\b2\b\u0010J\u001a\u0004\u0018\u00010\u00062\b\u0010S\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\bT\u0010\u001fJ\u0019\u0010V\u001a\u00020\b2\b\u0010U\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\bV\u0010\nJ\u000f\u0010W\u001a\u00020\u0006H\u0016¢\u0006\u0004\bW\u0010XJ-\u0010Z\u001a\u00020\b2\b\u0010U\u001a\u0004\u0018\u00010\u00062\b\u0010Y\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\bZ\u0010[J\u0019\u0010\\\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\\\u0010\u000fJ#\u0010^\u001a\u00020\b2\b\u0010*\u001a\u0004\u0018\u00010\u00062\b\u0010]\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b^\u0010\u001fJ#\u0010_\u001a\u00020\b2\b\u0010U\u001a\u0004\u0018\u00010\u00062\b\u0010Y\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b_\u0010\u001fJ7\u0010b\u001a\u00020\b2\b\u0010`\u001a\u0004\u0018\u00010\u00062\b\u0010M\u001a\u0004\u0018\u00010\u00062\b\u0010a\u001a\u0004\u0018\u00010\f2\b\u0010Q\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\bb\u0010cJ\u0019\u0010d\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\bd\u0010\u000fJ\u0019\u0010g\u001a\u00020\b2\b\u0010f\u001a\u0004\u0018\u00010eH\u0016¢\u0006\u0004\bg\u0010hJ#\u0010k\u001a\u00020\b2\b\u0010i\u001a\u0004\u0018\u00010\u00062\b\u0010j\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\bk\u0010\u001fJ\u000f\u0010l\u001a\u00020\bH\u0016¢\u0006\u0004\bl\u0010\u0005J\u0017\u0010n\u001a\u00020\b2\u0006\u0010m\u001a\u000207H\u0016¢\u0006\u0004\bn\u0010:J\u000f\u0010o\u001a\u00020\bH\u0016¢\u0006\u0004\bo\u0010\u0005J\u0017\u0010q\u001a\u00020\b2\b\u0010K\u001a\u0004\u0018\u00010p¢\u0006\u0004\bq\u0010rJ-\u0010s\u001a\u00020\b2\b\u0010U\u001a\u0004\u0018\u00010\u00062\b\u0010Y\u001a\u0004\u0018\u00010\u00062\b\u0010!\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\bs\u0010[J\u0017\u0010u\u001a\u00020\b2\b\u0010t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\bu\u0010\nJ\r\u0010v\u001a\u00020\b¢\u0006\u0004\bv\u0010\u0005J\u000f\u0010w\u001a\u00020\bH\u0016¢\u0006\u0004\bw\u0010\u0005R\u0016\u0010{\u001a\u00020x8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\by\u0010zR\u0018\u0010~\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010}R\u001a\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u0019\u0010\u0083\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0080\u0001R\u0019\u0010\u0085\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0080\u0001R\u001c\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0086\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001b\u0010\u008c\u0001\u001a\u0004\u0018\u00010p8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0019\u0010\u008f\u0001\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0019\u0010\u0091\u0001\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u008e\u0001R\u0019\u0010\u0093\u0001\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u008e\u0001R\u001a\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R\u001c\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u0096\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u0019\u0010\u009b\u0001\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u008e\u0001R\u0019\u0010\u009d\u0001\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u008e\u0001R\u0018\u0010¡\u0001\u001a\u00030\u009e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u0016\u0010£\u0001\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b¢\u0001\u0010XR\u0016\u0010¥\u0001\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b¤\u0001\u0010XR\u0017\u0010¨\u0001\u001a\u00020,8BX\u0082\u0004¢\u0006\b\u001a\u0006\b¦\u0001\u0010§\u0001¨\u0006«\u0001"}, d2 = {"Lnet/one97/paytm/pluginupi/accountlinking/singlebank/view/fragment/Gyx10a;", "Lsd/HicDZW;", "Lsj/AAnYcst;", "", "<init>", "()V", "", SDKConstants.ICON_URL, "", "rVUZ0kT", "(Ljava/lang/String;)V", "cHqesYC", "Lnet/one97/paytm/pluginupi/common/model/ItX6BnZf;", "userUpiDetails", "gPR8wSDL", "(Lnet/one97/paytm/pluginupi/common/model/ItX6BnZf;)V", "eeNMl", "bbm3Ae8Q", "sxFvHXY", "eKMa02P", "", "reqCode", "ncaY0ovd", "(I)V", "showLoading", "hideLoading", "msg", "o5jRF", "primaryMsg", "secondaryMsg", "hKDYFgjB", "(Ljava/lang/String;Ljava/lang/String;)V", "onSessionTimeOut", "responseCode", "yhZm6", "nixfT0", "xdu68", "ujRx4Hw0", "b2Rm3GCi", "y2LsG", "kizXFy", "aIDER", "errorCode", "kNsovV", "", "r3XKhbvb", "(Ljava/lang/String;)Z", "action", "egPsQi", "eventLabel", "eLTtT", "", "labels", "xUx1Ru", "(Ljava/util/List;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lsj/MY3jR;", "bankLinkingViewModel", "yuVF0a", "(Lsj/MY3jR;)V", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "gTWZq6s", "respCode", "accountProvider", "autoBankLinkingIfsc", "message", "e0iijGfH", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "adXMZ", "mAccountProviderName", "bxY7oY", "respMessage", "bJqVw", Constants.EVENTS_BANK_NAME, "ovlLw", "lxTJQA", "()Ljava/lang/String;", "mob", "jU0WYe", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "kTQyJgB", "errorMsg", "roOlr", "i79wcYC", "response", "finalUpiDetails", "qIFPdAS", "(Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/pluginupi/common/model/ItX6BnZf;Ljava/lang/String;)V", "s7zrvy2V", "Llk/MY3jR;", "commonMapperData", "kEFka3", "(Llk/MY3jR;)V", "resCode", "resMsg", "lyNDS", "nZssKt", "outState", "onSaveInstanceState", "onDetach", "Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$MY3jR;", "wfoNLtWI", "(Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$MY3jR;)V", "jbLylZb7", "label", "zqnm7T", "eYV4OT", "onDestroy", "Lmp/HicDZW;", "njNibPNp", "Lmp/HicDZW;", "binding", "vo5p9AUA", "Lsj/MY3jR;", "viewmodel", "gmzPK", "Ljava/lang/String;", "mVpa", "zYD7SXW6", "preferredPsp", "xINpNt2d", "pspToDeb", "LRj/AAnYcst;", "fdmP9GD", "LRj/AAnYcst;", "mProfileState", "vskcqLTQ", "Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$MY3jR;", "mSelectedBank", "pz7TsV", "Z", "initiateCompleteFlow", "dNE3s", "isUserRestrictedForOB", "i2VlO", "sendNewLapPulse", "zigsCJW", "Lnet/one97/paytm/pluginupi/common/model/ItX6BnZf;", "Lik/RFQ3AA8;", "ca3iT", "Lik/RFQ3AA8;", "eventFluxSubscriber", "bBHqyf", "withoutConsentFlow", "xnFvJEz", "isVpaOnly", "Landroid/text/TextWatcher;", "cOkM2", "Landroid/text/TextWatcher;", "mVpaWatcher", "awwDYus", "source", "nZA6mbkU", "flowName", "bPMWP", "()Z", "isInResumedState", "sRtu3PUY", "MY3jR", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Gyx10a extends p562sd.HicDZW implements p568sj.AAnYcst {

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int ytgMq = 8;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public boolean withoutConsentFlow;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public p265ik.RFQ3AA8 eventFluxSubscriber;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public boolean isUserRestrictedForOB;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public Rj.AAnYcst mProfileState;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public String mVpa;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public p394mp.HicDZW binding;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public boolean initiateCompleteFlow;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public p568sj.MY3jR viewmodel;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR mSelectedBank;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public boolean isVpaOnly;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public net.one97.paytm.pluginupi.common.model.ItX6BnZf userUpiDetails;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public String preferredPsp = "";

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public String pspToDeb = "";

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public boolean sendNewLapPulse = true;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final TextWatcher mVpaWatcher = new RFQ3AA8();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Zj.RFQ3AA8 {
        public AAnYcst() {
        }

        @Override // Zj.RFQ3AA8
        public void onError(String debError) {
            Intrinsics.checkNotNullParameter(debError, "debError");
            FragmentActivity activity = Gyx10a.this.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }

        @Override // Zj.RFQ3AA8
        public void onSuccess(boolean z10) {
            p568sj.MY3jR mY3jR = Gyx10a.this.viewmodel;
            if (mY3jR != null) {
                mY3jR.osx7Pl0E();
            }
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.pluginupi.accountlinking.singlebank.view.fragment.Gyx10a$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Gyx10a aXYSYCVY(Companion companion, net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR, String str, Rj.AAnYcst aAnYcst, Boolean bool, String str2, Boolean bool2, String str3, int i10, Object obj) {
            if ((i10 & 16) != 0) {
                str2 = "";
            }
            if ((i10 & 32) != 0) {
                bool2 = Boolean.FALSE;
            }
            if ((i10 & 64) != 0) {
                str3 = "";
            }
            return companion.eszJ2B0a(c1889MY3jR, str, aAnYcst, bool, str2, bool2, str3);
        }

        public final Gyx10a eszJ2B0a(net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR, String str, Rj.AAnYcst aAnYcst, Boolean bool, String preferredPsp, Boolean bool2, String pspToDeb) {
            Intrinsics.checkNotNullParameter(preferredPsp, "preferredPsp");
            Intrinsics.checkNotNullParameter(pspToDeb, "pspToDeb");
            Gyx10a gyx10a = new Gyx10a();
            Bundle bundle = new Bundle();
            bundle.putSerializable("selected_bank", c1889MY3jR);
            bundle.putString("vpa", str);
            bundle.putString("upi_plugin_extra_preferred_psp", preferredPsp);
            bundle.putString("upi_plugin_extra_psp_to_deb", pspToDeb);
            bundle.putSerializable("upi_profile_state", aAnYcst);
            bundle.putBoolean("initiateCompleteFlow", bool != null ? bool.booleanValue() : false);
            bundle.putBoolean("upi_plugin_extra_is_User_Restricted_For_OB", bool2 != null ? bool2.booleanValue() : false);
            gyx10a.setArguments(bundle);
            return gyx10a;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements TextWatcher {
        public RFQ3AA8() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            Intrinsics.checkNotNullParameter(editable, "editable");
            p394mp.HicDZW hicDZW = Gyx10a.this.binding;
            if (hicDZW == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                hicDZW = null;
            }
            if (hicDZW.c7YX1WU9.getVisibility() == 0) {
                Gyx10a.zECWbFJ(Gyx10a.this);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            Intrinsics.checkNotNullParameter(charSequence, "charSequence");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            Intrinsics.checkNotNullParameter(charSequence, "charSequence");
            Gyx10a.this.cHqesYC();
        }
    }

    public static final void aDAs2Wj(Gyx10a gyx10a, View view) {
        p568sj.MY3jR mY3jR = gyx10a.viewmodel;
        if (mY3jR != null) {
            mY3jR.osx7Pl0E();
        }
    }

    private final String awwDYus() {
        SingleBankLinkingActivity singleBankLinkingActivity;
        String strLxTJQA;
        return (getActivity() == null || !(getActivity() instanceof SingleBankLinkingActivity) || (singleBankLinkingActivity = (SingleBankLinkingActivity) getActivity()) == null || (strLxTJQA = singleBankLinkingActivity.lxTJQA()) == null) ? "bank_linking_error_screen" : strLxTJQA;
    }

    public static final void dtqdTx(Gyx10a gyx10a, View view) {
        gyx10a.showLoading();
        p394mp.HicDZW hicDZW = gyx10a.binding;
        if (hicDZW == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW = null;
        }
        hicDZW.qLTwSRg.setVisibility(8);
        if (gyx10a.withoutConsentFlow) {
            gyx10a.requireActivity().finish();
            return;
        }
        p568sj.MY3jR mY3jR = gyx10a.viewmodel;
        if (mY3jR != null) {
            mY3jR.aNB31q();
        }
    }

    private final void eeNMl() {
        if (getActivity() != null) {
            FragmentActivity activity = getActivity();
            p394mp.HicDZW hicDZW = null;
            Boolean boolValueOf = activity != null ? Boolean.valueOf(activity.isFinishing()) : null;
            Intrinsics.checkNotNull(boolValueOf);
            if (!boolValueOf.booleanValue() && isAdded() && isVisible()) {
                hideLoading();
                p394mp.HicDZW hicDZW2 = this.binding;
                if (hicDZW2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    hicDZW2 = null;
                }
                hicDZW2.aunfN.setTag(7);
                p394mp.HicDZW hicDZW3 = this.binding;
                if (hicDZW3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    hicDZW = hicDZW3;
                }
                hicDZW.aunfN.setText(getString(p363lp.GU39Hcg.upi_plugin_ok_got_it_cta));
                String string = getString(p363lp.GU39Hcg.upi_plugin_restricted_user_error_msg_primary);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = getString(p363lp.GU39Hcg.upi_plugin_restricted_user_error_msg_secondary);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                hKDYFgjB(string, string2);
                yhZm6("");
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0023  */
    private final void gPR8wSDL(net.one97.paytm.pluginupi.common.model.ItX6BnZf userUpiDetails) {
        String strSubstring;
        List<UpiSinglePspBankAccount> bankAccountList;
        net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR accountProvider;
        String str;
        String str2 = "";
        int i10 = 0;
        i10 = 0;
        if (userUpiDetails == null || (accountProvider = userUpiDetails.getAccountProvider()) == null || (str = accountProvider.ifsc) == null) {
            strSubstring = "";
        } else {
            if (str.length() > 4) {
                strSubstring = str.substring(0, 4);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            } else {
                strSubstring = "";
            }
            if (strSubstring == null) {
                strSubstring = "";
            }
        }
        if (userUpiDetails != null && (bankAccountList = userUpiDetails.getBankAccountList()) != null) {
            int size = bankAccountList.size();
            if (!bankAccountList.isEmpty()) {
                UpiBankPspDetail pspLinkedAccount = bankAccountList.get(0).getPspLinkedAccount();
                str2 = pspLinkedAccount != null ? pspLinkedAccount.isMpinSet() : false ? "yes" : "no";
            }
            i10 = size;
        }
        Qq2TyU2J.aXYSYCVY(getContext(), "upi_onb_v1", "list_account_response_success", "ifsc_" + strSubstring + ";accounts_" + i10, "mbeba_" + str2, "", "/upi_onb_device_binding_process", "paytm");
    }

    private final void hideLoading() {
        p394mp.HicDZW hicDZW = this.binding;
        p394mp.HicDZW hicDZW2 = null;
        if (hicDZW == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW = null;
        }
        hicDZW.qLTwSRg.setVisibility(8);
        p394mp.HicDZW hicDZW3 = this.binding;
        if (hicDZW3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW3 = null;
        }
        hicDZW3.ytgMq.setVisibility(8);
        p394mp.HicDZW hicDZW4 = this.binding;
        if (hicDZW4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW4 = null;
        }
        hicDZW4.aunfN.setVisibility(0);
        p394mp.HicDZW hicDZW5 = this.binding;
        if (hicDZW5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            hicDZW2 = hicDZW5;
        }
        hicDZW2.xnFvJEz.gmzPK.setVisibility(8);
    }

    public static final void iQdQxA(Gyx10a gyx10a) {
        gyx10a.eeNMl();
    }

    public static final void ii763sXT(Gyx10a gyx10a) {
        gyx10a.eeNMl();
    }

    public static final Unit k5jtefQd(Context context, Gyx10a gyx10a) {
        try {
            net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().sMxPLer(context, gyx10a.getString(p363lp.GU39Hcg.upi_bank_link_failed_object_null), gyx10a.lxTJQA(), "");
        } catch (Exception e10) {
            net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e10);
        }
        Toast.makeText(context, p363lp.GU39Hcg.upi_bank_link_failed_object_null, 1).show();
        try {
            gyx10a.requireActivity().getSupportFragmentManager().fJF5ikJ();
        } catch (Exception unused) {
            gyx10a.requireActivity().finish();
        }
        return Unit.INSTANCE;
    }

    private final void kNsovV(String errorCode) {
        String str;
        String str2;
        this.sendNewLapPulse = false;
        Dk.MY3jR mY3jR = Dk.MY3jR.eszJ2B0a;
        String str3 = mY3jR.uTIfLNK0() ? "multi_bank_linking_flag_yes" : "multi_bank_linking_flag_no";
        net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR = this.mSelectedBank;
        if (c1889MY3jR != null && c1889MY3jR.isFromSMSIfscMatched) {
            str = "bank_type_selected_popular_from_sms";
        } else if (c1889MY3jR == null || !c1889MY3jR.isTopBank) {
            str = ((Boolean) Dk.AAnYcst.eszJ2B0a.eLbhX59K().getValue()).booleanValue() ? "bank_type_selected_others_via_search" : "bank_type_selected_others_via_scroll";
        } else {
            str = "bank_type_selected_popular_from_static_list";
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(mY3jR.zPJpxWz());
        arrayList.add(str3);
        arrayList.add(str);
        net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR2 = this.mSelectedBank;
        if (c1889MY3jR2 == null || (str2 = c1889MY3jR2.accountProvider) == null) {
            str2 = "";
        }
        arrayList.add(str2);
        arrayList.add("bank_linking_status_failed");
        arrayList.add(errorCode);
        arrayList.add("");
        Qq2TyU2J.ivfTYNl(getContext(), "upi_bank_linking_new", "bank_linking_status", arrayList, "", "", "TPAP_UPI");
    }

    public static final void l67YuttP(Gyx10a gyx10a, View view) {
        gyx10a.zqnm7T("retry");
        Object tag = view.getTag();
        Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) tag).intValue();
        if (iIntValue == 1) {
            gyx10a.nixfT0();
            p568sj.MY3jR mY3jR = gyx10a.viewmodel;
            if (mY3jR != null) {
                mY3jR.osx7Pl0E();
                return;
            }
            return;
        }
        if (iIntValue == 3) {
            gyx10a.nixfT0();
            p568sj.MY3jR mY3jR2 = gyx10a.viewmodel;
            if (mY3jR2 != null) {
                mY3jR2.oZ7qYn();
                return;
            }
            return;
        }
        if (iIntValue != 4) {
            if (iIntValue == 6) {
                gyx10a.nixfT0();
                gyx10a.requireActivity().finish();
                return;
            } else {
                if (iIntValue != 7) {
                    return;
                }
                gyx10a.requireActivity().finish();
                return;
            }
        }
        if (!net.one97.paytm.pluginupi.common.utils.Gyx10a.sVizei(gyx10a.getContext())) {
            net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.zlPyDfl(gyx10a.getActivity());
            return;
        }
        gyx10a.nixfT0();
        p568sj.MY3jR mY3jR3 = gyx10a.viewmodel;
        if (mY3jR3 != null) {
            mY3jR3.osx7Pl0E();
        }
    }

    private final String nZA6mbkU() {
        if (getActivity() == null || !(getActivity() instanceof SingleBankLinkingActivity)) {
            return "bank_linking_via_lap";
        }
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.pluginupi.accountlinking.singlebank.view.activity.SingleBankLinkingActivity");
        return ((SingleBankLinkingActivity) activity).nimiGA();
    }

    public static final void oTNo2(Gyx10a gyx10a, H5MapperUpiEventModel h5MapperUpiEventModel) {
        if (h5MapperUpiEventModel != null) {
            gyx10a.eLTtT("h5_closed", h5MapperUpiEventModel.getIsSeeded() ? "user_seeded_yes" : "user_seeded_no");
        }
        gyx10a.sxFvHXY();
    }

    private final void onSessionTimeOut() {
        Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
        if (rfq3aa8Osx7Pl0E != null) {
            rfq3aa8Osx7Pl0E.mK94T(getActivity(), new net.one97.paytm.pluginupi.common.network.N1vNRFSd(), "UpiLandingPageActivity", null, "");
        }
    }

    private final void rVUZ0kT(String iconUrl) {
        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(contextRequireContext).bJd1xA("TPAP_UPI", "/upi_onb_device_binding_process"), iconUrl, null, 2, null);
        int i10 = p363lp.LNd998w.ic_mt_default_bank;
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRZPJpxWz = c1237MY3jRU4hrVG5i.aB0u11(Integer.valueOf(i10)).zPJpxWz(Integer.valueOf(i10));
        p394mp.HicDZW hicDZW = this.binding;
        if (hicDZW == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW = null;
        }
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRZPJpxWz, hicDZW.xnFvJEz.vo5p9AUA, null, 2, null);
    }

    private final void showLoading() {
        p394mp.HicDZW hicDZW = this.binding;
        p394mp.HicDZW hicDZW2 = null;
        if (hicDZW == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW = null;
        }
        hicDZW.qLTwSRg.setVisibility(8);
        p394mp.HicDZW hicDZW3 = this.binding;
        if (hicDZW3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW3 = null;
        }
        hicDZW3.ytgMq.setVisibility(8);
        p394mp.HicDZW hicDZW4 = this.binding;
        if (hicDZW4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW4 = null;
        }
        hicDZW4.aunfN.setVisibility(8);
        p394mp.HicDZW hicDZW5 = this.binding;
        if (hicDZW5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            hicDZW2 = hicDZW5;
        }
        hicDZW2.xnFvJEz.gmzPK.setVisibility(0);
    }

    public static final void verQq(Gyx10a gyx10a, View view) {
        gyx10a.requireActivity().finish();
    }

    public static final /* synthetic */ p599tj.XbU7b zECWbFJ(Gyx10a gyx10a) {
        gyx10a.getClass();
        return null;
    }

    public static final void zHXKq7(Gyx10a gyx10a, View view) {
        gyx10a.ujRx4Hw0();
    }

    public final void aIDER() {
        String str;
        String str2;
        List<UpiSinglePspBankAccount> bankAccountList;
        UpiBankPspDetail pspLinkedAccount;
        if (UpiGTMLoader.pv6OM().ziEMq() && this.sendNewLapPulse) {
            net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf = this.userUpiDetails;
            boolean zIsMpinSet = (itX6BnZf == null || (bankAccountList = itX6BnZf.getBankAccountList()) == null || bankAccountList.isEmpty() || (pspLinkedAccount = bankAccountList.get(0).getPspLinkedAccount()) == null) ? false : pspLinkedAccount.isMpinSet();
            this.sendNewLapPulse = false;
            Dk.MY3jR mY3jR = Dk.MY3jR.eszJ2B0a;
            String str3 = mY3jR.uTIfLNK0() ? "multi_bank_linking_flag_yes" : "multi_bank_linking_flag_no";
            net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR = this.mSelectedBank;
            if (c1889MY3jR != null && c1889MY3jR.isFromSMSIfscMatched) {
                str = "bank_type_selected_popular_from_sms";
            } else if (c1889MY3jR == null || !c1889MY3jR.isTopBank) {
                str = ((Boolean) Dk.AAnYcst.eszJ2B0a.eLbhX59K().getValue()).booleanValue() ? "bank_type_selected_others_via_search" : "bank_type_selected_others_via_scroll";
            } else {
                str = "bank_type_selected_popular_from_static_list";
            }
            String str4 = zIsMpinSet ? "mpin_set_yes" : "mpin_set_no";
            ArrayList arrayList = new ArrayList();
            arrayList.add(mY3jR.zPJpxWz());
            arrayList.add(str3);
            arrayList.add(str);
            net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR2 = this.mSelectedBank;
            if (c1889MY3jR2 == null || (str2 = c1889MY3jR2.accountProvider) == null) {
                str2 = "";
            }
            arrayList.add(str2);
            arrayList.add("bank_linking_status_success");
            arrayList.add("");
            arrayList.add(str4);
            Qq2TyU2J.ivfTYNl(getContext(), "upi_bank_linking_new", "bank_linking_status", arrayList, "", "", "TPAP_UPI");
        }
    }

    @Override // p568sj.AAnYcst
    public void adXMZ(String respCode, String accountProvider, String autoBankLinkingIfsc, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        hideLoading();
        this.withoutConsentFlow = true;
        p394mp.HicDZW hicDZW = this.binding;
        p394mp.HicDZW hicDZW2 = null;
        if (hicDZW == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW = null;
        }
        hicDZW.aunfN.setVisibility(8);
        p394mp.HicDZW hicDZW3 = this.binding;
        if (hicDZW3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW3 = null;
        }
        hicDZW3.qLTwSRg.setVisibility(0);
        hicDZW3.ytgMq.setVisibility(0);
        hicDZW3.qLTwSRg.setText(getString(p363lp.GU39Hcg.upi_link_error_without_consent_primary_btn));
        String string = getString(p363lp.GU39Hcg.upi_bank_auto_linking_title, accountProvider);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(p363lp.GU39Hcg.upi_bank_auto_linking_message_without_consent, accountProvider);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        hKDYFgjB(string, string2);
        if (respCode != null) {
            yhZm6(respCode);
        }
        p394mp.HicDZW hicDZW4 = this.binding;
        if (hicDZW4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            hicDZW2 = hicDZW4;
        }
        hicDZW2.lxTJQA.setVisibility(0);
    }

    public final void b2Rm3GCi() {
        net.one97.paytm.pluginupi.eventflux.GU39Hcg gU39Hcg = net.one97.paytm.pluginupi.eventflux.GU39Hcg.njNibPNp;
        String strLRish = UpiGTMLoader.pv6OM().lRish();
        Intrinsics.checkNotNullExpressionValue(strLRish, "getRefreshTAG(...)");
        gU39Hcg.eLbhX59K(gU39Hcg.eszJ2B0a(strLRish));
    }

    @Override // p568sj.AAnYcst
    public void bJqVw(String respCode, String respMessage) {
        if (net.one97.paytm.pluginupi.common.network.Lx1jI.uYRSwDm(respCode)) {
            onSessionTimeOut();
            return;
        }
        String string = getString(p363lp.GU39Hcg.some_went_wrong);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (respMessage == null) {
            respMessage = string;
        }
        Toast.makeText(requireContext().getApplicationContext(), respMessage, 1).show();
        p568sj.MY3jR mY3jR = this.viewmodel;
        if (mY3jR != null) {
            mY3jR.sgXstV();
        }
    }

    public final boolean bPMWP() {
        return getActivity() != null && isAdded() && isResumed();
    }

    public final void bbm3Ae8Q() {
        O0DWnU.eszJ2B0a("UPI_MAPPER", "redirectToMapperSeeding, isSeedingEnableByGTM -> " + UpiGTMLoader.pv6OM().bBHqyf());
        if (getActivity() == null || !UpiGTMLoader.pv6OM().bBHqyf()) {
            sxFvHXY();
            return;
        }
        egPsQi("create_cmid_api_triggered");
        p568sj.MY3jR mY3jR = this.viewmodel;
        if (mY3jR != null) {
            mY3jR.fk0tr();
        }
    }

    @Override // p568sj.AAnYcst
    public void bxY7oY(String mAccountProviderName) {
        hideLoading();
        p394mp.HicDZW hicDZW = this.binding;
        p394mp.HicDZW hicDZW2 = null;
        if (hicDZW == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW = null;
        }
        hicDZW.aunfN.setVisibility(8);
        p394mp.HicDZW hicDZW3 = this.binding;
        if (hicDZW3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            hicDZW2 = hicDZW3;
        }
        hicDZW2.qLTwSRg.setVisibility(0);
        if (requireActivity().getLifecycle().aXYSYCVY().isAtLeast(androidx.lifecycle.VI3TfJlk.AAnYcst.RESUMED)) {
            Fragment fragmentIQPti = getChildFragmentManager().iQPti(Jg4Z0Io9.class.getCanonicalName());
            if (fragmentIQPti != null || getActivity() == null || requireActivity().isFinishing()) {
                if (fragmentIQPti instanceof Jg4Z0Io9) {
                    Jg4Z0Io9 jg4Z0Io9 = (Jg4Z0Io9) fragmentIQPti;
                    if (jg4Z0Io9.isVisible()) {
                        jg4Z0Io9.dismiss();
                        return;
                    }
                    return;
                }
                return;
            }
            Jg4Z0Io9 jg4Z0Io10 = new Jg4Z0Io9();
            Bundle bundle = new Bundle();
            bundle.putString("bank_name", mAccountProviderName);
            jg4Z0Io10.setArguments(bundle);
            jg4Z0Io10.setCancelable(false);
            jg4Z0Io10.show(getChildFragmentManager(), Jg4Z0Io9.class.getCanonicalName());
        }
    }

    public final void cHqesYC() {
        p394mp.HicDZW hicDZW = this.binding;
        if (hicDZW == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW = null;
        }
        hicDZW.vskcqLTQ.setError(null);
    }

    @Override // p568sj.AAnYcst
    public void e0iijGfH(String respCode, String accountProvider, String autoBankLinkingIfsc, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        hideLoading();
        p394mp.HicDZW hicDZW = this.binding;
        p394mp.HicDZW hicDZW2 = null;
        if (hicDZW == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW = null;
        }
        hicDZW.aunfN.setVisibility(8);
        p394mp.HicDZW hicDZW3 = this.binding;
        if (hicDZW3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW3 = null;
        }
        hicDZW3.qLTwSRg.setVisibility(0);
        p394mp.HicDZW hicDZW4 = this.binding;
        if (hicDZW4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW4 = null;
        }
        hicDZW4.ytgMq.setVisibility(0);
        p394mp.HicDZW hicDZW5 = this.binding;
        if (hicDZW5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW5 = null;
        }
        hicDZW5.aunfN.setText(getString(p363lp.GU39Hcg.upi_proceed_auto_link));
        String string = getString(p363lp.GU39Hcg.upi_bank_auto_linking_title, accountProvider);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(p363lp.GU39Hcg.upi_bank_auto_linking_message, accountProvider);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        hKDYFgjB(string, string2);
        if (respCode != null) {
            yhZm6(respCode);
        }
        p394mp.HicDZW hicDZW6 = this.binding;
        if (hicDZW6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            hicDZW2 = hicDZW6;
        }
        hicDZW2.lxTJQA.setVisibility(0);
        this.withoutConsentFlow = false;
    }

    public final void eKMa02P() {
        O0DWnU.eszJ2B0a("UPI_MAPPER", "BankVpa.finishAddBankFlow");
        if (getActivity() != null) {
            aIDER();
            Intent intent = new Intent();
            net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf = this.userUpiDetails;
            if (itX6BnZf != null) {
                List<UpiSinglePspBankAccount> bankAccountList = itX6BnZf != null ? itX6BnZf.getBankAccountList() : null;
                if (bankAccountList != null && !bankAccountList.isEmpty()) {
                    net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf2 = this.userUpiDetails;
                    intent.putExtra("selected_bank", itX6BnZf2 != null ? itX6BnZf2.getSelectedBankAccount() : null);
                    net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf3 = this.userUpiDetails;
                    intent.putExtra("bank_account_list", CollectionsKt.arrayListOf(itX6BnZf3 != null ? itX6BnZf3.getBankAccountList() : null));
                }
            }
            requireActivity().setResult(-1, intent);
            requireActivity().finish();
        }
    }

    public final void eLTtT(String action, String eventLabel) {
        if (getActivity() != null) {
            Qq2TyU2J.aXYSYCVY(getContext(), "mapper_in_bank_linking_flow", action, lxTJQA(), eventLabel, "", "", "TPAP_UPI");
        }
    }

    public final void eYV4OT() {
        SingleBankLinkingActivity singleBankLinkingActivity;
        zqnm7T("other_bank_selected");
        this.sendNewLapPulse = true;
        if (getActivity() != null && (getActivity() instanceof SingleBankLinkingActivity) && (singleBankLinkingActivity = (SingleBankLinkingActivity) getActivity()) != null) {
            singleBankLinkingActivity.ytgMq("bank_linking_via_error_screen");
        }
        if (this.initiateCompleteFlow) {
            requireActivity().setResult(1111);
            requireActivity().finish();
        } else {
            UpiPluginBankLAPActivity.Companion companion = UpiPluginBankLAPActivity.INSTANCE;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            UpiPluginBankLAPActivity.Companion.ivfTYNl(companion, fragmentActivityRequireActivity, SingleBankLinkingActivity.INSTANCE.eszJ2B0a(), null, "other_banks_CTA_on_error_screen", null, null, false, null, false, false, false, null, 4080, null);
        }
    }

    public final void egPsQi(String action) {
        if (getActivity() != null) {
            Qq2TyU2J.aXYSYCVY(getContext(), "mapper_in_bank_linking_flow", action, lxTJQA(), "LAP_without_congratulations", "", "", "TPAP_UPI");
        }
    }

    @Override // p568sj.AAnYcst
    public void gTWZq6s() {
        ncaY0ovd(200);
    }

    public final void hKDYFgjB(String primaryMsg, String secondaryMsg) {
        p394mp.HicDZW hicDZW = this.binding;
        p394mp.HicDZW hicDZW2 = null;
        if (hicDZW == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW = null;
        }
        hicDZW.kEFka3.setText(primaryMsg);
        p394mp.HicDZW hicDZW3 = this.binding;
        if (hicDZW3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW3 = null;
        }
        hicDZW3.lxTJQA.setText(secondaryMsg);
        p394mp.HicDZW hicDZW4 = this.binding;
        if (hicDZW4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            hicDZW2 = hicDZW4;
        }
        hicDZW2.lxTJQA.setVisibility(0);
    }

    @Override // p568sj.AAnYcst
    public void i79wcYC(String bankName, String mob) {
        showLoading();
        String string = getString(p363lp.GU39Hcg.upi_progress_confirming_account_bank_new, bankName, mob);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(p363lp.GU39Hcg.upi_storing_your_details);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        hKDYFgjB(string, string2);
    }

    @Override // p568sj.AAnYcst
    public void jU0WYe(String bankName, String mob, String iconUrl) {
        if (getActivity() != null) {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            net.one97.paytm.pluginupi.common.utils.Gyx10a.htsFy(fragmentActivityRequireActivity, bankName == null ? "" : bankName);
        }
        showLoading();
        if (iconUrl != null) {
            rVUZ0kT(iconUrl);
        }
        String string = getString(p363lp.GU39Hcg.upi_progress_confirming_account_bank_new, bankName, mob);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(p363lp.GU39Hcg.upi_fetching_account_details);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        hKDYFgjB(string, string2);
    }

    @Override // p568sj.AAnYcst
    public void jbLylZb7(String bankName, String mob, String responseCode) {
        if (isAdded()) {
            hideLoading();
            p394mp.HicDZW hicDZW = this.binding;
            p394mp.HicDZW hicDZW2 = null;
            if (hicDZW == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                hicDZW = null;
            }
            hicDZW.aunfN.setTag(1);
            p394mp.HicDZW hicDZW3 = this.binding;
            if (hicDZW3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                hicDZW2 = hicDZW3;
            }
            hicDZW2.aunfN.setText(getString(p363lp.GU39Hcg.retry));
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = getString(p363lp.GU39Hcg.upi_no_bank_ac_dynamic_text);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{bankName, mob}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            hKDYFgjB(str, "");
            if (responseCode != null) {
                yhZm6(responseCode);
            }
        }
    }

    @Override // p568sj.AAnYcst
    public void kEFka3(p358lk.MY3jR commonMapperData) {
        p265ik.RFQ3AA8 rfq3aa8;
        O0DWnU.eszJ2B0a("UPI_MAPPER", "BankVPA.onMapperSuccessResponse");
        if (commonMapperData == null) {
            sxFvHXY();
            return;
        }
        String respCode = commonMapperData.getRespCode();
        String strAwwDYus = awwDYus();
        ArrayList arrayList = new ArrayList();
        arrayList.add("response_received");
        net.one97.paytm.pluginupi.common.utils.Gyx10a gyx10a = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a;
        arrayList.add(TextUtils.isEmpty(gyx10a.bsO5Vo(respCode)) ? "" : gyx10a.bsO5Vo(respCode));
        if (commonMapperData.getCreateCMIdCall() != null) {
            arrayList.add(commonMapperData.getCreateCMIdCall().getStatus() + "," + commonMapperData.getCreateCMIdCall().getRespCode());
        } else {
            arrayList.add("");
        }
        if (commonMapperData.getCreateCMIdStatusCall() != null) {
            arrayList.add(commonMapperData.getCreateCMIdStatusCall().getStatus() + "," + commonMapperData.getCreateCMIdStatusCall().getRespCode());
        } else {
            arrayList.add("");
        }
        xUx1Ru(arrayList);
        if (getActivity() == null || (rfq3aa8 = this.eventFluxSubscriber) == null) {
            sxFvHXY();
        } else if (rfq3aa8 != null) {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            rfq3aa8.ivfTYNl(fragmentActivityRequireActivity, respCode, strAwwDYus, "LAP_without_congratulations");
        }
    }

    @Override // p568sj.AAnYcst
    public void kTQyJgB(net.one97.paytm.pluginupi.common.model.ItX6BnZf userUpiDetails) {
        p568sj.MY3jR mY3jR = this.viewmodel;
        if (mY3jR != null) {
            mY3jR.oZ7qYn();
        }
        gPR8wSDL(userUpiDetails);
    }

    public final void kizXFy() {
        net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().gA0EO();
    }

    @Override // p568sj.AAnYcst
    public String lxTJQA() {
        if (getActivity() == null || !(getActivity() instanceof SingleBankLinkingActivity)) {
            return "NA";
        }
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.pluginupi.accountlinking.singlebank.view.activity.SingleBankLinkingActivity");
        return ((SingleBankLinkingActivity) activity).lxTJQA();
    }

    @Override // p568sj.AAnYcst
    public void lyNDS(String resCode, String resMsg) {
        O0DWnU.eszJ2B0a("UPI_MAPPER", "BankVpa.onMapperErrorResponse");
        if (StringsKt.equals("TimeOutError", resCode, true)) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("create_cmid_api_response-cmid_api_timeout");
            arrayList.add("");
            arrayList.add("");
            arrayList.add("");
            xUx1Ru(arrayList);
        }
        if (getActivity() != null) {
            sxFvHXY();
        }
    }

    @Override // p568sj.AAnYcst
    public void nZssKt() {
        if (getActivity() != null) {
            requireActivity().setResult(0);
            requireActivity().finish();
        }
    }

    public final void ncaY0ovd(int reqCode) {
        FragmentActivity activity = getActivity();
        PaytmActivity paytmActivity = activity instanceof PaytmActivity ? (PaytmActivity) activity : null;
        if (paytmActivity != null) {
            Zj.LNd998w.zDWsfFRp(paytmActivity, new AAnYcst(), false, true, nZA6mbkU(), awwDYus(), "bankLAP", "bankLAP", this.pspToDeb, null, null, 1536, null);
        }
    }

    public final void nixfT0() {
        p394mp.HicDZW hicDZW = this.binding;
        p394mp.HicDZW hicDZW2 = null;
        if (hicDZW == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW = null;
        }
        hicDZW.pz7TsV.setVisibility(8);
        p394mp.HicDZW hicDZW3 = this.binding;
        if (hicDZW3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW3 = null;
        }
        hicDZW3.vo5p9AUA.getRoot().setVisibility(8);
        p394mp.HicDZW hicDZW4 = this.binding;
        if (hicDZW4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            hicDZW2 = hicDZW4;
        }
        hicDZW2.dNE3s.setVisibility(8);
    }

    public final void o5jRF(String msg) {
        if (getActivity() != null) {
            Toast.makeText(getActivity(), msg, 1).show();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.binding = p394mp.HicDZW.eLbhX59K(getLayoutInflater());
        Qq2TyU2J.dUI84("/vpa-bank/create-upi", "TPAP_UPI", getActivity());
        p394mp.HicDZW hicDZW = this.binding;
        p394mp.HicDZW hicDZW2 = null;
        if (hicDZW == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW = null;
        }
        hicDZW.fdmP9GD.addTextChangedListener(this.mVpaWatcher);
        p394mp.HicDZW hicDZW3 = this.binding;
        if (hicDZW3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW3 = null;
        }
        hicDZW3.gmzPK.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.pluginupi.accountlinking.singlebank.view.fragment.HicDZW
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Gyx10a.verQq(this.njNibPNp, view);
            }
        });
        p394mp.HicDZW hicDZW4 = this.binding;
        if (hicDZW4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW4 = null;
        }
        hicDZW4.sRtu3PUY.setLayoutManager(new LinearLayoutManager(getActivity()));
        p394mp.HicDZW hicDZW5 = this.binding;
        if (hicDZW5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW5 = null;
        }
        hicDZW5.sRtu3PUY.setNestedScrollingEnabled(false);
        p394mp.HicDZW hicDZW6 = this.binding;
        if (hicDZW6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW6 = null;
        }
        hicDZW6.xnFvJEz.xINpNt2d.getIndeterminateDrawable().setColorFilter(fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), p363lp.AAnYcst.upi_pin_green), PorterDuff.Mode.SRC_IN);
        p394mp.HicDZW hicDZW7 = this.binding;
        if (hicDZW7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW7 = null;
        }
        hicDZW7.lw3QOa.setVisibility(8);
        p394mp.HicDZW hicDZW8 = this.binding;
        if (hicDZW8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW8 = null;
        }
        hicDZW8.aunfN.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.pluginupi.accountlinking.singlebank.view.fragment.JQAVH
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Gyx10a.l67YuttP(this.njNibPNp, view);
            }
        });
        p394mp.HicDZW hicDZW9 = this.binding;
        if (hicDZW9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW9 = null;
        }
        hicDZW9.qLTwSRg.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.pluginupi.accountlinking.singlebank.view.fragment.Lx1jI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Gyx10a.dtqdTx(this.njNibPNp, view);
            }
        });
        p394mp.HicDZW hicDZW10 = this.binding;
        if (hicDZW10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW10 = null;
        }
        hicDZW10.ytgMq.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.pluginupi.accountlinking.singlebank.view.fragment.Bv3FS
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Gyx10a.aDAs2Wj(this.njNibPNp, view);
            }
        });
        p394mp.HicDZW hicDZW11 = this.binding;
        if (hicDZW11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW11 = null;
        }
        hicDZW11.vo5p9AUA.getRoot().setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.pluginupi.accountlinking.singlebank.view.fragment.VVpVRy
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Gyx10a.zHXKq7(this.njNibPNp, view);
            }
        });
        p394mp.HicDZW hicDZW12 = this.binding;
        if (hicDZW12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            hicDZW2 = hicDZW12;
        }
        ConstraintLayout constraintLayoutAXYSYCVY = hicDZW2.getRoot();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutAXYSYCVY, "getRoot(...)");
        return constraintLayoutAXYSYCVY;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        p265ik.RFQ3AA8 rfq3aa8 = this.eventFluxSubscriber;
        if (rfq3aa8 != null) {
            if (rfq3aa8 != null) {
                rfq3aa8.eLbhX59K();
            }
            this.eventFluxSubscriber = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        p568sj.MY3jR mY3jR = this.viewmodel;
        if (mY3jR == null || mY3jR == null) {
            return;
        }
        mY3jR.destroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putString("vpa", this.mVpa);
        outState.putSerializable("selected_bank", this.mSelectedBank);
        outState.putSerializable("upi_profile_state", this.mProfileState);
        outState.putBoolean("initiateCompleteFlow", this.initiateCompleteFlow);
        outState.putSerializable("redirect_url_vpa_only", Boolean.valueOf(this.isVpaOnly));
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        xdu68();
        if (this.isUserRestrictedForOB) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: net.one97.paytm.pluginupi.accountlinking.singlebank.view.fragment.GU39Hcg
                @Override // java.lang.Runnable
                public final void run() {
                    Gyx10a.ii763sXT(this.njNibPNp);
                }
            }, 100L);
            return;
        }
        p568sj.MY3jR mY3jR = this.viewmodel;
        if (mY3jR != null) {
            mY3jR.start();
        }
    }

    @Override // p568sj.AAnYcst
    public void ovlLw(String bankName) {
        if (isAdded() && getActivity() != null) {
            net.one97.paytm.pluginupi.eventflux.RFQ3AA8.eszJ2B0a.aXYSYCVY(false, true);
            String string = getString(p363lp.GU39Hcg.bank_acc_already_linked, bankName);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Toast.makeText(getContext(), string, 0).show();
            requireActivity().setResult(-1);
            requireActivity().finish();
        }
    }

    @Override // p568sj.AAnYcst
    public void qIFPdAS(String response, String message, net.one97.paytm.pluginupi.common.model.ItX6BnZf finalUpiDetails, String mAccountProviderName) {
        Qq2TyU2J.aXYSYCVY(getContext(), "upi_onb_v1", "add_account_response_failure", response, "", "", "/upi_onb_device_binding_process", "paytm");
        Qq2TyU2J.eszJ2B0a(getActivity(), "paytm_money_transfer", Ac.RFQ3AA8.MONEY_TRANSFER_EVENT_ACTION_ADD_NEW_CLICKED, SDKConstants.FALSE, "", "", "TPAP_UPI");
        Qq2TyU2J.aXYSYCVY(getContext(), "mt_onb_new_v1_onb", "bank_account_linked_failure", "", response, "", "/add_new_bank_account_list", "TPAP_UPI");
        hideLoading();
        p394mp.HicDZW hicDZW = this.binding;
        p394mp.HicDZW hicDZW2 = null;
        if (hicDZW == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW = null;
        }
        hicDZW.aunfN.setTag(3);
        p394mp.HicDZW hicDZW3 = this.binding;
        if (hicDZW3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW3 = null;
        }
        hicDZW3.aunfN.setText(getString(p363lp.GU39Hcg.retry));
        String string = TextUtils.isEmpty(message) ? getString(p363lp.GU39Hcg.upi_press_retry_to_create_profile) : message;
        if (response != null) {
            yhZm6(response);
        }
        if (!Intrinsics.areEqual("96", response)) {
            if (net.one97.paytm.pluginupi.common.network.Lx1jI.uYRSwDm(response)) {
                onSessionTimeOut();
                return;
            }
            String string2 = getString(p363lp.GU39Hcg.upi_unable_to_add_bank);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            if (string == null) {
                string = "";
            }
            hKDYFgjB(string2, string);
            return;
        }
        if (finalUpiDetails == null) {
            String string3 = getString(p363lp.GU39Hcg.upi_unable_to_add_bank);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            String string4 = getString(p363lp.GU39Hcg.upi_bank_account_already_linked_new);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            hKDYFgjB(string3, string4);
            return;
        }
        UpiSinglePspBankAccount selectedBankAccount = finalUpiDetails.getSelectedBankAccount();
        if (selectedBankAccount == null) {
            String string5 = getString(p363lp.GU39Hcg.upi_unable_to_add_bank);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            String string6 = getString(p363lp.GU39Hcg.upi_bank_account_already_linked_new);
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            hKDYFgjB(string5, string6);
            return;
        }
        p394mp.HicDZW hicDZW4 = this.binding;
        if (hicDZW4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            hicDZW2 = hicDZW4;
        }
        hicDZW2.aunfN.setVisibility(8);
        String string7 = getString(p363lp.GU39Hcg.upi_unable_to_add_bank);
        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string8 = getString(p363lp.GU39Hcg.upi_bank_account_already_linked);
        Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
        net.one97.paytm.pluginupi.common.utils.Gyx10a gyx10a = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a;
        String maskedAccountNumber = selectedBankAccount.getMaskedAccountNumber();
        String str = String.format(string8, Arrays.copyOf(new Object[]{mAccountProviderName, gyx10a.rrOpSI(maskedAccountNumber != null ? maskedAccountNumber : "")}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        hKDYFgjB(string7, str);
    }

    public final boolean r3XKhbvb(String responseCode) {
        List listCC1u7 = UpiGTMLoader.pv6OM().cC1u7();
        Intrinsics.checkNotNullExpressionValue(listCC1u7, "getUpiPluginChangeMobileCTAHideErrorCodes(...)");
        return listCC1u7.isEmpty() || !listCC1u7.contains(responseCode);
    }

    @Override // p568sj.AAnYcst
    public void roOlr(String errorCode, String errorMsg) {
        Xj.RFQ3AA8 rfq3aa8Osx7Pl0E;
        hideLoading();
        Qq2TyU2J.aXYSYCVY(getContext(), "upi_onb_v1", "list_account_response_failure", errorCode, "", "", "/upi_onb_device_binding_process", "paytm");
        p394mp.HicDZW hicDZW = this.binding;
        p394mp.HicDZW hicDZW2 = null;
        if (hicDZW == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW = null;
        }
        hicDZW.aunfN.setTag(4);
        p394mp.HicDZW hicDZW3 = this.binding;
        if (hicDZW3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            hicDZW2 = hicDZW3;
        }
        hicDZW2.aunfN.setText(getString(p363lp.GU39Hcg.retry));
        String string = TextUtils.isEmpty(errorCode) ? getString(p363lp.GU39Hcg.upi_unable_to_get_bank_accounts) : errorCode;
        String string2 = getString(p363lp.GU39Hcg.upi_unable_to_get_bank_accounts);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = getString(p363lp.GU39Hcg.upi_press_retry_to_create_profile);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        hKDYFgjB(string2, string3);
        if (!net.one97.paytm.pluginupi.common.network.Lx1jI.uYRSwDm(string)) {
            if (string != null) {
                yhZm6(string);
            }
        } else {
            net.one97.paytm.pluginupi.MY3jR mY3jR = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a;
            if (mY3jR.osx7Pl0E() == null || (rfq3aa8Osx7Pl0E = mY3jR.osx7Pl0E()) == null) {
                return;
            }
            rfq3aa8Osx7Pl0E.mK94T(getActivity(), new net.one97.paytm.pluginupi.common.network.N1vNRFSd(), "UpiLandingPageActivity", null, "");
        }
    }

    @Override // p568sj.AAnYcst
    public void s7zrvy2V(net.one97.paytm.pluginupi.common.model.ItX6BnZf userUpiDetails) {
        p053bk.MY3jR mY3jRD3penA;
        O0DWnU.eszJ2B0a("UPI_MAPPER", "SingleBankLinkingFullScreenFragment.finishBankAddSuccess");
        this.userUpiDetails = userUpiDetails;
        egPsQi("bank_linked_successfully");
        net.one97.paytm.pluginupi.MY3jR mY3jR = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a;
        if (mY3jR.eLbhX59K().d3penA() != null && (mY3jRD3penA = mY3jR.eLbhX59K().d3penA()) != null) {
            mY3jRD3penA.aXYSYCVY();
        }
        if (getActivity() != null) {
            Qq2TyU2J.eszJ2B0a(getActivity(), "paytm_money_transfer", Ac.RFQ3AA8.MONEY_TRANSFER_EVENT_ACTION_ADD_NEW_CLICKED, "true", "", "", "TPAP_UPI");
            aIDER();
            b2Rm3GCi();
            kizXFy();
            String string = getString(p363lp.GU39Hcg.upi_bank_link_success);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            o5jRF(string);
            O0DWnU.eszJ2B0a("UPI_MAPPER", "[SingleBankLinkingFullScreenFragment] mProfileState: " + this.mProfileState);
            if (this.mProfileState == Rj.AAnYcst.ADD_BANK) {
                bbm3Ae8Q();
            } else {
                sxFvHXY();
            }
        }
    }

    public final void sxFvHXY() {
        O0DWnU.eszJ2B0a("UPI_MAPPER", "handleFinishCall:: mProfileState" + this.mProfileState);
        net.one97.paytm.pluginupi.eventflux.RFQ3AA8.eLbhX59K(net.one97.paytm.pluginupi.eventflux.RFQ3AA8.eszJ2B0a, true, false, 2, null);
        if (this.mProfileState == Rj.AAnYcst.ADD_BANK) {
            eKMa02P();
        } else {
            nZssKt();
        }
    }

    public final void ujRx4Hw0() {
        if (isAdded()) {
            zqnm7T("account_switch_login");
            Uj.N1vNRFSd n1vNRFSdEszJ2B0a = Uj.N1vNRFSd.INSTANCE.eszJ2B0a();
            n1vNRFSdEszJ2B0a.showNow(getChildFragmentManager(), n1vNRFSdEszJ2B0a.getClass().getName());
        }
    }

    public final void wfoNLtWI(net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR accountProvider) {
        if (accountProvider == null) {
            if (getActivity() != null) {
                Toast.makeText(getActivity(), p363lp.GU39Hcg.upi_some_went_wrong, 1).show();
                return;
            }
            return;
        }
        this.sendNewLapPulse = true;
        nixfT0();
        this.mSelectedBank = accountProvider;
        p568sj.MY3jR mY3jR = this.viewmodel;
        if (mY3jR != null) {
            mY3jR.dUI84(accountProvider);
        }
        if (this.isUserRestrictedForOB) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: net.one97.paytm.pluginupi.accountlinking.singlebank.view.fragment.SFMiYa
                @Override // java.lang.Runnable
                public final void run() {
                    Gyx10a.iQdQxA(this.njNibPNp);
                }
            }, 100L);
            return;
        }
        p568sj.MY3jR mY3jR2 = this.viewmodel;
        if (mY3jR2 != null) {
            mY3jR2.osx7Pl0E();
        }
    }

    public final void xUx1Ru(List labels) {
        if (getActivity() != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(lxTJQA());
            arrayList.add("LAP_without_congratulations");
            arrayList.addAll(labels);
            Qq2TyU2J.ivfTYNl(getContext(), "mapper_in_bank_linking_flow", "create_cmid_api_response", arrayList, "", "", "TPAP_UPI");
        }
    }

    public final void xdu68() {
        SingleBankLinkingActivity singleBankLinkingActivity;
        if (Rj.AAnYcst.ADD_BANK == this.mProfileState && (getActivity() instanceof SingleBankLinkingActivity) && (singleBankLinkingActivity = (SingleBankLinkingActivity) getActivity()) != null) {
            singleBankLinkingActivity.njNibPNp();
        }
    }

    public final void y2LsG() {
        net.one97.paytm.pluginupi.eventflux.GU39Hcg.njNibPNp.uTIfLNK0();
    }

    public final void yhZm6(String responseCode) {
        String str;
        p053bk.MY3jR mY3jRD3penA = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().d3penA();
        if (mY3jRD3penA != null) {
            mY3jRD3penA.eszJ2B0a();
        }
        if (UpiGTMLoader.pv6OM().ziEMq() && this.sendNewLapPulse) {
            kNsovV(responseCode);
        }
        if (bPMWP()) {
            p394mp.HicDZW hicDZW = null;
            if (!this.isUserRestrictedForOB) {
                p394mp.HicDZW hicDZW2 = this.binding;
                if (hicDZW2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    hicDZW2 = null;
                }
                hicDZW2.lxTJQA.setVisibility(8);
            }
            if (r3XKhbvb(responseCode)) {
                p394mp.HicDZW hicDZW3 = this.binding;
                if (hicDZW3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    hicDZW3 = null;
                }
                hicDZW3.vo5p9AUA.getRoot().setVisibility(0);
            }
            p394mp.HicDZW hicDZW4 = this.binding;
            if (hicDZW4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                hicDZW4 = null;
            }
            hicDZW4.dNE3s.setVisibility(0);
            p394mp.HicDZW hicDZW5 = this.binding;
            if (hicDZW5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                hicDZW5 = null;
            }
            hicDZW5.pz7TsV.setVisibility(0);
            net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR = this.mSelectedBank;
            if (TextUtils.isEmpty(c1889MY3jR != null ? c1889MY3jR.bankLogoUrl : null)) {
                net.one97.paytm.pluginupi.common.utils.Gyx10a gyx10a = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a;
                p394mp.HicDZW hicDZW6 = this.binding;
                if (hicDZW6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    hicDZW6 = null;
                }
                ImageView ivErrorIcon = hicDZW6.i2VlO;
                Intrinsics.checkNotNullExpressionValue(ivErrorIcon, "ivErrorIcon");
                net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR2 = this.mSelectedBank;
                if (c1889MY3jR2 == null || (str = c1889MY3jR2.ifsc) == null) {
                    str = "";
                }
                String str2 = str;
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                gyx10a.wZvYQ(ivErrorIcon, str2, contextRequireContext, "TPAP_UPI", "/vpa-bank/create-upi");
            } else {
                com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
                FragmentActivity fragmentActivityRequireActivity = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRBJd1xA = mY3jR.eszJ2B0a(fragmentActivityRequireActivity).bJd1xA("TPAP_UPI", "/vpa-bank/create-upi");
                net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR3 = this.mSelectedBank;
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jRBJd1xA, c1889MY3jR3 != null ? c1889MY3jR3.bankLogoUrl : null, null, 2, null);
                int i10 = p363lp.LNd998w.ic_mt_default_bank;
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRZPJpxWz = c1237MY3jRU4hrVG5i.aB0u11(Integer.valueOf(i10)).zPJpxWz(Integer.valueOf(i10));
                p394mp.HicDZW hicDZW7 = this.binding;
                if (hicDZW7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    hicDZW7 = null;
                }
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRZPJpxWz, hicDZW7.i2VlO, null, 2, null);
            }
            p394mp.HicDZW hicDZW8 = this.binding;
            if (hicDZW8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                hicDZW = hicDZW8;
            }
            hicDZW.vo5p9AUA.vo5p9AUA.setText(getString(p363lp.GU39Hcg.upi_account_change_bottom_bar_text, p497q7.LNd998w.fk0tr(getContext())));
            UvR31Td uvR31TdRtsRj = getChildFragmentManager().rtsRj();
            Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj, "beginTransaction(...)");
            net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR4 = this.mSelectedBank;
            if (c1889MY3jR4 != null) {
                uvR31TdRtsRj.n84TFkA9(p363lp.N1vNRFSd.fragmentContainer, ZKBAd.INSTANCE.eszJ2B0a(c1889MY3jR4, responseCode), ZKBAd.class.getName()).zPJpxWz();
                Qq2TyU2J.aXYSYCVY(getContext(), "mt_onb_new_v1_onb", "bank_account_linked_failure", "", responseCode, "", "/add_new_bank_account_list", "");
            }
        }
    }

    public final void zqnm7T(String label) {
        Qq2TyU2J.aXYSYCVY(getContext(), "mt_onb_new_v1_onb", "bank_account_not_found_action", label, "", "", "/bank_account_not_found", "");
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        Context context;
        super.onCreate(savedInstanceState);
        y2LsG();
        Bundle arguments = getArguments();
        String str6 = zkhTrzmEWKTQ.lMzWjAJDIVUMGx;
        if (arguments != null) {
            this.mSelectedBank = (net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) requireArguments().getSerializable("selected_bank");
            this.mVpa = requireArguments().getString("vpa");
            String string = requireArguments().getString("upi_plugin_extra_preferred_psp");
            if (string == null) {
                string = "";
            }
            this.preferredPsp = string;
            String string2 = requireArguments().getString(str6);
            if (string2 == null) {
                string2 = "";
            }
            this.pspToDeb = string2;
            this.mProfileState = (Rj.AAnYcst) requireArguments().getSerializable("upi_profile_state");
            this.initiateCompleteFlow = requireArguments().getBoolean("initiateCompleteFlow");
            this.isUserRestrictedForOB = requireArguments().getBoolean("upi_plugin_extra_is_User_Restricted_For_OB");
            this.isVpaOnly = requireArguments().getBoolean("redirect_url_vpa_only");
            p326kj.MY3jR.C1497MY3jR c1497MY3jR = p326kj.MY3jR.eLbhX59K;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            p326kj.MY3jR mY3jREszJ2B0a = c1497MY3jR.eszJ2B0a(contextRequireContext);
            net.one97.paytm.pluginupi.common.repository.N1vNRFSd.MY3jR mY3jR = net.one97.paytm.pluginupi.common.repository.N1vNRFSd.q1ORKN;
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSdELbhX59K = net.one97.paytm.pluginupi.common.repository.N1vNRFSd.MY3jR.eLbhX59K(mY3jR, contextRequireContext2, null, 2, null);
            p420nk.MY3jR.C2134MY3jR c2134MY3jR = p420nk.MY3jR.eLbhX59K;
            Context contextRequireContext3 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
            p420nk.MY3jR mY3jREszJ2B0a2 = c2134MY3jR.eszJ2B0a(contextRequireContext3);
            net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR = this.mSelectedBank;
            String str7 = this.mVpa;
            net.one97.paytm.pluginupi.common.utils.Gyx10a gyx10a = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            String strEImdmIyv = gyx10a.eImdmIyv(fragmentActivityRequireActivity);
            Rj.AAnYcst aAnYcst = this.mProfileState;
            if (aAnYcst == null) {
                aAnYcst = Rj.AAnYcst.ADD_BANK;
            }
            str4 = "selected_bank";
            Rj.AAnYcst aAnYcst2 = aAnYcst;
            str = str6;
            str3 = "vpa";
            str2 = "upi_plugin_extra_is_User_Restricted_For_OB";
            this.viewmodel = new net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.MY3jR(mY3jREszJ2B0a, n1vNRFSdELbhX59K, mY3jREszJ2B0a2, this, c1889MY3jR, str7, strEImdmIyv, aAnYcst2);
        } else {
            str = str6;
            str2 = "upi_plugin_extra_is_User_Restricted_For_OB";
            str3 = "vpa";
            str4 = "selected_bank";
        }
        if (savedInstanceState != null) {
            Serializable serializable = savedInstanceState.getSerializable(str4);
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type net.one97.paytm.pluginupi.selectbank.data.models.AccountProviderBody.AccountProvider");
            this.mSelectedBank = (net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) serializable;
            this.mVpa = savedInstanceState.getString(str3);
            String string3 = requireArguments().getString("upi_plugin_extra_preferred_psp");
            if (string3 == null) {
                string3 = "";
            }
            this.preferredPsp = string3;
            String string4 = requireArguments().getString(str);
            if (string4 == null) {
                string4 = "";
            }
            this.pspToDeb = string4;
            Serializable serializable2 = savedInstanceState.getSerializable("upi_profile_state");
            Intrinsics.checkNotNull(serializable2, "null cannot be cast to non-null type net.one97.paytm.pluginupi.common.utils.enums.UpiPluginProfileState");
            this.mProfileState = (Rj.AAnYcst) serializable2;
            this.initiateCompleteFlow = savedInstanceState.getBoolean("initiateCompleteFlow");
            this.isUserRestrictedForOB = requireArguments().getBoolean(str2);
            this.isVpaOnly = savedInstanceState.getBoolean("redirect_url_vpa_only");
            p326kj.MY3jR.C1497MY3jR c1497MY3jR2 = p326kj.MY3jR.eLbhX59K;
            Context contextRequireContext4 = requireContext();
            str5 = "requireContext(...)";
            Intrinsics.checkNotNullExpressionValue(contextRequireContext4, str5);
            p326kj.MY3jR mY3jREszJ2B0a3 = c1497MY3jR2.eszJ2B0a(contextRequireContext4);
            net.one97.paytm.pluginupi.common.repository.N1vNRFSd.MY3jR mY3jR2 = net.one97.paytm.pluginupi.common.repository.N1vNRFSd.q1ORKN;
            Context contextRequireContext5 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext5, str5);
            context = null;
            net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSdELbhX59K2 = net.one97.paytm.pluginupi.common.repository.N1vNRFSd.MY3jR.eLbhX59K(mY3jR2, contextRequireContext5, null, 2, null);
            p420nk.MY3jR.C2134MY3jR c2134MY3jR2 = p420nk.MY3jR.eLbhX59K;
            Context contextRequireContext6 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext6, str5);
            p420nk.MY3jR mY3jREszJ2B0a4 = c2134MY3jR2.eszJ2B0a(contextRequireContext6);
            net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR2 = this.mSelectedBank;
            String str8 = this.mVpa;
            net.one97.paytm.pluginupi.common.utils.Gyx10a gyx10a2 = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a;
            FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
            String strEImdmIyv2 = gyx10a2.eImdmIyv(fragmentActivityRequireActivity2);
            Rj.AAnYcst aAnYcst3 = this.mProfileState;
            if (aAnYcst3 == null) {
                aAnYcst3 = Rj.AAnYcst.ADD_BANK;
            }
            this.viewmodel = new net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.MY3jR(mY3jREszJ2B0a3, n1vNRFSdELbhX59K2, mY3jREszJ2B0a4, this, c1889MY3jR2, str8, strEImdmIyv2, aAnYcst3);
        } else {
            str5 = r7;
            context = null;
        }
        p568sj.MY3jR mY3jR3 = this.viewmodel;
        if (mY3jR3 != null) {
            mY3jR3.ydGaB1bU(this.preferredPsp);
        }
        p568sj.MY3jR mY3jR4 = this.viewmodel;
        if (mY3jR4 != null) {
            mY3jR4.sVizei(this.pspToDeb);
        }
        if (this.mSelectedBank == null) {
            FragmentActivity activity = getActivity();
            final Context applicationContext = activity != null ? activity.getApplicationContext() : context;
            new Function0() { // from class: net.one97.paytm.pluginupi.accountlinking.singlebank.view.fragment.U080F
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Gyx10a.k5jtefQd(applicationContext, this);
                }
            };
        }
        if (!UpiGTMLoader.pv6OM().bBHqyf()) {
            O0DWnU.eszJ2B0a("UPI_MAPPER", "Mapper seeding not enable?");
        } else if (this.eventFluxSubscriber == null) {
            p265ik.RFQ3AA8 rfq3aa8EszJ2B0a = p265ik.RFQ3AA8.zYD7SXW6.eszJ2B0a(new p296jk.AAnYcst() { // from class: net.one97.paytm.pluginupi.accountlinking.singlebank.view.fragment.VI3TfJlk
                @Override // p296jk.AAnYcst
                public final void eszJ2B0a(H5MapperUpiEventModel h5MapperUpiEventModel) {
                    Gyx10a.oTNo2(this.eszJ2B0a, h5MapperUpiEventModel);
                }
            });
            this.eventFluxSubscriber = rfq3aa8EszJ2B0a;
            if (rfq3aa8EszJ2B0a != null) {
                rfq3aa8EszJ2B0a.dUI84();
            }
        }
        p688wj.O5Z56VT6 o5z56vt6 = p688wj.O5Z56VT6.eszJ2B0a;
        Context contextRequireContext7 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext7, str5);
        p688wj.HicDZW hicDZW = p688wj.HicDZW.LOCAL;
        p688wj.GU39Hcg gU39Hcg = p688wj.GU39Hcg.ScreenRendered;
        p688wj.SFMiYa sFMiYa = p688wj.SFMiYa.BANK_LINKING;
        o5z56vt6.eLbhX59K(contextRequireContext7, hicDZW, gU39Hcg, sFMiYa + "#SingleBankLinkingFullScreenFragment", p688wj.N1vNRFSd.SUCCESS, new p688wj.U080F(sFMiYa, "SingleBankLinkingFullScreenFragment#onCreate"), null);
    }

    @Override // p775zj.AAnYcst
    /* JADX INFO: renamed from: yuVF0a, reason: merged with bridge method [inline-methods] */
    public void setPresenter(p568sj.MY3jR bankLinkingViewModel) {
    }
}
