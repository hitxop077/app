package com.paytm.utility.permission;

import M7.U080F;
import android.app.AlertDialog;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.Gson;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.storefront.utils.SFConstants;
import p497q7.Db8eU7XV;
import p497q7.DrXCNOo9;
import p497q7.FtRxP0tp;
import p497q7.KpPYc30;
import p497q7.SFMiYa;
import p497q7.TPlO3;
import p497q7.ZnYtB8l;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u0000 È\u00012\u00020\u00012\u00020\u0002:\u0002É\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u000e\u0010\u0004J\u001d\u0010\u0012\u001a\u00020\u00072\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u001c\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H&¢\u0006\u0004\b!\u0010\"J\u0019\u0010$\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b$\u0010\tJ\u000f\u0010%\u001a\u00020\u0007H\u0016¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010&\u001a\u00020 H\u0016¢\u0006\u0004\b&\u0010\"J\u0017\u0010)\u001a\u00020\u00072\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0007H\u0016¢\u0006\u0004\b+\u0010\u0004J\u000f\u0010,\u001a\u00020\u0007H\u0014¢\u0006\u0004\b,\u0010\u0004J\u000f\u0010-\u001a\u00020\u0007H\u0014¢\u0006\u0004\b-\u0010\u0004J\u0017\u0010/\u001a\u00020\u00072\u0006\u0010(\u001a\u00020.H\u0000¢\u0006\u0004\b/\u00100J/\u00106\u001a\u00020\u00072\u0006\u00101\u001a\u00020 2\u000e\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0010022\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0007H\u0016¢\u0006\u0004\b8\u0010\u0004J1\u0010<\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u0001022\u0016\u0010;\u001a\u0012\u0012\u0004\u0012\u00020\u001009j\b\u0012\u0004\u0012\u00020\u0010`:H\u0016¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0007H\u0016¢\u0006\u0004\b>\u0010\u0004J\u000f\u0010?\u001a\u00020\u0007H\u0016¢\u0006\u0004\b?\u0010\u0004J\u000f\u0010@\u001a\u00020\u0007H\u0016¢\u0006\u0004\b@\u0010\u0004J\u000f\u0010A\u001a\u00020\u0007H\u0016¢\u0006\u0004\bA\u0010\u0004J\u000f\u0010B\u001a\u00020\u0007H\u0016¢\u0006\u0004\bB\u0010\u0004J\u0017\u0010C\u001a\u00020\u00072\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\bC\u0010*R\u001a\u0010I\u001a\u00020D8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u0018\u0010M\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\"\u0010U\u001a\u00020N8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR$\u0010]\u001a\u0004\u0018\u00010V8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R$\u0010e\u001a\u0004\u0018\u00010^8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR$\u0010k\u001a\u0004\u0018\u00010J8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bf\u0010L\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR$\u0010o\u001a\u0004\u0018\u00010^8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bl\u0010`\u001a\u0004\bm\u0010b\"\u0004\bn\u0010dR\"\u0010w\u001a\u00020p8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR2\u0010~\u001a\u0012\u0012\u0004\u0012\u00020\u001009j\b\u0012\u0004\u0012\u00020\u0010`:8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R9\u0010\u0082\u0001\u001a\u0016\u0012\u0004\u0012\u00020N\u0018\u000109j\n\u0012\u0004\u0012\u00020N\u0018\u0001`:8\u0004@\u0004X\u0084\u000e¢\u0006\u0014\n\u0004\b\u007f\u0010y\u001a\u0005\b\u0080\u0001\u0010{\"\u0005\b\u0081\u0001\u0010}R6\u0010\u0086\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u001009j\b\u0012\u0004\u0012\u00020\u0010`:8\u0004@\u0004X\u0084.¢\u0006\u0015\n\u0005\b\u0083\u0001\u0010y\u001a\u0005\b\u0084\u0001\u0010{\"\u0005\b\u0085\u0001\u0010}R6\u0010\u008a\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u001009j\b\u0012\u0004\u0012\u00020\u0010`:8\u0004@\u0004X\u0084.¢\u0006\u0015\n\u0005\b\u0087\u0001\u0010y\u001a\u0005\b\u0088\u0001\u0010{\"\u0005\b\u0089\u0001\u0010}R6\u0010\u008e\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u001009j\b\u0012\u0004\u0012\u00020\u0010`:8\u0004@\u0004X\u0084.¢\u0006\u0015\n\u0005\b\u008b\u0001\u0010y\u001a\u0005\b\u008c\u0001\u0010{\"\u0005\b\u008d\u0001\u0010}R6\u0010\u0092\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u001009j\b\u0012\u0004\u0012\u00020\u0010`:8\u0004@\u0004X\u0084.¢\u0006\u0015\n\u0005\b\u008f\u0001\u0010y\u001a\u0005\b\u0090\u0001\u0010{\"\u0005\b\u0091\u0001\u0010}R)\u0010\u0099\u0001\u001a\u00020\u00108\u0004@\u0004X\u0084.¢\u0006\u0018\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001\"\u0006\b\u0097\u0001\u0010\u0098\u0001R*\u0010¡\u0001\u001a\u00030\u009a\u00018\u0004@\u0004X\u0084.¢\u0006\u0018\n\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001\"\u0006\b\u009f\u0001\u0010 \u0001R*\u0010©\u0001\u001a\u00030¢\u00018\u0004@\u0004X\u0084.¢\u0006\u0018\n\u0006\b£\u0001\u0010¤\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001\"\u0006\b§\u0001\u0010¨\u0001R)\u0010\u00ad\u0001\u001a\u00020\u00108\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\bª\u0001\u0010\u0094\u0001\u001a\u0006\b«\u0001\u0010\u0096\u0001\"\u0006\b¬\u0001\u0010\u0098\u0001R)\u0010±\u0001\u001a\u00020\u00108\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b®\u0001\u0010\u0094\u0001\u001a\u0006\b¯\u0001\u0010\u0096\u0001\"\u0006\b°\u0001\u0010\u0098\u0001R)\u0010µ\u0001\u001a\u00020\u00108\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b²\u0001\u0010\u0094\u0001\u001a\u0006\b³\u0001\u0010\u0096\u0001\"\u0006\b´\u0001\u0010\u0098\u0001R&\u0010·\u0001\u001a\u00020N8\u0004@\u0004X\u0084\u000e¢\u0006\u0015\n\u0005\b¶\u0001\u0010P\u001a\u0005\b·\u0001\u0010R\"\u0005\b¸\u0001\u0010TR\u0018\u0010¼\u0001\u001a\u00030¹\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bº\u0001\u0010»\u0001R\u0018\u0010¾\u0001\u001a\u00020N8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b½\u0001\u0010PR\u0017\u0010Á\u0001\u001a\u00020 8\u0002X\u0082D¢\u0006\b\n\u0006\b¿\u0001\u0010À\u0001R)\u0010Ç\u0001\u001a\u0014\u0012\u000f\u0012\r Ä\u0001*\u0005\u0018\u00010Ã\u00010Ã\u00010Â\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÅ\u0001\u0010Æ\u0001¨\u0006Ê\u0001"}, d2 = {"Lcom/paytm/utility/permission/PermissionConsentDialogBase;", "Lcom/google/android/material/bottomsheet/RFQ3AA8;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "Landroid/view/View;", SFConstants.VIEW, "", "initViews", "(Landroid/view/View;)V", "setData", "o5jRF", "wfoNLtWI", "zHXKq7", "l9JoL", "", "", "blockedList", "ujRx4Hw0", "(Ljava/util/List;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "rVUZ0kT", "()I", "v", "onClick", "onStart", "getTheme", "Landroid/content/DialogInterface;", "dialog", "onCancel", "(Landroid/content/DialogInterface;)V", "dismiss", "ii763sXT", "iQdQxA", "Landroid/app/Dialog;", "nZA6mbkU", "(Landroid/app/Dialog;)V", CJRWalletConstants.REQUEST_CODE, "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "eLTtT", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "arrayList", "zLvhw", "(Ljava/util/ArrayList;)[Ljava/lang/String;", "kizXFy", "aDAs2Wj", "sxFvHXY", "onDestroy", "onDestroyView", "onDismiss", "Lcom/paytm/utility/permission/Lx1jI;", "njNibPNp", "Lcom/paytm/utility/permission/Lx1jI;", "verQq", "()Lcom/paytm/utility/permission/Lx1jI;", "permissionHandlerDelegate", "Landroidx/appcompat/widget/AppCompatTextView;", "vo5p9AUA", "Landroidx/appcompat/widget/AppCompatTextView;", "titleTv", "", "gmzPK", "Z", "getEnableDialog", "()Z", "setEnableDialog", "(Z)V", "enableDialog", "Landroidx/appcompat/widget/AppCompatButton;", "zYD7SXW6", "Landroidx/appcompat/widget/AppCompatButton;", "getConsentBt", "()Landroidx/appcompat/widget/AppCompatButton;", "setConsentBt", "(Landroidx/appcompat/widget/AppCompatButton;)V", "consentBt", "Landroidx/appcompat/widget/AppCompatImageView;", "xINpNt2d", "Landroidx/appcompat/widget/AppCompatImageView;", "getCancelIv", "()Landroidx/appcompat/widget/AppCompatImageView;", "setCancelIv", "(Landroidx/appcompat/widget/AppCompatImageView;)V", "cancelIv", "fdmP9GD", "getDescriptionTv", "()Landroidx/appcompat/widget/AppCompatTextView;", "setDescriptionTv", "(Landroidx/appcompat/widget/AppCompatTextView;)V", "descriptionTv", "vskcqLTQ", "getConsentTypeIv", "setConsentTypeIv", "consentTypeIv", "Lcom/paytm/utility/permission/MY3jR;", "pz7TsV", "Lcom/paytm/utility/permission/MY3jR;", "xdu68", "()Lcom/paytm/utility/permission/MY3jR;", "zqnm7T", "(Lcom/paytm/utility/permission/MY3jR;)V", "consentMetaData", "dNE3s", "Ljava/util/ArrayList;", "l67YuttP", "()Ljava/util/ArrayList;", "r3XKhbvb", "(Ljava/util/ArrayList;)V", "permissionsList", "i2VlO", "dtqdTx", "setPermissionsRequirementList", "permissionsRequirementList", "zigsCJW", "y2LsG", "kNsovV", "deniedPermissions", "ca3iT", "bPMWP", "aIDER", "grantedPermissions", "bBHqyf", "k5jtefQd", "yuVF0a", "noRationaleList", "xnFvJEz", "eYV4OT", "nixfT0", "alreadyGrantedPermissionList", "cOkM2", "Ljava/lang/String;", "getRationale", "()Ljava/lang/String;", "hKDYFgjB", "(Ljava/lang/String;)V", "rationale", "Lcom/paytm/utility/permission/VVpVRy$AAnYcst;", "sRtu3PUY", "Lcom/paytm/utility/permission/VVpVRy$AAnYcst;", "oTNo2", "()Lcom/paytm/utility/permission/VVpVRy$AAnYcst;", "eeNMl", "(Lcom/paytm/utility/permission/VVpVRy$AAnYcst;)V", "options", "Lcom/paytm/utility/permission/VVpVRy$MY3jR;", "ytgMq", "Lcom/paytm/utility/permission/VVpVRy$MY3jR;", "cHqesYC", "()Lcom/paytm/utility/permission/VVpVRy$MY3jR;", "gPR8wSDL", "(Lcom/paytm/utility/permission/VVpVRy$MY3jR;)V", "consentType", "lw3QOa", "getVerticalName", "setVerticalName", "verticalName", "qLTwSRg", "getScreenName", "setScreenName", "screenName", "kEFka3", "getEventCategory", "setEventCategory", TxnTagBottomSheetV3.EVENT_CATEGORY, "nhkrxQ", "isBlockedFlow", "setBlockedFlow", "Lcom/google/gson/Gson;", "gzG2nSGx", "Lcom/google/gson/Gson;", "gson", "aunfN", "isDarkModeEnabled", "lxTJQA", "I", "RC_PERMISSION", "Lby9d0b1/AAnYcst;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "c7YX1WU9", "Lby9d0b1/AAnYcst;", "startSettingsForResult", "unpHX", "MY3jR", "android-module-utilityCommon_paytmRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class PermissionConsentDialogBase extends com.google.android.material.bottomsheet.RFQ3AA8 implements View.OnClickListener {
    public static boolean egwiL;

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public boolean isDarkModeEnabled;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public ArrayList noRationaleList;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public final by9d0b1.AAnYcst startSettingsForResult;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public String rationale;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public ArrayList grantedPermissions;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public ArrayList permissionsList;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public AppCompatTextView descriptionTv;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public boolean enableDialog;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public ArrayList permissionsRequirementList;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public boolean isBlockedFlow;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public MY3jR consentMetaData;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public VVpVRy.AAnYcst options;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public AppCompatTextView titleTv;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public AppCompatImageView consentTypeIv;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public AppCompatImageView cancelIv;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public ArrayList alreadyGrantedPermissionList;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public VVpVRy.MY3jR consentType;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public AppCompatButton consentBt;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public ArrayList deniedPermissions;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int jac3rpKK = 8;
    public static final Lazy hPPIn = LazyKt.lazy(new Function0() { // from class: com.paytm.utility.permission.XbU7b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(PermissionConsentDialogBase.eKMa02P());
        }
    });

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Lx1jI permissionHandlerDelegate = new Lx1jI();

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public String verticalName = "";

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public String screenName = "";

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public String eventCategory = "";

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public final Gson gson = new Gson();

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public final int RC_PERMISSION = 6937;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ List<String> $deniedPermissions;
        final /* synthetic */ List<String> $grantedPermissions;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(List<String> list, List<String> list2, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$grantedPermissions = list;
            this.$deniedPermissions = list2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PermissionConsentDialogBase.this.new AAnYcst(this.$grantedPermissions, this.$deniedPermissions, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Utils.MY3jR mY3jR = Utils.eszJ2B0a;
                Application application = T4.MY3jR.eszJ2B0a.get();
                this.label = 1;
                obj = mY3jR.eLbhX59K(application, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            HashMap map = (HashMap) obj;
            int size = PermissionConsentDialogBase.this.l67YuttP().size();
            for (int i11 = 0; i11 < size; i11++) {
                if (VVpVRy.eLbhX59K(T4.MY3jR.eszJ2B0a.get(), (String) PermissionConsentDialogBase.this.l67YuttP().get(i11))) {
                    if (map != null) {
                    }
                    List<String> list = this.$grantedPermissions;
                    Object obj2 = PermissionConsentDialogBase.this.l67YuttP().get(i11);
                    Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                    list.add((String) obj2);
                } else {
                    List<String> list2 = this.$deniedPermissions;
                    Object obj3 = PermissionConsentDialogBase.this.l67YuttP().get(i11);
                    Intrinsics.checkNotNullExpressionValue(obj3, "get(...)");
                    list2.add((String) obj3);
                }
            }
            if (map != null && !map.isEmpty()) {
                p497q7.Lx1jI.aVvcBYIN(T4.MY3jR.eszJ2B0a.get(), "permissionsRequirement", PermissionConsentDialogBase.this.gson.toJson(map));
            }
            PermissionConsentDialogBase.this.getPermissionHandlerDelegate().qLLw0g(this.$grantedPermissions, this.$deniedPermissions);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.utility.permission.PermissionConsentDialogBase$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {

        /* JADX INFO: renamed from: com.paytm.utility.permission.PermissionConsentDialogBase$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1245MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ String $action;
            final /* synthetic */ String $category;
            final /* synthetic */ Context $context;
            final /* synthetic */ ArrayList<String> $labels;
            final /* synthetic */ String $screenName;
            final /* synthetic */ String $value;
            final /* synthetic */ String $verticalName;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1245MY3jR(Context context, String str, String str2, String str3, ArrayList<String> arrayList, String str4, String str5, Continuation<? super C1245MY3jR> continuation) {
                super(2, continuation);
                this.$context = context;
                this.$category = str;
                this.$action = str2;
                this.$value = str3;
                this.$labels = arrayList;
                this.$screenName = str4;
                this.$verticalName = str5;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1245MY3jR(this.$context, this.$category, this.$action, this.$value, this.$labels, this.$screenName, this.$verticalName, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (FtRxP0tp.eLbhX59K() != null) {
                    KpPYc30.MY3jR.eszJ2B0a(FtRxP0tp.eLbhX59K(), this.$context, this.$category, this.$action, this.$value, this.$labels, this.$screenName, this.$verticalName, null, 128, null);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C1245MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean aXYSYCVY() {
            return ((Boolean) PermissionConsentDialogBase.hPPIn.getValue()).booleanValue();
        }

        public final boolean eLbhX59K() {
            return PermissionConsentDialogBase.egwiL;
        }

        public final void ivfTYNl(boolean z10) {
            PermissionConsentDialogBase.egwiL = z10;
        }

        public final void zDWsfFRp(Context context, String str, String action, String str2, ArrayList arrayList, String str3, String str4) {
            Intrinsics.checkNotNullParameter(action, "action");
            kotlinx.coroutines.Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new C1245MY3jR(context, str, action, str2, arrayList, str3, str4, null), 2, null);
        }

        public Companion() {
        }
    }

    public PermissionConsentDialogBase() {
        by9d0b1.AAnYcst aAnYcstRegisterForActivityResult = registerForActivityResult(new bvyou.JQAVH(), new by9d0b1.MY3jR() { // from class: com.paytm.utility.permission.AAnYcst
            @Override // by9d0b1.MY3jR
            public final void eszJ2B0a(Object obj) {
                PermissionConsentDialogBase.hTBFqFPh(this.eszJ2B0a, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(aAnYcstRegisterForActivityResult, "registerForActivityResult(...)");
        this.startSettingsForResult = aAnYcstRegisterForActivityResult;
    }

    public static final void awwDYus(DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        View viewFindViewById = ((BottomSheetDialog) dialogInterface).findViewById(g13xi.W7Cnq5.design_bottom_sheet);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.FrameLayout");
        BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from((FrameLayout) viewFindViewById);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
        bottomSheetBehaviorFrom.setState(3);
    }

    public static final void b2Rm3GCi(PermissionConsentDialogBase permissionConsentDialogBase, DialogInterface dialogInterface, int i10) {
        INSTANCE.zDWsfFRp(permissionConsentDialogBase.getContext(), permissionConsentDialogBase.eventCategory, "go to settings cancelled", "Permissions to be taken", permissionConsentDialogBase.l67YuttP(), permissionConsentDialogBase.screenName, permissionConsentDialogBase.verticalName);
        permissionConsentDialogBase.kizXFy();
    }

    public static final void bbm3Ae8Q(PermissionConsentDialogBase permissionConsentDialogBase, DialogInterface dialogInterface) {
        permissionConsentDialogBase.kizXFy();
    }

    public static final boolean eKMa02P() {
        KpPYc30 kpPYc30ELbhX59K = FtRxP0tp.eLbhX59K();
        if (kpPYc30ELbhX59K != null) {
            return kpPYc30ELbhX59K.dUI84(SFMiYa.KEY_PERMISSION_CENTRAL_ENABLE_DIALOG);
        }
        return false;
    }

    public static final void egPsQi(Context context, String str, String str2, String str3, ArrayList arrayList, String str4, String str5) {
        INSTANCE.zDWsfFRp(context, str, str2, str3, arrayList, str4, str5);
    }

    public static final void hTBFqFPh(PermissionConsentDialogBase permissionConsentDialogBase, ActivityResult result) {
        Boolean[] boolArr;
        Intrinsics.checkNotNullParameter(result, "result");
        permissionConsentDialogBase.sxFvHXY();
        if (permissionConsentDialogBase.permissionHandlerDelegate.eszJ2B0a() != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.aXYSYCVY(), null, null, permissionConsentDialogBase.new AAnYcst(arrayList2, arrayList, null), 3, null);
            if (arrayList2.size() == permissionConsentDialogBase.l67YuttP().size()) {
                INSTANCE.zDWsfFRp(permissionConsentDialogBase.getContext(), permissionConsentDialogBase.eventCategory, "returned from settings", "Permissions granted from settings", permissionConsentDialogBase.l67YuttP(), permissionConsentDialogBase.screenName, permissionConsentDialogBase.verticalName);
            } else {
                ArrayList arrayList3 = new ArrayList();
                arrayList3.addAll(arrayList);
                INSTANCE.zDWsfFRp(permissionConsentDialogBase.getContext(), permissionConsentDialogBase.eventCategory, "returned from settings", "Permissions to be taken", arrayList3, permissionConsentDialogBase.screenName, permissionConsentDialogBase.verticalName);
            }
            if (permissionConsentDialogBase.permissionsRequirementList == null) {
                Context context = permissionConsentDialogBase.getContext();
                String[] strArrZLvhw = permissionConsentDialogBase.zLvhw(permissionConsentDialogBase.l67YuttP());
                if (strArrZLvhw == null) {
                    strArrZLvhw = new String[0];
                }
                VVpVRy.zPJpxWz(context, strArrZLvhw, permissionConsentDialogBase.cHqesYC(), permissionConsentDialogBase.verticalName, permissionConsentDialogBase.screenName, permissionConsentDialogBase.eventCategory, permissionConsentDialogBase.permissionHandlerDelegate.eszJ2B0a(), Boolean.valueOf(permissionConsentDialogBase.enableDialog));
                return;
            }
            Context context2 = permissionConsentDialogBase.getContext();
            String[] strArrZLvhw2 = permissionConsentDialogBase.zLvhw(permissionConsentDialogBase.l67YuttP());
            if (strArrZLvhw2 == null) {
                strArrZLvhw2 = new String[0];
            }
            String[] strArr = strArrZLvhw2;
            ArrayList arrayList4 = permissionConsentDialogBase.permissionsRequirementList;
            if (arrayList4 == null || (boolArr = (Boolean[]) arrayList4.toArray(new Boolean[0])) == null) {
                boolArr = new Boolean[0];
            }
            VVpVRy.q1ORKN(context2, strArr, boolArr, permissionConsentDialogBase.cHqesYC(), permissionConsentDialogBase.verticalName, permissionConsentDialogBase.screenName, permissionConsentDialogBase.eventCategory, permissionConsentDialogBase.permissionHandlerDelegate.eszJ2B0a(), Boolean.valueOf(permissionConsentDialogBase.enableDialog));
        }
    }

    private final void initViews(View view) {
        if (!this.enableDialog) {
            ((LinearLayoutCompat) view.findViewById(DrXCNOo9.root_view)).setVisibility(8);
        }
        this.consentBt = (AppCompatButton) view.findViewById(DrXCNOo9.btnApermissionAllow);
        this.titleTv = (AppCompatTextView) view.findViewById(DrXCNOo9.title_tv);
        this.descriptionTv = (AppCompatTextView) view.findViewById(DrXCNOo9.description_tv);
        this.cancelIv = (AppCompatImageView) view.findViewById(DrXCNOo9.dialog_cancel_iv);
        this.consentTypeIv = (AppCompatImageView) view.findViewById(DrXCNOo9.consent_type_iv);
    }

    private final void setData() {
        Unit unit;
        if (getContext() != null) {
            AppCompatTextView appCompatTextView = this.titleTv;
            if (appCompatTextView != null) {
                appCompatTextView.setText(xdu68().getSeekTitle());
            }
            AppCompatTextView appCompatTextView2 = this.descriptionTv;
            if (appCompatTextView2 != null) {
                appCompatTextView2.setText(xdu68().getSeekDescription());
            }
            AppCompatButton appCompatButton = this.consentBt;
            if (appCompatButton != null) {
                appCompatButton.setText(xdu68().getSeekButtonText());
            }
            Integer seekDrawableId = xdu68().getSeekDrawableId();
            if (seekDrawableId != null) {
                int iIntValue = seekDrawableId.intValue();
                AppCompatImageView appCompatImageView = this.consentTypeIv;
                if (appCompatImageView != null) {
                    appCompatImageView.setImageResource(iIntValue);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit != null) {
                    return;
                }
            }
            String seekImageUrl = xdu68().getSeekImageUrl();
            if (seekImageUrl == null || seekImageUrl.length() == 0) {
                AppCompatImageView appCompatImageView2 = this.consentTypeIv;
                if (appCompatImageView2 != null) {
                    appCompatImageView2.setImageResource(ZnYtB8l.ic_launcher);
                    return;
                }
                return;
            }
            AppCompatImageView appCompatImageView3 = this.consentTypeIv;
            if (appCompatImageView3 != null) {
                com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(contextRequireContext), xdu68().getSeekImageUrl(), null, 2, null).zPJpxWz(Integer.valueOf(ZnYtB8l.ic_launcher)).oZ7qYn(), appCompatImageView3, null, 2, null);
            }
        }
    }

    public static final void xUx1Ru(PermissionConsentDialogBase permissionConsentDialogBase, DialogInterface dialogInterface, int i10) {
        if (permissionConsentDialogBase.getContext() != null) {
            permissionConsentDialogBase.startSettingsForResult.aXYSYCVY(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts(SFMiYa.KEY_PACKAGE, permissionConsentDialogBase.requireContext().getPackageName(), null)));
            permissionConsentDialogBase.permissionHandlerDelegate.oZ7qYn();
        }
        INSTANCE.zDWsfFRp(permissionConsentDialogBase.getContext(), permissionConsentDialogBase.eventCategory, "go to settings clicked", "Permissions to be taken", permissionConsentDialogBase.l67YuttP(), permissionConsentDialogBase.screenName, permissionConsentDialogBase.verticalName);
    }

    public void aDAs2Wj() {
        INSTANCE.zDWsfFRp(getContext(), this.eventCategory, "permission granted", "All Permissions Granted", bPMWP(), this.screenName, this.verticalName);
        sxFvHXY();
        this.permissionHandlerDelegate.rjljd6i(getContext(), bPMWP());
        this.permissionHandlerDelegate.uTIfLNK0(null);
    }

    public final void aIDER(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.grantedPermissions = arrayList;
    }

    public final ArrayList bPMWP() {
        ArrayList arrayList = this.grantedPermissions;
        if (arrayList != null) {
            return arrayList;
        }
        Intrinsics.throwUninitializedPropertyAccessException("grantedPermissions");
        return null;
    }

    public final VVpVRy.MY3jR cHqesYC() {
        VVpVRy.MY3jR mY3jR = this.consentType;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("consentType");
        return null;
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.fragment.app.VVpVRy
    public void dismiss() {
        super.dismiss();
        egwiL = false;
        PermissionConsentDialog.INSTANCE.eLbhX59K(new WeakReference(null));
    }

    /* JADX INFO: renamed from: dtqdTx, reason: from getter */
    public final ArrayList getPermissionsRequirementList() {
        return this.permissionsRequirementList;
    }

    public void eLTtT() {
        if (!oTNo2().sendBlockedToSettings) {
            kizXFy();
            return;
        }
        VVpVRy.ivfTYNl("Ask to go to settings.");
        Context contextRequireContext = requireContext();
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        new AlertDialog.Builder(contextRequireContext, Uc.AAnYcst.eszJ2B0a(contextRequireContext2)).setTitle(oTNo2().settingsDialogTitle).setMessage(oTNo2().settingsText).setPositiveButton(Db8eU7XV.go_to_settings, new DialogInterface.OnClickListener() { // from class: com.paytm.utility.permission.RFQ3AA8
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                PermissionConsentDialogBase.xUx1Ru(this.njNibPNp, dialogInterface, i10);
            }
        }).setNegativeButton(Db8eU7XV.cancel, new DialogInterface.OnClickListener() { // from class: com.paytm.utility.permission.LNd998w
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                PermissionConsentDialogBase.b2Rm3GCi(this.njNibPNp, dialogInterface, i10);
            }
        }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.paytm.utility.permission.N1vNRFSd
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                PermissionConsentDialogBase.bbm3Ae8Q(this.njNibPNp, dialogInterface);
            }
        }).create().show();
        INSTANCE.zDWsfFRp(getContext(), this.eventCategory, "go to settings shown", "Permissions to be taken", l67YuttP(), this.screenName, this.verticalName);
    }

    public final ArrayList eYV4OT() {
        ArrayList arrayList = this.alreadyGrantedPermissionList;
        if (arrayList != null) {
            return arrayList;
        }
        Intrinsics.throwUninitializedPropertyAccessException("alreadyGrantedPermissionList");
        return null;
    }

    public final void eeNMl(VVpVRy.AAnYcst aAnYcst) {
        Intrinsics.checkNotNullParameter(aAnYcst, "<set-?>");
        this.options = aAnYcst;
    }

    public final void gPR8wSDL(VVpVRy.MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(mY3jR, "<set-?>");
        this.consentType = mY3jR;
    }

    @Override // androidx.fragment.app.VVpVRy
    public int getTheme() {
        return this.enableDialog ? TPlO3.CommonConsentDialogBottomSheet : TPlO3.BottomSheetTransparent;
    }

    public final void hKDYFgjB(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.rationale = str;
    }

    public final ArrayList k5jtefQd() {
        ArrayList arrayList = this.noRationaleList;
        if (arrayList != null) {
            return arrayList;
        }
        Intrinsics.throwUninitializedPropertyAccessException("noRationaleList");
        return null;
    }

    public final void kNsovV(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.deniedPermissions = arrayList;
    }

    public void kizXFy() {
        INSTANCE.zDWsfFRp(getContext(), this.eventCategory, "permission denied", "Permissions Denied", y2LsG(), this.screenName, this.verticalName);
        sxFvHXY();
        this.permissionHandlerDelegate.ivfTYNl(getContext(), y2LsG());
        this.permissionHandlerDelegate.uTIfLNK0(null);
    }

    public final ArrayList l67YuttP() {
        ArrayList arrayList = this.permissionsList;
        if (arrayList != null) {
            return arrayList;
        }
        Intrinsics.throwUninitializedPropertyAccessException("permissionsList");
        return null;
    }

    public final void l9JoL() {
        kNsovV(new ArrayList());
        yuVF0a(new ArrayList());
        aIDER(new ArrayList());
        Iterator it2 = l67YuttP().iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            String str = (String) next;
            Context context = getContext();
            if (context == null || fc6oya3h.W7Cnq5.aXYSYCVY(context, str) != 0) {
                y2LsG().add(str);
                if (!shouldShowRequestPermissionRationale(str)) {
                    k5jtefQd().add(str);
                }
            } else {
                bPMWP().add(str);
            }
        }
        if (y2LsG().isEmpty()) {
            aDAs2Wj();
            return;
        }
        String[] strArrZLvhw = zLvhw(y2LsG());
        if (strArrZLvhw != null) {
            requestPermissions(strArrZLvhw, this.RC_PERMISSION);
        }
    }

    public final void nZA6mbkU(Dialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.paytm.utility.permission.W7Cnq5
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                PermissionConsentDialogBase.awwDYus(dialogInterface);
            }
        });
    }

    public final void nixfT0(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.alreadyGrantedPermissionList = arrayList;
    }

    public final void o5jRF() {
        AppCompatButton appCompatButton = this.consentBt;
        if (appCompatButton != null) {
            appCompatButton.setOnClickListener(this);
        }
        AppCompatImageView appCompatImageView = this.cancelIv;
        if (appCompatImageView != null) {
            appCompatImageView.setOnClickListener(this);
        }
    }

    public final VVpVRy.AAnYcst oTNo2() {
        VVpVRy.AAnYcst aAnYcst = this.options;
        if (aAnYcst != null) {
            return aAnYcst;
        }
        Intrinsics.throwUninitializedPropertyAccessException("options");
        return null;
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        egwiL = false;
        if (this.enableDialog) {
            INSTANCE.zDWsfFRp(getContext(), this.eventCategory, "consent dialog cancelled", "Permissions to be taken", l67YuttP(), this.screenName, this.verticalName);
            this.permissionHandlerDelegate.zDWsfFRp();
            PermissionConsentDialog.INSTANCE.eLbhX59K(new WeakReference(null));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        Integer numValueOf = v10 != null ? Integer.valueOf(v10.getId()) : null;
        int i10 = DrXCNOo9.btnApermissionAllow;
        if (numValueOf != null && numValueOf.intValue() == i10) {
            zHXKq7();
            return;
        }
        int i11 = DrXCNOo9.dialog_cancel_iv;
        if (numValueOf != null && numValueOf.intValue() == i11) {
            wfoNLtWI();
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        ArrayList arrayList;
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            Serializable serializable = arguments.getSerializable(SFMiYa.EXTRA_PERMISSION_CONSENT_META);
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.paytm.utility.permission.ConsentMetaData");
            zqnm7T((MY3jR) serializable);
            VVpVRy.AAnYcst options = xdu68().getOptions();
            if (options != null) {
                eeNMl(options);
            }
            VVpVRy.MY3jR consentType = xdu68().getConsentType();
            if (consentType != null) {
                gPR8wSDL(consentType);
            }
            this.isBlockedFlow = arguments.getBoolean(SFMiYa.EXTRA_PERMISSION_CONSENT_BLOCKED_FLOW);
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            Serializable serializable2 = arguments2.getSerializable(SFMiYa.EXTRA_PERMISSION_CONSENT_META_LIST);
            Intrinsics.checkNotNull(serializable2, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>");
            r3XKhbvb((ArrayList) serializable2);
            Serializable serializable3 = arguments2.getSerializable(SFMiYa.EXTRA_PERMISSION_CONSENT_META_ALREADY_GRANTED_LIST);
            Intrinsics.checkNotNull(serializable3, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>");
            nixfT0((ArrayList) serializable3);
            Serializable serializable4 = arguments2.getSerializable(SFMiYa.EXTRA_PERMISSION_CONSENT_REQUIRED_FLAG_LIST);
            if (serializable4 != null) {
                Intrinsics.checkNotNull(serializable4, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Boolean>");
                arrayList = (ArrayList) serializable4;
            } else {
                arrayList = null;
            }
            this.permissionsRequirementList = arrayList;
        }
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            Serializable serializable5 = arguments3.getSerializable(SFMiYa.EXTRA_PERMISSION_CONSENT_META_RATIONALE);
            Intrinsics.checkNotNull(serializable5, "null cannot be cast to non-null type kotlin.String");
            hKDYFgjB((String) serializable5);
        }
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            this.verticalName = arguments4.getString("vertical", "");
            this.screenName = arguments4.getString("screenName", "");
            this.eventCategory = arguments4.getString(SFMiYa.KEY_EVENT_NAME, "");
        }
        Bundle arguments5 = getArguments();
        if (arguments5 != null) {
            boolean z10 = arguments5.getBoolean(SFMiYa.KEY_PERMISSION_ENABLE_DIALOG, false) && INSTANCE.aXYSYCVY();
            this.enableDialog = z10;
            if (!z10) {
                setStyle(0, TPlO3.BottomSheetTransparent);
            }
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.isDarkModeEnabled = Uc.AAnYcst.osx7Pl0E(contextRequireContext);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        return inflater.cloneInContext(Uc.AAnYcst.ivfTYNl(contextRequireContext, Uc.AAnYcst.osx7Pl0E(contextRequireContext2))).inflate(rVUZ0kT(), container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        if (l67YuttP().contains("android.permission.POST_NOTIFICATIONS")) {
            U080F.eszJ2B0a.n84TFkA9();
        }
        egwiL = false;
        PermissionConsentDialog.INSTANCE.eLbhX59K(new WeakReference(null));
        super.onDestroy();
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.permissionHandlerDelegate.osx7Pl0E();
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        this.permissionHandlerDelegate.dUI84();
        super.onDismiss(dialog);
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        if (requestCode == this.RC_PERMISSION) {
            if (this.deniedPermissions == null && this.grantedPermissions == null) {
                wfoNLtWI();
                return;
            }
            if (grantResults.length == 0) {
                kizXFy();
                return;
            }
            y2LsG().clear();
            bPMWP().clear();
            bPMWP().addAll(eYV4OT());
            int length = grantResults.length;
            for (int i10 = 0; i10 < length; i10++) {
                if (grantResults[i10] != 0) {
                    y2LsG().add(String.valueOf(permissions[i10]));
                } else {
                    bPMWP().add(String.valueOf(permissions[i10]));
                }
            }
            if (y2LsG().size() == 0) {
                VVpVRy.ivfTYNl("Just allowed.");
                aDAs2Wj();
                return;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = y2LsG().iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                Object next = it2.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                String str = (String) next;
                if (shouldShowRequestPermissionRationale(str)) {
                    arrayList3.add(str);
                } else {
                    arrayList.add(str);
                    if (!k5jtefQd().contains(str)) {
                        arrayList2.add(str);
                    }
                }
            }
            if (arrayList2.size() > 0) {
                INSTANCE.zDWsfFRp(getContext(), this.eventCategory, "permission just blocked", "Permissions Just Blocked", arrayList2, this.screenName, this.verticalName);
                ujRx4Hw0(arrayList);
                sxFvHXY();
                this.permissionHandlerDelegate.zPJpxWz(getContext(), arrayList2, y2LsG());
                this.permissionHandlerDelegate.uTIfLNK0(null);
                return;
            }
            if (arrayList3.size() > 0) {
                kizXFy();
                return;
            }
            ujRx4Hw0(arrayList);
            INSTANCE.zDWsfFRp(getContext(), this.eventCategory, "permission just blocked", "Permissions Blocked", y2LsG(), this.screenName, this.verticalName);
            boolean zELbhX59K = this.permissionHandlerDelegate.eLbhX59K(getContext(), arrayList);
            if (this.permissionHandlerDelegate.eszJ2B0a() == null) {
                sxFvHXY();
                this.permissionHandlerDelegate.uTIfLNK0(null);
            } else if (zELbhX59K) {
                sxFvHXY();
            } else {
                eLTtT();
            }
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onStart() {
        View view;
        super.onStart();
        if (this.enableDialog || (view = getView()) == null) {
            return;
        }
        view.setVisibility(8);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initViews(view);
        if (!this.enableDialog) {
            zHXKq7();
        }
        o5jRF();
        setData();
        Dialog dialog = getDialog();
        if (dialog != null) {
            nZA6mbkU(dialog);
        }
        Companion companion = INSTANCE;
        Context context = getContext();
        String str = this.eventCategory;
        ArrayList arrayList = new ArrayList(l67YuttP());
        arrayList.add("enable_dialog:" + this.enableDialog);
        Unit unit = Unit.INSTANCE;
        companion.zDWsfFRp(context, str, "consent dialog shown", "Permissions to be taken", arrayList, this.screenName, this.verticalName);
    }

    public final void r3XKhbvb(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.permissionsList = arrayList;
    }

    public abstract int rVUZ0kT();

    public void sxFvHXY() {
        dismiss();
    }

    public final void ujRx4Hw0(List blockedList) {
        Context context;
        Context applicationContext;
        if (blockedList.isEmpty() || (context = getContext()) == null || (applicationContext = context.getApplicationContext()) == null) {
            return;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new PermissionConsentDialogBase$saveOptionalBlockedPermissionStateInPref$1(applicationContext, this, blockedList, null), 2, null);
    }

    /* JADX INFO: renamed from: verQq, reason: from getter */
    public final Lx1jI getPermissionHandlerDelegate() {
        return this.permissionHandlerDelegate;
    }

    public final void wfoNLtWI() {
        ii763sXT();
        INSTANCE.zDWsfFRp(getContext(), this.eventCategory, "consent dialog cancel clicked", "Permissions to be taken", l67YuttP(), this.screenName, this.verticalName);
        dismiss();
        this.permissionHandlerDelegate.zDWsfFRp();
        this.permissionHandlerDelegate.uTIfLNK0(null);
    }

    public final MY3jR xdu68() {
        MY3jR mY3jR = this.consentMetaData;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("consentMetaData");
        return null;
    }

    public final ArrayList y2LsG() {
        ArrayList arrayList = this.deniedPermissions;
        if (arrayList != null) {
            return arrayList;
        }
        Intrinsics.throwUninitializedPropertyAccessException("deniedPermissions");
        return null;
    }

    public final void yuVF0a(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.noRationaleList = arrayList;
    }

    public final void zHXKq7() {
        if (this.enableDialog) {
            this.permissionHandlerDelegate.aXYSYCVY(l67YuttP());
            INSTANCE.zDWsfFRp(getContext(), this.eventCategory, "consent dialog allow clicked", "Permissions to be taken", l67YuttP(), this.screenName, this.verticalName);
        }
        if (Intrinsics.areEqual(this.verticalName, Ac.RFQ3AA8.GTM_VERTICLE_OATH)) {
            if (!this.enableDialog) {
                this.permissionHandlerDelegate.aXYSYCVY(l67YuttP());
            }
            dismiss();
        } else {
            if (getContext() != null) {
                l9JoL();
            }
            iQdQxA();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String[] zLvhw(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "arrayList");
        int size = arrayList.size();
        String[] strArr = new String[size];
        for (int i10 = 0; i10 < size; i10++) {
            strArr[i10] = arrayList.get(i10);
        }
        return strArr;
    }

    public final void zqnm7T(MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(mY3jR, "<set-?>");
        this.consentMetaData = mY3jR;
    }

    public void iQdQxA() {
    }

    public void ii763sXT() {
    }
}
