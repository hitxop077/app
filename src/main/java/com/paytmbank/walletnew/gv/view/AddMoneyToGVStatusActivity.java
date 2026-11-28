package com.paytmbank.walletnew.gv.view;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentManager;
import com.paytm.utility.permission.JQAVH;
import com.paytm.utility.permission.VVpVRy;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.walletnew.BlLMP4ep;
import com.paytmbank.walletnew.Cp3LsT0;
import com.paytmbank.walletnew.GOEop;
import com.paytmbank.walletnew.IN53Wicu;
import com.paytmbank.walletnew.KOcix7AQ;
import com.paytmbank.walletnew.MkXy0K3;
import com.paytmbank.walletnew.R4Fn7SA;
import com.paytmbank.walletnew.Si68Zh;
import com.paytmbank.walletnew.UpCEL;
import com.paytmbank.walletnew.VxC6IxVA;
import com.paytmbank.walletnew.WOb5wBB;
import com.paytmbank.walletnew.XlD7V;
import com.paytmbank.walletnew.XuBSeWFS;
import com.paytmbank.walletnew.YPuLKyXn;
import com.paytmbank.walletnew.gv.view.AddMoneyToGVStatusActivity;
import com.paytmbank.walletnew.passbook.base.BaseActivity;
import com.paytmbank.walletnew.provider.AddMoneyDeepLinkConstant;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.utilitycommon.CJRWalletUtility;
import com.paytmbank.walletnew.utilitycommon.IAddMoneyListener;
import com.paytmbank.walletnew.utilitycommon.c;
import com.paytmbank.walletnew.utilitycommon.d;
import com.paytmbank.walletnew.walletaddmoney.AddMoneyBaseToolbarActivity;
import easypay.manager.Constants;
import fc6oya3h.RFQ3AA8;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.utils.SFConstants;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0005J\u000f\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0005J\u000f\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0005J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001e\u0010\u0005J\u000f\u0010\u001f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001f\u0010\u0005J\u000f\u0010 \u001a\u00020\bH\u0002¢\u0006\u0004\b \u0010\u0005J\u000f\u0010!\u001a\u00020\bH\u0002¢\u0006\u0004\b!\u0010\u0005J\u000f\u0010\"\u001a\u00020\bH\u0002¢\u0006\u0004\b\"\u0010\u0005J_\u0010,\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00122\u0006\u0010$\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u001aH\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\bH\u0002¢\u0006\u0004\b.\u0010\u0005J\u001f\u00100\u001a\u00020\b2\u0006\u0010/\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020\u001aH\u0002¢\u0006\u0004\b0\u00101J\u000f\u00103\u001a\u000202H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u000202H\u0016¢\u0006\u0004\b5\u00104J\u0019\u00108\u001a\u00020\b2\b\u00107\u001a\u0004\u0018\u000106H\u0014¢\u0006\u0004\b8\u00109J\u0017\u0010<\u001a\u00020\b2\u0006\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010?\u001a\u00020\b2\u0006\u0010>\u001a\u00020\u000bH\u0016¢\u0006\u0004\b?\u0010\u000eJ\u000f\u0010@\u001a\u00020\bH\u0016¢\u0006\u0004\b@\u0010\u0005J\u0015\u0010C\u001a\u00020B2\u0006\u0010\f\u001a\u00020A¢\u0006\u0004\bC\u0010DJ\u0017\u0010G\u001a\u00020\b2\u0006\u0010F\u001a\u00020EH\u0016¢\u0006\u0004\bG\u0010HJ\u001f\u0010L\u001a\u00020\b2\u000e\u0010K\u001a\n\u0018\u00010Ij\u0004\u0018\u0001`JH\u0016¢\u0006\u0004\bL\u0010MJg\u0010O\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020\u001a2\u0006\u0010N\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u001aH\u0016¢\u0006\u0004\bO\u0010PJg\u0010R\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020\u001a2\u0006\u0010N\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u001a2\u0006\u0010Q\u001a\u00020\u001aH\u0016¢\u0006\u0004\bR\u0010SJg\u0010T\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020\u001a2\u0006\u0010N\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u001a2\u0006\u0010Q\u001a\u00020\u001aH\u0016¢\u0006\u0004\bT\u0010SJ_\u0010U\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020\u001a2\u0006\u0010N\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u001aH\u0016¢\u0006\u0004\bU\u0010VJ\u0017\u0010W\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\bW\u0010\u0019J\u0011\u0010X\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\bX\u0010YR\u0018\u0010[\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010^\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010`\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010_R\u0018\u0010a\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010_R\u0018\u0010c\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0018\u0010e\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010dR\u0018\u0010g\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0018\u0010i\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010hR\u0018\u0010j\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010hR\u0018\u0010k\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010hR\u0018\u0010l\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010dR\u0018\u0010m\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010hR\u0018\u0010o\u001a\u0004\u0018\u00010n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u0018\u0010q\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010hR\u0018\u0010r\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010hR\u0018\u0010s\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010hR\u0018\u0010t\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010hR\u0018\u0010u\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010_R\u0018\u0010v\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010_R\u0018\u0010w\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010_R\u0018\u0010x\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010_R\u0018\u0010y\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010dR\u0018\u0010z\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010dR\u0018\u0010{\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010hR\u0018\u0010|\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010hR\u0018\u0010}\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010hR\u0018\u0010~\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010hR\u001b\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u007f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001a\u0010\u0082\u0001\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010_R\u001a\u0010\u0083\u0001\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010hR\u001a\u0010\u0084\u0001\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0084\u0001\u0010hR\u001a\u0010\u0085\u0001\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010hR\u001a\u0010\u0086\u0001\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010hR\u001a\u0010\u0087\u0001\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0087\u0001\u0010hR\u001a\u0010\u0088\u0001\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0088\u0001\u0010hR\u001c\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u001c\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u0089\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008b\u0001R\u001a\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u0089\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008b\u0001R\u001b\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R\u001c\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u0089\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u008b\u0001R\u001b\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u008f\u0001R\u001a\u0010\u0092\u0001\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0092\u0001\u0010hR\u001a\u0010\u0093\u0001\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0093\u0001\u0010hR\u001a\u0010\u0094\u0001\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0094\u0001\u0010hR\u001a\u0010\u0095\u0001\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0095\u0001\u0010hR\u001a\u0010\u0096\u0001\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0096\u0001\u0010hR\u001a\u0010\u0097\u0001\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0097\u0001\u0010dR5\u0010\u009a\u0001\u001a \u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000b0\u0098\u0001j\u000f\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000b`\u0099\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u001c\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u009c\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u001b\u0010\u009f\u0001\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u001b\u0010¡\u0001\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u001b\u0010£\u0001\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0001\u0010¢\u0001R\u001b\u0010¤\u0001\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010¢\u0001R\u001b\u0010¥\u0001\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010¢\u0001R\u0019\u0010¦\u0001\u001a\u00020E8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001R\u0019\u0010¨\u0001\u001a\u00020E8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010§\u0001R\u001a\u0010©\u0001\u001a\u0004\u0018\u00010n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b©\u0001\u0010pR\u001a\u0010ª\u0001\u001a\u0004\u0018\u00010n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bª\u0001\u0010pR\u001a\u0010«\u0001\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b«\u0001\u0010_R\u001a\u0010¬\u0001\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¬\u0001\u0010hR,\u0010®\u0001\u001a\u0005\u0018\u00010\u00ad\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b®\u0001\u0010¯\u0001\u001a\u0006\b°\u0001\u0010±\u0001\"\u0006\b²\u0001\u0010³\u0001R\u001a\u0010´\u0001\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b´\u0001\u0010d¨\u0006µ\u0001"}, d2 = {"Lcom/paytmbank/walletnew/gv/view/AddMoneyToGVStatusActivity;", "Lcom/paytmbank/walletnew/walletaddmoney/AddMoneyBaseToolbarActivity;", "Landroid/view/View$OnClickListener;", "Lcom/paytmbank/walletnew/Cp3LsT0;", "<init>", "()V", "Landroid/content/Context;", "context", "", "loadHomeButton", "(Landroid/content/Context;)V", "Landroid/view/View;", SFConstants.VIEW, "addWidgetScrollListener", "(Landroid/view/View;)V", "initViews", "setClickListeners", "onShareClick", "", SFConstants.UPI_LITE_BALANCE, "Landroid/text/SpannableString;", "getSpannableString", "(D)Landroid/text/SpannableString;", "amount", "setAmount", "(D)V", "", SFMiYa.AUTOMATIC_EXPIRY_DATE, "setGvExpiry", "(Ljava/lang/String;)V", "showSuccessView", "onShowButtonDetailClick", "showPendingView", "showErrorView", "showFullFillmentFailedView", "redeemPointsPrice", "orderId", "giftMessage", "timeStamp", Constants.EVENTS_BANK_NAME, "payMode", SFMiYa.INTENT_EXTRA_BANK_TXN_ID, "receiverName", AddMoneyDeepLinkConstant.QUERY_PARAMETER_TARGET_MOBILE, "setData", "(Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "addDealsView", "bankTransactionId", "updateCashBackView", "(Ljava/lang/String;Ljava/lang/String;)V", "", "getLayoutId", "()I", "getToolbarLayoutId", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/paytmbank/walletnew/WOb5wBB;", "presenter", "setPresenter", "(Lcom/paytmbank/walletnew/WOb5wBB;)V", "v", "onClick", "onBackPressed", "Landroid/view/ViewGroup;", "Landroid/graphics/Bitmap;", "viewToBitmap", "(Landroid/view/ViewGroup;)Landroid/graphics/Bitmap;", "", "doShow", "showLoader", "(Z)V", "Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;", "Lcom/paytmbank/walletnew/walletlibalias/WalletNetworkCustomError;", AddMoneyConstants.THIRD_PARTY_ERROR, "onSessionTimeoutError", "(Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;)V", "gvId", "onSuccessfulOrder", "(Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "errorMessage", "onFailedOrder", "(DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "onPendingOrder", "onFullfillmentFailedOrder", "(DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "updateGvBalance", "getFullFillmentFailedMessage", "()Ljava/lang/String;", "Landroidx/core/widget/NestedScrollView;", "mSvContent", "Landroidx/core/widget/NestedScrollView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "mClSuccessTxnDetailContainer", "Landroidx/constraintlayout/widget/ConstraintLayout;", "mClSuccessGiftCard", "mClOrderIdDateTime", "Landroid/widget/ImageView;", "mIvBackButton", "Landroid/widget/ImageView;", "mIvShareToolBar", "Landroid/widget/TextView;", "mTvRecipientName", "Landroid/widget/TextView;", "mTvGvCardAmount", "mTvGiftMessage", "mTvSenderName", "mIvButtonViewDetails", "mTvShowHideDetails", "Landroid/widget/LinearLayout;", "mLlShowGiftCardDetails", "Landroid/widget/LinearLayout;", "mTvSentBankName", "mTvSentFrom", "mTvSentPayInstrument", "mTvTransactionId", "mClPendingFailureTxnDetailContainer", "mClStatusBannerLarge", "mClSuccessGiftCardView", "mClFullFillmentPendingTxnDetails", "mIvStatusDrawable", "mIvStatusBannerShare", "mTvAmount", "mTvAmountInWords", "mTvStatusMessage", "mTvGvNotigyMessage", "Landroidx/constraintlayout/widget/Group;", "mGHideViewDetailShare", "Landroidx/constraintlayout/widget/Group;", "mClFailedTxnDetailContainer", "mTvFailureTitle", "mTvFailureButtonTitle", "mTvFailureSubTitle", "mTvOrderId", "mTvGvDate", "mTvBuyAnotherGv", "Landroid/widget/TableRow;", "mTrBuyGv", "Landroid/widget/TableRow;", "mTrViewPassbook", "mTrGvBalance", "mBalanceDivider", "Landroid/view/View;", "mTrGvNeedHelp", "mGvPurchaseDivider", "mTvGvBalanceTitle", "mTvOrderIdDetails", "mTvDateTimeDetails", "mTvFullfillmentFailedAmount", "mTvSuccessMessage", "mImgCross", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "homeTabViewsMap", "Ljava/util/HashMap;", "Lcom/paytmbank/walletnew/XlD7V;", "mCustomWalletLoaderDialog", "Lcom/paytmbank/walletnew/XlD7V;", "mPresenter", "Lcom/paytmbank/walletnew/WOb5wBB;", "mOrderId", "Ljava/lang/String;", "mMid", "mGvTitle", "mPayMode", "isDetailsVisible", "Z", "doPoll", "llCashback", "llViewDetails", "mClGvToolbar", "mTvFullfillmentFailedLabel", "", "sfWidgetView", "Ljava/lang/Object;", "getSfWidgetView", "()Ljava/lang/Object;", "setSfWidgetView", "(Ljava/lang/Object;)V", "mIvPoweredByPpbl", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AddMoneyToGVStatusActivity extends AddMoneyBaseToolbarActivity implements View.OnClickListener, Cp3LsT0 {
    private boolean doPoll;
    private final HashMap<String, View> homeTabViewsMap = new HashMap<>();
    private boolean isDetailsVisible;
    private LinearLayout llCashback;
    private LinearLayout llViewDetails;
    private View mBalanceDivider;
    private ConstraintLayout mClFailedTxnDetailContainer;
    private ConstraintLayout mClFullFillmentPendingTxnDetails;
    private ConstraintLayout mClGvToolbar;
    private ConstraintLayout mClOrderIdDateTime;
    private ConstraintLayout mClPendingFailureTxnDetailContainer;
    private ConstraintLayout mClStatusBannerLarge;
    private ConstraintLayout mClSuccessGiftCard;
    private ConstraintLayout mClSuccessGiftCardView;
    private ConstraintLayout mClSuccessTxnDetailContainer;
    private XlD7V mCustomWalletLoaderDialog;
    private Group mGHideViewDetailShare;
    private View mGvPurchaseDivider;
    private String mGvTitle;
    private ImageView mImgCross;
    private ImageView mIvBackButton;
    private ImageView mIvButtonViewDetails;
    private ImageView mIvPoweredByPpbl;
    private ImageView mIvShareToolBar;
    private ImageView mIvStatusBannerShare;
    private ImageView mIvStatusDrawable;
    private LinearLayout mLlShowGiftCardDetails;
    private String mMid;
    private String mOrderId;
    private String mPayMode;
    private WOb5wBB mPresenter;
    private NestedScrollView mSvContent;
    private TableRow mTrBuyGv;
    private final TableRow mTrGvBalance;
    private TableRow mTrGvNeedHelp;
    private TableRow mTrViewPassbook;
    private TextView mTvAmount;
    private TextView mTvAmountInWords;
    private TextView mTvBuyAnotherGv;
    private TextView mTvDateTimeDetails;
    private TextView mTvFailureButtonTitle;
    private TextView mTvFailureSubTitle;
    private TextView mTvFailureTitle;
    private TextView mTvFullfillmentFailedAmount;
    private TextView mTvFullfillmentFailedLabel;
    private TextView mTvGiftMessage;
    private TextView mTvGvBalanceTitle;
    private TextView mTvGvCardAmount;
    private TextView mTvGvDate;
    private TextView mTvGvNotigyMessage;
    private TextView mTvOrderId;
    private TextView mTvOrderIdDetails;
    private TextView mTvRecipientName;
    private TextView mTvSenderName;
    private TextView mTvSentBankName;
    private TextView mTvSentFrom;
    private TextView mTvSentPayInstrument;
    private TextView mTvShowHideDetails;
    private TextView mTvStatusMessage;
    private TextView mTvSuccessMessage;
    private TextView mTvTransactionId;
    private Object sfWidgetView;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends JQAVH {
        public AAnYcst() {
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onDenied(Context context, ArrayList arrayList) {
            Toast.makeText(AddMoneyToGVStatusActivity.this, "Permission denied", 0).show();
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onGranted(Context context, ArrayList arrayList) {
            AddMoneyToGVStatusActivity.this.onShareClick();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements NestedScrollView.N1vNRFSd {
        public final /* synthetic */ View eszJ2B0a;

        public MY3jR(View view) {
            this.eszJ2B0a = view;
        }

        @Override // androidx.core.widget.NestedScrollView.N1vNRFSd
        public void eszJ2B0a(NestedScrollView v10, int i10, int i11, int i12, int i13) {
            Intrinsics.checkNotNullParameter(v10, "v");
            if (i11 > i13) {
                this.eszJ2B0a.setVisibility(8);
            } else if (i11 < i13) {
                this.eszJ2B0a.setVisibility(0);
            }
        }
    }

    private final void addDealsView() {
        IAddMoneyListener addMoneyListener = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        addMoneyListener.loadPostPaymentDealFragment(supportFragmentManager, IN53Wicu.fl_gv_deals);
    }

    private final void addWidgetScrollListener(View view) {
        NestedScrollView nestedScrollView = this.mSvContent;
        if (nestedScrollView != null) {
            nestedScrollView.setOnScrollChangeListener(new MY3jR(view));
        }
    }

    private final SpannableString getSpannableString(double balance) {
        String strMam7B = Lx1jI.mam7B(Double.valueOf(balance));
        Intrinsics.checkNotNullExpressionValue(strMam7B, "priceToString(...)");
        String string = getString(KOcix7AQ.uam_gv_balance, this.mGvTitle, strMam7B);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        SpannableString spannableString = new SpannableString(string);
        try {
            spannableString.setSpan(new StyleSpan(1), StringsKt.indexOf$default((CharSequence) string, strMam7B, 0, false, 6, (Object) null) - 1, string.length(), 18);
            return spannableString;
        } catch (Exception e10) {
            e10.printStackTrace();
            return spannableString;
        }
    }

    private final void initViews() {
        this.mSvContent = (NestedScrollView) findViewById(IN53Wicu.sv_gv_content);
        this.mImgCross = (ImageView) findViewById(IN53Wicu.cross_iv);
        this.mClSuccessTxnDetailContainer = (ConstraintLayout) findViewById(IN53Wicu.cl_gv_success_txn_detail_container);
        this.mClSuccessGiftCard = (ConstraintLayout) findViewById(IN53Wicu.i_gv_gift_card);
        this.mIvBackButton = (ImageView) findViewById(IN53Wicu.iv_gv_back_button);
        this.mIvShareToolBar = (ImageView) findViewById(IN53Wicu.iv_gv_share_header);
        this.mTvRecipientName = (TextView) findViewById(IN53Wicu.tv_gv_recipient_name);
        this.mTvGvCardAmount = (TextView) findViewById(IN53Wicu.tv_gv_card_amount);
        this.mTvGiftMessage = (TextView) findViewById(IN53Wicu.tv_gv_card_gift_message);
        this.mTvSenderName = (TextView) findViewById(IN53Wicu.tv_gv_sender_name);
        this.mIvButtonViewDetails = (ImageView) findViewById(IN53Wicu.iv_gv_btn_collapse);
        this.mTvShowHideDetails = (TextView) findViewById(IN53Wicu.tv_gv_view_detail);
        this.mLlShowGiftCardDetails = (LinearLayout) findViewById(IN53Wicu.ll_gv_details);
        this.mTvSentBankName = (TextView) findViewById(IN53Wicu.tv_gv_sent_from_bank);
        this.mTvSentFrom = (TextView) findViewById(IN53Wicu.tv_gv_sent_from);
        this.mTvSentPayInstrument = (TextView) findViewById(IN53Wicu.tv_gv_sent_from_pay_instrument);
        this.mTvTransactionId = (TextView) findViewById(IN53Wicu.tv_gv_transaction_id);
        this.mClOrderIdDateTime = (ConstraintLayout) findViewById(IN53Wicu.i_gv_id_date_time);
        this.mTvOrderId = (TextView) findViewById(IN53Wicu.tv_gv_order_id);
        this.mTvGvDate = (TextView) findViewById(IN53Wicu.tv_gv_date_time);
        this.mClPendingFailureTxnDetailContainer = (ConstraintLayout) findViewById(IN53Wicu.cl_gv_failure_pending_txn_details);
        this.mClStatusBannerLarge = (ConstraintLayout) findViewById(IN53Wicu.cl_success_banner_large);
        this.mIvStatusDrawable = (ImageView) findViewById(IN53Wicu.iv_gv_status_drawable);
        this.mIvStatusBannerShare = (ImageView) findViewById(IN53Wicu.iv_gv_share);
        this.mTvAmount = (TextView) findViewById(IN53Wicu.tv_gv_amount);
        this.mTvAmountInWords = (TextView) findViewById(IN53Wicu.tv_gv_amount_in_words);
        this.mTvStatusMessage = (TextView) findViewById(IN53Wicu.tv_gv_status_msg_banner);
        this.mTvGvNotigyMessage = (TextView) findViewById(IN53Wicu.tv_gv_notify);
        this.mGHideViewDetailShare = (Group) findViewById(IN53Wicu.g_gv_pending_failure);
        this.mClFailedTxnDetailContainer = (ConstraintLayout) findViewById(IN53Wicu.cl_gv_failed_txn_detail_container);
        this.mTvFailureTitle = (TextView) findViewById(IN53Wicu.tv_gv_failure_title);
        this.mTvFailureButtonTitle = (TextView) findViewById(IN53Wicu.tv_gv_failure_button_title);
        this.mTvFailureSubTitle = (TextView) findViewById(IN53Wicu.tv_gv_failure_subtitle);
        TextView textView = (TextView) findViewById(IN53Wicu.tv_buy_another);
        this.mTvBuyAnotherGv = textView;
        if (textView != null) {
            textView.setText(getString(KOcix7AQ.uam_buy_gv, this.mGvTitle));
        }
        this.mTrBuyGv = (TableRow) findViewById(IN53Wicu.tr_buy_gv);
        this.mTrViewPassbook = (TableRow) findViewById(IN53Wicu.tr_gv_view_passbook);
        this.mBalanceDivider = findViewById(IN53Wicu.v_gv_balance_divider);
        this.mTrGvNeedHelp = (TableRow) findViewById(IN53Wicu.tr_need_help);
        this.mGvPurchaseDivider = findViewById(IN53Wicu.v_gv_purchase_divider);
        TextView textView2 = (TextView) findViewById(IN53Wicu.tv_gv_balance_title);
        this.mTvGvBalanceTitle = textView2;
        if (textView2 != null) {
            textView2.setText(getString(KOcix7AQ.uam_gv_balance, this.mGvTitle, "---"));
        }
        this.mTvOrderIdDetails = (TextView) findViewById(IN53Wicu.tv_gv_order_id_details);
        this.mTvDateTimeDetails = (TextView) findViewById(IN53Wicu.tv_gv_date_time_details);
        this.mClSuccessGiftCardView = (ConstraintLayout) findViewById(IN53Wicu.cl_gv_success_gift_card);
        this.mClFullFillmentPendingTxnDetails = (ConstraintLayout) findViewById(IN53Wicu.cl_fullfillment_pending_txn_detail_container);
        this.mTvFullfillmentFailedAmount = (TextView) findViewById(IN53Wicu.tv_gv_pending_amount);
        this.llCashback = (LinearLayout) findViewById(IN53Wicu.cashBackContainerLl);
        this.llViewDetails = (LinearLayout) findViewById(IN53Wicu.ll_gv_btn_view_detail);
        this.mClGvToolbar = (ConstraintLayout) findViewById(IN53Wicu.cl_gv_toolbar);
        this.mTvSuccessMessage = (TextView) findViewById(IN53Wicu.tv_gv_status_msg_success);
        this.mTvFullfillmentFailedLabel = (TextView) findViewById(IN53Wicu.tv_gv_status_msg_pending);
        this.mIvPoweredByPpbl = (ImageView) findViewById(IN53Wicu.iv_gv_powered_by_ppbl);
        String strANB31q = Lx1jI.aNB31q(this);
        String stringfromGTM = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.WALLET_BUY_SEND_GV_CTA_ENABLED, AddMoneyConstants.WALLET_COMPLIANCE_DEFAULT_VERSION);
        if (strANB31q == null || stringfromGTM.length() == 0 || !CJRWalletUtility.INSTANCE.isFeatureCompatibleWithMinVersion(stringfromGTM, strANB31q)) {
            TableRow tableRow = this.mTrBuyGv;
            if (tableRow != null) {
                tableRow.setVisibility(8);
            }
        } else {
            TableRow tableRow2 = this.mTrBuyGv;
            if (tableRow2 != null) {
                tableRow2.setVisibility(0);
            }
        }
        loadHomeButton(this);
    }

    private final void loadHomeButton(Context context) {
        ImageView imageView = this.mImgCross;
        Intrinsics.checkNotNull(imageView);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: W8.Lx1jI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddMoneyToGVStatusActivity.loadHomeButton$lambda$0(this.njNibPNp, view);
            }
        });
        View viewFindViewById = findViewById(IN53Wicu.lyt_bottom_tab_bar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        addWidgetScrollListener(viewFindViewById);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadHomeButton$lambda$0(AddMoneyToGVStatusActivity addMoneyToGVStatusActivity, View view) {
        addMoneyToGVStatusActivity.startActivity(new Intent(addMoneyToGVStatusActivity, (Class<?>) AddMoneyToGVActivity.class));
        addMoneyToGVStatusActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onShareClick() {
        if (!d.bsO5Vo() && !VVpVRy.eLbhX59K(this, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            VVpVRy.osx7Pl0E(this, "android.permission.WRITE_EXTERNAL_STORAGE", VVpVRy.MY3jR.FILE, "add_money", AddMoneyToGVStatusActivity.class.getName(), "add_money", new AAnYcst());
            return;
        }
        try {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("image/*");
            intent.putExtra("android.intent.extra.SUBJECT", this.mGvTitle);
            intent.putExtra("android.intent.extra.TEXT", getString(KOcix7AQ.uam_gv_share_body_gifting));
            View viewFindViewById = findViewById(IN53Wicu.cl_gv_card);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            Uri uriJAM6dcNA = d.jAM6dcNA(this, viewToBitmap((ViewGroup) viewFindViewById));
            if (uriJAM6dcNA == null) {
                return;
            }
            intent.putExtra("android.intent.extra.STREAM", uriJAM6dcNA);
            Intent intentCreateChooser = Intent.createChooser(intent, getString(KOcix7AQ.uam_gv_share_title, this.mGvTitle));
            Intrinsics.checkNotNullExpressionValue(intentCreateChooser, "createChooser(...)");
            if (intentCreateChooser.resolveActivity(getPackageManager()) != null) {
                startActivity(intentCreateChooser);
            } else {
                Toast.makeText(this, getString(KOcix7AQ.uam_gv_no_app_found), 1).show();
            }
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.printStackTrace();
            }
        }
    }

    private final void onShowButtonDetailClick() {
        if (this.isDetailsVisible) {
            LinearLayout linearLayout = this.mLlShowGiftCardDetails;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            TextView textView = this.mTvDateTimeDetails;
            if (textView != null) {
                textView.setVisibility(8);
            }
            TextView textView2 = this.mTvOrderIdDetails;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            ImageView imageView = this.mIvButtonViewDetails;
            Intrinsics.checkNotNull(imageView);
            imageView.setImageResource(VxC6IxVA.ic_gv_collapse_down);
            TextView textView3 = this.mTvShowHideDetails;
            if (textView3 != null) {
                textView3.setText(getString(KOcix7AQ.uam_gv_view_details));
            }
        } else {
            LinearLayout linearLayout2 = this.mLlShowGiftCardDetails;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(0);
            }
            TextView textView4 = this.mTvDateTimeDetails;
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
            TextView textView5 = this.mTvOrderIdDetails;
            if (textView5 != null) {
                textView5.setVisibility(0);
            }
            ImageView imageView2 = this.mIvButtonViewDetails;
            Intrinsics.checkNotNull(imageView2);
            imageView2.setImageResource(VxC6IxVA.ic_gv_collapse_up);
            TextView textView6 = this.mTvShowHideDetails;
            if (textView6 != null) {
                textView6.setText(getString(KOcix7AQ.uam_gv_hide_details));
            }
        }
        this.isDetailsVisible = !this.isDetailsVisible;
    }

    private final void setAmount(double amount) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(getString(KOcix7AQ.uam_gv_amount, Lx1jI.mam7B(Double.valueOf(amount))));
        StyleSpan styleSpan = new StyleSpan(1);
        String string = spannableStringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        spannableStringBuilder.setSpan(styleSpan, StringsKt.indexOf$default((CharSequence) string, ' ', 0, false, 6, (Object) null), spannableStringBuilder.toString().length(), 34);
        TextView textView = this.mTvAmount;
        if (textView != null) {
            textView.setText(spannableStringBuilder);
        }
    }

    private final void setClickListeners() {
        ImageView imageView = this.mIvButtonViewDetails;
        Intrinsics.checkNotNull(imageView);
        imageView.setOnClickListener(this);
        TableRow tableRow = this.mTrBuyGv;
        Intrinsics.checkNotNull(tableRow);
        tableRow.setOnClickListener(this);
        TableRow tableRow2 = this.mTrGvNeedHelp;
        Intrinsics.checkNotNull(tableRow2);
        tableRow2.setOnClickListener(this);
        TableRow tableRow3 = this.mTrViewPassbook;
        Intrinsics.checkNotNull(tableRow3);
        tableRow3.setOnClickListener(this);
        ImageView imageView2 = this.mIvBackButton;
        Intrinsics.checkNotNull(imageView2);
        imageView2.setOnClickListener(this);
        ImageView imageView3 = this.mIvShareToolBar;
        Intrinsics.checkNotNull(imageView3);
        imageView3.setOnClickListener(this);
        LinearLayout linearLayout = this.llViewDetails;
        if (linearLayout != null) {
            linearLayout.setOnClickListener(this);
        }
    }

    private final void setData(String redeemPointsPrice, double amount, String orderId, String giftMessage, String timeStamp, String bankName, String payMode, String bankTxnId, String receiverName, String targetMobile) {
        String string;
        String strAXYSYCVY = payMode;
        this.mPayMode = strAXYSYCVY;
        TextView textView = this.mTvGvCardAmount;
        if (textView != null) {
            textView.setText(getString(KOcix7AQ.uam_gv_amount, Lx1jI.mam7B(Double.valueOf(amount))));
        }
        TextView textView2 = this.mTvOrderId;
        if (textView2 != null) {
            textView2.setText(getString(KOcix7AQ.uam_gv_order_id, orderId));
        }
        TextView textView3 = this.mTvGvDate;
        if (textView3 != null) {
            textView3.setText(timeStamp);
        }
        if (!TextUtils.isEmpty(orderId)) {
            TextView textView4 = this.mTvOrderId;
            if (textView4 != null) {
                textView4.setText(getString(KOcix7AQ.uam_gv_order_id, orderId));
            }
            TextView textView5 = this.mTvOrderIdDetails;
            if (textView5 != null) {
                textView5.setText(getString(KOcix7AQ.uam_gv_order_id, orderId));
            }
        }
        if (!TextUtils.isEmpty(timeStamp)) {
            TextView textView6 = this.mTvGvDate;
            if (textView6 != null) {
                textView6.setText(timeStamp);
            }
            TextView textView7 = this.mTvDateTimeDetails;
            if (textView7 != null) {
                textView7.setText(timeStamp);
            }
        }
        if (StringsKt.equals(AddMoneyConstants.KEY_LOYALTY_POINTS, strAXYSYCVY, true)) {
            TextView textView8 = this.mTvSentBankName;
            if (textView8 != null) {
                textView8.setVisibility(0);
            }
            TextView textView9 = this.mTvSentBankName;
            if (textView9 != null) {
                textView9.setText(getString(KOcix7AQ.uam_gv_paytm_first_points));
            }
            string = bankName;
        } else if (TextUtils.isEmpty(bankName)) {
            string = bankName;
            TextView textView10 = this.mTvSentBankName;
            if (textView10 != null) {
                textView10.setVisibility(8);
            }
        } else {
            TextView textView11 = this.mTvSentBankName;
            if (textView11 != null) {
                textView11.setVisibility(0);
            }
            string = bankName;
            if (StringsKt.equals(string, "ppbl", true)) {
                string = getString(KOcix7AQ.paytm_payment_bank);
            }
            TextView textView12 = this.mTvSentBankName;
            if (textView12 != null) {
                textView12.setText(string);
            }
        }
        if (!TextUtils.isEmpty(strAXYSYCVY)) {
            strAXYSYCVY = c.eszJ2B0a.aXYSYCVY(this, strAXYSYCVY);
        }
        if (TextUtils.isEmpty(string)) {
            string = "";
        }
        if (TextUtils.isEmpty(strAXYSYCVY)) {
            strAXYSYCVY = "";
        }
        int length = strAXYSYCVY.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean z11 = Intrinsics.compare((int) strAXYSYCVY.charAt(!z10 ? i10 : length), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                } else {
                    length--;
                }
            } else if (z11) {
                i10++;
            } else {
                z10 = true;
            }
        }
        if (TextUtils.isEmpty(strAXYSYCVY.subSequence(i10, length + 1).toString())) {
            TextView textView13 = this.mTvSentPayInstrument;
            if (textView13 != null) {
                textView13.setVisibility(8);
            }
        } else {
            TextView textView14 = this.mTvSentPayInstrument;
            if (textView14 != null) {
                textView14.setVisibility(0);
            }
            int length2 = strAXYSYCVY.length() - 1;
            int i11 = 0;
            boolean z12 = false;
            while (i11 <= length2) {
                boolean z13 = Intrinsics.compare((int) strAXYSYCVY.charAt(!z12 ? i11 : length2), 32) <= 0;
                if (z12) {
                    if (!z13) {
                        break;
                    } else {
                        length2--;
                    }
                } else if (z13) {
                    i11++;
                } else {
                    z12 = true;
                }
            }
            if (StringsKt.equals(AddMoneyConstants.KEY_LOYALTY_POINTS, strAXYSYCVY.subSequence(i11, length2 + 1).toString(), true)) {
                TextView textView15 = this.mTvSentPayInstrument;
                if (textView15 != null) {
                    textView15.setText(getString(KOcix7AQ.uam_gv_points_redeemed, redeemPointsPrice));
                }
            } else {
                TextView textView16 = this.mTvSentPayInstrument;
                if (textView16 != null) {
                    textView16.setText(getString(KOcix7AQ.uam_gv_payment_mode, strAXYSYCVY));
                }
            }
        }
        if (TextUtils.isEmpty(string) && TextUtils.isEmpty(strAXYSYCVY) && TextUtils.isEmpty(bankTxnId)) {
            TextView textView17 = this.mTvSentFrom;
            if (textView17 != null) {
                textView17.setVisibility(8);
            }
        } else {
            TextView textView18 = this.mTvSentFrom;
            if (textView18 != null) {
                textView18.setVisibility(0);
            }
        }
        if (TextUtils.isEmpty(bankTxnId)) {
            TextView textView19 = this.mTvTransactionId;
            if (textView19 != null) {
                textView19.setVisibility(8);
            }
        } else {
            TextView textView20 = this.mTvTransactionId;
            if (textView20 != null) {
                textView20.setText(getString(KOcix7AQ.uam_gv_transaction_id, bankTxnId));
            }
            TextView textView21 = this.mTvTransactionId;
            if (textView21 != null) {
                textView21.setVisibility(0);
            }
        }
        if (TextUtils.isEmpty(receiverName)) {
            TextView textView22 = this.mTvRecipientName;
            if (textView22 != null) {
                textView22.setText(targetMobile);
            }
        } else {
            TextView textView23 = this.mTvRecipientName;
            if (textView23 != null) {
                textView23.setText(receiverName);
            }
        }
        String strUeK9oLv = Lx1jI.ueK9oLv(this);
        Intrinsics.checkNotNullExpressionValue(strUeK9oLv, "getUserName(...)");
        if (TextUtils.isEmpty(strUeK9oLv)) {
            TextView textView24 = this.mTvSenderName;
            if (textView24 != null) {
                textView24.setText(getString(KOcix7AQ.uam_gv_from, Lx1jI.jQ1un5PA(this)));
            }
        } else {
            TextView textView25 = this.mTvSenderName;
            if (textView25 != null) {
                textView25.setText(getString(KOcix7AQ.uam_gv_from, strUeK9oLv));
            }
        }
        TextView textView26 = this.mTvAmount;
        if (textView26 != null) {
            textView26.setText(getString(KOcix7AQ.uam_gv_amount, Lx1jI.mam7B(Double.valueOf(amount))));
        }
        TextView textView27 = this.mTvFullfillmentFailedAmount;
        if (textView27 != null) {
            textView27.setText(getString(KOcix7AQ.uam_gv_amount, Lx1jI.mam7B(Double.valueOf(amount))));
        }
        String strAXYSYCVY2 = Si68Zh.aXYSYCVY(String.valueOf(amount));
        String string2 = amount <= 1.0d ? getString(KOcix7AQ.rupee_only, strAXYSYCVY2) : getString(KOcix7AQ.rupees_only, strAXYSYCVY2);
        TextView textView28 = this.mTvAmountInWords;
        if (textView28 != null) {
            textView28.setText(string2);
        }
    }

    private final void setGvExpiry(String expiryDate) {
        if (TextUtils.isEmpty(expiryDate)) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(getString(KOcix7AQ.uam_gv_expiry, expiryDate));
        StyleSpan styleSpan = new StyleSpan(1);
        String string = spannableStringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        spannableStringBuilder.setSpan(styleSpan, StringsKt.indexOf$default((CharSequence) string, ' ', 0, false, 6, (Object) null), spannableStringBuilder.toString().length(), 34);
    }

    private final void showErrorView() {
        ConstraintLayout constraintLayout = this.mClSuccessTxnDetailContainer;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
        ConstraintLayout constraintLayout2 = this.mClPendingFailureTxnDetailContainer;
        if (constraintLayout2 != null) {
            constraintLayout2.setVisibility(0);
        }
        ConstraintLayout constraintLayout3 = this.mClFailedTxnDetailContainer;
        if (constraintLayout3 != null) {
            constraintLayout3.setVisibility(0);
        }
        TextView textView = this.mTvStatusMessage;
        if (textView != null) {
            textView.setText(getResources().getString(KOcix7AQ.uam_gv_purchase_fail, this.mGvTitle));
        }
        ImageView imageView = this.mIvStatusDrawable;
        Intrinsics.checkNotNull(imageView);
        imageView.setImageResource(VxC6IxVA.uam_gv_ic_failed_white);
        ConstraintLayout constraintLayout4 = this.mClStatusBannerLarge;
        if (constraintLayout4 != null) {
            constraintLayout4.setBackgroundColor(getResources().getColor(GOEop.order_failure_color));
        }
        Group group = this.mGHideViewDetailShare;
        Intrinsics.checkNotNull(group);
        group.setVisibility(8);
        TextView textView2 = this.mTvGvNotigyMessage;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        ConstraintLayout constraintLayout5 = this.mClOrderIdDateTime;
        if (constraintLayout5 != null) {
            constraintLayout5.setVisibility(0);
        }
        ImageView imageView2 = this.mIvShareToolBar;
        Intrinsics.checkNotNull(imageView2);
        imageView2.setVisibility(8);
        ConstraintLayout constraintLayout6 = this.mClGvToolbar;
        if (constraintLayout6 != null) {
            constraintLayout6.setVisibility(8);
        }
        ImageView imageView3 = this.mIvPoweredByPpbl;
        Intrinsics.checkNotNull(imageView3);
        imageView3.setVisibility(0);
    }

    private final void showFullFillmentFailedView() {
        ConstraintLayout constraintLayout = this.mClSuccessTxnDetailContainer;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(0);
        }
        ConstraintLayout constraintLayout2 = this.mClSuccessGiftCardView;
        if (constraintLayout2 != null) {
            constraintLayout2.setVisibility(8);
        }
        ConstraintLayout constraintLayout3 = this.mClFullFillmentPendingTxnDetails;
        if (constraintLayout3 != null) {
            constraintLayout3.setVisibility(0);
        }
        ConstraintLayout constraintLayout4 = this.mClPendingFailureTxnDetailContainer;
        if (constraintLayout4 != null) {
            constraintLayout4.setVisibility(8);
        }
        ConstraintLayout constraintLayout5 = this.mClOrderIdDateTime;
        if (constraintLayout5 != null) {
            constraintLayout5.setVisibility(0);
        }
        ConstraintLayout constraintLayout6 = this.mClFailedTxnDetailContainer;
        if (constraintLayout6 != null) {
            constraintLayout6.setVisibility(8);
        }
        LinearLayout linearLayout = this.mLlShowGiftCardDetails;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        TextView textView = this.mTvDateTimeDetails;
        if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView2 = this.mTvOrderIdDetails;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        ImageView imageView = this.mIvShareToolBar;
        Intrinsics.checkNotNull(imageView);
        imageView.setVisibility(8);
        ConstraintLayout constraintLayout7 = this.mClGvToolbar;
        if (constraintLayout7 != null) {
            constraintLayout7.setVisibility(0);
        }
        ImageView imageView2 = this.mIvPoweredByPpbl;
        Intrinsics.checkNotNull(imageView2);
        imageView2.setVisibility(8);
        TextView textView3 = this.mTvFullfillmentFailedLabel;
        if (textView3 != null) {
            textView3.setText(getString(KOcix7AQ.uam_gv_purchase_pending_text, this.mGvTitle));
        }
    }

    private final void showPendingView() {
        ConstraintLayout constraintLayout = this.mClSuccessTxnDetailContainer;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
        ConstraintLayout constraintLayout2 = this.mClPendingFailureTxnDetailContainer;
        if (constraintLayout2 != null) {
            constraintLayout2.setVisibility(0);
        }
        ConstraintLayout constraintLayout3 = this.mClFailedTxnDetailContainer;
        if (constraintLayout3 != null) {
            constraintLayout3.setVisibility(8);
        }
        TextView textView = this.mTvStatusMessage;
        if (textView != null) {
            textView.setText(getResources().getString(KOcix7AQ.uam_gv_purchase_pending_text, this.mGvTitle));
        }
        ImageView imageView = this.mIvStatusDrawable;
        Intrinsics.checkNotNull(imageView);
        imageView.setImageResource(VxC6IxVA.uam_gv_pending_white);
        ConstraintLayout constraintLayout4 = this.mClStatusBannerLarge;
        if (constraintLayout4 != null) {
            constraintLayout4.setBackgroundColor(getResources().getColor(GOEop.order_pending_color));
        }
        Group group = this.mGHideViewDetailShare;
        Intrinsics.checkNotNull(group);
        group.setVisibility(8);
        ConstraintLayout constraintLayout5 = this.mClOrderIdDateTime;
        if (constraintLayout5 != null) {
            constraintLayout5.setVisibility(0);
        }
        ImageView imageView2 = this.mIvShareToolBar;
        Intrinsics.checkNotNull(imageView2);
        imageView2.setVisibility(8);
        ConstraintLayout constraintLayout6 = this.mClGvToolbar;
        if (constraintLayout6 != null) {
            constraintLayout6.setVisibility(8);
        }
        ImageView imageView3 = this.mIvPoweredByPpbl;
        Intrinsics.checkNotNull(imageView3);
        imageView3.setVisibility(0);
    }

    private final void showSuccessView() {
        ConstraintLayout constraintLayout = this.mClSuccessTxnDetailContainer;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(0);
        }
        ConstraintLayout constraintLayout2 = this.mClSuccessGiftCardView;
        if (constraintLayout2 != null) {
            constraintLayout2.setVisibility(0);
        }
        ConstraintLayout constraintLayout3 = this.mClFullFillmentPendingTxnDetails;
        if (constraintLayout3 != null) {
            constraintLayout3.setVisibility(8);
        }
        ConstraintLayout constraintLayout4 = this.mClPendingFailureTxnDetailContainer;
        if (constraintLayout4 != null) {
            constraintLayout4.setVisibility(8);
        }
        ConstraintLayout constraintLayout5 = this.mClOrderIdDateTime;
        if (constraintLayout5 != null) {
            constraintLayout5.setVisibility(8);
        }
        ConstraintLayout constraintLayout6 = this.mClFailedTxnDetailContainer;
        if (constraintLayout6 != null) {
            constraintLayout6.setVisibility(8);
        }
        LinearLayout linearLayout = this.mLlShowGiftCardDetails;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        TextView textView = this.mTvDateTimeDetails;
        if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView2 = this.mTvOrderIdDetails;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        ImageView imageView = this.mIvShareToolBar;
        Intrinsics.checkNotNull(imageView);
        imageView.setVisibility(0);
        ConstraintLayout constraintLayout7 = this.mClGvToolbar;
        if (constraintLayout7 != null) {
            constraintLayout7.setVisibility(0);
        }
        ImageView imageView2 = this.mIvPoweredByPpbl;
        Intrinsics.checkNotNull(imageView2);
        imageView2.setVisibility(8);
        TextView textView3 = this.mTvSuccessMessage;
        if (textView3 != null) {
            textView3.setText(getString(KOcix7AQ.uam_gv_sent_success_gift, this.mGvTitle));
        }
    }

    private final void updateCashBackView(String bankTransactionId, String orderId) {
        if (TextUtils.isEmpty(bankTransactionId)) {
            return;
        }
        IAddMoneyListener addMoneyListener = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener();
        Object obj = this.sfWidgetView;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        View viewOnTransactionComplete = addMoneyListener.onTransactionComplete(obj, this, supportFragmentManager, bankTransactionId, null, orderId, AddMoneyConstants.ADD_MONEY_CASHBACK_VERTICAL_ID, p514qp.MY3jR.GIFT_VOUCHER, "");
        if (viewOnTransactionComplete != null) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.topMargin = getResources().getDimensionPixelOffset(BlLMP4ep.dimen_20dp);
            LinearLayout linearLayout = this.llCashback;
            if (linearLayout != null) {
                linearLayout.addView(viewOnTransactionComplete, layoutParams);
            }
        }
    }

    @Override // com.paytmbank.walletnew.Cp3LsT0
    public String getFullFillmentFailedMessage() {
        return getString(KOcix7AQ.fullfillment_failure_text);
    }

    @Override // com.paytmbank.walletnew.walletaddmoney.AddMoneyBaseToolbarActivity
    public int getLayoutId() {
        return UpCEL.uam_activity_gv_status;
    }

    public final Object getSfWidgetView() {
        return this.sfWidgetView;
    }

    @Override // com.paytmbank.walletnew.walletaddmoney.AddMoneyBaseToolbarActivity
    public int getToolbarLayoutId() {
        return AddMoneyBaseToolbarActivity.INSTANCE.eszJ2B0a();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.isDetailsVisible) {
            super.onBackPressed();
            return;
        }
        BaseActivity.Companion companion = BaseActivity.INSTANCE;
        if (companion.eszJ2B0a() == 1 || companion.eszJ2B0a() == 0) {
            showLogoutDialog();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        Intrinsics.checkNotNullParameter(v10, "v");
        int id2 = v10.getId();
        if (id2 == IN53Wicu.iv_gv_share_header || id2 == IN53Wicu.iv_gv_share) {
            onShareClick();
            return;
        }
        if (id2 == IN53Wicu.tv_gv_order_id) {
            MkXy0K3.aXYSYCVY(this, "gift_voucher", "payconfirm_orderid_clicked ", "/gift-voucher/order-confirmation", null, null);
            Intent aJROrderSummaryActivity = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getAJROrderSummaryActivity(this);
            aJROrderSummaryActivity.putExtra("order_id", this.mOrderId);
            aJROrderSummaryActivity.putExtra("From", "Order_history");
            startActivity(aJROrderSummaryActivity);
            finish();
            return;
        }
        if (id2 == IN53Wicu.tr_buy_gv) {
            MkXy0K3.aXYSYCVY(this, "gift_voucher", "payconfirm_buygv_clicked ", "/gift-voucher/order-confirmation", null, null);
            if (StringsKt.equals(AddMoneyConstants.KEY_LOYALTY_POINTS, this.mPayMode, true)) {
                AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().checkDeepLinking(this, "paytmmp://redeemcoins");
                return;
            } else {
                startActivity(new Intent(this, (Class<?>) AddMoneyToGVActivity.class));
                finish();
                return;
            }
        }
        if (id2 == IN53Wicu.tr_gv_balance) {
            MkXy0K3.aXYSYCVY(this, "gift_voucher", "payconfirm_balance_clicked ", "/gift-voucher/order-confirmation", null, null);
            Bundle bundle = new Bundle();
            bundle.putInt("sub_wallet_type", 12);
            bundle.putString("display_name", getString(KOcix7AQ.uam_gv_gift_vouchere));
            AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().handleDeepLink(this, "paytmmp://cash_wallet?featuretype=cash_ledger&tab=gift_voucher", bundle);
            finish();
            return;
        }
        if (id2 == IN53Wicu.tr_need_help) {
            AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
            companion.getAddMoneyListener().handleDeepLink(this, companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_ADD_MONEY_TO_GV_POST_TXN_CST_DEEPLINK, "paytmmp://mini-app?aId=5bdde7c737ee423b98beb769b281df5e&data=eyJzcGFyYW1zIjp7InNob3dUaXRsZUJhciI6ZmFsc2V9LCJwYXJhbXMiOiI/ZmVhdHVyZXR5cGU9Y29tbW9uX21pbmkmb3Blbl9zY3JlZW49Y3N0X2Zsb3cifQ==&verticalId=2&cstentity=gift"), null);
        } else {
            if (id2 == IN53Wicu.iv_gv_btn_collapse || id2 == IN53Wicu.ll_gv_btn_view_detail) {
                onShowButtonDetailClick();
                return;
            }
            if (id2 == IN53Wicu.tr_gv_view_passbook) {
                AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().handleDeepLink(this, "paytmmp://cash_wallet?featuretype=cash_ledger&tab=gift_voucher", null);
                finish();
            } else if (id2 == IN53Wicu.iv_gv_back_button) {
                onBackPressed();
            }
        }
    }

    @Override // com.paytmbank.walletnew.walletaddmoney.AddMoneyBaseToolbarActivity, com.paytmbank.walletnew.passbook.base.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        R4Fn7SA.eszJ2B0a.aXYSYCVY(this, RFQ3AA8.eLbhX59K(this, GOEop.app_theme_color), true);
        String giftVoucherTitleNew = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getGiftVoucherTitleNew();
        if (giftVoucherTitleNew == null) {
            giftVoucherTitleNew = "";
        }
        this.mGvTitle = giftVoucherTitleNew;
        initViews();
        setClickListeners();
        this.mOrderId = getIntent().getStringExtra("order_id");
        this.mMid = getIntent().getStringExtra("merchant_id");
        this.doPoll = getIntent().getBooleanExtra(AddMoneyConstants.DO_CHECK_ORDER_STATUS_BY_POLLING, false);
        XuBSeWFS xuBSeWFS = new XuBSeWFS(this, YPuLKyXn.eLbhX59K(getApplicationContext(), this), this.mOrderId, this.mMid, this.doPoll);
        this.mPresenter = xuBSeWFS;
        xuBSeWFS.start();
    }

    @Override // com.paytmbank.walletnew.Cp3LsT0
    public void onFailedOrder(double amount, String giftMessage, String orderId, String gvId, String timeStamp, String receiverName, String targetMobile, String bankName, String payMode, String bankTxnId, String errorMessage) {
        Intrinsics.checkNotNullParameter(giftMessage, "giftMessage");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(gvId, "gvId");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(receiverName, "receiverName");
        Intrinsics.checkNotNullParameter(targetMobile, "targetMobile");
        Intrinsics.checkNotNullParameter(bankName, "bankName");
        Intrinsics.checkNotNullParameter(payMode, "payMode");
        Intrinsics.checkNotNullParameter(bankTxnId, "bankTxnId");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        setData("", amount, orderId, giftMessage, timeStamp, bankName, payMode, bankTxnId, receiverName, targetMobile);
        showErrorView();
        TextView textView = this.mTvFailureSubTitle;
        if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView2 = this.mTvFailureButtonTitle;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        if (TextUtils.isEmpty(errorMessage)) {
            TextView textView3 = this.mTvFailureTitle;
            if (textView3 != null) {
                textView3.setVisibility(8);
                return;
            }
            return;
        }
        TextView textView4 = this.mTvFailureTitle;
        if (textView4 != null) {
            textView4.setText(errorMessage);
        }
    }

    @Override // com.paytmbank.walletnew.Cp3LsT0
    public void onFullfillmentFailedOrder(double amount, String giftMessage, String orderId, String gvId, String timeStamp, String receiverName, String targetMobile, String bankName, String payMode, String bankTxnId) {
        Intrinsics.checkNotNullParameter(giftMessage, "giftMessage");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(gvId, "gvId");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(receiverName, "receiverName");
        Intrinsics.checkNotNullParameter(targetMobile, "targetMobile");
        Intrinsics.checkNotNullParameter(bankName, "bankName");
        Intrinsics.checkNotNullParameter(payMode, "payMode");
        Intrinsics.checkNotNullParameter(bankTxnId, "bankTxnId");
        setData("", amount, orderId, giftMessage, timeStamp, bankName, payMode, bankTxnId, receiverName, targetMobile);
        showFullFillmentFailedView();
    }

    @Override // com.paytmbank.walletnew.Cp3LsT0
    public void onPendingOrder(double amount, String giftMessage, String orderId, String gvId, String timeStamp, String receiverName, String targetMobile, String bankName, String payMode, String bankTxnId, String errorMessage) {
        Intrinsics.checkNotNullParameter(giftMessage, "giftMessage");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(gvId, "gvId");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(receiverName, "receiverName");
        Intrinsics.checkNotNullParameter(targetMobile, "targetMobile");
        Intrinsics.checkNotNullParameter(bankName, "bankName");
        Intrinsics.checkNotNullParameter(payMode, "payMode");
        Intrinsics.checkNotNullParameter(bankTxnId, "bankTxnId");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        setData("", amount, orderId, giftMessage, timeStamp, bankName, payMode, bankTxnId, receiverName, targetMobile);
        String string = getString(KOcix7AQ.uam_gv_notify_pending_text, receiverName);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        showPendingView();
        if (TextUtils.isEmpty(errorMessage)) {
            TextView textView = this.mTvGvNotigyMessage;
            if (textView != null) {
                textView.setText(string);
                return;
            }
            return;
        }
        TextView textView2 = this.mTvGvNotigyMessage;
        if (textView2 != null) {
            textView2.setText(errorMessage);
        }
    }

    @Override // com.paytmbank.walletnew.Cp3LsT0
    public void onSuccessfulOrder(String redeemPointsPrice, double amount, String giftMessage, String orderId, String gvId, String timeStamp, String receiverName, String targetMobile, String bankName, String payMode, String bankTxnId) {
        Intrinsics.checkNotNullParameter(redeemPointsPrice, "redeemPointsPrice");
        Intrinsics.checkNotNullParameter(giftMessage, "giftMessage");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(gvId, "gvId");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(receiverName, "receiverName");
        Intrinsics.checkNotNullParameter(targetMobile, "targetMobile");
        Intrinsics.checkNotNullParameter(bankName, "bankName");
        Intrinsics.checkNotNullParameter(payMode, "payMode");
        Intrinsics.checkNotNullParameter(bankTxnId, "bankTxnId");
        setData(redeemPointsPrice, amount, orderId, giftMessage, timeStamp, bankName, payMode, bankTxnId, receiverName, targetMobile);
        addDealsView();
        updateCashBackView(bankTxnId, orderId);
        showSuccessView();
    }

    public void setPresenter(WOb5wBB presenter) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
    }

    public final void setSfWidgetView(Object obj) {
        this.sfWidgetView = obj;
    }

    @Override // com.paytmbank.walletnew.Cp3LsT0, com.paytmbank.walletnew.J9DzB
    public void showLoader(boolean doShow) {
        if (doShow) {
            NestedScrollView nestedScrollView = this.mSvContent;
            if (nestedScrollView != null) {
                nestedScrollView.setVisibility(8);
            }
        } else {
            NestedScrollView nestedScrollView2 = this.mSvContent;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setVisibility(0);
            }
        }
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
                xlD7V2.aXYSYCVY(getString(KOcix7AQ.uam_gv_fetching_order_status));
            }
            XlD7V xlD7V3 = this.mCustomWalletLoaderDialog;
            if (xlD7V3 != null) {
                xlD7V3.eLbhX59K();
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @Override // com.paytmbank.walletnew.Cp3LsT0
    public void updateGvBalance(double balance) {
        if (Double.compare(balance, -1.0d) == 0) {
            TextView textView = this.mTvGvBalanceTitle;
            if (textView != null) {
                textView.setText(getString(KOcix7AQ.uam_gv_balance, this.mGvTitle, "---"));
                return;
            }
            return;
        }
        TextView textView2 = this.mTvGvBalanceTitle;
        if (textView2 != null) {
            textView2.setText(getSpannableString(balance));
        }
    }

    public final Bitmap viewToBitmap(ViewGroup view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        view.draw(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }

    @Override // com.paytmbank.walletnew.J9DzB
    public void onSessionTimeoutError(PBNetworkCustomError error) {
    }
}
