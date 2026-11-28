package com.paytmbank.ppssdk.viewmodel;

import M8.AZpXlk8;
import M8.B7bW3g;
import M8.BUkEd;
import M8.BdD6v;
import M8.BfwhFBL;
import M8.DbVfpSJ;
import M8.ER8B1J;
import M8.EqoNERY;
import M8.H1bwTCnZ;
import M8.JjvEnYw;
import M8.LDeUE;
import M8.O4dWSEah;
import M8.OQ2mkx;
import M8.PURLX;
import M8.PiBgHC;
import M8.QFe8e;
import M8.QYn9P;
import M8.RVhqXS;
import M8.U7YhE89I;
import M8.W8ZYB;
import M8.XxnYoM8;
import M8.Z0E0Z;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.view.View;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.CuakH3s9;
import androidx.lifecycle.ZKBAd;
import com.paytmbank.ppssdk.model.BankPPSBalanceState;
import com.paytmbank.ppssdk.model.BankPPSCTA;
import com.paytmbank.ppssdk.model.BankPPSPostTransactionUIDataModel;
import com.paytmbank.ppssdk.model.BankPPSShareReceipt;
import com.paytmbank.ppssdk.model.BankPPSTimerAndProgressState;
import com.paytmbank.ppssdk.model.BankPPSTxnMeta;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSUITheme;
import com.paytmbank.ppssdk.s;
import com.paytmbank.ppssdk.util.BankMTPpsUtils;
import com.paytmbank.ppssdk.w2;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.flow.AliKj1I;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;
import kotlinx.coroutines.flow.Qq2TyU2J;
import kotlinx.coroutines.flow.RNKsLmd;
import net.one97.paytm.scanner.database.PaytmDbTables$EventLogColumns;
import net.one97.storefront.view.viewmodel.SingleEventLiveData;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\b\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b#\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0016\u001a\u00020\t2\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b \u0010\u001fJ\u0015\u0010\"\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020!¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u00020\t2\u0006\u0010$\u001a\u00020\u0004¢\u0006\u0004\b%\u0010\u0012J\u0015\u0010'\u001a\u00020\t2\u0006\u0010&\u001a\u00020\u0004¢\u0006\u0004\b'\u0010\u0012J\u0015\u0010*\u001a\u00020\t2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\u0015\u0010,\u001a\u00020\t2\u0006\u0010&\u001a\u00020\u0004¢\u0006\u0004\b,\u0010\u0012J\u0015\u0010-\u001a\u00020\t2\u0006\u0010&\u001a\u00020\u0004¢\u0006\u0004\b-\u0010\u0012J\u0015\u0010.\u001a\u00020\t2\u0006\u0010$\u001a\u00020\u0004¢\u0006\u0004\b.\u0010\u0012J\u001d\u00102\u001a\u00020\t2\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020\u0004¢\u0006\u0004\b2\u00103J\u0015\u00105\u001a\u00020\t2\u0006\u00104\u001a\u00020\u0004¢\u0006\u0004\b5\u0010\u0012J\u0017\u00106\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b6\u00107J\u0015\u00108\u001a\u00020\t2\u0006\u0010$\u001a\u00020\u0004¢\u0006\u0004\b8\u0010\u0012J\u0015\u00109\u001a\u00020\t2\u0006\u0010$\u001a\u00020\u0004¢\u0006\u0004\b9\u0010\u0012J\u0015\u0010:\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b:\u0010\u001fJ\r\u0010;\u001a\u00020\u0004¢\u0006\u0004\b;\u0010\u0006J\u0015\u0010=\u001a\u00020\t2\u0006\u0010$\u001a\u00020<¢\u0006\u0004\b=\u0010>J\u0017\u0010?\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b?\u0010\u000bJ\u0015\u0010B\u001a\u00020\t2\u0006\u0010A\u001a\u00020@¢\u0006\u0004\bB\u0010CJ\u0015\u0010E\u001a\u00020\t2\u0006\u0010D\u001a\u00020/¢\u0006\u0004\bE\u0010FJ\u0015\u0010I\u001a\u00020\t2\u0006\u0010H\u001a\u00020G¢\u0006\u0004\bI\u0010JJ\u0015\u0010K\u001a\u00020\t2\u0006\u0010H\u001a\u00020G¢\u0006\u0004\bK\u0010JJ\r\u0010L\u001a\u00020\t¢\u0006\u0004\bL\u0010\u0003J\u0015\u0010M\u001a\u00020\t2\u0006\u0010$\u001a\u00020\u0004¢\u0006\u0004\bM\u0010\u0012J\u0015\u0010N\u001a\u00020\t2\u0006\u0010$\u001a\u00020\u0004¢\u0006\u0004\bN\u0010\u0012J\u0015\u0010Q\u001a\u00020\t2\u0006\u0010P\u001a\u00020O¢\u0006\u0004\bQ\u0010RJ\r\u0010S\u001a\u00020O¢\u0006\u0004\bS\u0010TJ\u0015\u0010V\u001a\u00020\t2\u0006\u0010U\u001a\u00020\u0004¢\u0006\u0004\bV\u0010\u0012J\u0015\u0010X\u001a\u00020\t2\u0006\u0010W\u001a\u00020\u0004¢\u0006\u0004\bX\u0010\u0012J1\u0010[\u001a\u00020\t2\"\u0010\u0015\u001a\u001e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020/0Yj\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020/`Z¢\u0006\u0004\b[\u0010\\J\u0015\u0010^\u001a\u00020\t2\u0006\u0010]\u001a\u00020/¢\u0006\u0004\b^\u0010FJ\u0015\u0010_\u001a\u00020\t2\u0006\u0010P\u001a\u00020O¢\u0006\u0004\b_\u0010RR$\u0010`\u001a\u0004\u0018\u00010/8F@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010FR\u001a\u0010g\u001a\b\u0012\u0004\u0012\u00020f0e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u001d\u0010j\u001a\b\u0012\u0004\u0012\u00020f0i8\u0006¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bl\u0010mR\u001a\u0010o\u001a\b\u0012\u0004\u0012\u00020\f0n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010pR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0q8\u0006¢\u0006\f\n\u0004\b\r\u0010r\u001a\u0004\bs\u0010tR\u001a\u0010u\u001a\b\u0012\u0004\u0012\u00020\u00040e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010hR\u001d\u0010v\u001a\b\u0012\u0004\u0012\u00020\u00040i8\u0006¢\u0006\f\n\u0004\bv\u0010k\u001a\u0004\bw\u0010mR\u001a\u0010y\u001a\b\u0012\u0004\u0012\u00020\u001c0x8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010zR\u001d\u0010|\u001a\b\u0012\u0004\u0012\u00020\u001c0{8\u0006¢\u0006\f\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007fR\u001c\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\u001c0x8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010zR \u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020\u001c0{8\u0006¢\u0006\u000e\n\u0005\b\u0081\u0001\u0010}\u001a\u0005\b\u0082\u0001\u0010\u007fR\u001c\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020!0e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010hR \u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020!0i8\u0006¢\u0006\u000e\n\u0005\b\u0084\u0001\u0010k\u001a\u0005\b\u0085\u0001\u0010mR*\u0010\u0086\u0001\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00130x8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010zR,\u0010\u001e\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00130{8\u0006¢\u0006\r\n\u0004\b\u001e\u0010}\u001a\u0005\b\u0087\u0001\u0010\u007fR\u001c\u0010\u0088\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040x8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0088\u0001\u0010zR\u001e\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00040{8\u0006¢\u0006\r\n\u0004\b'\u0010}\u001a\u0005\b\u0089\u0001\u0010\u007fR\u001c\u0010\u008a\u0001\u001a\b\u0012\u0004\u0012\u00020(0x8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u008a\u0001\u0010zR\u001e\u0010*\u001a\b\u0012\u0004\u0012\u00020(0{8\u0006¢\u0006\r\n\u0004\b*\u0010}\u001a\u0005\b\u008b\u0001\u0010\u007fR\u001c\u0010\u008c\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040x8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u008c\u0001\u0010zR\u001e\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00040{8\u0006¢\u0006\r\n\u0004\b,\u0010}\u001a\u0005\b\u008d\u0001\u0010\u007fR\u001c\u0010\u008e\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u008e\u0001\u0010hR\u001e\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00040i8\u0006¢\u0006\r\n\u0004\b-\u0010k\u001a\u0005\b\u008f\u0001\u0010mR\u001e\u0010\u0091\u0001\u001a\t\u0012\u0004\u0012\u00020\u00040\u0090\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R#\u0010\u0093\u0001\u001a\t\u0012\u0004\u0012\u00020\u00040\u0090\u00018\u0006¢\u0006\u0010\n\u0006\b\u0093\u0001\u0010\u0092\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001R\u001c\u0010\u0096\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0096\u0001\u0010hR,\u0010\u0097\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040i8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0097\u0001\u0010k\u001a\u0005\b\u0097\u0001\u0010m\"\u0005\b\u0011\u0010\u0098\u0001R\u001c\u0010\u0099\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0099\u0001\u0010hR \u0010\u009a\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040i8\u0006¢\u0006\u000e\n\u0005\b\u009a\u0001\u0010k\u001a\u0005\b\u009b\u0001\u0010mR(\u0010\u009c\u0001\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u00040\u00130x8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u009c\u0001\u0010zR,\u0010\u009d\u0001\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u00040\u00130{8\u0006¢\u0006\u000e\n\u0005\b\u009d\u0001\u0010}\u001a\u0005\b\u009e\u0001\u0010\u007fR\u001c\u0010\u009f\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u009f\u0001\u0010hR \u0010 \u0001\u001a\b\u0012\u0004\u0012\u00020\u00040i8\u0006¢\u0006\u000e\n\u0005\b \u0001\u0010k\u001a\u0005\b¡\u0001\u0010mR\u001c\u0010¢\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¢\u0001\u0010hR \u0010£\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040i8\u0006¢\u0006\u000e\n\u0005\b£\u0001\u0010k\u001a\u0005\b£\u0001\u0010mR\u001c\u0010¤\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¤\u0001\u0010hR \u0010¥\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040i8\u0006¢\u0006\u000e\n\u0005\b¥\u0001\u0010k\u001a\u0005\b¦\u0001\u0010mR\u001c\u0010§\u0001\u001a\b\u0012\u0004\u0012\u00020/0x8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b§\u0001\u0010zR \u0010¨\u0001\u001a\b\u0012\u0004\u0012\u00020/0{8\u0006¢\u0006\u000e\n\u0005\b¨\u0001\u0010}\u001a\u0005\b©\u0001\u0010\u007fR\u001e\u0010ª\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180x8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bª\u0001\u0010zR \u0010«\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180{8\u0006¢\u0006\u000e\n\u0005\b«\u0001\u0010}\u001a\u0005\b¬\u0001\u0010\u007fR\u0018\u0010®\u0001\u001a\u00030\u00ad\u00018\u0002X\u0082D¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001R\u0018\u0010°\u0001\u001a\u00030\u00ad\u00018\u0002X\u0082D¢\u0006\b\n\u0006\b°\u0001\u0010¯\u0001R\u0019\u0010±\u0001\u001a\u00020O8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001R(\u0010³\u0001\u001a\u00020<8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b³\u0001\u0010´\u0001\u001a\u0006\bµ\u0001\u0010¶\u0001\"\u0005\b·\u0001\u0010>R'\u0010¸\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b¸\u0001\u0010¹\u0001\u001a\u0005\bº\u0001\u0010\u0006\"\u0005\b»\u0001\u0010\u0012R'\u0010¼\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b¼\u0001\u0010¹\u0001\u001a\u0005\b½\u0001\u0010\u0006\"\u0005\b¾\u0001\u0010\u0012R*\u0010¿\u0001\u001a\u0004\u0018\u00010(8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b¿\u0001\u0010À\u0001\u001a\u0006\bÁ\u0001\u0010Â\u0001\"\u0005\bÃ\u0001\u0010+R*\u0010Ä\u0001\u001a\u0004\u0018\u00010@8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÄ\u0001\u0010Å\u0001\u001a\u0006\bÆ\u0001\u0010Ç\u0001\"\u0005\bÈ\u0001\u0010CR(\u0010É\u0001\u001a\u0004\u0018\u00010/8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÉ\u0001\u0010a\u001a\u0005\bÊ\u0001\u0010c\"\u0005\bË\u0001\u0010FR*\u0010Ì\u0001\u001a\u0004\u0018\u00010G8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÌ\u0001\u0010Í\u0001\u001a\u0006\bÎ\u0001\u0010Ï\u0001\"\u0005\bÐ\u0001\u0010JR,\u0010Ò\u0001\u001a\u0005\u0018\u00010Ñ\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÒ\u0001\u0010Ó\u0001\u001a\u0006\bÔ\u0001\u0010Õ\u0001\"\u0006\bÖ\u0001\u0010×\u0001R'\u0010Ø\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bØ\u0001\u0010¹\u0001\u001a\u0005\bÙ\u0001\u0010\u0006\"\u0005\bÚ\u0001\u0010\u0012R\u0019\u0010Û\u0001\u001a\u00020O8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÛ\u0001\u0010²\u0001RD\u0010Ü\u0001\u001a\u001e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020/0Yj\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020/`Z8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÜ\u0001\u0010Ý\u0001\u001a\u0006\bÞ\u0001\u0010ß\u0001\"\u0005\bà\u0001\u0010\\R'\u0010á\u0001\u001a\u00020O8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bá\u0001\u0010²\u0001\u001a\u0005\bâ\u0001\u0010T\"\u0005\bã\u0001\u0010RR*\u0010ä\u0001\u001a\u0004\u0018\u00010G8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bä\u0001\u0010Í\u0001\u001a\u0006\bå\u0001\u0010Ï\u0001\"\u0005\bæ\u0001\u0010JR\u001c\u0010ç\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040x8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bç\u0001\u0010zR!\u0010è\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040x8\u0006¢\u0006\u000f\n\u0005\bè\u0001\u0010z\u001a\u0006\bé\u0001\u0010ê\u0001R\u001e\u0010ë\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040x8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bë\u0001\u0010zR \u0010ì\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040{8\u0006¢\u0006\u000e\n\u0005\bì\u0001\u0010}\u001a\u0005\bí\u0001\u0010\u007fR:\u0010î\u0001\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020/0Yj\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020/`Z0x8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bî\u0001\u0010zR<\u0010ï\u0001\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020/0Yj\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020/`Z0{8\u0006¢\u0006\u000e\n\u0005\bï\u0001\u0010}\u001a\u0005\bð\u0001\u0010\u007fR\u001c\u0010ñ\u0001\u001a\b\u0012\u0004\u0012\u00020/0x8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bñ\u0001\u0010zR \u0010ò\u0001\u001a\b\u0012\u0004\u0012\u00020/0{8\u0006¢\u0006\u000e\n\u0005\bò\u0001\u0010}\u001a\u0005\bó\u0001\u0010\u007f¨\u0006ô\u0001"}, d2 = {"Lcom/paytmbank/ppssdk/viewmodel/BankPPSPostTxnEventSharedViewModelBankPPS;", "Lcom/paytmbank/ppssdk/s;", "<init>", "()V", "", "isValidateCTAClick", "()Z", "Lcom/paytmbank/ppssdk/model/BankPPSPostTransactionUIDataModel;", "uiDataModel", "", "updateUiData", "(Lcom/paytmbank/ppssdk/model/BankPPSPostTransactionUIDataModel;)V", "Lcom/paytmbank/ppssdk/model/BankPPSShareReceipt;", "bankPPSShareReceiptData", "updateShareReceiptData", "(Lcom/paytmbank/ppssdk/model/BankPPSShareReceipt;)V", "value", "setActivityRecreated", "(Z)V", "Lkotlin/Pair;", "", "data", "updateCTABalance", "(Lkotlin/Pair;)V", "Lcom/paytmbank/ppssdk/model/BankPPSBalanceState;", "state", "changeBalanceState", "(Lcom/paytmbank/ppssdk/model/BankPPSBalanceState;)V", "Lcom/paytmbank/ppssdk/model/BankPPSCTA;", "bankPPSCTA", "checkBalanceCTAClicked", "(Lcom/paytmbank/ppssdk/model/BankPPSCTA;)V", "ctaClicked", "Lcom/paytmbank/ppssdk/model/BankPPSTimerAndProgressState;", "updatePollingTimerStatus", "(Lcom/paytmbank/ppssdk/model/BankPPSTimerAndProgressState;)V", "status", "updateSuccessAnimationStatus", "isClicked", "helpIconClicked", "Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSTxnStatus;", "bankPPSTxnStatus", "bottomButtonClicked", "(Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSTxnStatus;)V", "backIconClicked", "doneIconClicked", "showBottomSheet", "", "text", "isUMN", "copyTextToClipBoard", "(Ljava/lang/String;Z)V", "isPredefined", "setPredefinedTxnIdFlow", "shouldShowSuccessAnimation", "(Lcom/paytmbank/ppssdk/model/BankPPSPostTransactionUIDataModel;)Z", "updateSuccessActionPlayed", "updateFullSuccessAnimPlayed", "sharedCtaClicked", "isValidateCTAClickTwoSecond", "Lcom/paytmbank/ppssdk/w2;", "updateRibbonAnimationStatus", "(Lcom/paytmbank/ppssdk/w2;)V", "updateLastTxnStatus", "Landroid/text/SpannableString;", "ss", "saveBankInstrumentDesSpannable", "(Landroid/text/SpannableString;)V", "str", "saveBankInstrumentDesString", "(Ljava/lang/String;)V", "Landroid/graphics/drawable/Drawable;", "drawable", "savePayeeDrawable", "(Landroid/graphics/drawable/Drawable;)V", "savepcLogoDrawable", "clearData", "updateShowTickAnimation", "updateHasUpdateUiMethodCalledFromEndAnim", "", PaytmDbTables$EventLogColumns.COLUMN_TIME, "updateTxnStartTime", "(J)V", "getTxnStartTime", "()J", "toShow", "updateBottomLogoVisibility", "isUpdated", "updatePaddingForNavBar", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "updateCashBackData", "(Ljava/util/HashMap;)V", "deepLink", "cashBackDeepLinkRedirection", "updateSuccessAnimationPlayTime", "bgColor", "Ljava/lang/String;", "getBgColor", "()Ljava/lang/String;", "setBgColor", "Lkotlinx/coroutines/flow/ItX6BnZf;", "LM8/DztMZac;", "_postTxnUIData", "Lkotlinx/coroutines/flow/ItX6BnZf;", "Lkotlinx/coroutines/flow/CWlPQz9u;", "postTxnUIData", "Lkotlinx/coroutines/flow/CWlPQz9u;", "getPostTxnUIData", "()Lkotlinx/coroutines/flow/CWlPQz9u;", "Landroidx/lifecycle/AfGFIA;", "_BankPPS_shareReceiptData", "Landroidx/lifecycle/AfGFIA;", "Landroidx/lifecycle/ZKBAd;", "Landroidx/lifecycle/ZKBAd;", "getBankPPSShareReceiptData", "()Landroidx/lifecycle/ZKBAd;", "_successLvAnimationStatus", "successLvAnimationStatus", "getSuccessLvAnimationStatus", "Lkotlinx/coroutines/flow/AliKj1I;", "_bankPPSCTAClicked", "Lkotlinx/coroutines/flow/AliKj1I;", "Lkotlinx/coroutines/flow/Qq2TyU2J;", "bankPPSCTAClicked", "Lkotlinx/coroutines/flow/Qq2TyU2J;", "getBankPPSCTAClicked", "()Lkotlinx/coroutines/flow/Qq2TyU2J;", "_shareBankPPSCTAClicked", "shareBankPPSCTAClicked", "getShareBankPPSCTAClicked", "_timerAndProgressBarFlow", "timerAndProgressBarFlow", "getTimerAndProgressBarFlow", "_checkBalanceCTAClicked", "getCheckBalanceCTAClicked", "_helpIconClicked", "getHelpIconClicked", "_bottomButtonClicked", "getBottomButtonClicked", "_backIconClicked", "getBackIconClicked", "_doneIconClicked", "getDoneIconClicked", "Lnet/one97/storefront/view/viewmodel/SingleEventLiveData;", "_bottomSheetStatus", "Lnet/one97/storefront/view/viewmodel/SingleEventLiveData;", "bottomSheetStatus", "getBottomSheetStatus", "()Lnet/one97/storefront/view/viewmodel/SingleEventLiveData;", "_isActivityRecreated", "isActivityRecreated", "(Lkotlinx/coroutines/flow/CWlPQz9u;)V", "_arrowTurnedDown", "arrowTurnedDown", "getArrowTurnedDown", "_copiedText", "copiedText", "getCopiedText", "_inviteIconClicked", "inviteIconClicked", "getInviteIconClicked", "_isPredefinedTxnIdFlow", "isPredefinedTxnIdFlow", "_showTickAnimation", "showTickAnimation", "getShowTickAnimation", "_toast", "toast", "getToast", "_BankPPS_balanceState", "bankPPSBalanceState", "getBankPPSBalanceState", "", SFMiYa.AUTOMATIC_INTERVAL, "I", "intervalTwoSecond", "lastClickTime", "J", "hasRibbonAnimationPlayed", "Lcom/paytmbank/ppssdk/w2;", "getHasRibbonAnimationPlayed", "()Lcom/paytmbank/ppssdk/w2;", "setHasRibbonAnimationPlayed", "hasSuccessActionPlayed", "Z", "getHasSuccessActionPlayed", "setHasSuccessActionPlayed", "hasFullSuccessAnimPlayed", "getHasFullSuccessAnimPlayed", "setHasFullSuccessAnimPlayed", "lastBankPPSTxnStatus", "Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSTxnStatus;", "getLastBankPPSTxnStatus", "()Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSTxnStatus;", "setLastBankPPSTxnStatus", "bankInstrumentDesSpannable", "Landroid/text/SpannableString;", "getBankInstrumentDesSpannable", "()Landroid/text/SpannableString;", "setBankInstrumentDesSpannable", "bankInstrumentDesString", "getBankInstrumentDesString", "setBankInstrumentDesString", "payeeDrawable", "Landroid/graphics/drawable/Drawable;", "getPayeeDrawable", "()Landroid/graphics/drawable/Drawable;", "setPayeeDrawable", "Landroid/view/View;", "lottieViewLocation", "Landroid/view/View;", "getLottieViewLocation", "()Landroid/view/View;", "setLottieViewLocation", "(Landroid/view/View;)V", "hasUpdateUiMethodCalledFromEndAnim", "getHasUpdateUiMethodCalledFromEndAnim", "setHasUpdateUiMethodCalledFromEndAnim", "txnStartTime", "cashBackdata", "Ljava/util/HashMap;", "getCashBackdata", "()Ljava/util/HashMap;", "setCashBackdata", "successAnimationPlayTime", "getSuccessAnimationPlayTime", "setSuccessAnimationPlayTime", "pcLogoDrawable", "getPcLogoDrawable", "setPcLogoDrawable", "_showBottomLogosLayout", "showBottomLogosLayout", "getShowBottomLogosLayout", "()Lkotlinx/coroutines/flow/AliKj1I;", "_updateNavFooterLayout", "updateNavFooterLayout", "getUpdateNavFooterLayout", "_cashbackPointsData", "cashbackPointsData", "getCashbackPointsData", "_cashBackStripClicked", "cashBackStripClicked", "getCashBackStripClicked", "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class BankPPSPostTxnEventSharedViewModelBankPPS extends s {
    public static final int $stable = 8;
    private AliKj1I _BankPPS_balanceState;
    private final AfGFIA _BankPPS_shareReceiptData;
    private final ItX6BnZf _arrowTurnedDown;
    private final AliKj1I _backIconClicked;
    private final AliKj1I _bankPPSCTAClicked;
    private final AliKj1I _bottomButtonClicked;
    private final SingleEventLiveData<Boolean> _bottomSheetStatus;
    private final AliKj1I _cashBackStripClicked;
    private AliKj1I _cashbackPointsData;
    private final AliKj1I _checkBalanceCTAClicked;
    private final AliKj1I _copiedText;
    private final ItX6BnZf _doneIconClicked;
    private final AliKj1I _helpIconClicked;
    private final ItX6BnZf _inviteIconClicked;
    private final ItX6BnZf _isActivityRecreated;
    private final ItX6BnZf _isPredefinedTxnIdFlow;
    private final ItX6BnZf _postTxnUIData;
    private final AliKj1I _shareBankPPSCTAClicked;
    private final AliKj1I _showBottomLogosLayout;
    private final ItX6BnZf _showTickAnimation;
    private final ItX6BnZf _successLvAnimationStatus;
    private final ItX6BnZf _timerAndProgressBarFlow;
    private final AliKj1I _toast;
    private AliKj1I _updateNavFooterLayout;
    private final CWlPQz9u arrowTurnedDown;
    private final Qq2TyU2J backIconClicked;
    private SpannableString bankInstrumentDesSpannable;
    private String bankInstrumentDesString;
    private final Qq2TyU2J bankPPSBalanceState;
    private final Qq2TyU2J bankPPSCTAClicked;
    private final ZKBAd bankPPSShareReceiptData;
    private String bgColor;
    private final Qq2TyU2J bottomButtonClicked;
    private final SingleEventLiveData<Boolean> bottomSheetStatus;
    private final Qq2TyU2J cashBackStripClicked;
    private HashMap<String, String> cashBackdata;
    private final Qq2TyU2J cashbackPointsData;
    private final Qq2TyU2J checkBalanceCTAClicked;
    private final Qq2TyU2J copiedText;
    private final CWlPQz9u doneIconClicked;
    private boolean hasFullSuccessAnimPlayed;
    private w2 hasRibbonAnimationPlayed;
    private boolean hasSuccessActionPlayed;
    private boolean hasUpdateUiMethodCalledFromEndAnim;
    private final Qq2TyU2J helpIconClicked;
    private final int interval;
    private final int intervalTwoSecond;
    private final CWlPQz9u inviteIconClicked;
    private CWlPQz9u isActivityRecreated;
    private final CWlPQz9u isPredefinedTxnIdFlow;
    private BankPPSTxnStatus lastBankPPSTxnStatus;
    private long lastClickTime;
    private View lottieViewLocation;
    private Drawable payeeDrawable;
    private Drawable pcLogoDrawable;
    private final CWlPQz9u postTxnUIData;
    private final Qq2TyU2J shareBankPPSCTAClicked;
    private final AliKj1I showBottomLogosLayout;
    private final CWlPQz9u showTickAnimation;
    private long successAnimationPlayTime;
    private final CWlPQz9u successLvAnimationStatus;
    private final CWlPQz9u timerAndProgressBarFlow;
    private final Qq2TyU2J toast;
    private long txnStartTime;
    private final Qq2TyU2J updateNavFooterLayout;

    public BankPPSPostTxnEventSharedViewModelBankPPS() {
        ItX6BnZf itX6BnZfEszJ2B0a = FsJiNjAN.eszJ2B0a(Z0E0Z.eszJ2B0a);
        this._postTxnUIData = itX6BnZfEszJ2B0a;
        this.postTxnUIData = itX6BnZfEszJ2B0a;
        AfGFIA afGFIA = new AfGFIA();
        this._BankPPS_shareReceiptData = afGFIA;
        this.bankPPSShareReceiptData = afGFIA;
        Boolean bool = Boolean.FALSE;
        ItX6BnZf itX6BnZfEszJ2B0a2 = FsJiNjAN.eszJ2B0a(bool);
        this._successLvAnimationStatus = itX6BnZfEszJ2B0a2;
        this.successLvAnimationStatus = itX6BnZfEszJ2B0a2;
        AliKj1I aliKj1IAXYSYCVY = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this._bankPPSCTAClicked = aliKj1IAXYSYCVY;
        this.bankPPSCTAClicked = aliKj1IAXYSYCVY;
        AliKj1I aliKj1IAXYSYCVY2 = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this._shareBankPPSCTAClicked = aliKj1IAXYSYCVY2;
        this.shareBankPPSCTAClicked = aliKj1IAXYSYCVY2;
        ItX6BnZf itX6BnZfEszJ2B0a3 = FsJiNjAN.eszJ2B0a(BankPPSTimerAndProgressState.EmptyStateBankPPS.INSTANCE);
        this._timerAndProgressBarFlow = itX6BnZfEszJ2B0a3;
        this.timerAndProgressBarFlow = itX6BnZfEszJ2B0a3;
        AliKj1I aliKj1IAXYSYCVY3 = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this._checkBalanceCTAClicked = aliKj1IAXYSYCVY3;
        this.checkBalanceCTAClicked = aliKj1IAXYSYCVY3;
        AliKj1I aliKj1IAXYSYCVY4 = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this._helpIconClicked = aliKj1IAXYSYCVY4;
        this.helpIconClicked = aliKj1IAXYSYCVY4;
        AliKj1I aliKj1IAXYSYCVY5 = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this._bottomButtonClicked = aliKj1IAXYSYCVY5;
        this.bottomButtonClicked = aliKj1IAXYSYCVY5;
        AliKj1I aliKj1IAXYSYCVY6 = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this._backIconClicked = aliKj1IAXYSYCVY6;
        this.backIconClicked = aliKj1IAXYSYCVY6;
        ItX6BnZf itX6BnZfEszJ2B0a4 = FsJiNjAN.eszJ2B0a(bool);
        this._doneIconClicked = itX6BnZfEszJ2B0a4;
        this.doneIconClicked = itX6BnZfEszJ2B0a4;
        SingleEventLiveData<Boolean> singleEventLiveData = new SingleEventLiveData<>();
        this._bottomSheetStatus = singleEventLiveData;
        this.bottomSheetStatus = singleEventLiveData;
        ItX6BnZf itX6BnZfEszJ2B0a5 = FsJiNjAN.eszJ2B0a(bool);
        this._isActivityRecreated = itX6BnZfEszJ2B0a5;
        this.isActivityRecreated = itX6BnZfEszJ2B0a5;
        ItX6BnZf itX6BnZfEszJ2B0a6 = FsJiNjAN.eszJ2B0a(bool);
        this._arrowTurnedDown = itX6BnZfEszJ2B0a6;
        this.arrowTurnedDown = itX6BnZfEszJ2B0a6;
        AliKj1I aliKj1IAXYSYCVY7 = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this._copiedText = aliKj1IAXYSYCVY7;
        this.copiedText = aliKj1IAXYSYCVY7;
        ItX6BnZf itX6BnZfEszJ2B0a7 = FsJiNjAN.eszJ2B0a(bool);
        this._inviteIconClicked = itX6BnZfEszJ2B0a7;
        this.inviteIconClicked = itX6BnZfEszJ2B0a7;
        ItX6BnZf itX6BnZfEszJ2B0a8 = FsJiNjAN.eszJ2B0a(bool);
        this._isPredefinedTxnIdFlow = itX6BnZfEszJ2B0a8;
        this.isPredefinedTxnIdFlow = itX6BnZfEszJ2B0a8;
        ItX6BnZf itX6BnZfEszJ2B0a9 = FsJiNjAN.eszJ2B0a(bool);
        this._showTickAnimation = itX6BnZfEszJ2B0a9;
        this.showTickAnimation = itX6BnZfEszJ2B0a9;
        AliKj1I aliKj1IAXYSYCVY8 = RNKsLmd.aXYSYCVY(0, 1, null, 5, null);
        this._toast = aliKj1IAXYSYCVY8;
        this.toast = aliKj1IAXYSYCVY8;
        AliKj1I aliKj1IAXYSYCVY9 = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this._BankPPS_balanceState = aliKj1IAXYSYCVY9;
        this.bankPPSBalanceState = aliKj1IAXYSYCVY9;
        this.interval = 1000;
        this.intervalTwoSecond = 2000;
        this.hasRibbonAnimationPlayed = w2.NOTSTARTED;
        this.cashBackdata = new HashMap<>();
        AliKj1I aliKj1IAXYSYCVY10 = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this._showBottomLogosLayout = aliKj1IAXYSYCVY10;
        this.showBottomLogosLayout = aliKj1IAXYSYCVY10;
        AliKj1I aliKj1IAXYSYCVY11 = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this._updateNavFooterLayout = aliKj1IAXYSYCVY11;
        this.updateNavFooterLayout = aliKj1IAXYSYCVY11;
        AliKj1I aliKj1IAXYSYCVY12 = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this._cashbackPointsData = aliKj1IAXYSYCVY12;
        this.cashbackPointsData = aliKj1IAXYSYCVY12;
        AliKj1I aliKj1IAXYSYCVY13 = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this._cashBackStripClicked = aliKj1IAXYSYCVY13;
        this.cashBackStripClicked = aliKj1IAXYSYCVY13;
    }

    private final boolean isValidateCTAClick() {
        if (System.currentTimeMillis() - this.lastClickTime < this.interval) {
            return false;
        }
        this.lastClickTime = System.currentTimeMillis();
        return true;
    }

    public final void backIconClicked(boolean isClicked) {
        if (isValidateCTAClick()) {
            Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new O4dWSEah(this, isClicked, null), 3, null);
        }
    }

    public final void bottomButtonClicked(BankPPSTxnStatus bankPPSTxnStatus) {
        Intrinsics.checkNotNullParameter(bankPPSTxnStatus, "bankPPSTxnStatus");
        if (isValidateCTAClick()) {
            Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new JjvEnYw(this, bankPPSTxnStatus, null), 3, null);
        }
    }

    public final void cashBackDeepLinkRedirection(String deepLink) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new RVhqXS(this, deepLink, null), 3, null);
    }

    public final void changeBalanceState(BankPPSBalanceState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new EqoNERY(this, state, null), 3, null);
    }

    public final void checkBalanceCTAClicked(BankPPSCTA bankPPSCTA) {
        Intrinsics.checkNotNullParameter(bankPPSCTA, "bankPPSCTA");
        Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new BfwhFBL(this, bankPPSCTA, null), 3, null);
    }

    public final void clearData() {
        this.lottieViewLocation = null;
    }

    public final void copyTextToClipBoard(String text, boolean isUMN) {
        Intrinsics.checkNotNullParameter(text, "text");
        Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new BUkEd(this, text, isUMN, null), 3, null);
    }

    public final void ctaClicked(BankPPSCTA bankPPSCTA) {
        Intrinsics.checkNotNullParameter(bankPPSCTA, "bankPPSCTA");
        if (isValidateCTAClick()) {
            Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new OQ2mkx(this, bankPPSCTA, null), 3, null);
        }
    }

    public final void doneIconClicked(boolean isClicked) {
        if (isValidateCTAClick()) {
            Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new DbVfpSJ(this, isClicked, null), 3, null);
        }
    }

    public final CWlPQz9u getArrowTurnedDown() {
        return this.arrowTurnedDown;
    }

    public final Qq2TyU2J getBackIconClicked() {
        return this.backIconClicked;
    }

    public final SpannableString getBankInstrumentDesSpannable() {
        return this.bankInstrumentDesSpannable;
    }

    public final String getBankInstrumentDesString() {
        return this.bankInstrumentDesString;
    }

    public final Qq2TyU2J getBankPPSBalanceState() {
        return this.bankPPSBalanceState;
    }

    public final Qq2TyU2J getBankPPSCTAClicked() {
        return this.bankPPSCTAClicked;
    }

    public final ZKBAd getBankPPSShareReceiptData() {
        return this.bankPPSShareReceiptData;
    }

    public final String getBgColor() {
        if (this.bgColor == null) {
            BankMTPpsUtils bankMTPpsUtils = BankMTPpsUtils.INSTANCE;
            this.bgColor = bankMTPpsUtils.getColorArray()[Random.INSTANCE.nextInt(bankMTPpsUtils.getColorArray().length)];
        }
        return this.bgColor;
    }

    public final Qq2TyU2J getBottomButtonClicked() {
        return this.bottomButtonClicked;
    }

    public final SingleEventLiveData<Boolean> getBottomSheetStatus() {
        return this.bottomSheetStatus;
    }

    public final Qq2TyU2J getCashBackStripClicked() {
        return this.cashBackStripClicked;
    }

    public final HashMap<String, String> getCashBackdata() {
        return this.cashBackdata;
    }

    public final Qq2TyU2J getCashbackPointsData() {
        return this.cashbackPointsData;
    }

    public final Qq2TyU2J getCheckBalanceCTAClicked() {
        return this.checkBalanceCTAClicked;
    }

    public final Qq2TyU2J getCopiedText() {
        return this.copiedText;
    }

    public final CWlPQz9u getDoneIconClicked() {
        return this.doneIconClicked;
    }

    public final boolean getHasFullSuccessAnimPlayed() {
        return this.hasFullSuccessAnimPlayed;
    }

    public final w2 getHasRibbonAnimationPlayed() {
        return this.hasRibbonAnimationPlayed;
    }

    public final boolean getHasSuccessActionPlayed() {
        return this.hasSuccessActionPlayed;
    }

    public final boolean getHasUpdateUiMethodCalledFromEndAnim() {
        return this.hasUpdateUiMethodCalledFromEndAnim;
    }

    public final Qq2TyU2J getHelpIconClicked() {
        return this.helpIconClicked;
    }

    public final CWlPQz9u getInviteIconClicked() {
        return this.inviteIconClicked;
    }

    public final BankPPSTxnStatus getLastBankPPSTxnStatus() {
        return this.lastBankPPSTxnStatus;
    }

    public final View getLottieViewLocation() {
        return this.lottieViewLocation;
    }

    public final Drawable getPayeeDrawable() {
        return this.payeeDrawable;
    }

    public final Drawable getPcLogoDrawable() {
        return this.pcLogoDrawable;
    }

    public final CWlPQz9u getPostTxnUIData() {
        return this.postTxnUIData;
    }

    public final Qq2TyU2J getShareBankPPSCTAClicked() {
        return this.shareBankPPSCTAClicked;
    }

    public final AliKj1I getShowBottomLogosLayout() {
        return this.showBottomLogosLayout;
    }

    public final CWlPQz9u getShowTickAnimation() {
        return this.showTickAnimation;
    }

    public final long getSuccessAnimationPlayTime() {
        return this.successAnimationPlayTime;
    }

    public final CWlPQz9u getSuccessLvAnimationStatus() {
        return this.successLvAnimationStatus;
    }

    public final CWlPQz9u getTimerAndProgressBarFlow() {
        return this.timerAndProgressBarFlow;
    }

    public final Qq2TyU2J getToast() {
        return this.toast;
    }

    public final long getTxnStartTime() {
        return this.txnStartTime;
    }

    public final Qq2TyU2J getUpdateNavFooterLayout() {
        return this.updateNavFooterLayout;
    }

    public final void helpIconClicked(boolean isClicked) {
        if (isValidateCTAClick()) {
            Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new W8ZYB(this, isClicked, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: isActivityRecreated, reason: from getter */
    public final CWlPQz9u getIsActivityRecreated() {
        return this.isActivityRecreated;
    }

    /* JADX INFO: renamed from: isPredefinedTxnIdFlow, reason: from getter */
    public final CWlPQz9u getIsPredefinedTxnIdFlow() {
        return this.isPredefinedTxnIdFlow;
    }

    public final boolean isValidateCTAClickTwoSecond() {
        if (System.currentTimeMillis() - this.lastClickTime < this.intervalTwoSecond) {
            return false;
        }
        this.lastClickTime = System.currentTimeMillis();
        return true;
    }

    public final void saveBankInstrumentDesSpannable(SpannableString ss2) {
        Intrinsics.checkNotNullParameter(ss2, "ss");
        this.bankInstrumentDesSpannable = ss2;
    }

    public final void saveBankInstrumentDesString(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        this.bankInstrumentDesString = str;
    }

    public final void savePayeeDrawable(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.payeeDrawable = drawable;
    }

    public final void savepcLogoDrawable(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.pcLogoDrawable = drawable;
    }

    public final void setActivityRecreated(CWlPQz9u cWlPQz9u) {
        Intrinsics.checkNotNullParameter(cWlPQz9u, "<set-?>");
        this.isActivityRecreated = cWlPQz9u;
    }

    public final void setBankInstrumentDesSpannable(SpannableString spannableString) {
        this.bankInstrumentDesSpannable = spannableString;
    }

    public final void setBankInstrumentDesString(String str) {
        this.bankInstrumentDesString = str;
    }

    public final void setBgColor(String str) {
        this.bgColor = str;
    }

    public final void setCashBackdata(HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.cashBackdata = map;
    }

    public final void setHasFullSuccessAnimPlayed(boolean z10) {
        this.hasFullSuccessAnimPlayed = z10;
    }

    public final void setHasRibbonAnimationPlayed(w2 w2Var) {
        Intrinsics.checkNotNullParameter(w2Var, "<set-?>");
        this.hasRibbonAnimationPlayed = w2Var;
    }

    public final void setHasSuccessActionPlayed(boolean z10) {
        this.hasSuccessActionPlayed = z10;
    }

    public final void setHasUpdateUiMethodCalledFromEndAnim(boolean z10) {
        this.hasUpdateUiMethodCalledFromEndAnim = z10;
    }

    public final void setLastBankPPSTxnStatus(BankPPSTxnStatus bankPPSTxnStatus) {
        this.lastBankPPSTxnStatus = bankPPSTxnStatus;
    }

    public final void setLottieViewLocation(View view) {
        this.lottieViewLocation = view;
    }

    public final void setPayeeDrawable(Drawable drawable) {
        this.payeeDrawable = drawable;
    }

    public final void setPcLogoDrawable(Drawable drawable) {
        this.pcLogoDrawable = drawable;
    }

    public final void setPredefinedTxnIdFlow(boolean isPredefined) {
        this._isPredefinedTxnIdFlow.setValue(Boolean.valueOf(isPredefined));
    }

    public final void setSuccessAnimationPlayTime(long j10) {
        this.successAnimationPlayTime = j10;
    }

    public final void sharedCtaClicked(BankPPSCTA bankPPSCTA) {
        Intrinsics.checkNotNullParameter(bankPPSCTA, "bankPPSCTA");
        if (isValidateCTAClick()) {
            Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new BdD6v(this, bankPPSCTA, null), 3, null);
        }
    }

    public final boolean shouldShowSuccessAnimation(BankPPSPostTransactionUIDataModel data) {
        if (data != null && data.getBankPPSTxnStatus() == BankPPSTxnStatus.SUCCESS) {
            BankPPSTxnMeta bankPPSTxnMeta = data.getBankPPSTxnMeta();
            if ((bankPPSTxnMeta != null ? bankPPSTxnMeta.getBankPPSUITheme() : null) != BankPPSUITheme.MINIMILISTIC) {
                return true;
            }
        }
        return false;
    }

    public final void showBottomSheet(boolean status) {
        Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new QFe8e(this, status, null), 3, null);
        this._arrowTurnedDown.setValue(Boolean.valueOf(!status));
    }

    public final void updateBottomLogoVisibility(boolean toShow) {
        Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new AZpXlk8(this, toShow, null), 3, null);
    }

    public final void updateCTABalance(Pair<Boolean, Double> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new U7YhE89I(this, data, null), 3, null);
    }

    public final void updateCashBackData(HashMap<String, String> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new ER8B1J(this, data, null), 3, null);
    }

    public final void updateFullSuccessAnimPlayed(boolean status) {
        this.hasFullSuccessAnimPlayed = status;
    }

    public final void updateHasUpdateUiMethodCalledFromEndAnim(boolean status) {
        this.hasUpdateUiMethodCalledFromEndAnim = status;
    }

    public final void updateLastTxnStatus(BankPPSPostTransactionUIDataModel uiDataModel) {
        BankPPSTxnStatus bankPPSTxnStatus = this.lastBankPPSTxnStatus;
        if (bankPPSTxnStatus != null) {
            if (bankPPSTxnStatus == (uiDataModel != null ? uiDataModel.getBankPPSTxnStatus() : null)) {
                return;
            }
        }
        this.lastBankPPSTxnStatus = uiDataModel != null ? uiDataModel.getBankPPSTxnStatus() : null;
    }

    public final void updatePaddingForNavBar(boolean isUpdated) {
        Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new PURLX(this, isUpdated, null), 3, null);
    }

    public final void updatePollingTimerStatus(BankPPSTimerAndProgressState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new QYn9P(this, state, null), 3, null);
    }

    public final void updateRibbonAnimationStatus(w2 status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.hasRibbonAnimationPlayed = status;
    }

    public final void updateShareReceiptData(BankPPSShareReceipt bankPPSShareReceiptData) {
        Intrinsics.checkNotNullParameter(bankPPSShareReceiptData, "bankPPSShareReceiptData");
        Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new LDeUE(this, bankPPSShareReceiptData, null), 3, null);
    }

    public final void updateShowTickAnimation(boolean status) {
        Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new H1bwTCnZ(this, status, null), 3, null);
    }

    public final void updateSuccessActionPlayed(boolean status) {
        this.hasSuccessActionPlayed = status;
    }

    public final void updateSuccessAnimationPlayTime(long time) {
        this.successAnimationPlayTime += time;
    }

    public final void updateSuccessAnimationStatus(boolean status) {
        Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new B7bW3g(this, status, null), 3, null);
    }

    public final void updateTxnStartTime(long time) {
        this.txnStartTime = time;
    }

    public final void updateUiData(BankPPSPostTransactionUIDataModel uiDataModel) {
        Intrinsics.checkNotNullParameter(uiDataModel, "uiDataModel");
        Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new XxnYoM8(uiDataModel, this, null), 3, null);
    }

    public final void setActivityRecreated(boolean value) {
        Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new PiBgHC(this, value, null), 3, null);
    }
}
