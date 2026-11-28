package com.paytmbank.walletnew.gv.view;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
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
import com.paytmbank.walletnew.gv.view.AddMoneyToGvSelfStatusActivity;
import com.paytmbank.walletnew.passbook.base.BaseActivity;
import com.paytmbank.walletnew.provider.AddMoneyDeepLinkConstant;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.utilitycommon.CJRWalletUtility;
import com.paytmbank.walletnew.utilitycommon.GAConstants;
import com.paytmbank.walletnew.utilitycommon.IAddMoneyListener;
import com.paytmbank.walletnew.utilitycommon.UtilsConstants;
import com.paytmbank.walletnew.utilitycommon.XbU7b;
import com.paytmbank.walletnew.utilitycommon.c;
import com.paytmbank.walletnew.utilitycommon.d;
import com.paytmbank.walletnew.walletaddmoney.AddMoneyBaseToolbarActivity;
import easypay.manager.Constants;
import fc6oya3h.RFQ3AA8;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.utils.SFConstants;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0005J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0005J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0005J\u000f\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u0005J\u000f\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u0005J\u000f\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u0005J\u000f\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u0005J\u000f\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u0005JO\u0010'\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020\u001eH\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010\u0005J\u001f\u0010+\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u001eH\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020-H\u0016¢\u0006\u0004\b0\u0010/J\u0019\u00103\u001a\u00020\u00062\b\u00102\u001a\u0004\u0018\u000101H\u0014¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0006H\u0014¢\u0006\u0004\b5\u0010\u0005J\u0017\u00108\u001a\u00020\u00062\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u00020\u00062\u0006\u0010:\u001a\u00020\rH\u0016¢\u0006\u0004\b;\u0010\u0010J\u0017\u0010>\u001a\u00020\u00062\u0006\u0010=\u001a\u00020<H\u0016¢\u0006\u0004\b>\u0010?J\u001f\u0010C\u001a\u00020\u00062\u000e\u0010B\u001a\n\u0018\u00010@j\u0004\u0018\u0001`AH\u0016¢\u0006\u0004\bC\u0010DJg\u0010I\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u00132\u0006\u0010E\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u001e2\u0006\u0010F\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u001e2\u0006\u0010G\u001a\u00020\u001e2\u0006\u0010H\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020\u001eH\u0016¢\u0006\u0004\bI\u0010JJg\u0010L\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00132\u0006\u0010E\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u001e2\u0006\u0010F\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u001e2\u0006\u0010G\u001a\u00020\u001e2\u0006\u0010H\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020\u001e2\u0006\u0010K\u001a\u00020\u001eH\u0016¢\u0006\u0004\bL\u0010MJg\u0010N\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00132\u0006\u0010E\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u001e2\u0006\u0010F\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u001e2\u0006\u0010G\u001a\u00020\u001e2\u0006\u0010H\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020\u001e2\u0006\u0010K\u001a\u00020\u001eH\u0016¢\u0006\u0004\bN\u0010MJ_\u0010O\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00132\u0006\u0010E\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u001e2\u0006\u0010F\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u001e2\u0006\u0010G\u001a\u00020\u001e2\u0006\u0010H\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020\u001eH\u0016¢\u0006\u0004\bO\u0010PJ\u0017\u0010Q\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\bQ\u0010RJ\u0011\u0010S\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\bS\u0010TJ\r\u0010U\u001a\u00020\u0006¢\u0006\u0004\bU\u0010\u0005J\u0015\u0010W\u001a\u00020V2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\bW\u0010XJ\u000f\u0010Y\u001a\u00020\u0006H\u0016¢\u0006\u0004\bY\u0010\u0005R\u0018\u0010[\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010]\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010\\R\u0018\u0010_\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0018\u0010a\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010\\R\u0018\u0010c\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0018\u0010e\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010dR\u0018\u0010f\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010dR\u0018\u0010h\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010j\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010iR\u0018\u0010k\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010iR\u0018\u0010l\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010iR\u0018\u0010m\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010iR\u0018\u0010o\u001a\u0004\u0018\u00010n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u0018\u0010q\u001a\u0004\u0018\u00010n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010pR\u0018\u0010r\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010iR\u0018\u0010s\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u0018\u0010u\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010\\R\u0018\u0010v\u001a\u0004\u0018\u00010n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010pR\u0018\u0010w\u001a\u0004\u0018\u00010n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010pR\u0018\u0010x\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010\\R\u0018\u0010z\u001a\u0004\u0018\u00010y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0018\u0010|\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010\\R\u0018\u0010}\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010\\R\u0018\u0010~\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010\\R\u0018\u0010\u007f\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u007f\u0010\\R\u001a\u0010\u0080\u0001\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010\\R\u001a\u0010\u0081\u0001\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010\\R\u001a\u0010\u0082\u0001\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010\\R\u001a\u0010\u0083\u0001\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010\\R\u001a\u0010\u0084\u0001\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0084\u0001\u0010\\R\u001a\u0010\u0085\u0001\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010iR\u001a\u0010\u0086\u0001\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010\\R\u001a\u0010\u0087\u0001\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0087\u0001\u0010\\R\u001c\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0088\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001a\u0010\u008b\u0001\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008b\u0001\u0010\\R\u001a\u0010\u008c\u0001\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008c\u0001\u0010\\R\u001a\u0010\u008d\u0001\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008d\u0001\u0010\\R\u001c\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u0088\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008a\u0001R\u001b\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001a\u0010\u0091\u0001\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0091\u0001\u0010\\R$\u0010\u0093\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\r0\u0092\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u001c\u0010\u0096\u0001\u001a\u0005\u0018\u00010\u0095\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R\u001b\u0010\u0098\u0001\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R\u001b\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u0090\u0001R\u001b\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u0090\u0001R\u001b\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u0090\u0001R\u001a\u0010\u009d\u0001\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009d\u0001\u0010\\R\u0019\u0010\u009e\u0001\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001R\u0019\u0010 \u0001\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0001\u0010\u009f\u0001R\u001c\u0010¢\u0001\u001a\u0005\u0018\u00010¡\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R\u001a\u0010¤\u0001\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¤\u0001\u0010\\R\u001b\u0010¥\u0001\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010\u0090\u0001R\u0019\u0010¦\u0001\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010\u009f\u0001R\u001a\u0010§\u0001\u001a\u0004\u0018\u00010n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b§\u0001\u0010pR,\u0010©\u0001\u001a\u0005\u0018\u00010¨\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b©\u0001\u0010ª\u0001\u001a\u0006\b«\u0001\u0010¬\u0001\"\u0006\b\u00ad\u0001\u0010®\u0001R\u001a\u0010¯\u0001\u001a\u0004\u0018\u00010n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¯\u0001\u0010pR\u001b\u0010°\u0001\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b°\u0001\u0010\u0090\u0001¨\u0006±\u0001"}, d2 = {"Lcom/paytmbank/walletnew/gv/view/AddMoneyToGvSelfStatusActivity;", "Lcom/paytmbank/walletnew/walletaddmoney/AddMoneyBaseToolbarActivity;", "Lcom/paytmbank/walletnew/Cp3LsT0;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "", "initViews", "setClickListeners", "Landroid/content/Context;", "context", "loadHomeButton", "(Landroid/content/Context;)V", "Landroid/view/View;", SFConstants.VIEW, "addWidgetScrollListener", "(Landroid/view/View;)V", "loadDoneButton", "onCallbackReturn", "", SFConstants.UPI_LITE_BALANCE, "Landroid/text/SpannableString;", "getSpannableString", "(D)Landroid/text/SpannableString;", "showSuccessBannerView", "setUpWalletActivation", "showSuccessDetailView", "showPendingBannerView", "showPendingDetailView", "showErrorBannerDetailView", "", "redeemPointsPrice", "amount", "orderId", "timeStamp", Constants.EVENTS_BANK_NAME, "payMode", SFMiYa.INTENT_EXTRA_BANK_TXN_ID, "failureReason", "setData", "(Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "addDealsView", "bankTransactionId", "updateCashBackView", "(Ljava/lang/String;Ljava/lang/String;)V", "", "getLayoutId", "()I", "getToolbarLayoutId", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "Lcom/paytmbank/walletnew/WOb5wBB;", "presenter", "setPresenter", "(Lcom/paytmbank/walletnew/WOb5wBB;)V", "v", "onClick", "", "doShow", "showLoader", "(Z)V", "Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;", "Lcom/paytmbank/walletnew/walletlibalias/WalletNetworkCustomError;", AddMoneyConstants.THIRD_PARTY_ERROR, "onSessionTimeoutError", "(Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;)V", "giftMessage", "gvId", "receiverName", AddMoneyDeepLinkConstant.QUERY_PARAMETER_TARGET_MOBILE, "onSuccessfulOrder", "(Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "errorMessage", "onFailedOrder", "(DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "onPendingOrder", "onFullfillmentFailedOrder", "(DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "updateGvBalance", "(D)V", "getFullFillmentFailedMessage", "()Ljava/lang/String;", "share", "Landroid/graphics/Bitmap;", "viewToBitmap", "(Landroid/view/View;)Landroid/graphics/Bitmap;", "onBackPressed", "Landroid/widget/TextView;", "mTvAmount", "Landroid/widget/TextView;", "mTvAmountInWords", "Landroidx/core/widget/NestedScrollView;", "mSvContent", "Landroidx/core/widget/NestedScrollView;", "mTvGvBalanceTitle", "Landroid/widget/TableRow;", "mTrViewPassbook", "Landroid/widget/TableRow;", "mTrBuyGv", "mTrGvNeedHelp", "Landroidx/constraintlayout/widget/ConstraintLayout;", "mClToolbar", "Landroidx/constraintlayout/widget/ConstraintLayout;", "mClBannerLarge", "mClSuccessTxnDetailContainer", "mClPendingTxnDetailContainer", "mClFailureTxnDetailContainer", "Landroid/widget/ImageView;", "mIvBackButton", "Landroid/widget/ImageView;", "mShareHeader", "mClBannerSuccessLarge", "mActivationLayout", "Landroid/view/View;", "mTvStatusMessage", "mIvStatusDrawable", "mIvShareBanner", "mTvViewDetailBanner", "Landroidx/constraintlayout/widget/Group;", "mGHideViewDetailShare", "Landroidx/constraintlayout/widget/Group;", "mTvNotifyMessage", "mTvAmountDetailView", "mTvAmountInWordsDetailView", "mTvAddedFromPayInstrument", "mTvTransactionId", "mTvAmountPending", "mTvFailureTitle", "mTvFailureButtonTitle", "mTvFailureSubTitle", "mClOrderIddateTime", "mTvOrderId", "mTvGvDate", "Landroid/widget/FrameLayout;", "mClTransactionDetailsContainer", "Landroid/widget/FrameLayout;", "mTvGvDetailsStatusMsg", "mTvAddedFromLabel", "mTvPayMode", "mFlDeals", "gvTitle", "Ljava/lang/String;", "mTvGvStatusPendingTitleDetailsView", "Ljava/util/HashMap;", "homeTabViewsMap", "Ljava/util/HashMap;", "Lcom/paytmbank/walletnew/XlD7V;", "mCustomWalletLoaderDialog", "Lcom/paytmbank/walletnew/XlD7V;", "mPresenter", "Lcom/paytmbank/walletnew/WOb5wBB;", "mOrderId", "mMid", "mPayMode", "mTvBuyAnother", "isDetailsVisible", "Z", "doPoll", "Landroid/widget/LinearLayout;", "llCashbackContainer", "Landroid/widget/LinearLayout;", "mTvToGvLabel", "state", AddMoneyConstants.KEY_IS_CALLBACK_NEED, "mImgCross", "", "sfWidgetView", "Ljava/lang/Object;", "getSfWidgetView", "()Ljava/lang/Object;", "setSfWidgetView", "(Ljava/lang/Object;)V", "mIvPoweredByPpbl", "deeplinkSource", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AddMoneyToGvSelfStatusActivity extends AddMoneyBaseToolbarActivity implements Cp3LsT0, View.OnClickListener {
    private boolean doPoll;
    private String gvTitle;
    private boolean isCallbackRequired;
    private boolean isDetailsVisible;
    private LinearLayout llCashbackContainer;
    private View mActivationLayout;
    private ConstraintLayout mClBannerLarge;
    private ConstraintLayout mClBannerSuccessLarge;
    private ConstraintLayout mClFailureTxnDetailContainer;
    private ConstraintLayout mClOrderIddateTime;
    private ConstraintLayout mClPendingTxnDetailContainer;
    private ConstraintLayout mClSuccessTxnDetailContainer;
    private ConstraintLayout mClToolbar;
    private FrameLayout mClTransactionDetailsContainer;
    private XlD7V mCustomWalletLoaderDialog;
    private FrameLayout mFlDeals;
    private Group mGHideViewDetailShare;
    private ImageView mImgCross;
    private ImageView mIvBackButton;
    private ImageView mIvPoweredByPpbl;
    private ImageView mIvShareBanner;
    private ImageView mIvStatusDrawable;
    private String mMid;
    private String mOrderId;
    private String mPayMode;
    private WOb5wBB mPresenter;
    private ImageView mShareHeader;
    private NestedScrollView mSvContent;
    private TableRow mTrBuyGv;
    private TableRow mTrGvNeedHelp;
    private TableRow mTrViewPassbook;
    private TextView mTvAddedFromLabel;
    private TextView mTvAddedFromPayInstrument;
    private TextView mTvAmount;
    private TextView mTvAmountDetailView;
    private TextView mTvAmountInWords;
    private TextView mTvAmountInWordsDetailView;
    private TextView mTvAmountPending;
    private TextView mTvBuyAnother;
    private TextView mTvFailureButtonTitle;
    private TextView mTvFailureSubTitle;
    private TextView mTvFailureTitle;
    private TextView mTvGvBalanceTitle;
    private TextView mTvGvDate;
    private TextView mTvGvDetailsStatusMsg;
    private TextView mTvGvStatusPendingTitleDetailsView;
    private TextView mTvNotifyMessage;
    private TextView mTvOrderId;
    private TextView mTvPayMode;
    private TextView mTvStatusMessage;
    private TextView mTvToGvLabel;
    private TextView mTvTransactionId;
    private TextView mTvViewDetailBanner;
    private Object sfWidgetView;
    private String state;
    private final HashMap<String, View> homeTabViewsMap = new HashMap<>();
    private String deeplinkSource = "";

    private final void addDealsView() {
        IAddMoneyListener addMoneyListener = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        addMoneyListener.loadPostPaymentDealFragment(supportFragmentManager, IN53Wicu.fl_gv_deals);
    }

    private final void addWidgetScrollListener(final View view) {
        NestedScrollView nestedScrollView = this.mSvContent;
        if (nestedScrollView != null) {
            NestedScrollView.N1vNRFSd n1vNRFSd = new NestedScrollView.N1vNRFSd() { // from class: W8.VVpVRy
                @Override // androidx.core.widget.NestedScrollView.N1vNRFSd
                public final void eszJ2B0a(NestedScrollView nestedScrollView2, int i10, int i11, int i12, int i13) {
                    AddMoneyToGvSelfStatusActivity.addWidgetScrollListener$lambda$0(view, nestedScrollView2, i10, i11, i12, i13);
                }
            };
            Intrinsics.checkNotNull(n1vNRFSd, "null cannot be cast to non-null type androidx.core.widget.NestedScrollView.OnScrollChangeListener");
            nestedScrollView.setOnScrollChangeListener(n1vNRFSd);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addWidgetScrollListener$lambda$0(View view, NestedScrollView nestedScrollView, int i10, int i11, int i12, int i13) {
        if (i11 > i13) {
            view.setVisibility(8);
        }
        if (i11 < i13) {
            view.setVisibility(0);
        }
    }

    private final SpannableString getSpannableString(double balance) {
        String strMam7B = Lx1jI.mam7B(Double.valueOf(balance));
        Intrinsics.checkNotNullExpressionValue(strMam7B, "priceToString(...)");
        int i10 = KOcix7AQ.uam_gv_balance;
        String giftVoucherTitleNew = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getGiftVoucherTitleNew();
        if (giftVoucherTitleNew == null) {
            giftVoucherTitleNew = "";
        }
        String string = getString(i10, giftVoucherTitleNew, strMam7B);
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
        this.mSvContent = (NestedScrollView) findViewById(IN53Wicu.sv_content);
        this.mImgCross = (ImageView) findViewById(IN53Wicu.cross_iv);
        this.mTvAmount = (TextView) findViewById(IN53Wicu.tv_gv_amount);
        this.mTvAmountInWords = (TextView) findViewById(IN53Wicu.tv_gv_amount_in_words);
        TextView textView = (TextView) findViewById(IN53Wicu.tv_gv_balance_title);
        this.mTvGvBalanceTitle = textView;
        if (textView != null) {
            int i10 = KOcix7AQ.uam_gv_balance;
            String giftVoucherTitleNew = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getGiftVoucherTitleNew();
            if (giftVoucherTitleNew == null) {
                giftVoucherTitleNew = "---";
            }
            textView.setText(getString(i10, giftVoucherTitleNew, "---"));
        }
        this.mClBannerLarge = (ConstraintLayout) findViewById(IN53Wicu.cl_success_banner_large);
        this.mClFailureTxnDetailContainer = (ConstraintLayout) findViewById(IN53Wicu.cl_failed_txn_detail_container);
        this.mClOrderIddateTime = (ConstraintLayout) findViewById(IN53Wicu.i_gv_orderId_dateTime);
        this.mClToolbar = (ConstraintLayout) findViewById(IN53Wicu.cl_toolbar);
        this.mClSuccessTxnDetailContainer = (ConstraintLayout) findViewById(IN53Wicu.cl_success_txn_detail_container);
        this.mClPendingTxnDetailContainer = (ConstraintLayout) findViewById(IN53Wicu.cl_pending_txn_detail_container);
        this.mIvBackButton = (ImageView) findViewById(IN53Wicu.iv_back_arrow);
        this.mShareHeader = (ImageView) findViewById(IN53Wicu.iv_share_header);
        this.mClBannerSuccessLarge = (ConstraintLayout) findViewById(IN53Wicu.i_gv_success_banner);
        this.mActivationLayout = findViewById(IN53Wicu.activation_layout);
        this.mTvStatusMessage = (TextView) findViewById(IN53Wicu.tv_gv_status_msg_banner);
        this.mIvStatusDrawable = (ImageView) findViewById(IN53Wicu.iv_gv_status_drawable);
        this.mIvShareBanner = (ImageView) findViewById(IN53Wicu.iv_gv_share);
        this.mTvViewDetailBanner = (TextView) findViewById(IN53Wicu.tv_gv_view_detail_banner);
        this.mGHideViewDetailShare = (Group) findViewById(IN53Wicu.g_gv_pending_failure);
        this.mTvNotifyMessage = (TextView) findViewById(IN53Wicu.tv_gv_notify);
        this.mTvAmountDetailView = (TextView) findViewById(IN53Wicu.tv_gv_detail_view_amount);
        this.mTvAmountInWordsDetailView = (TextView) findViewById(IN53Wicu.tv_gv_detail_view_amount_in_words);
        this.mTvAddedFromPayInstrument = (TextView) findViewById(IN53Wicu.tv_gv_added_from_pay_instrument);
        this.mTvTransactionId = (TextView) findViewById(IN53Wicu.tv_gv_transaction_id);
        this.mTvAmountPending = (TextView) findViewById(IN53Wicu.tv_gv_pending_amount);
        this.mTvFailureTitle = (TextView) findViewById(IN53Wicu.tv_gv_failure_title);
        this.mTvFailureSubTitle = (TextView) findViewById(IN53Wicu.tv_gv_failure_subtitle);
        this.mTvFailureButtonTitle = (TextView) findViewById(IN53Wicu.tv_gv_failure_button_title);
        this.mTvOrderId = (TextView) findViewById(IN53Wicu.tv_gv_order_id);
        this.mTrViewPassbook = (TableRow) findViewById(IN53Wicu.tr_gv_view_passbook);
        TextView textView2 = (TextView) findViewById(IN53Wicu.tv_buy_another);
        this.mTvBuyAnother = textView2;
        if (textView2 != null) {
            textView2.setText(getString(KOcix7AQ.make_payment));
        }
        this.mTrBuyGv = (TableRow) findViewById(IN53Wicu.tr_buy_gv);
        this.mTrGvNeedHelp = (TableRow) findViewById(IN53Wicu.tr_need_help);
        this.mClTransactionDetailsContainer = (FrameLayout) findViewById(IN53Wicu.i_gv_payment_status);
        this.mTvGvDate = (TextView) findViewById(IN53Wicu.tv_gv_date_time);
        this.mTvGvDetailsStatusMsg = (TextView) findViewById(IN53Wicu.tv_gv_status_msg_success);
        this.mTvAddedFromLabel = (TextView) findViewById(IN53Wicu.tv_gv_added_from_title);
        this.mTvPayMode = (TextView) findViewById(IN53Wicu.tv_gv_pay_mode);
        this.mFlDeals = (FrameLayout) findViewById(IN53Wicu.fl_gv_deals);
        this.llCashbackContainer = (LinearLayout) findViewById(IN53Wicu.cashBackContainerLl);
        this.mTvToGvLabel = (TextView) findViewById(IN53Wicu.tv_gv_to_);
        this.mTvGvStatusPendingTitleDetailsView = (TextView) findViewById(IN53Wicu.tv_gv_status_msg_pending);
        this.mIvPoweredByPpbl = (ImageView) findViewById(IN53Wicu.iv_gv_powered_by_ppbl);
        setUpWalletActivation();
        if (getIntent().hasExtra(AddMoneyConstants.KEY_IS_CALLBACK_NEED)) {
            this.isCallbackRequired = getIntent().getBooleanExtra(AddMoneyConstants.KEY_IS_CALLBACK_NEED, false);
        }
    }

    private final void loadDoneButton() {
        if (!this.isCallbackRequired) {
            loadHomeButton(this);
            return;
        }
        View viewFindViewById = findViewById(IN53Wicu.stub);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        viewFindViewById.setBackground(RFQ3AA8.osx7Pl0E(this, VxC6IxVA.elevation_effect_background));
        Button button = (Button) viewFindViewById.findViewById(IN53Wicu.btn_done);
        button.setVisibility(0);
        if (getIntent().hasExtra(AddMoneyConstants.EXTRA_DONE_BUTTON_TEXT)) {
            button.setText(getIntent().getStringExtra(AddMoneyConstants.EXTRA_DONE_BUTTON_TEXT));
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: W8.Bv3FS
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.onCallbackReturn();
            }
        });
    }

    private final void loadHomeButton(Context context) {
        View viewFindViewById = findViewById(IN53Wicu.lyt_bottom_tab_bar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        addWidgetScrollListener(viewFindViewById);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onCallbackReturn() {
        Intent intent = new Intent();
        intent.putExtra(AddMoneyConstants.KEY_ADDMONEY_STATUS, this.state);
        intent.putExtra("wallet_balance", getString(KOcix7AQ.add_paytm_balance_new) + " ₹ " + CJRWalletUtility.INSTANCE.getPrefGVAndWalletCombinedBalance(getApplicationContext()));
        setResult(-1, intent);
        finish();
    }

    private final void setClickListeners() {
        TableRow tableRow = this.mTrBuyGv;
        Intrinsics.checkNotNull(tableRow);
        tableRow.setOnClickListener(this);
        TableRow tableRow2 = this.mTrGvNeedHelp;
        Intrinsics.checkNotNull(tableRow2);
        tableRow2.setOnClickListener(this);
        TableRow tableRow3 = this.mTrViewPassbook;
        Intrinsics.checkNotNull(tableRow3);
        tableRow3.setOnClickListener(this);
        TextView textView = this.mTvViewDetailBanner;
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        ImageView imageView = this.mIvShareBanner;
        Intrinsics.checkNotNull(imageView);
        imageView.setOnClickListener(this);
        ImageView imageView2 = this.mShareHeader;
        Intrinsics.checkNotNull(imageView2);
        imageView2.setOnClickListener(this);
        ImageView imageView3 = this.mIvBackButton;
        Intrinsics.checkNotNull(imageView3);
        imageView3.setOnClickListener(this);
        ImageView imageView4 = this.mImgCross;
        Intrinsics.checkNotNull(imageView4);
        imageView4.setOnClickListener(this);
    }

    private final void setData(String redeemPointsPrice, double amount, String orderId, String timeStamp, String bankName, String payMode, String bankTxnId, String failureReason) {
        TextView textView;
        TextView textView2;
        TextView textView3;
        this.mPayMode = payMode;
        TextView textView4 = this.mTvAmount;
        if (textView4 != null) {
            textView4.setText(getString(KOcix7AQ.uam_gv_amount, Lx1jI.mam7B(Double.valueOf(amount))));
        }
        TextView textView5 = this.mTvAmountDetailView;
        if (textView5 != null) {
            textView5.setText(getString(KOcix7AQ.uam_gv_amount, Lx1jI.mam7B(Double.valueOf(amount))));
        }
        TextView textView6 = this.mTvAmountPending;
        if (textView6 != null) {
            textView6.setText(getString(KOcix7AQ.uam_gv_amount, Lx1jI.mam7B(Double.valueOf(amount))));
        }
        String strAXYSYCVY = Si68Zh.aXYSYCVY(String.valueOf(amount));
        String string = amount <= 1.0d ? getString(KOcix7AQ.rupee_only, strAXYSYCVY) : getString(KOcix7AQ.rupees_only, strAXYSYCVY);
        TextView textView7 = this.mTvAmountInWords;
        if (textView7 != null) {
            textView7.setText(string);
        }
        if (!TextUtils.isEmpty(orderId) && (textView3 = this.mTvOrderId) != null) {
            textView3.setText(getString(KOcix7AQ.uam_gv_order_id, orderId));
        }
        if (!TextUtils.isEmpty(timeStamp) && (textView2 = this.mTvGvDate) != null) {
            textView2.setText(timeStamp);
        }
        if (StringsKt.equals(AddMoneyConstants.KEY_LOYALTY_POINTS, payMode, true)) {
            TextView textView8 = this.mTvAddedFromPayInstrument;
            if (textView8 != null) {
                textView8.setVisibility(0);
            }
            TextView textView9 = this.mTvAddedFromPayInstrument;
            if (textView9 != null) {
                textView9.setText(getString(KOcix7AQ.uam_gv_paytm_first_points));
            }
        } else if (TextUtils.isEmpty(bankName)) {
            TextView textView10 = this.mTvAddedFromPayInstrument;
            if (textView10 != null) {
                textView10.setVisibility(8);
            }
        } else {
            if (StringsKt.equals(bankName, "ppbl", true)) {
                bankName = getString(KOcix7AQ.paytm_payment_bank);
            }
            TextView textView11 = this.mTvAddedFromPayInstrument;
            if (textView11 != null) {
                textView11.setVisibility(0);
            }
            TextView textView12 = this.mTvAddedFromPayInstrument;
            if (textView12 != null) {
                textView12.setText(bankName);
            }
        }
        if (TextUtils.isEmpty(bankTxnId)) {
            TextView textView13 = this.mTvTransactionId;
            if (textView13 != null) {
                textView13.setVisibility(8);
            }
        } else {
            TextView textView14 = this.mTvTransactionId;
            if (textView14 != null) {
                textView14.setVisibility(0);
            }
            TextView textView15 = this.mTvTransactionId;
            if (textView15 != null) {
                textView15.setText(getString(KOcix7AQ.uam_gv_transaction_id, bankTxnId));
            }
        }
        if (!TextUtils.isEmpty(payMode)) {
            payMode = c.eszJ2B0a.aXYSYCVY(this, payMode);
        }
        if (TextUtils.isEmpty(bankName)) {
            bankName = "";
        }
        if (TextUtils.isEmpty(payMode)) {
            payMode = "";
        }
        int length = payMode.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean z11 = Intrinsics.compare((int) payMode.charAt(!z10 ? i10 : length), 32) <= 0;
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
        if (TextUtils.isEmpty(payMode.subSequence(i10, length + 1).toString())) {
            TextView textView16 = this.mTvPayMode;
            if (textView16 != null) {
                textView16.setVisibility(8);
            }
        } else {
            TextView textView17 = this.mTvPayMode;
            if (textView17 != null) {
                textView17.setVisibility(0);
            }
            int length2 = payMode.length() - 1;
            int i11 = 0;
            boolean z12 = false;
            while (i11 <= length2) {
                boolean z13 = Intrinsics.compare((int) payMode.charAt(!z12 ? i11 : length2), 32) <= 0;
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
            if (StringsKt.equals(AddMoneyConstants.KEY_LOYALTY_POINTS, payMode.subSequence(i11, length2 + 1).toString(), true)) {
                TextView textView18 = this.mTvPayMode;
                if (textView18 != null) {
                    textView18.setText(getString(KOcix7AQ.uam_gv_points_redeemed, redeemPointsPrice));
                }
            } else {
                TextView textView19 = this.mTvPayMode;
                if (textView19 != null) {
                    textView19.setText(getString(KOcix7AQ.uam_gv_payment_mode, payMode));
                }
            }
        }
        if (TextUtils.isEmpty(bankName) && TextUtils.isEmpty(payMode) && TextUtils.isEmpty(bankTxnId)) {
            TextView textView20 = this.mTvAddedFromLabel;
            if (textView20 != null) {
                textView20.setVisibility(8);
            }
        } else {
            TextView textView21 = this.mTvAddedFromLabel;
            if (textView21 != null) {
                textView21.setVisibility(0);
            }
        }
        if (TextUtils.isEmpty(failureReason) || (textView = this.mTvFailureTitle) == null) {
            return;
        }
        textView.setText(failureReason);
    }

    private final void setUpWalletActivation() {
        findViewById(IN53Wicu.activate_wallet).setOnClickListener(new View.OnClickListener() { // from class: W8.U080F
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddMoneyToGvSelfStatusActivity.setUpWalletActivation$lambda$2(this.njNibPNp, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpWalletActivation$lambda$2(AddMoneyToGvSelfStatusActivity addMoneyToGvSelfStatusActivity, View view) {
        MkXy0K3.zDWsfFRp(addMoneyToGvSelfStatusActivity, "add_money", "add_money_min_kyc_selected", AddMoneyConstants.POST_TRANSACTION_SCREEN_NAME, new ArrayList(Arrays.asList(XbU7b.oZ7qYn(), GAConstants.GV, "", addMoneyToGvSelfStatusActivity.deeplinkSource)), "");
        AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().checkDeepLinking(addMoneyToGvSelfStatusActivity, "paytmmp://min_kyc?featuretype=popup");
        MkXy0K3.zDWsfFRp(addMoneyToGvSelfStatusActivity, "add_money", "add_money_wallet_activate", Ac.RFQ3AA8.GTM_SCREEN_NAME_ADD_MONEY, new ArrayList(Arrays.asList(XbU7b.oZ7qYn(), "", "", addMoneyToGvSelfStatusActivity.deeplinkSource)), "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void share$lambda$5(AddMoneyToGvSelfStatusActivity addMoneyToGvSelfStatusActivity) {
        try {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("image/png");
            String giftVoucherTitleNew = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getGiftVoucherTitleNew();
            if (giftVoucherTitleNew == null) {
                giftVoucherTitleNew = "";
            }
            intent.putExtra("android.intent.extra.SUBJECT", giftVoucherTitleNew);
            String string = addMoneyToGvSelfStatusActivity.getString(KOcix7AQ.uam_gv_share_body_self);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            intent.putExtra("android.intent.extra.TEXT", string);
            View viewFindViewById = addMoneyToGvSelfStatusActivity.findViewById(IN53Wicu.ll_share_details_gp);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            Uri uriJAM6dcNA = d.jAM6dcNA(addMoneyToGvSelfStatusActivity, addMoneyToGvSelfStatusActivity.viewToBitmap(viewFindViewById));
            if (uriJAM6dcNA == null) {
                return;
            }
            intent.putExtra("android.intent.extra.STREAM", uriJAM6dcNA);
            Intent intentCreateChooser = Intent.createChooser(intent, addMoneyToGvSelfStatusActivity.getString(KOcix7AQ.uam_gv_share));
            Intrinsics.checkNotNullExpressionValue(intentCreateChooser, "createChooser(...)");
            if (intentCreateChooser.resolveActivity(addMoneyToGvSelfStatusActivity.getPackageManager()) != null) {
                addMoneyToGvSelfStatusActivity.startActivity(intentCreateChooser);
            } else {
                Toast.makeText(addMoneyToGvSelfStatusActivity, addMoneyToGvSelfStatusActivity.getString(KOcix7AQ.no_app_found), 1).show();
            }
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.printStackTrace();
            }
        }
    }

    private final void showErrorBannerDetailView() {
        ConstraintLayout constraintLayout = this.mClToolbar;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
        ImageView imageView = this.mIvPoweredByPpbl;
        Intrinsics.checkNotNull(imageView);
        imageView.setVisibility(0);
        FrameLayout frameLayout = this.mClTransactionDetailsContainer;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        ConstraintLayout constraintLayout2 = this.mClPendingTxnDetailContainer;
        if (constraintLayout2 != null) {
            constraintLayout2.setVisibility(8);
        }
        ConstraintLayout constraintLayout3 = this.mClSuccessTxnDetailContainer;
        if (constraintLayout3 != null) {
            constraintLayout3.setVisibility(8);
        }
        ConstraintLayout constraintLayout4 = this.mClBannerSuccessLarge;
        if (constraintLayout4 != null) {
            constraintLayout4.setVisibility(0);
        }
        ConstraintLayout constraintLayout5 = this.mClFailureTxnDetailContainer;
        if (constraintLayout5 != null) {
            constraintLayout5.setVisibility(0);
        }
        Group group = this.mGHideViewDetailShare;
        Intrinsics.checkNotNull(group);
        group.setVisibility(8);
        ConstraintLayout constraintLayout6 = this.mClBannerLarge;
        if (constraintLayout6 != null) {
            constraintLayout6.setBackgroundColor(getResources().getColor(GOEop.color_fd5c5c));
        }
        TextView textView = this.mTvStatusMessage;
        if (textView != null) {
            textView.setText(getResources().getString(KOcix7AQ.uam_gv_purchase_fail, this.gvTitle));
        }
        ImageView imageView2 = this.mIvStatusDrawable;
        Intrinsics.checkNotNull(imageView2);
        imageView2.setImageResource(VxC6IxVA.uam_gv_ic_failed_white);
        ConstraintLayout constraintLayout7 = this.mClOrderIddateTime;
        if (constraintLayout7 != null) {
            constraintLayout7.setVisibility(0);
        }
        TextView textView2 = this.mTvNotifyMessage;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        FrameLayout frameLayout2 = this.mFlDeals;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(8);
        }
        LinearLayout linearLayout = this.llCashbackContainer;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
    }

    private final void showPendingBannerView() {
        ConstraintLayout constraintLayout = this.mClBannerSuccessLarge;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(0);
        }
        ConstraintLayout constraintLayout2 = this.mClBannerLarge;
        if (constraintLayout2 != null) {
            constraintLayout2.setBackgroundColor(getResources().getColor(GOEop.color_ffa400));
        }
        TextView textView = this.mTvStatusMessage;
        if (textView != null) {
            textView.setText(getResources().getString(KOcix7AQ.uam_gv_purchase_pending_text, this.gvTitle));
        }
        ImageView imageView = this.mIvStatusDrawable;
        Intrinsics.checkNotNull(imageView);
        imageView.setImageResource(VxC6IxVA.uam_gv_pending_white);
        ConstraintLayout constraintLayout3 = this.mClToolbar;
        if (constraintLayout3 != null) {
            constraintLayout3.setVisibility(8);
        }
        ImageView imageView2 = this.mIvPoweredByPpbl;
        Intrinsics.checkNotNull(imageView2);
        imageView2.setVisibility(0);
        FrameLayout frameLayout = this.mClTransactionDetailsContainer;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        ConstraintLayout constraintLayout4 = this.mClOrderIddateTime;
        if (constraintLayout4 != null) {
            constraintLayout4.setVisibility(0);
        }
        Group group = this.mGHideViewDetailShare;
        Intrinsics.checkNotNull(group);
        group.setVisibility(8);
        TextView textView2 = this.mTvNotifyMessage;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        ConstraintLayout constraintLayout5 = this.mClFailureTxnDetailContainer;
        if (constraintLayout5 != null) {
            constraintLayout5.setVisibility(8);
        }
        FrameLayout frameLayout2 = this.mFlDeals;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(8);
        }
        LinearLayout linearLayout = this.llCashbackContainer;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
    }

    private final void showPendingDetailView() {
        ConstraintLayout constraintLayout = this.mClBannerSuccessLarge;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
        ConstraintLayout constraintLayout2 = this.mClToolbar;
        if (constraintLayout2 != null) {
            constraintLayout2.setVisibility(0);
        }
        ImageView imageView = this.mIvPoweredByPpbl;
        Intrinsics.checkNotNull(imageView);
        imageView.setVisibility(8);
        FrameLayout frameLayout = this.mClTransactionDetailsContainer;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        ConstraintLayout constraintLayout3 = this.mClSuccessTxnDetailContainer;
        if (constraintLayout3 != null) {
            constraintLayout3.setVisibility(8);
        }
        ConstraintLayout constraintLayout4 = this.mClPendingTxnDetailContainer;
        if (constraintLayout4 != null) {
            constraintLayout4.setVisibility(0);
        }
        ConstraintLayout constraintLayout5 = this.mClFailureTxnDetailContainer;
        if (constraintLayout5 != null) {
            constraintLayout5.setVisibility(8);
        }
        ConstraintLayout constraintLayout6 = this.mClOrderIddateTime;
        if (constraintLayout6 != null) {
            constraintLayout6.setVisibility(0);
        }
        Group group = this.mGHideViewDetailShare;
        Intrinsics.checkNotNull(group);
        group.setVisibility(8);
        TextView textView = this.mTvNotifyMessage;
        if (textView != null) {
            textView.setVisibility(8);
        }
        FrameLayout frameLayout2 = this.mFlDeals;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(8);
        }
        LinearLayout linearLayout = this.llCashbackContainer;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        ImageView imageView2 = this.mShareHeader;
        Intrinsics.checkNotNull(imageView2);
        imageView2.setVisibility(8);
        TextView textView2 = this.mTvGvStatusPendingTitleDetailsView;
        if (textView2 != null) {
            textView2.setText(getString(KOcix7AQ.uam_gv_purchase_pending_text, this.gvTitle));
        }
    }

    private final void showSuccessBannerView() {
        ConstraintLayout constraintLayout = this.mClBannerLarge;
        if (constraintLayout != null) {
            constraintLayout.setBackgroundColor(getResources().getColor(GOEop.color_21c17a));
        }
        ImageView imageView = this.mIvStatusDrawable;
        Intrinsics.checkNotNull(imageView);
        imageView.setImageResource(VxC6IxVA.add_money_ic_success);
        TextView textView = this.mTvStatusMessage;
        if (textView != null) {
            textView.setText(getResources().getString(KOcix7AQ.uam_gv_success, this.gvTitle));
        }
        ConstraintLayout constraintLayout2 = this.mClBannerSuccessLarge;
        if (constraintLayout2 != null) {
            constraintLayout2.setVisibility(0);
        }
        Group group = this.mGHideViewDetailShare;
        Intrinsics.checkNotNull(group);
        group.setVisibility(0);
        TextView textView2 = this.mTvNotifyMessage;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        FrameLayout frameLayout = this.mClTransactionDetailsContainer;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        ConstraintLayout constraintLayout3 = this.mClToolbar;
        if (constraintLayout3 != null) {
            constraintLayout3.setVisibility(8);
        }
        ImageView imageView2 = this.mIvPoweredByPpbl;
        Intrinsics.checkNotNull(imageView2);
        imageView2.setVisibility(0);
        ConstraintLayout constraintLayout4 = this.mClOrderIddateTime;
        if (constraintLayout4 != null) {
            constraintLayout4.setVisibility(8);
        }
        FrameLayout frameLayout2 = this.mFlDeals;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(0);
        }
        LinearLayout linearLayout = this.llCashbackContainer;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        this.isDetailsVisible = false;
        if (XbU7b.zPJpxWz()) {
            View view = this.mActivationLayout;
            Intrinsics.checkNotNull(view);
            view.setVisibility(0);
        }
    }

    private final void showSuccessDetailView() {
        ConstraintLayout constraintLayout = this.mClBannerSuccessLarge;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
        View view = this.mActivationLayout;
        Intrinsics.checkNotNull(view);
        view.setVisibility(8);
        TextView textView = this.mTvNotifyMessage;
        if (textView != null) {
            textView.setVisibility(8);
        }
        FrameLayout frameLayout = this.mClTransactionDetailsContainer;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        ConstraintLayout constraintLayout2 = this.mClSuccessTxnDetailContainer;
        if (constraintLayout2 != null) {
            constraintLayout2.setVisibility(0);
        }
        ConstraintLayout constraintLayout3 = this.mClPendingTxnDetailContainer;
        if (constraintLayout3 != null) {
            constraintLayout3.setVisibility(8);
        }
        ConstraintLayout constraintLayout4 = this.mClFailureTxnDetailContainer;
        if (constraintLayout4 != null) {
            constraintLayout4.setVisibility(8);
        }
        ConstraintLayout constraintLayout5 = this.mClToolbar;
        if (constraintLayout5 != null) {
            constraintLayout5.setVisibility(0);
        }
        ImageView imageView = this.mIvPoweredByPpbl;
        Intrinsics.checkNotNull(imageView);
        imageView.setVisibility(8);
        ConstraintLayout constraintLayout6 = this.mClOrderIddateTime;
        if (constraintLayout6 != null) {
            constraintLayout6.setVisibility(0);
        }
        this.isDetailsVisible = true;
        FrameLayout frameLayout2 = this.mFlDeals;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(0);
        }
        LinearLayout linearLayout = this.llCashbackContainer;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        ImageView imageView2 = this.mShareHeader;
        Intrinsics.checkNotNull(imageView2);
        imageView2.setVisibility(0);
        TextView textView2 = this.mTvGvDetailsStatusMsg;
        if (textView2 != null) {
            textView2.setText(getString(KOcix7AQ.uam_gv_success, this.gvTitle));
        }
    }

    private final void updateCashBackView(String bankTransactionId, String orderId) {
        if (TextUtils.isEmpty(bankTransactionId)) {
            LinearLayout linearLayout = this.llCashbackContainer;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
                return;
            }
            return;
        }
        LinearLayout linearLayout2 = this.llCashbackContainer;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(0);
        }
        IAddMoneyListener addMoneyListener = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener();
        Object obj = this.sfWidgetView;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        View viewOnTransactionComplete = addMoneyListener.onTransactionComplete(obj, this, supportFragmentManager, bankTransactionId, null, orderId, AddMoneyConstants.ADD_MONEY_CASHBACK_VERTICAL_ID, p514qp.MY3jR.GIFT_VOUCHER, "");
        if (viewOnTransactionComplete != null) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.topMargin = getResources().getDimensionPixelOffset(BlLMP4ep.dimen_20dp);
            LinearLayout linearLayout3 = this.llCashbackContainer;
            if (linearLayout3 != null) {
                linearLayout3.addView(viewOnTransactionComplete, layoutParams);
            }
        }
    }

    @Override // com.paytmbank.walletnew.Cp3LsT0
    public String getFullFillmentFailedMessage() {
        return getString(KOcix7AQ.fullfillment_failure_text);
    }

    @Override // com.paytmbank.walletnew.walletaddmoney.AddMoneyBaseToolbarActivity
    public int getLayoutId() {
        return UpCEL.uam_activity_gv_self_status;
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
            showSuccessBannerView();
            return;
        }
        if (this.isCallbackRequired) {
            onCallbackReturn();
            return;
        }
        if (getIntent() != null && getIntent().hasExtra("From")) {
            startActivity(new Intent(this, (Class<?>) AddMoneyToGVActivity.class));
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
        if (id2 == IN53Wicu.tv_gv_order_id) {
            MkXy0K3.zDWsfFRp(this, "gift_voucher", "payconfirm_orderid_clicked ", "/gift-voucher/order-confirmation", new ArrayList(Arrays.asList("", "", "", this.deeplinkSource)), null);
            Intent aJROrderSummaryActivity = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getAJROrderSummaryActivity(this);
            aJROrderSummaryActivity.putExtra("order_id", this.mOrderId);
            aJROrderSummaryActivity.putExtra("From", "Order_history");
            startActivity(aJROrderSummaryActivity);
            finish();
            return;
        }
        if (id2 == IN53Wicu.tr_buy_gv) {
            AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().handleDeepLink(this, SFMiYa.SCAN_DEEP_LINKING_URL, null);
            return;
        }
        if (id2 == IN53Wicu.tr_gv_balance) {
            MkXy0K3.zDWsfFRp(this, "gift_voucher", "payconfirm_balance_clicked ", "/gift-voucher/order-confirmation", new ArrayList(Arrays.asList("", "", "", this.deeplinkSource)), null);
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
            finish();
            return;
        }
        if (id2 == IN53Wicu.tr_gv_view_passbook) {
            AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().handleDeepLink(this, "paytmmp://cash_wallet?featuretype=cash_ledger&tab=gift_voucher", null);
            finish();
            return;
        }
        if (id2 == IN53Wicu.tv_gv_view_detail_banner) {
            showSuccessDetailView();
            return;
        }
        if (id2 == IN53Wicu.iv_gv_share || id2 == IN53Wicu.iv_share_header) {
            share();
        } else if (id2 == IN53Wicu.iv_back_arrow) {
            onBackPressed();
        } else if (id2 == IN53Wicu.cross_iv) {
            onBackPressed();
        }
    }

    @Override // com.paytmbank.walletnew.walletaddmoney.AddMoneyBaseToolbarActivity, com.paytmbank.walletnew.passbook.base.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        R4Fn7SA.eszJ2B0a.aXYSYCVY(this, RFQ3AA8.eLbhX59K(this, GOEop.app_theme_color), true);
        if (getIntent() != null && getIntent().hasExtra("source")) {
            this.deeplinkSource = getIntent().getStringExtra("source");
        }
        initViews();
        setClickListeners();
        String stringExtra = getIntent().getStringExtra("order_id");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.mOrderId = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("merchant_id");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.mMid = stringExtra2;
        this.doPoll = getIntent().getBooleanExtra(AddMoneyConstants.DO_CHECK_ORDER_STATUS_BY_POLLING, false);
        XuBSeWFS xuBSeWFS = new XuBSeWFS(this, YPuLKyXn.eLbhX59K(getApplicationContext(), this), this.mOrderId, this.mMid, this.doPoll);
        this.mPresenter = xuBSeWFS;
        xuBSeWFS.start();
        String giftVoucherTitleNew = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getGiftVoucherTitleNew();
        this.gvTitle = giftVoucherTitleNew != null ? giftVoucherTitleNew : "";
    }

    @Override // com.paytmbank.walletnew.passbook.base.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        WOb5wBB wOb5wBB = this.mPresenter;
        if (wOb5wBB != null) {
            wOb5wBB.destroy();
        }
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
        MkXy0K3.zDWsfFRp(this, "add_money", "gv_failure", GAConstants.WALLET_ADD_MONEY, new ArrayList(Arrays.asList(XbU7b.oZ7qYn(), this.deeplinkSource)), UtilsConstants.EVENT_TYPE_OPEN_SCREEN);
        setData("", amount, orderId, timeStamp, bankName, payMode, bankTxnId, "");
        showErrorBannerDetailView();
        if (TextUtils.isEmpty(errorMessage)) {
            TextView textView = this.mTvFailureTitle;
            if (textView != null) {
                textView.setVisibility(8);
            }
        } else {
            TextView textView2 = this.mTvFailureTitle;
            if (textView2 != null) {
                textView2.setText(errorMessage);
            }
        }
        loadDoneButton();
        this.state = "FAILURE";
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
        setData("", amount, orderId, timeStamp, bankName, payMode, bankTxnId, "");
        showPendingDetailView();
        loadDoneButton();
        this.state = "PENDING";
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
        MkXy0K3.zDWsfFRp(this, "add_money", "gv_pending", GAConstants.WALLET_ADD_MONEY, new ArrayList(Arrays.asList(XbU7b.oZ7qYn(), this.deeplinkSource)), UtilsConstants.EVENT_TYPE_OPEN_SCREEN);
        setData("", amount, orderId, timeStamp, bankName, payMode, bankTxnId, "");
        showPendingBannerView();
        if (TextUtils.isEmpty(errorMessage)) {
            TextView textView = this.mTvNotifyMessage;
            if (textView != null) {
                textView.setText(getString(KOcix7AQ.uam_gv_we_will_notify));
            }
        } else {
            TextView textView2 = this.mTvNotifyMessage;
            if (textView2 != null) {
                textView2.setText(errorMessage);
            }
        }
        loadDoneButton();
        this.state = "PENDING";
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
        MkXy0K3.zDWsfFRp(this, "add_money", "gv_success", GAConstants.WALLET_ADD_MONEY, new ArrayList(Arrays.asList(XbU7b.oZ7qYn(), this.deeplinkSource)), UtilsConstants.EVENT_TYPE_OPEN_SCREEN);
        setData(redeemPointsPrice, amount, orderId, timeStamp, bankName, payMode, bankTxnId, "");
        addDealsView();
        updateCashBackView(bankTxnId, orderId);
        showSuccessBannerView();
        loadDoneButton();
        this.state = "SUCCESS";
    }

    public void setPresenter(WOb5wBB presenter) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
    }

    public final void setSfWidgetView(Object obj) {
        this.sfWidgetView = obj;
    }

    public final void share() {
        int i10;
        if (!d.bsO5Vo() && !VVpVRy.eLbhX59K(this, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            VVpVRy.osx7Pl0E(this, "android.permission.WRITE_EXTERNAL_STORAGE", VVpVRy.MY3jR.FILE, "add_money", AddMoneyToGvSelfStatusActivity.class.getName(), "add_money", new MY3jR());
            return;
        }
        if (this.isDetailsVisible) {
            i10 = 0;
        } else {
            showSuccessDetailView();
            i10 = 100;
        }
        new Handler().postDelayed(new Runnable() { // from class: W8.SFMiYa
            @Override // java.lang.Runnable
            public final void run() {
                AddMoneyToGvSelfStatusActivity.share$lambda$5(this.njNibPNp);
            }
        }, i10);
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
            TextView textView = this.mTvAmountInWords;
            if (textView != null) {
                textView.setText(getString(KOcix7AQ.add_paytm_balance_new) + " ₹ --.--");
            }
            TextView textView2 = this.mTvAmountInWordsDetailView;
            if (textView2 != null) {
                textView2.setText(getString(KOcix7AQ.add_paytm_balance_new) + " ₹ --.--");
                return;
            }
            return;
        }
        String strMam7B = Lx1jI.mam7B(Double.valueOf(balance));
        Intrinsics.checkNotNullExpressionValue(strMam7B, "priceToString(...)");
        TextView textView3 = this.mTvAmountInWords;
        if (textView3 != null) {
            textView3.setText(getString(KOcix7AQ.add_paytm_balance_new) + " ₹" + strMam7B);
        }
        TextView textView4 = this.mTvAmountInWordsDetailView;
        if (textView4 != null) {
            textView4.setText(getString(KOcix7AQ.add_paytm_balance_new) + " ₹" + strMam7B);
        }
    }

    public final Bitmap viewToBitmap(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setBackgroundColor(RFQ3AA8.eLbhX59K(this, GOEop.white));
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        view.draw(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }

    @Override // com.paytmbank.walletnew.J9DzB
    public void onSessionTimeoutError(PBNetworkCustomError error) {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends JQAVH {
        public MY3jR() {
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onDenied(Context context, ArrayList arrayList) {
            AddMoneyToGvSelfStatusActivity addMoneyToGvSelfStatusActivity = AddMoneyToGvSelfStatusActivity.this;
            Toast.makeText(addMoneyToGvSelfStatusActivity, addMoneyToGvSelfStatusActivity.getString(KOcix7AQ.permission_not_granted), 0).show();
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onGranted(Context context, ArrayList arrayList) {
        }
    }
}
