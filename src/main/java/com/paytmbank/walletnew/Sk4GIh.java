package com.paytmbank.walletnew;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Filter;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.paytmbank.walletnew.utilitycommon.c;
import com.paytmbank.walletnew.walletaddmoney.FastScrollerLinearLayout;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u009e\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\t\b\u0016¢\u0006\u0004\b\u0005\u0010\u0006B\u0013\b\u0017\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tB\u0013\b\u0017\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u0006J\u000f\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0006J\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\fJ\u000f\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0006J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0006J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001d\u0010\u0006J\u000f\u0010\u001e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001e\u0010\u0006J-\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010 \u001a\u00020\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b&\u0010'J\u0019\u0010)\u001a\u00020\r2\b\u0010(\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b)\u0010*J\u0015\u0010,\u001a\u00020\r2\u0006\u0010+\u001a\u00020%¢\u0006\u0004\b,\u0010*J\r\u0010-\u001a\u00020\r¢\u0006\u0004\b-\u0010\u0006J\r\u0010.\u001a\u00020\r¢\u0006\u0004\b.\u0010\u0006J\u001f\u00101\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J\u0015\u00104\u001a\u00020\r2\u0006\u00103\u001a\u00020\n¢\u0006\u0004\b4\u0010\fJ\r\u00105\u001a\u00020\r¢\u0006\u0004\b5\u0010\u0006J\u0017\u0010,\u001a\u00020\r2\u0006\u00103\u001a\u00020\nH\u0016¢\u0006\u0004\b,\u0010\fJ\u000f\u00106\u001a\u00020\rH\u0016¢\u0006\u0004\b6\u0010\u0006J\u000f\u00107\u001a\u00020\rH\u0016¢\u0006\u0004\b7\u0010\u0006J\u000f\u00108\u001a\u00020\rH\u0016¢\u0006\u0004\b8\u0010\u0006J\u0017\u0010,\u001a\u00020\r2\u0006\u00109\u001a\u00020\u001aH\u0016¢\u0006\u0004\b,\u0010:JE\u0010?\u001a\u00020\r2\u001a\u0010=\u001a\u0016\u0012\u0004\u0012\u00020\u0013\u0018\u00010;j\n\u0012\u0004\u0012\u00020\u0013\u0018\u0001`<2\u001a\u0010>\u001a\u0016\u0012\u0004\u0012\u00020\u0013\u0018\u00010;j\n\u0012\u0004\u0012\u00020\u0013\u0018\u0001`<¢\u0006\u0004\b?\u0010@J\r\u0010A\u001a\u00020\r¢\u0006\u0004\bA\u0010\u0006J\u0015\u0010\u0011\u001a\u00020\r2\u0006\u0010B\u001a\u00020\u001a¢\u0006\u0004\b\u0011\u0010:J\u0017\u0010E\u001a\u00020\r2\b\u0010D\u001a\u0004\u0018\u00010C¢\u0006\u0004\bE\u0010FR\u0016\u0010J\u001a\u00020G8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010N\u001a\u00020K8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010R\u001a\u00020O8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bP\u0010QR\u0018\u0010V\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR*\u0010Y\u001a\u0016\u0012\u0004\u0012\u00020\u0013\u0018\u00010;j\n\u0012\u0004\u0012\u00020\u0013\u0018\u0001`<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR*\u0010[\u001a\u0016\u0012\u0004\u0012\u00020\u0013\u0018\u00010;j\n\u0012\u0004\u0012\u00020\u0013\u0018\u0001`<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010XR\u0018\u0010_\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u001c\u0010c\u001a\b\u0012\u0004\u0012\u00020\n0`8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\ba\u0010bR\u0016\u0010g\u001a\u00020d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010k\u001a\u00020h8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bi\u0010jR\u0018\u0010o\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010s\u001a\u00020p8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bq\u0010rR\u0014\u0010w\u001a\u00020t8\u0002X\u0082D¢\u0006\u0006\n\u0004\bu\u0010vR\u0014\u0010{\u001a\u00020x8\u0002X\u0082D¢\u0006\u0006\n\u0004\by\u0010zR\u001a\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020\n0|8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010~R\u001a\u0010\u0081\u0001\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010jR\u0017\u0010\u0084\u0001\u001a\u00020/8\u0002X\u0082D¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0017\u0010\u0086\u0001\u001a\u00020/8\u0002X\u0082D¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0083\u0001R\u0018\u0010\u008a\u0001\u001a\u00030\u0087\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0018\u0010\u008c\u0001\u001a\u00030\u0087\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u0089\u0001R\u001a\u0010\u0090\u0001\u001a\u00030\u008d\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R\u001c\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0091\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0019\u0010\u0097\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u001c\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u0098\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R\u001a\u0010\u009d\u0001\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009c\u0001\u0010^R\u001c\u0010¡\u0001\u001a\u0005\u0018\u00010\u009e\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u001a\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R\u001a\u0010©\u0001\u001a\u00030¦\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R\u001a\u0010\u00ad\u0001\u001a\u00030ª\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001¨\u0006®\u0001"}, d2 = {"Lcom/paytmbank/walletnew/Sk4GIh;", "Landroidx/fragment/app/Fragment;", "Landroid/view/View$OnClickListener;", "Lcom/paytmbank/walletnew/HTDmd$LNd998w;", "Lcom/paytmbank/walletnew/walletaddmoney/FastScrollerLinearLayout$MY3jR;", "<init>", "()V", "Lcom/paytmbank/walletnew/OTtpwH;", "onConactSelectedListener", "(Lcom/paytmbank/walletnew/OTtpwH;)V", "", "selfContact", "(Ljava/lang/String;)V", "", "g", "e", "searchString", "b", "h", "Lcom/paytmbank/walletnew/Ctz0A;", "contactModel", "ekiPo", "(Lcom/paytmbank/walletnew/Ctz0A;)V", "Lcom/paytmbank/walletnew/EzDLb;", "oBgel", "()Lcom/paytmbank/walletnew/EzDLb;", "", "lF33E", "()Z", "i", "j", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", SFConstants.VIEW, p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "k", "d", "", "position", "qIyFhFZs", "(Lcom/paytmbank/walletnew/Ctz0A;I)V", "data", "c", "f", "onStart", "onDestroyView", "hideProgressBar", "value", "(Z)V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "contactItemModels", "headerItems", "mEx3H", "(Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "l", "isNumber", "Landroid/app/Activity;", "activity", "nCkWf", "(Landroid/app/Activity;)V", "Landroidx/recyclerview/widget/RecyclerView$VI3TfJlk;", "njNibPNp", "Landroidx/recyclerview/widget/RecyclerView$VI3TfJlk;", "viewManager", "Landroidx/recyclerview/widget/RecyclerView;", "vo5p9AUA", "Landroidx/recyclerview/widget/RecyclerView;", "contactsRV", "Lcom/google/android/material/textfield/TextInputEditText;", "gmzPK", "Lcom/google/android/material/textfield/TextInputEditText;", "mSearchEditText", "Lcom/paytmbank/walletnew/HTDmd;", "zYD7SXW6", "Lcom/paytmbank/walletnew/HTDmd;", "mContactListAdapter", "xINpNt2d", "Ljava/util/ArrayList;", "originalContactList", "fdmP9GD", "originalHeaderList", "Lcom/airbnb/lottie/LottieAnimationView;", "vskcqLTQ", "Lcom/airbnb/lottie/LottieAnimationView;", "animationView", "", "pz7TsV", "[Ljava/lang/String;", "indexList", "Landroid/widget/ImageView;", "dNE3s", "Landroid/widget/ImageView;", "ivCross", "Landroid/widget/TextView;", "i2VlO", "Landroid/widget/TextView;", "tvProceedButton", "Lcom/google/android/material/textfield/TextInputLayout;", "zigsCJW", "Lcom/google/android/material/textfield/TextInputLayout;", "tilSearchBox", "Lcom/paytmbank/walletnew/walletaddmoney/FastScrollerLinearLayout;", "ca3iT", "Lcom/paytmbank/walletnew/walletaddmoney/FastScrollerLinearLayout;", "fastScroller", "", "bBHqyf", "F", "speedFactorForScroller", "", "xnFvJEz", "J", "QUERY_TIME_DELAY", "Lio/reactivex/rxjava3/subjects/AAnYcst;", "cOkM2", "Lio/reactivex/rxjava3/subjects/AAnYcst;", "subject", "sRtu3PUY", "tvNoResultFound", "ytgMq", "I", "MAX_PHONE_LENGTH", "lw3QOa", "MAX_CHAR_LENGTH", "Landroid/text/InputFilter$LengthFilter;", "qLTwSRg", "Landroid/text/InputFilter$LengthFilter;", "numberLengthFilter", "kEFka3", "textLengthFilter", "Landroidx/recyclerview/widget/U080F;", "nhkrxQ", "Landroidx/recyclerview/widget/U080F;", "smoothScroller", "Landroid/text/TextWatcher;", "gzG2nSGx", "Landroid/text/TextWatcher;", "searchTextWatcher", "aunfN", "Z", "isToDisableFilter", "Landroid/widget/RelativeLayout;", "lxTJQA", "Landroid/widget/RelativeLayout;", "rlTransferProgressView", "c7YX1WU9", "lavProgress", "Lcom/paytmbank/walletnew/STpyeugG;", "unpHX", "Lcom/paytmbank/walletnew/STpyeugG;", "mPresenter", "jac3rpKK", "Lcom/paytmbank/walletnew/OTtpwH;", "egwiL", "Ljava/lang/String;", "LRa/AAnYcst;", "hPPIn", "LRa/AAnYcst;", "compositeDisposable", "LRa/RFQ3AA8;", "tEbMphw", "LRa/RFQ3AA8;", "disposable", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Sk4GIh extends Fragment implements View.OnClickListener, HTDmd.LNd998w, FastScrollerLinearLayout.MY3jR {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public boolean isToDisableFilter;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public LottieAnimationView lavProgress;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final p269io.reactivex.rxjava3.subjects.AAnYcst subject;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public FastScrollerLinearLayout fastScroller;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public ImageView ivCross;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public String selfContact;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public ArrayList originalHeaderList;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public TextInputEditText mSearchEditText;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public TextWatcher searchTextWatcher;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public Ra.AAnYcst compositeDisposable;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public TextView tvProceedButton;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public OTtpwH onConactSelectedListener;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public final InputFilter.LengthFilter textLengthFilter;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public final int MAX_CHAR_LENGTH;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public RelativeLayout rlTransferProgressView;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public androidx.recyclerview.widget.U080F smoothScroller;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public RecyclerView.VI3TfJlk viewManager;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public String[] indexList;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public final InputFilter.LengthFilter numberLengthFilter;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public TextView tvNoResultFound;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public Ra.RFQ3AA8 disposable;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public STpyeugG mPresenter;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public RecyclerView contactsRV;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public LottieAnimationView animationView;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public ArrayList originalContactList;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public final int MAX_PHONE_LENGTH;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public HTDmd mContactListAdapter;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public TextInputLayout tilSearchBox;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final float speedFactorForScroller = 0.2f;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final long QUERY_TIME_DELAY = 100;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Ta.LNd998w {
        public AAnYcst() {
        }

        @Override // Ta.LNd998w
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final void accept(EzDLb ezDLb) {
            Sk4GIh.this.mEx3H(ezDLb.eszJ2B0a(), ezDLb.eLbhX59K());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements Ta.N1vNRFSd {
        public static final GU39Hcg eszJ2B0a = new GU39Hcg();

        @Override // Ta.N1vNRFSd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final String apply(String str) {
            Intrinsics.checkNotNull(str);
            String lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return StringsKt.trim((CharSequence) lowerCase).toString();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW implements Ta.LNd998w {
        public HicDZW() {
        }

        @Override // Ta.LNd998w
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final void accept(String it2) {
            Filter filter;
            Intrinsics.checkNotNullParameter(it2, "it");
            if (TextUtils.isEmpty(it2)) {
                Sk4GIh.this.h();
                return;
            }
            HTDmd hTDmd = Sk4GIh.this.mContactListAdapter;
            if (hTDmd == null || (filter = hTDmd.getFilter()) == null) {
                return;
            }
            filter.filter(it2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends com.paytm.utility.permission.JQAVH {
        public MY3jR() {
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onDenied(Context context, ArrayList arrayList) {
            Sk4GIh.this.i();
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onGranted(Context context, ArrayList arrayList) {
            Sk4GIh.this.isToDisableFilter = false;
            Sk4GIh.this.b();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends RecyclerView.AXWzg4r {
        public N1vNRFSd() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
        public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
            ArrayList arrayList;
            ArrayList arrayList2;
            Ctz0A ctz0A;
            Ctz0A ctz0A2;
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, i10, i11);
            RecyclerView.VI3TfJlk layoutManager = recyclerView.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            int iFindFirstCompletelyVisibleItemPosition = ((LinearLayoutManager) layoutManager).findFirstCompletelyVisibleItemPosition();
            RecyclerView.VI3TfJlk layoutManager2 = recyclerView.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            int iFindLastCompletelyVisibleItemPosition = ((LinearLayoutManager) layoutManager2).findLastCompletelyVisibleItemPosition();
            FastScrollerLinearLayout fastScrollerLinearLayout = Sk4GIh.this.fastScroller;
            String strA = null;
            if (fastScrollerLinearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fastScroller");
                fastScrollerLinearLayout = null;
            }
            if (fastScrollerLinearLayout.getVisibility() != 0 || (arrayList = Sk4GIh.this.originalContactList) == null || arrayList.isEmpty()) {
                return;
            }
            ArrayList arrayList3 = Sk4GIh.this.originalContactList;
            Integer numValueOf = arrayList3 != null ? Integer.valueOf(arrayList3.size()) : null;
            Intrinsics.checkNotNull(numValueOf);
            if (iFindLastCompletelyVisibleItemPosition >= numValueOf.intValue() - 1 || iFindFirstCompletelyVisibleItemPosition < 0 || (arrayList2 = Sk4GIh.this.originalContactList) == null || (ctz0A = (Ctz0A) arrayList2.get(iFindFirstCompletelyVisibleItemPosition)) == null || !ctz0A.d()) {
                return;
            }
            FastScrollerLinearLayout fastScrollerLinearLayout2 = Sk4GIh.this.fastScroller;
            if (fastScrollerLinearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fastScroller");
                fastScrollerLinearLayout2 = null;
            }
            ArrayList arrayList4 = Sk4GIh.this.originalContactList;
            if (arrayList4 != null && (ctz0A2 = (Ctz0A) arrayList4.get(iFindFirstCompletelyVisibleItemPosition)) != null) {
                strA = ctz0A2.a();
            }
            fastScrollerLinearLayout2.zDWsfFRp(strA);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Ta.LNd998w {
        public static final RFQ3AA8 njNibPNp = new RFQ3AA8();

        @Override // Ta.LNd998w
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            it2.printStackTrace();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends androidx.recyclerview.widget.U080F {
        public W7Cnq5(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.U080F
        public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
            return super.calculateSpeedPerPixel(displayMetrics) * Sk4GIh.this.speedFactorForScroller;
        }

        @Override // androidx.recyclerview.widget.U080F
        public int getVerticalSnapPreference() {
            return -1;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements TextView.OnEditorActionListener {
        public XbU7b() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
            if (i10 != 6) {
                return false;
            }
            TextView textView2 = Sk4GIh.this.tvProceedButton;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvProceedButton");
                textView2 = null;
            }
            if (textView2.getVisibility() != 0) {
                return false;
            }
            Sk4GIh.this.g();
            return true;
        }
    }

    public Sk4GIh() {
        p269io.reactivex.rxjava3.subjects.AAnYcst aAnYcstSMxPLer = p269io.reactivex.rxjava3.subjects.AAnYcst.sMxPLer();
        Intrinsics.checkNotNullExpressionValue(aAnYcstSMxPLer, "create(...)");
        this.subject = aAnYcstSMxPLer;
        this.MAX_PHONE_LENGTH = 12;
        this.MAX_CHAR_LENGTH = 100;
        this.numberLengthFilter = new InputFilter.LengthFilter(12);
        this.textLengthFilter = new InputFilter.LengthFilter(100);
    }

    public static final boolean dxmdhl6(Sk4GIh sk4GIh, String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return !sk4GIh.isToDisableFilter;
    }

    public static final EzDLb eYV4OT(Sk4GIh sk4GIh) {
        return sk4GIh.oBgel();
    }

    public final void a(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewFindViewById = view.findViewById(IN53Wicu.iv_back);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(this);
        }
        TextInputEditText textInputEditText = (TextInputEditText) view.findViewById(IN53Wicu.contactEditText);
        this.mSearchEditText = textInputEditText;
        RecyclerView recyclerView = null;
        if (textInputEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchEditText");
            textInputEditText = null;
        }
        textInputEditText.requestFocus();
        this.contactsRV = (RecyclerView) view.findViewById(IN53Wicu.contactsRecyclerView);
        this.viewManager = new LinearLayoutManager(getContext());
        this.mContactListAdapter = new HTDmd(new ArrayList(), getContext(), this);
        this.tilSearchBox = (TextInputLayout) view.findViewById(IN53Wicu.til_searchbox);
        RecyclerView recyclerView2 = this.contactsRV;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contactsRV");
            recyclerView2 = null;
        }
        recyclerView2.setNestedScrollingEnabled(false);
        RecyclerView recyclerView3 = this.contactsRV;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contactsRV");
            recyclerView3 = null;
        }
        RecyclerView.VI3TfJlk vI3TfJlk = this.viewManager;
        if (vI3TfJlk == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewManager");
            vI3TfJlk = null;
        }
        recyclerView3.setLayoutManager(vI3TfJlk);
        RecyclerView recyclerView4 = this.contactsRV;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contactsRV");
            recyclerView4 = null;
        }
        recyclerView4.setAdapter(this.mContactListAdapter);
        TextView textView = (TextView) view.findViewById(IN53Wicu.tv_btn_proceed);
        this.tvProceedButton = textView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvProceedButton");
            textView = null;
        }
        textView.setOnClickListener(this);
        this.searchTextWatcher = new LNd998w();
        TextInputEditText textInputEditText2 = this.mSearchEditText;
        if (textInputEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchEditText");
            textInputEditText2 = null;
        }
        textInputEditText2.addTextChangedListener(this.searchTextWatcher);
        j();
        this.animationView = (LottieAnimationView) view.findViewById(IN53Wicu.top_success_anim_view);
        this.indexList = getResources().getStringArray(OSWQdga.alphabet_array);
        RecyclerView recyclerView5 = this.contactsRV;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contactsRV");
            recyclerView5 = null;
        }
        recyclerView5.addOnScrollListener(new N1vNRFSd());
        ImageView imageView = (ImageView) view.findViewById(IN53Wicu.iv_cross_search);
        this.ivCross = imageView;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCross");
            imageView = null;
        }
        imageView.setOnClickListener(this);
        TextInputEditText textInputEditText3 = this.mSearchEditText;
        if (textInputEditText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchEditText");
            textInputEditText3 = null;
        }
        textInputEditText3.setOnEditorActionListener(new XbU7b());
        FastScrollerLinearLayout fastScrollerLinearLayout = (FastScrollerLinearLayout) view.findViewById(IN53Wicu.fast_scroller);
        this.fastScroller = fastScrollerLinearLayout;
        if (fastScrollerLinearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fastScroller");
            fastScrollerLinearLayout = null;
        }
        RecyclerView recyclerView6 = this.contactsRV;
        if (recyclerView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contactsRV");
            recyclerView6 = null;
        }
        String[] strArr = this.indexList;
        if (strArr == null) {
            Intrinsics.throwUninitializedPropertyAccessException("indexList");
            strArr = null;
        }
        fastScrollerLinearLayout.setUpWithRecyclerView(recyclerView6, strArr, this);
        RecyclerView recyclerView7 = this.contactsRV;
        if (recyclerView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contactsRV");
        } else {
            recyclerView = recyclerView7;
        }
        recyclerView.setNestedScrollingEnabled(false);
        this.tvNoResultFound = (TextView) view.findViewById(IN53Wicu.tv_no_result_found);
        this.smoothScroller = new W7Cnq5(getContext());
        this.rlTransferProgressView = (RelativeLayout) view.findViewById(IN53Wicu.money_transfer_loader_container);
        this.lavProgress = (LottieAnimationView) view.findViewById(IN53Wicu.money_transfer_loader);
        ArrayList arrayList = this.originalContactList;
        if (arrayList == null || arrayList.size() != 0) {
            return;
        }
        i();
    }

    public final void b(String searchString) {
        if (new Regex("[0-9]+$").containsMatchIn(searchString)) {
            b(true);
        } else {
            b(false);
        }
    }

    public final void c(String data) {
        ArrayList arrayList;
        int iIndexOf;
        Intrinsics.checkNotNullParameter(data, "data");
        ArrayList arrayList2 = this.originalHeaderList;
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i10 = 0; i10 < size; i10++) {
                Object obj = arrayList2.get(i10);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                if (StringsKt.equals(((Ctz0A) obj).a(), data, true) && (arrayList = this.originalContactList) != null && (iIndexOf = arrayList.indexOf(obj)) >= 0 && iIndexOf < arrayList.size()) {
                    RecyclerView.VI3TfJlk vI3TfJlk = this.viewManager;
                    androidx.recyclerview.widget.U080F u080f = null;
                    if (vI3TfJlk == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewManager");
                        vI3TfJlk = null;
                    }
                    if (vI3TfJlk instanceof LinearLayoutManager) {
                        androidx.recyclerview.widget.U080F u080f2 = this.smoothScroller;
                        if (u080f2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("smoothScroller");
                            u080f2 = null;
                        }
                        u080f2.setTargetPosition(iIndexOf);
                        try {
                            RecyclerView.VI3TfJlk vI3TfJlk2 = this.viewManager;
                            if (vI3TfJlk2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewManager");
                                vI3TfJlk2 = null;
                            }
                            Intrinsics.checkNotNull(vI3TfJlk2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) vI3TfJlk2;
                            androidx.recyclerview.widget.U080F u080f3 = this.smoothScroller;
                            if (u080f3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("smoothScroller");
                            } else {
                                u080f = u080f3;
                            }
                            linearLayoutManager.startSmoothScroll(u080f);
                        } catch (Exception e10) {
                            e10.printStackTrace();
                        }
                    }
                }
            }
        }
    }

    public final void d() {
        try {
            net.one97.paytm.common.widgets.MY3jR.aXYSYCVY(this.animationView);
        } catch (Exception unused) {
        }
    }

    public final void e() {
        TextInputEditText textInputEditText = this.mSearchEditText;
        TextInputEditText textInputEditText2 = null;
        if (textInputEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchEditText");
            textInputEditText = null;
        }
        Ctz0A ctz0A = new Ctz0A(null, String.valueOf(textInputEditText.getText()), null, false);
        TextInputEditText textInputEditText3 = this.mSearchEditText;
        if (textInputEditText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchEditText");
        } else {
            textInputEditText2 = textInputEditText3;
        }
        if (GBjpyZh.osx7Pl0E(String.valueOf(textInputEditText2.getText()))) {
            qIyFhFZs(ctz0A, 0);
            return;
        }
        TextInputLayout textInputLayout = this.tilSearchBox;
        if (textInputLayout != null) {
            textInputLayout.setError(getString(KOcix7AQ.err_valid_phone));
        }
    }

    public final void ekiPo(Ctz0A contactModel) {
        STpyeugG sTpyeugG = this.mPresenter;
        if (sTpyeugG != null) {
            sTpyeugG.d(contactModel.b().toString());
        }
    }

    public final void f() {
        FragmentManager supportFragmentManager;
        if (getActivity() != null) {
            FragmentActivity activity = getActivity();
            Boolean boolValueOf = activity != null ? Boolean.valueOf(activity.isFinishing()) : null;
            Intrinsics.checkNotNull(boolValueOf);
            if (boolValueOf.booleanValue()) {
                return;
            }
            nCkWf(getActivity());
            if (requireActivity().getIntent().getBooleanExtra("EXTRA_DEEP_LINK_FLAG", false)) {
                requireActivity().finish();
                return;
            }
            FragmentActivity activity2 = getActivity();
            if (activity2 == null || (supportFragmentManager = activity2.getSupportFragmentManager()) == null) {
                return;
            }
            supportFragmentManager.fJF5ikJ();
        }
    }

    public final void g() {
        e();
    }

    public final void h() {
        ArrayList arrayList;
        HTDmd hTDmd;
        HTDmd hTDmd2 = this.mContactListAdapter;
        if (hTDmd2 != null) {
            hTDmd2.uTIfLNK0("");
        }
        TextInputLayout textInputLayout = this.tilSearchBox;
        if (textInputLayout != null) {
            textInputLayout.setError("");
        }
        TextInputLayout textInputLayout2 = this.tilSearchBox;
        if (textInputLayout2 != null) {
            textInputLayout2.setErrorEnabled(false);
        }
        ImageView imageView = this.ivCross;
        TextView textView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCross");
            imageView = null;
        }
        imageView.setVisibility(8);
        if (this.isToDisableFilter || (arrayList = this.originalContactList) == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = this.originalContactList;
        if (arrayList2 != null && (hTDmd = this.mContactListAdapter) != null) {
            hTDmd.mTWLV(arrayList2);
        }
        FastScrollerLinearLayout fastScrollerLinearLayout = this.fastScroller;
        if (fastScrollerLinearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fastScroller");
            fastScrollerLinearLayout = null;
        }
        fastScrollerLinearLayout.setVisibility(0);
        FastScrollerLinearLayout fastScrollerLinearLayout2 = this.fastScroller;
        if (fastScrollerLinearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fastScroller");
            fastScrollerLinearLayout2 = null;
        }
        fastScrollerLinearLayout2.aXYSYCVY(0);
        TextView textView2 = this.tvProceedButton;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvProceedButton");
        } else {
            textView = textView2;
        }
        textView.setVisibility(8);
    }

    @Override // com.paytmbank.walletnew.HTDmd.LNd998w
    public void hideProgressBar() {
        d();
    }

    public final void i() {
        this.isToDisableFilter = true;
        TextInputLayout textInputLayout = this.tilSearchBox;
        if (textInputLayout != null) {
            textInputLayout.setHint(getString(KOcix7AQ.mt_enter_mobile_no_contact_search));
        }
        b(true);
        TextInputEditText textInputEditText = this.mSearchEditText;
        TextView textView = null;
        if (textInputEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchEditText");
            textInputEditText = null;
        }
        textInputEditText.setInputType(2);
        FastScrollerLinearLayout fastScrollerLinearLayout = this.fastScroller;
        if (fastScrollerLinearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fastScroller");
            fastScrollerLinearLayout = null;
        }
        fastScrollerLinearLayout.setVisibility(8);
        TextView textView2 = this.tvProceedButton;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvProceedButton");
        } else {
            textView = textView2;
        }
        textView.setVisibility(0);
    }

    public final void j() {
        this.disposable = this.subject.zDWsfFRp(this.QUERY_TIME_DELAY, TimeUnit.MILLISECONDS).osx7Pl0E().q1ORKN(Pa.AAnYcst.zDWsfFRp()).oZ7qYn(new Ta.W7Cnq5() { // from class: com.paytmbank.walletnew.IGWlX
            @Override // Ta.W7Cnq5
            public final boolean test(Object obj) {
                return Sk4GIh.dxmdhl6(this.njNibPNp, (String) obj);
            }
        }).oyaOvpOs(p014ab.MY3jR.zDWsfFRp()).qLLw0g(GU39Hcg.eszJ2B0a).mTWLV(new HicDZW());
        Ra.AAnYcst aAnYcst = this.compositeDisposable;
        Ra.RFQ3AA8 rfq3aa8 = null;
        if (aAnYcst == null) {
            Intrinsics.throwUninitializedPropertyAccessException("compositeDisposable");
            aAnYcst = null;
        }
        Ra.RFQ3AA8 rfq3aa9 = this.disposable;
        if (rfq3aa9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disposable");
        } else {
            rfq3aa8 = rfq3aa9;
        }
        aAnYcst.zDWsfFRp(rfq3aa8);
    }

    public final void k() {
        try {
            net.one97.paytm.common.widgets.MY3jR.eszJ2B0a(this.animationView);
        } catch (Exception unused) {
        }
    }

    public final void l() {
        ArrayList arrayList = this.originalContactList;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        HTDmd hTDmd = this.mContactListAdapter;
        if (hTDmd != null) {
            hTDmd.mTWLV(arrayList);
        }
        HTDmd hTDmd2 = this.mContactListAdapter;
        if (hTDmd2 != null) {
            hTDmd2.jAM6dcNA(arrayList);
        }
    }

    public final boolean lF33E() {
        if (com.paytm.utility.permission.VVpVRy.eLbhX59K(requireContext(), "android.permission.READ_CONTACTS")) {
            return true;
        }
        com.paytm.utility.permission.VVpVRy.osx7Pl0E(requireContext(), "android.permission.READ_CONTACTS", com.paytm.utility.permission.VVpVRy.MY3jR.CONTACTS, "addMoney", Sk4GIh.class.getName(), "addMoney", new MY3jR());
        return false;
    }

    public final void mEx3H(ArrayList contactItemModels, ArrayList headerItems) {
        if (c.eszJ2B0a.rJCQt16(this)) {
            this.originalContactList = contactItemModels;
            this.originalHeaderList = headerItems;
            l();
            d();
            if (getActivity() != null) {
                TextInputEditText textInputEditText = this.mSearchEditText;
                if (textInputEditText == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSearchEditText");
                    textInputEditText = null;
                }
                FragmentActivity activity = getActivity();
                Intrinsics.checkNotNull(activity);
                GBjpyZh.zDWsfFRp(textInputEditText, activity, 350L);
            }
        }
    }

    public final void nCkWf(Activity activity) {
        if (activity != null) {
            Object systemService = activity.getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            InputMethodManager inputMethodManager = (InputMethodManager) systemService;
            if (activity.getCurrentFocus() != null) {
                View currentFocus = activity.getCurrentFocus();
                Intrinsics.checkNotNull(currentFocus);
                if (currentFocus.getWindowToken() != null) {
                    View currentFocus2 = activity.getCurrentFocus();
                    Intrinsics.checkNotNull(currentFocus2);
                    inputMethodManager.hideSoftInputFromWindow(currentFocus2.getWindowToken(), 2);
                }
            }
        }
    }

    public final EzDLb oBgel() {
        ContentResolver contentResolver;
        EzDLb ezDLb = new EzDLb();
        Uri uri = ContactsContract.CommonDataKinds.Phone.CONTENT_URI;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        String[] strArr = {"display_name", "data1", "photo_uri"};
        Context context = getContext();
        Cursor cursorQuery = (context == null || (contentResolver = context.getContentResolver()) == null) ? null : contentResolver.query(uri, strArr, null, null, "display_name COLLATE NOCASE ASC");
        ArrayList arrayList4 = new ArrayList();
        Intrinsics.checkNotNull(cursorQuery);
        cursorQuery.moveToFirst();
        String str = "";
        while (!cursorQuery.isAfterLast()) {
            String string = cursorQuery.getString(cursorQuery.getColumnIndex("display_name"));
            String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("data1"));
            String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("photo_uri"));
            Context context2 = getContext();
            if (context2 != null) {
                String strEszJ2B0a = GBjpyZh.eszJ2B0a(context2, string2);
                if (strEszJ2B0a.length() > 10) {
                    strEszJ2B0a = GBjpyZh.aXYSYCVY(strEszJ2B0a);
                }
                if (GBjpyZh.osx7Pl0E(strEszJ2B0a) && !arrayList4.contains(strEszJ2B0a)) {
                    arrayList4.add(strEszJ2B0a);
                    if (GBjpyZh.dUI84(string)) {
                        String strIvfTYNl = GBjpyZh.ivfTYNl(string);
                        if (TextUtils.isEmpty(str) || !StringsKt.equals(strIvfTYNl, str, true)) {
                            Ctz0A ctz0A = new Ctz0A(strIvfTYNl, null, null, true);
                            arrayList.add(ctz0A);
                            arrayList3.add(ctz0A);
                            str = strIvfTYNl;
                        }
                        arrayList.add(new Ctz0A(string, strEszJ2B0a, string3, false));
                    } else {
                        arrayList2.add(new Ctz0A(string, strEszJ2B0a, string3, false));
                    }
                }
            }
            cursorQuery.moveToNext();
        }
        cursorQuery.close();
        if (arrayList2.size() > 0) {
            Ctz0A ctz0A2 = new Ctz0A("#", null, null, true);
            arrayList.add(ctz0A2);
            arrayList3.add(ctz0A2);
            arrayList.addAll(arrayList2);
        }
        ezDLb.aXYSYCVY(arrayList);
        ezDLb.zDWsfFRp(arrayList3);
        return ezDLb;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        TextInputEditText textInputEditText = null;
        Integer numValueOf = v10 != null ? Integer.valueOf(v10.getId()) : null;
        int i10 = IN53Wicu.iv_back;
        if (numValueOf != null && numValueOf.intValue() == i10) {
            f();
            return;
        }
        int i11 = IN53Wicu.iv_cross_search;
        if (numValueOf == null || numValueOf.intValue() != i11) {
            int i12 = IN53Wicu.tv_btn_proceed;
            if (numValueOf != null && numValueOf.intValue() == i12) {
                g();
                return;
            }
            return;
        }
        nCkWf(getActivity());
        TextInputEditText textInputEditText2 = this.mSearchEditText;
        if (textInputEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchEditText");
        } else {
            textInputEditText = textInputEditText2;
        }
        textInputEditText.setText("");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(UpCEL.contacts_list_fragment, container, false);
        this.compositeDisposable = new Ra.AAnYcst();
        Intrinsics.checkNotNull(viewInflate);
        a(viewInflate);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Ra.AAnYcst aAnYcst = this.compositeDisposable;
        if (aAnYcst == null) {
            Intrinsics.throwUninitializedPropertyAccessException("compositeDisposable");
            aAnYcst = null;
        }
        aAnYcst.dispose();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (lF33E()) {
            b();
        }
    }

    @Override // com.paytmbank.walletnew.HTDmd.LNd998w
    public void qIyFhFZs(Ctz0A contactModel, int position) {
        Intrinsics.checkNotNullParameter(contactModel, "contactModel");
        if (!TextUtils.isEmpty(contactModel.b()) && contactModel.b().equals(p497q7.Lx1jI.jQ1un5PA(getActivity()))) {
            p497q7.Lx1jI.iu8f9oI(getActivity(), "Alert", "Please select a contact other than your own");
            return;
        }
        OTtpwH oTtpwH = this.onConactSelectedListener;
        if (oTtpwH != null) {
            oTtpwH.eszJ2B0a(contactModel);
        }
        ekiPo(contactModel);
    }

    public final void b() {
        k();
        Ra.RFQ3AA8 rfq3aa8Osx7Pl0E = Qa.NUIvmoc.eLbhX59K(new Callable() { // from class: com.paytmbank.walletnew.Wl27nX2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Sk4GIh.eYV4OT(this.njNibPNp);
            }
        }).zDWsfFRp(Pa.AAnYcst.zDWsfFRp()).oZ7qYn(p014ab.MY3jR.zDWsfFRp()).osx7Pl0E(new AAnYcst(), RFQ3AA8.njNibPNp);
        Intrinsics.checkNotNullExpressionValue(rfq3aa8Osx7Pl0E, "subscribe(...)");
        Ra.AAnYcst aAnYcst = this.compositeDisposable;
        if (aAnYcst == null) {
            Intrinsics.throwUninitializedPropertyAccessException("compositeDisposable");
            aAnYcst = null;
        }
        aAnYcst.zDWsfFRp(rfq3aa8Osx7Pl0E);
    }

    public Sk4GIh(OTtpwH oTtpwH) {
        p269io.reactivex.rxjava3.subjects.AAnYcst aAnYcstSMxPLer = p269io.reactivex.rxjava3.subjects.AAnYcst.sMxPLer();
        Intrinsics.checkNotNullExpressionValue(aAnYcstSMxPLer, "create(...)");
        this.subject = aAnYcstSMxPLer;
        this.MAX_PHONE_LENGTH = 12;
        this.MAX_CHAR_LENGTH = 100;
        this.numberLengthFilter = new InputFilter.LengthFilter(12);
        this.textLengthFilter = new InputFilter.LengthFilter(100);
        this.onConactSelectedListener = oTtpwH;
    }

    public final void b(boolean isNumber) {
        TextInputEditText textInputEditText = null;
        if (isNumber) {
            TextInputEditText textInputEditText2 = this.mSearchEditText;
            if (textInputEditText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSearchEditText");
            } else {
                textInputEditText = textInputEditText2;
            }
            textInputEditText.setFilters(new InputFilter.LengthFilter[]{this.numberLengthFilter});
            return;
        }
        TextInputEditText textInputEditText3 = this.mSearchEditText;
        if (textInputEditText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchEditText");
        } else {
            textInputEditText = textInputEditText3;
        }
        textInputEditText.setFilters(new InputFilter.LengthFilter[]{this.textLengthFilter});
    }

    public Sk4GIh(String str) {
        p269io.reactivex.rxjava3.subjects.AAnYcst aAnYcstSMxPLer = p269io.reactivex.rxjava3.subjects.AAnYcst.sMxPLer();
        Intrinsics.checkNotNullExpressionValue(aAnYcstSMxPLer, "create(...)");
        this.subject = aAnYcstSMxPLer;
        this.MAX_PHONE_LENGTH = 12;
        this.MAX_CHAR_LENGTH = 100;
        this.numberLengthFilter = new InputFilter.LengthFilter(12);
        this.textLengthFilter = new InputFilter.LengthFilter(100);
        this.selfContact = str;
    }

    @Override // com.paytmbank.walletnew.walletaddmoney.FastScrollerLinearLayout.MY3jR
    public void a(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        c(data);
    }

    @Override // com.paytmbank.walletnew.HTDmd.LNd998w
    public void a(boolean value) {
        TextView textView = null;
        if (value) {
            Regex regex = new Regex("[0-9]+$");
            TextInputEditText textInputEditText = this.mSearchEditText;
            if (textInputEditText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSearchEditText");
                textInputEditText = null;
            }
            String strValueOf = String.valueOf(textInputEditText.getText());
            if (regex.containsMatchIn(strValueOf)) {
                TextView textView2 = this.tvProceedButton;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvProceedButton");
                } else {
                    textView = textView2;
                }
                textView.setVisibility(0);
                TextView textView3 = this.tvNoResultFound;
                if (textView3 != null) {
                    textView3.setVisibility(8);
                    return;
                }
                return;
            }
            TextView textView4 = this.tvProceedButton;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvProceedButton");
            } else {
                textView = textView4;
            }
            textView.setVisibility(8);
            TextView textView5 = this.tvNoResultFound;
            if (textView5 != null) {
                textView5.setText(getString(KOcix7AQ.contact_not_found_error, strValueOf));
            }
            TextView textView6 = this.tvNoResultFound;
            if (textView6 != null) {
                textView6.setVisibility(0);
                return;
            }
            return;
        }
        TextView textView7 = this.tvProceedButton;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvProceedButton");
        } else {
            textView = textView7;
        }
        textView.setVisibility(8);
        TextView textView8 = this.tvNoResultFound;
        if (textView8 != null) {
            textView8.setVisibility(8);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements TextWatcher {
        public LNd998w() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            Sk4GIh.this.subject.onNext(String.valueOf(editable));
            if (TextUtils.isEmpty(StringsKt.trim((CharSequence) String.valueOf(editable)).toString())) {
                Sk4GIh.this.h();
                return;
            }
            ImageView imageView = Sk4GIh.this.ivCross;
            FastScrollerLinearLayout fastScrollerLinearLayout = null;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivCross");
                imageView = null;
            }
            imageView.setVisibility(0);
            if (Sk4GIh.this.isToDisableFilter) {
                return;
            }
            Sk4GIh.this.b(StringsKt.trim((CharSequence) String.valueOf(editable)).toString());
            TextInputLayout textInputLayout = Sk4GIh.this.tilSearchBox;
            if (textInputLayout != null) {
                textInputLayout.setError("");
            }
            TextInputLayout textInputLayout2 = Sk4GIh.this.tilSearchBox;
            if (textInputLayout2 != null) {
                textInputLayout2.setErrorEnabled(false);
            }
            FastScrollerLinearLayout fastScrollerLinearLayout2 = Sk4GIh.this.fastScroller;
            if (fastScrollerLinearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fastScroller");
            } else {
                fastScrollerLinearLayout = fastScrollerLinearLayout2;
            }
            fastScrollerLinearLayout.setVisibility(8);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
