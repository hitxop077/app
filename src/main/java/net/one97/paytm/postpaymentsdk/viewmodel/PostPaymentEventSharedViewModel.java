package net.one97.paytm.postpaymentsdk.viewmodel;

import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.view.View;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.CuakH3s9;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.ZKBAd;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;
import kotlinx.coroutines.flow.Qq2TyU2J;
import kotlinx.coroutines.flow.RNKsLmd;
import net.one97.paytm.homepage.fragment.CP.aOrlEQzSQza;
import net.one97.paytm.postpaymentsdk.helper.IPostPaymentListener;
import net.one97.paytm.postpaymentsdk.helper.PostPaymentAppCommunicator;
import net.one97.paytm.postpaymentsdk.model.CTA;
import net.one97.paytm.postpaymentsdk.model.PostPaymentTransactionUIDataModel;
import net.one97.paytm.postpaymentsdk.model.TxnMeta;
import net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentSDKUITheme;
import net.one97.paytm.postpaymentsdk.model.p002enum.RocketAnimationStatus;
import net.one97.paytm.postpaymentsdk.model.p002enum.TransactionStatus;
import net.one97.paytm.postpaymentsdk.share.model.ShareReceipt;
import net.one97.paytm.scanner.database.PaytmDbTables$EventLogColumns;
import p184g0.JD.AKXHYEfN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b2\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\bG\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0013\u001a\u00020\u00062\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\rH\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\u001c\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u001eH\u0007¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010$\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\"\u0010#J\r\u0010%\u001a\u00020\u0006¢\u0006\u0004\b%\u0010\u0003J\u0017\u0010'\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u000eH\u0007¢\u0006\u0004\b'\u0010#J\u0017\u0010(\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u000eH\u0007¢\u0006\u0004\b(\u0010#J\u0017\u0010)\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u000eH\u0007¢\u0006\u0004\b)\u0010#J\u0017\u0010+\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u000eH\u0000¢\u0006\u0004\b*\u0010#J\u000f\u0010-\u001a\u00020\u0006H\u0000¢\u0006\u0004\b,\u0010\u0003J\u000f\u0010/\u001a\u00020\u0006H\u0000¢\u0006\u0004\b.\u0010\u0003J\u0017\u00100\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u000eH\u0007¢\u0006\u0004\b0\u0010#J\u0017\u00103\u001a\u00020\u00062\u0006\u00102\u001a\u000201H\u0007¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u00020\u00062\u0006\u00105\u001a\u00020\u000eH\u0007¢\u0006\u0004\b6\u0010#J\u0019\u00109\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b7\u00108J\u0017\u0010;\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u000eH\u0000¢\u0006\u0004\b:\u0010#J\u0017\u0010=\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u000eH\u0000¢\u0006\u0004\b<\u0010#J\u0017\u0010?\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0000¢\u0006\u0004\b>\u0010\u001bJ\u000f\u0010B\u001a\u00020\u000eH\u0000¢\u0006\u0004\b@\u0010AJ\u000f\u0010D\u001a\u00020\u000eH\u0000¢\u0006\u0004\bC\u0010AJ\u0017\u0010H\u001a\u00020\u00062\u0006\u0010!\u001a\u00020EH\u0000¢\u0006\u0004\bF\u0010GJ\u0019\u0010J\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\bI\u0010\bJ\u0017\u0010O\u001a\u00020\u00062\u0006\u0010L\u001a\u00020KH\u0000¢\u0006\u0004\bM\u0010NJ\u0017\u0010R\u001a\u00020\u00062\u0006\u0010P\u001a\u000201H\u0000¢\u0006\u0004\bQ\u00104J\u0017\u0010W\u001a\u00020\u00062\u0006\u0010T\u001a\u00020SH\u0000¢\u0006\u0004\bU\u0010VJ\u0017\u0010Y\u001a\u00020\u00062\u0006\u0010T\u001a\u00020SH\u0000¢\u0006\u0004\bX\u0010VJ\u0017\u0010[\u001a\u00020\u00062\u0006\u0010T\u001a\u00020SH\u0000¢\u0006\u0004\bZ\u0010VJ\u000f\u0010]\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\\\u0010\u0003J\u0017\u0010_\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u000eH\u0000¢\u0006\u0004\b^\u0010#J\u0017\u0010a\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u000eH\u0000¢\u0006\u0004\b`\u0010#J\u0017\u0010d\u001a\u00020\u00062\u0006\u0010c\u001a\u00020bH\u0007¢\u0006\u0004\bd\u0010eJ\u000f\u0010h\u001a\u00020bH\u0000¢\u0006\u0004\bf\u0010gJ\u0017\u0010i\u001a\u00020\u00062\u0006\u0010c\u001a\u00020bH\u0007¢\u0006\u0004\bi\u0010eJ\u000f\u0010k\u001a\u00020bH\u0000¢\u0006\u0004\bj\u0010gJ\u0017\u0010n\u001a\u00020\u00062\u0006\u0010l\u001a\u00020\u000eH\u0000¢\u0006\u0004\bm\u0010#J\u0017\u0010q\u001a\u00020\u00062\u0006\u0010o\u001a\u00020\u000eH\u0000¢\u0006\u0004\bp\u0010#J3\u0010t\u001a\u00020\u00062\"\u0010\u0010\u001a\u001e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u0002010rj\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u000201`sH\u0007¢\u0006\u0004\bt\u0010uJ\u0017\u0010x\u001a\u00020\u00062\u0006\u0010v\u001a\u000201H\u0000¢\u0006\u0004\bw\u00104J\u0017\u0010y\u001a\u00020\u00062\u0006\u0010c\u001a\u00020bH\u0007¢\u0006\u0004\by\u0010eJ\u0015\u0010{\u001a\u00020\u00062\u0006\u0010z\u001a\u00020\u000e¢\u0006\u0004\b{\u0010#J\u0017\u0010~\u001a\u00020\u00062\u0006\u0010|\u001a\u00020\u000eH\u0000¢\u0006\u0004\b}\u0010#J\u0010\u0010\u0080\u0001\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u007f\u0010\u0003J\u0011\u0010\u0082\u0001\u001a\u00020\u0006H\u0000¢\u0006\u0005\b\u0081\u0001\u0010\u0003J\u0011\u0010\u0084\u0001\u001a\u00020\u0006H\u0000¢\u0006\u0005\b\u0083\u0001\u0010\u0003J\u000f\u0010\u0085\u0001\u001a\u00020\u000e¢\u0006\u0005\b\u0085\u0001\u0010AJ\u001a\u0010\u0088\u0001\u001a\u00020\u000e2\u0007\u0010\u0086\u0001\u001a\u00020\u0004H\u0000¢\u0006\u0005\b\u0087\u0001\u00108J\u001b\u0010\u008a\u0001\u001a\u00020\u00062\t\u0010\u0010\u001a\u0005\u0018\u00010\u0089\u0001¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u0018\u0010\u008d\u0001\u001a\u00020\u00062\u0007\u0010\u008c\u0001\u001a\u00020\u000e¢\u0006\u0005\b\u008d\u0001\u0010#J\u001a\u0010\u0090\u0001\u001a\u00020\u00062\u0007\u0010\u008e\u0001\u001a\u00020\u000eH\u0000¢\u0006\u0005\b\u008f\u0001\u0010#J\u001a\u0010\u0092\u0001\u001a\u00020\u00062\u0007\u0010\u008e\u0001\u001a\u00020\u000eH\u0000¢\u0006\u0005\b\u0091\u0001\u0010#J\u0019\u0010\u0094\u0001\u001a\u00020\u00062\u0006\u0010|\u001a\u00020\u000eH\u0000¢\u0006\u0005\b\u0093\u0001\u0010#J\u0011\u0010\u0095\u0001\u001a\u00020\u0006H\u0007¢\u0006\u0005\b\u0095\u0001\u0010\u0003R\u001f\u0010\u0098\u0001\u001a\n\u0012\u0005\u0012\u00030\u0097\u00010\u0096\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R$\u0010\u009b\u0001\u001a\n\u0012\u0005\u0012\u00030\u0097\u00010\u009a\u00018\u0006¢\u0006\u0010\n\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001R.\u0010 \u0001\u001a\u0004\u0018\u00010\u00042\t\u0010\u009f\u0001\u001a\u0004\u0018\u00010\u00048\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b \u0001\u0010¡\u0001\u001a\u0006\b¢\u0001\u0010£\u0001R\u001e\u0010¥\u0001\u001a\t\u0012\u0004\u0012\u00020\u00040¤\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R#\u0010¨\u0001\u001a\t\u0012\u0004\u0012\u00020\u00040§\u00018\u0006¢\u0006\u0010\n\u0006\b¨\u0001\u0010©\u0001\u001a\u0006\bª\u0001\u0010«\u0001R\u001e\u0010\u00ad\u0001\u001a\t\u0012\u0004\u0012\u00020\t0¬\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u00ad\u0001\u0010®\u0001R!\u0010\n\u001a\t\u0012\u0004\u0012\u00020\t0¯\u00018\u0006¢\u0006\u000f\n\u0005\b\n\u0010°\u0001\u001a\u0006\b±\u0001\u0010²\u0001R\u001e\u0010³\u0001\u001a\t\u0012\u0004\u0012\u00020\u000e0\u0096\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b³\u0001\u0010\u0099\u0001R#\u0010´\u0001\u001a\t\u0012\u0004\u0012\u00020\u000e0\u009a\u00018\u0006¢\u0006\u0010\n\u0006\b´\u0001\u0010\u009c\u0001\u001a\u0006\bµ\u0001\u0010\u009e\u0001R\u001e\u0010¶\u0001\u001a\t\u0012\u0004\u0012\u00020\u00180¤\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¶\u0001\u0010¦\u0001R!\u0010\u001d\u001a\t\u0012\u0004\u0012\u00020\u00180§\u00018\u0006¢\u0006\u000f\n\u0005\b\u001d\u0010©\u0001\u001a\u0006\b·\u0001\u0010«\u0001R\u001e\u0010¸\u0001\u001a\t\u0012\u0004\u0012\u00020\u00180¤\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¸\u0001\u0010¦\u0001R#\u0010¹\u0001\u001a\t\u0012\u0004\u0012\u00020\u00180§\u00018\u0006¢\u0006\u0010\n\u0006\b¹\u0001\u0010©\u0001\u001a\u0006\bº\u0001\u0010«\u0001R\u001e\u0010»\u0001\u001a\t\u0012\u0004\u0012\u00020\u001e0\u0096\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b»\u0001\u0010\u0099\u0001R#\u0010¼\u0001\u001a\t\u0012\u0004\u0012\u00020\u001e0\u009a\u00018\u0006¢\u0006\u0010\n\u0006\b¼\u0001\u0010\u009c\u0001\u001a\u0006\b½\u0001\u0010\u009e\u0001R,\u0010¾\u0001\u001a\u0017\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\r0¤\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¾\u0001\u0010¦\u0001R/\u0010\u001a\u001a\u0017\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\r0§\u00018\u0006¢\u0006\u000f\n\u0005\b\u001a\u0010©\u0001\u001a\u0006\b¿\u0001\u0010«\u0001R\u001e\u0010À\u0001\u001a\t\u0012\u0004\u0012\u00020\u000e0¤\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÀ\u0001\u0010¦\u0001R!\u0010'\u001a\t\u0012\u0004\u0012\u00020\u000e0§\u00018\u0006¢\u0006\u000f\n\u0005\b'\u0010©\u0001\u001a\u0006\bÁ\u0001\u0010«\u0001R\u001e\u0010Â\u0001\u001a\t\u0012\u0004\u0012\u00020\u000e0¤\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÂ\u0001\u0010¦\u0001R!\u0010(\u001a\t\u0012\u0004\u0012\u00020\u000e0§\u00018\u0006¢\u0006\u000f\n\u0005\b(\u0010©\u0001\u001a\u0006\bÃ\u0001\u0010«\u0001R\u001e\u0010Ä\u0001\u001a\t\u0012\u0004\u0012\u00020\u000e0\u0096\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÄ\u0001\u0010\u0099\u0001R!\u0010)\u001a\t\u0012\u0004\u0012\u00020\u000e0\u009a\u00018\u0006¢\u0006\u000f\n\u0005\b)\u0010\u009c\u0001\u001a\u0006\bÅ\u0001\u0010\u009e\u0001R\u001e\u0010Æ\u0001\u001a\t\u0012\u0004\u0012\u00020\u000e0¤\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÆ\u0001\u0010¦\u0001R#\u0010Ç\u0001\u001a\t\u0012\u0004\u0012\u00020\u000e0§\u00018\u0006¢\u0006\u0010\n\u0006\bÇ\u0001\u0010©\u0001\u001a\u0006\bÈ\u0001\u0010«\u0001R\u001e\u0010É\u0001\u001a\t\u0012\u0004\u0012\u00020\u000e0¤\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÉ\u0001\u0010¦\u0001R#\u0010Ê\u0001\u001a\t\u0012\u0004\u0012\u00020\u000e0§\u00018\u0006¢\u0006\u0010\n\u0006\bÊ\u0001\u0010©\u0001\u001a\u0006\bË\u0001\u0010«\u0001R\u0019\u0010Ì\u0001\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÌ\u0001\u0010Í\u0001R\u001e\u0010Î\u0001\u001a\t\u0012\u0004\u0012\u00020\u000e0¤\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÎ\u0001\u0010¦\u0001R#\u0010Ï\u0001\u001a\t\u0012\u0004\u0012\u00020\u000e0§\u00018\u0006¢\u0006\u0010\n\u0006\bÏ\u0001\u0010©\u0001\u001a\u0006\bÐ\u0001\u0010«\u0001R\u001e\u0010Ñ\u0001\u001a\t\u0012\u0004\u0012\u00020\u000e0\u0096\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÑ\u0001\u0010\u0099\u0001R#\u0010Ò\u0001\u001a\t\u0012\u0004\u0012\u00020\u000e0\u009a\u00018\u0006¢\u0006\u0010\n\u0006\bÒ\u0001\u0010\u009c\u0001\u001a\u0006\bÓ\u0001\u0010\u009e\u0001R\u001e\u0010Ô\u0001\u001a\t\u0012\u0004\u0012\u0002010¤\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÔ\u0001\u0010¦\u0001R#\u0010Õ\u0001\u001a\t\u0012\u0004\u0012\u0002010§\u00018\u0006¢\u0006\u0010\n\u0006\bÕ\u0001\u0010©\u0001\u001a\u0006\bÖ\u0001\u0010«\u0001R\u001e\u0010×\u0001\u001a\t\u0012\u0004\u0012\u00020\u000e0\u0096\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b×\u0001\u0010\u0099\u0001R#\u0010Ø\u0001\u001a\t\u0012\u0004\u0012\u00020\u000e0\u009a\u00018\u0006¢\u0006\u0010\n\u0006\bØ\u0001\u0010\u009c\u0001\u001a\u0006\bÙ\u0001\u0010\u009e\u0001R\u001e\u0010Ú\u0001\u001a\t\u0012\u0004\u0012\u00020\u000e0\u0096\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÚ\u0001\u0010\u0099\u0001R#\u0010Û\u0001\u001a\t\u0012\u0004\u0012\u00020\u000e0\u009a\u00018\u0006¢\u0006\u0010\n\u0006\bÛ\u0001\u0010\u009c\u0001\u001a\u0006\bÛ\u0001\u0010\u009e\u0001R\u001e\u0010Ü\u0001\u001a\t\u0012\u0004\u0012\u00020\u000e0\u0096\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÜ\u0001\u0010\u0099\u0001R#\u0010Ý\u0001\u001a\t\u0012\u0004\u0012\u00020\u000e0\u009a\u00018\u0006¢\u0006\u0010\n\u0006\bÝ\u0001\u0010\u009c\u0001\u001a\u0006\bÞ\u0001\u0010\u009e\u0001R \u0010ß\u0001\u001a\t\u0012\u0004\u0012\u00020\u00140¤\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bß\u0001\u0010¦\u0001R#\u0010à\u0001\u001a\t\u0012\u0004\u0012\u00020\u00140§\u00018\u0006¢\u0006\u0010\n\u0006\bà\u0001\u0010©\u0001\u001a\u0006\bá\u0001\u0010«\u0001R\u0018\u0010ã\u0001\u001a\u00030â\u00018\u0002X\u0082D¢\u0006\b\n\u0006\bã\u0001\u0010ä\u0001R\u0018\u0010å\u0001\u001a\u00030â\u00018\u0002X\u0082D¢\u0006\b\n\u0006\bå\u0001\u0010ä\u0001R\u0019\u0010æ\u0001\u001a\u00020b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bæ\u0001\u0010ç\u0001R7\u0010é\u0001\u001a\t\u0012\u0004\u0012\u00020b0è\u00018\u0000@\u0000X\u0081\u000e¢\u0006\u001f\n\u0006\bé\u0001\u0010ê\u0001\u0012\u0005\bï\u0001\u0010\u0003\u001a\u0006\bë\u0001\u0010ì\u0001\"\u0006\bí\u0001\u0010î\u0001R(\u0010ð\u0001\u001a\u00020E8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bð\u0001\u0010ñ\u0001\u001a\u0006\bò\u0001\u0010ó\u0001\"\u0005\bô\u0001\u0010GR'\u0010õ\u0001\u001a\u00020\u000e8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0006\bõ\u0001\u0010Í\u0001\u001a\u0005\bö\u0001\u0010A\"\u0005\b÷\u0001\u0010#R'\u0010ø\u0001\u001a\u00020\u000e8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0006\bø\u0001\u0010Í\u0001\u001a\u0005\bù\u0001\u0010A\"\u0005\bú\u0001\u0010#R,\u0010ü\u0001\u001a\u0005\u0018\u00010û\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bü\u0001\u0010ý\u0001\u001a\u0006\bþ\u0001\u0010ÿ\u0001\"\u0006\b\u0080\u0002\u0010\u0081\u0002R*\u0010\u0082\u0002\u001a\u0004\u0018\u00010K8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u0082\u0002\u0010\u0083\u0002\u001a\u0006\b\u0084\u0002\u0010\u0085\u0002\"\u0005\b\u0086\u0002\u0010NR*\u0010\u0087\u0002\u001a\u0004\u0018\u0001018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u0087\u0002\u0010\u0088\u0002\u001a\u0006\b\u0089\u0002\u0010\u008a\u0002\"\u0005\b\u008b\u0002\u00104R*\u0010\u008c\u0002\u001a\u0004\u0018\u00010S8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u008c\u0002\u0010\u008d\u0002\u001a\u0006\b\u008e\u0002\u0010\u008f\u0002\"\u0005\b\u0090\u0002\u0010VR*\u0010\u0091\u0002\u001a\u0004\u0018\u00010S8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u0091\u0002\u0010\u008d\u0002\u001a\u0006\b\u0092\u0002\u0010\u008f\u0002\"\u0005\b\u0093\u0002\u0010VR,\u0010\u0095\u0002\u001a\u0005\u0018\u00010\u0094\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0095\u0002\u0010\u0096\u0002\u001a\u0006\b\u0097\u0002\u0010\u0098\u0002\"\u0006\b\u0099\u0002\u0010\u009a\u0002R'\u0010\u009b\u0002\u001a\u00020\u000e8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0006\b\u009b\u0002\u0010Í\u0001\u001a\u0005\b\u009c\u0002\u0010A\"\u0005\b\u009d\u0002\u0010#R'\u0010\u009e\u0002\u001a\u00020\u000e8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0006\b\u009e\u0002\u0010Í\u0001\u001a\u0005\b\u009f\u0002\u0010A\"\u0005\b \u0002\u0010#R\u0019\u0010¡\u0002\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0002\u0010Í\u0001R\u0019\u0010¢\u0002\u001a\u00020b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0002\u0010ç\u0001R\u0019\u0010£\u0002\u001a\u00020b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0002\u0010ç\u0001RD\u0010¤\u0002\u001a\u001e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u0002010rj\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u000201`s8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b¤\u0002\u0010¥\u0002\u001a\u0006\b¦\u0002\u0010§\u0002\"\u0005\b¨\u0002\u0010uR'\u0010©\u0002\u001a\u00020b8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0006\b©\u0002\u0010ç\u0001\u001a\u0005\bª\u0002\u0010g\"\u0005\b«\u0002\u0010eR*\u0010¬\u0002\u001a\u0004\u0018\u00010S8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b¬\u0002\u0010\u008d\u0002\u001a\u0006\b\u00ad\u0002\u0010\u008f\u0002\"\u0005\b®\u0002\u0010VR'\u0010¯\u0002\u001a\u00020\u000e8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0006\b¯\u0002\u0010Í\u0001\u001a\u0005\b°\u0002\u0010A\"\u0005\b±\u0002\u0010#R'\u0010²\u0002\u001a\u00020\u000e8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0006\b²\u0002\u0010Í\u0001\u001a\u0005\b³\u0002\u0010A\"\u0005\b´\u0002\u0010#R'\u0010µ\u0002\u001a\u00020\u000e8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0006\bµ\u0002\u0010Í\u0001\u001a\u0005\b¶\u0002\u0010A\"\u0005\b·\u0002\u0010#R\u001e\u0010¸\u0002\u001a\t\u0012\u0004\u0012\u00020\u000e0¤\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¸\u0002\u0010¦\u0001R#\u0010¹\u0002\u001a\t\u0012\u0004\u0012\u00020\u000e0¤\u00018\u0006¢\u0006\u0010\n\u0006\b¹\u0002\u0010¦\u0001\u001a\u0006\bº\u0002\u0010»\u0002R \u0010¼\u0002\u001a\t\u0012\u0004\u0012\u00020\u000e0¤\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¼\u0002\u0010¦\u0001R#\u0010½\u0002\u001a\t\u0012\u0004\u0012\u00020\u000e0§\u00018\u0006¢\u0006\u0010\n\u0006\b½\u0002\u0010©\u0001\u001a\u0006\b¾\u0002\u0010«\u0001R<\u0010¿\u0002\u001a%\u0012 \u0012\u001e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u0002010rj\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u000201`s0¤\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0002\u0010¦\u0001R?\u0010À\u0002\u001a%\u0012 \u0012\u001e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u0002010rj\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u000201`s0§\u00018\u0006¢\u0006\u0010\n\u0006\bÀ\u0002\u0010©\u0001\u001a\u0006\bÁ\u0002\u0010«\u0001R\u001e\u0010Â\u0002\u001a\t\u0012\u0004\u0012\u0002010¤\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÂ\u0002\u0010¦\u0001R#\u0010Ã\u0002\u001a\t\u0012\u0004\u0012\u0002010§\u00018\u0006¢\u0006\u0010\n\u0006\bÃ\u0002\u0010©\u0001\u001a\u0006\bÄ\u0002\u0010«\u0001R\u001e\u0010Å\u0002\u001a\t\u0012\u0004\u0012\u00020\u000e0¤\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÅ\u0002\u0010¦\u0001R#\u0010Æ\u0002\u001a\t\u0012\u0004\u0012\u00020\u000e0§\u00018\u0006¢\u0006\u0010\n\u0006\bÆ\u0002\u0010©\u0001\u001a\u0006\bÇ\u0002\u0010«\u0001R\u001e\u0010È\u0002\u001a\t\u0012\u0004\u0012\u00020\u000e0¤\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÈ\u0002\u0010¦\u0001R#\u0010É\u0002\u001a\t\u0012\u0004\u0012\u00020\u000e0§\u00018\u0006¢\u0006\u0010\n\u0006\bÉ\u0002\u0010©\u0001\u001a\u0006\bÊ\u0002\u0010«\u0001R!\u0010Ë\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0089\u00010\u0096\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bË\u0002\u0010\u0099\u0001R&\u0010Ì\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0089\u00010\u009a\u00018\u0006¢\u0006\u0010\n\u0006\bÌ\u0002\u0010\u009c\u0001\u001a\u0006\bÍ\u0002\u0010\u009e\u0001R\u001e\u0010Î\u0002\u001a\t\u0012\u0004\u0012\u00020\u000e0\u0096\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÎ\u0002\u0010\u0099\u0001R#\u0010Ï\u0002\u001a\t\u0012\u0004\u0012\u00020\u000e0\u009a\u00018\u0006¢\u0006\u0010\n\u0006\bÏ\u0002\u0010\u009c\u0001\u001a\u0006\bÏ\u0002\u0010\u009e\u0001R\u001e\u0010Ð\u0002\u001a\t\u0012\u0004\u0012\u00020\u000e0¤\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÐ\u0002\u0010¦\u0001R#\u0010Ñ\u0002\u001a\t\u0012\u0004\u0012\u00020\u000e0§\u00018\u0006¢\u0006\u0010\n\u0006\bÑ\u0002\u0010©\u0001\u001a\u0006\bÑ\u0002\u0010«\u0001R\u001e\u0010Ò\u0002\u001a\t\u0012\u0004\u0012\u00020\u000e0¤\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÒ\u0002\u0010¦\u0001R#\u0010Ó\u0002\u001a\t\u0012\u0004\u0012\u00020\u000e0§\u00018\u0006¢\u0006\u0010\n\u0006\bÓ\u0002\u0010©\u0001\u001a\u0006\bÓ\u0002\u0010«\u0001R\u001e\u0010Ô\u0002\u001a\t\u0012\u0004\u0012\u00020\u000e0¤\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÔ\u0002\u0010¦\u0001R#\u0010Õ\u0002\u001a\t\u0012\u0004\u0012\u00020\u000e0§\u00018\u0006¢\u0006\u0010\n\u0006\bÕ\u0002\u0010©\u0001\u001a\u0006\bÕ\u0002\u0010«\u0001R'\u0010\u0085\u0001\u001a\u00020\u000e8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0006\b\u0085\u0001\u0010Í\u0001\u001a\u0005\bÖ\u0002\u0010A\"\u0005\b×\u0002\u0010#R\u001e\u0010Ø\u0002\u001a\t\u0012\u0004\u0012\u00020\u000e0¤\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bØ\u0002\u0010¦\u0001R#\u0010Ù\u0002\u001a\t\u0012\u0004\u0012\u00020\u000e0§\u00018\u0006¢\u0006\u0010\n\u0006\bÙ\u0002\u0010©\u0001\u001a\u0006\bÚ\u0002\u0010«\u0001¨\u0006Û\u0002"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentEventSharedViewModel;", "Landroidx/lifecycle/Q5YIo;", "<init>", "()V", "Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;", "uiDataModel", "", "updateUiData", "(Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;)V", "Lnet/one97/paytm/postpaymentsdk/share/model/ShareReceipt;", "shareReceiptData", "updateShareReceiptData", "(Lnet/one97/paytm/postpaymentsdk/share/model/ShareReceipt;)V", "Lkotlin/Pair;", "", "", "data", "updateCTABalance$PaytmPps_release", "(Lkotlin/Pair;)V", "updateCTABalance", "LZk/LNd998w;", "state", "changeBalanceState", "(LZk/LNd998w;)V", "Lnet/one97/paytm/postpaymentsdk/model/CTA;", "cta", "checkBalanceCTAClicked", "(Lnet/one97/paytm/postpaymentsdk/model/CTA;)V", "ctaClicked$PaytmPps_release", "ctaClicked", "LZk/Bv3FS;", "updatePollingTimerStatus", "(LZk/Bv3FS;)V", "status", "updateSuccessAnimationStatus$PaytmPps_release", "(Z)V", "updateSuccessAnimationStatus", "emitScreenshotDetected", "isClicked", "helpIconClicked", "backIconClicked", "doneIconClicked", "showBottomSheet$PaytmPps_release", "showBottomSheet", "showConversionDetailsSheet$PaytmPps_release", "showConversionDetailsSheet", "onConversionDetailsSheetDismissed$PaytmPps_release", "onConversionDetailsSheetDismissed", "showBottomActionMenuSheet", "", "text", "copyTextToClipBoard", "(Ljava/lang/String;)V", "isPredefined", "setPredefinedTxnIdFlow", "shouldShowSuccessAnimation$PaytmPps_release", "(Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;)Z", "shouldShowSuccessAnimation", "updateSuccessActionPlayed$PaytmPps_release", "updateSuccessActionPlayed", "updateFullSuccessAnimPlayed$PaytmPps_release", "updateFullSuccessAnimPlayed", "sharedCtaClicked$PaytmPps_release", "sharedCtaClicked", "isValidateCTAClick$PaytmPps_release", "()Z", "isValidateCTAClick", "isValidateCTAClickTwoSecond$PaytmPps_release", "isValidateCTAClickTwoSecond", "Lnet/one97/paytm/postpaymentsdk/model/enum/RocketAnimationStatus;", "updateRibbonAnimationStatus$PaytmPps_release", "(Lnet/one97/paytm/postpaymentsdk/model/enum/RocketAnimationStatus;)V", "updateRibbonAnimationStatus", "updateLastTxnStatus$PaytmPps_release", "updateLastTxnStatus", "Landroid/text/SpannableString;", "ss", "saveBankInstrumentDesSpannable$PaytmPps_release", "(Landroid/text/SpannableString;)V", "saveBankInstrumentDesSpannable", "str", "saveBankInstrumentDesString$PaytmPps_release", "saveBankInstrumentDesString", "Landroid/graphics/drawable/Drawable;", "drawable", "savePayeeDrawable$PaytmPps_release", "(Landroid/graphics/drawable/Drawable;)V", "savePayeeDrawable", "savepcLogoDrawable$PaytmPps_release", "savepcLogoDrawable", "saveLiteMoneyCTADrawable$PaytmPps_release", "saveLiteMoneyCTADrawable", "clearData$PaytmPps_release", "clearData", "updateShowTickAnimation$PaytmPps_release", "updateShowTickAnimation", "updateHasUpdateUiMethodCalledFromEndAnim$PaytmPps_release", "updateHasUpdateUiMethodCalledFromEndAnim", "", PaytmDbTables$EventLogColumns.COLUMN_TIME, "updateTxnStartTime", "(J)V", "getTxnStartTime$PaytmPps_release", "()J", "getTxnStartTime", "updateTxnTerminalTime", "getTxnTerminalTime$PaytmPps_release", "getTxnTerminalTime", "toShow", "updateBottomLogoVisibility$PaytmPps_release", "updateBottomLogoVisibility", "isUpdated", "updatePaddingForNavBar$PaytmPps_release", "updatePaddingForNavBar", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "updateCashBackData", "(Ljava/util/HashMap;)V", "deepLink", "cashBackDeepLinkRedirection$PaytmPps_release", "cashBackDeepLinkRedirection", "updateSuccessAnimationPlayTime", "message", "triggerPrimaryCardV2RenderedEvent", "isPlaying", "updateRiveAnimationPlaying$PaytmPps_release", "updateRiveAnimationPlaying", "onRiveProcessingDismissed$PaytmPps_release", "onRiveProcessingDismissed", "notifyRiveAnimationCompleted$PaytmPps_release", "notifyRiveAnimationCompleted", "resetRiveSuccessAnimationCompleted$PaytmPps_release", "resetRiveSuccessAnimationCompleted", "hasRiveSuccessAnimationCompleted", "uiData", "canApplySilentSuccessEnrich$PaytmPps_release", "canApplySilentSuccessEnrich", "LZk/HicDZW;", "updateStickyHeaderData", "(LZk/HicDZW;)V", "isAnimating", "updateStickyAnimationState", "isShowing", "updateStickyHeaderState$PaytmPps_release", "updateStickyHeaderState", "updateScratchPluginState$PaytmPps_release", "updateScratchPluginState", "updateProcessingAnimPlayingState$PaytmPps_release", "updateProcessingAnimPlayingState", "requestOpenNotificationAlertBS", "Lkotlinx/coroutines/flow/ItX6BnZf;", "LZk/JQAVH;", "_postTxnUIData", "Lkotlinx/coroutines/flow/ItX6BnZf;", "Lkotlinx/coroutines/flow/CWlPQz9u;", "postTxnUIData", "Lkotlinx/coroutines/flow/CWlPQz9u;", "getPostTxnUIData", "()Lkotlinx/coroutines/flow/CWlPQz9u;", "value", "latestPostTxnUiData", "Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;", "getLatestPostTxnUiData", "()Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;", "Lkotlinx/coroutines/flow/AliKj1I;", "_silentEnrichEvent", "Lkotlinx/coroutines/flow/AliKj1I;", "Lkotlinx/coroutines/flow/Qq2TyU2J;", "silentEnrichEvent", "Lkotlinx/coroutines/flow/Qq2TyU2J;", "getSilentEnrichEvent", "()Lkotlinx/coroutines/flow/Qq2TyU2J;", "Landroidx/lifecycle/AfGFIA;", "_shareReceiptData", "Landroidx/lifecycle/AfGFIA;", "Landroidx/lifecycle/ZKBAd;", "Landroidx/lifecycle/ZKBAd;", "getShareReceiptData", "()Landroidx/lifecycle/ZKBAd;", "_successLvAnimationStatus", "successLvAnimationStatus", "getSuccessLvAnimationStatus", "_ctaClicked", "getCtaClicked", "_shareCTAClicked", "shareCTAClicked", "getShareCTAClicked", "_timerAndProgressBarFlow", "timerAndProgressBarFlow", "getTimerAndProgressBarFlow", "_checkBalanceCTAClicked", "getCheckBalanceCTAClicked", "_helpIconClicked", "getHelpIconClicked", "_backIconClicked", "getBackIconClicked", "_doneIconClicked", "getDoneIconClicked", "_bottomSheetStatus", "bottomSheetStatus", "getBottomSheetStatus", "_conversionDetailsSheetStatus", "conversionDetailsSheetStatus", "getConversionDetailsSheetStatus", "isConversionDetailsSheetOpen", "Z", "_bottomActionMenuSheetStatus", "bottomActionMenuSheetStatus", "getBottomActionMenuSheetStatus", "_arrowTurnedDown", "arrowTurnedDown", "getArrowTurnedDown", "_copiedText", "copiedText", "getCopiedText", "_inviteIconClicked", "inviteIconClicked", "getInviteIconClicked", "_isPredefinedTxnIdFlow", "isPredefinedTxnIdFlow", "_showTickAnimation", "showTickAnimation", "getShowTickAnimation", "_balanceState", "balanceState", "getBalanceState", "", p497q7.SFMiYa.AUTOMATIC_INTERVAL, "I", "intervalTwoSecond", "lastClickTime", "J", "Lkotlin/Function0;", "currentTimeMillis", "Lkotlin/jvm/functions/Function0;", "getCurrentTimeMillis$PaytmPps_release", "()Lkotlin/jvm/functions/Function0;", "setCurrentTimeMillis$PaytmPps_release", "(Lkotlin/jvm/functions/Function0;)V", "getCurrentTimeMillis$PaytmPps_release$annotations", "hasRibbonAnimationPlayed", "Lnet/one97/paytm/postpaymentsdk/model/enum/RocketAnimationStatus;", "getHasRibbonAnimationPlayed$PaytmPps_release", "()Lnet/one97/paytm/postpaymentsdk/model/enum/RocketAnimationStatus;", "setHasRibbonAnimationPlayed$PaytmPps_release", "hasSuccessActionPlayed", "getHasSuccessActionPlayed$PaytmPps_release", "setHasSuccessActionPlayed$PaytmPps_release", "hasFullSuccessAnimPlayed", "getHasFullSuccessAnimPlayed$PaytmPps_release", "setHasFullSuccessAnimPlayed$PaytmPps_release", "Lnet/one97/paytm/postpaymentsdk/model/enum/TransactionStatus;", "lastTxnStatus", "Lnet/one97/paytm/postpaymentsdk/model/enum/TransactionStatus;", "getLastTxnStatus$PaytmPps_release", "()Lnet/one97/paytm/postpaymentsdk/model/enum/TransactionStatus;", "setLastTxnStatus$PaytmPps_release", "(Lnet/one97/paytm/postpaymentsdk/model/enum/TransactionStatus;)V", "bankInstrumentDesSpannable", "Landroid/text/SpannableString;", "getBankInstrumentDesSpannable$PaytmPps_release", "()Landroid/text/SpannableString;", "setBankInstrumentDesSpannable$PaytmPps_release", "bankInstrumentDesString", "Ljava/lang/String;", "getBankInstrumentDesString$PaytmPps_release", "()Ljava/lang/String;", "setBankInstrumentDesString$PaytmPps_release", "payeeDrawable", "Landroid/graphics/drawable/Drawable;", "getPayeeDrawable$PaytmPps_release", "()Landroid/graphics/drawable/Drawable;", "setPayeeDrawable$PaytmPps_release", "liteMoneyCtaLogoDrawable", "getLiteMoneyCtaLogoDrawable$PaytmPps_release", "setLiteMoneyCtaLogoDrawable$PaytmPps_release", "Landroid/view/View;", "lottieViewLocation", "Landroid/view/View;", "getLottieViewLocation$PaytmPps_release", "()Landroid/view/View;", "setLottieViewLocation$PaytmPps_release", "(Landroid/view/View;)V", "hasUpdateUiMethodCalledFromEndAnim", "getHasUpdateUiMethodCalledFromEndAnim$PaytmPps_release", "setHasUpdateUiMethodCalledFromEndAnim$PaytmPps_release", "isRiveAnimationPlaying", "isRiveAnimationPlaying$PaytmPps_release", "setRiveAnimationPlaying$PaytmPps_release", "verdictRiveRunActive", "txnStartTime", "txnTerminalTime", "cashBackdata", "Ljava/util/HashMap;", "getCashBackdata$PaytmPps_release", "()Ljava/util/HashMap;", "setCashBackdata$PaytmPps_release", "successAnimationPlayTime", "getSuccessAnimationPlayTime$PaytmPps_release", "setSuccessAnimationPlayTime$PaytmPps_release", "pcLogoDrawable", "getPcLogoDrawable$PaytmPps_release", "setPcLogoDrawable$PaytmPps_release", "isManualCtaClicked", "isManualCtaClicked$PaytmPps_release", "setManualCtaClicked$PaytmPps_release", "hasOpenedNotificationAlertBS", "getHasOpenedNotificationAlertBS$PaytmPps_release", "setHasOpenedNotificationAlertBS$PaytmPps_release", "isEnableCollapseBar", "isEnableCollapseBar$PaytmPps_release", "setEnableCollapseBar$PaytmPps_release", "_showBottomLogosLayout", "showBottomLogosLayout", "getShowBottomLogosLayout", "()Lkotlinx/coroutines/flow/AliKj1I;", "_updateNavFooterLayout", "updateNavFooterLayout", "getUpdateNavFooterLayout", "_cashbackPointsData", "cashbackPointsData", "getCashbackPointsData", "_cashBackStripClicked", "cashBackStripClicked", "getCashBackStripClicked", "_screenshotDetected", "screenshotDetected", "getScreenshotDetected", "_primaryCardV2RenderedEvent", "primaryCardV2RenderedEvent", "getPrimaryCardV2RenderedEvent", "_stickyHeaderData", "stickyHeaderData", "getStickyHeaderData", "_isStickyAnimating", "isStickyAnimating", "_isStickyHeaderShowing", "isStickyHeaderShowing", "_isScratchPluginViewReady", "isScratchPluginViewReady", "_isProcessingAnimPlaying", "isProcessingAnimPlaying", "getHasRiveSuccessAnimationCompleted$PaytmPps_release", "setHasRiveSuccessAnimationCompleted$PaytmPps_release", "_openNotificationAlertBS", "openNotificationAlertBS", "getOpenNotificationAlertBS", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class PostPaymentEventSharedViewModel extends Q5YIo {
    public static final int $stable = 8;
    private final ItX6BnZf _arrowTurnedDown;
    private final kotlinx.coroutines.flow.AliKj1I _backIconClicked;
    private kotlinx.coroutines.flow.AliKj1I _balanceState;
    private final kotlinx.coroutines.flow.AliKj1I _bottomActionMenuSheetStatus;
    private final kotlinx.coroutines.flow.AliKj1I _bottomSheetStatus;
    private final kotlinx.coroutines.flow.AliKj1I _cashBackStripClicked;
    private kotlinx.coroutines.flow.AliKj1I _cashbackPointsData;
    private final kotlinx.coroutines.flow.AliKj1I _checkBalanceCTAClicked;
    private final kotlinx.coroutines.flow.AliKj1I _conversionDetailsSheetStatus;
    private final kotlinx.coroutines.flow.AliKj1I _copiedText;
    private final kotlinx.coroutines.flow.AliKj1I _ctaClicked;
    private final ItX6BnZf _doneIconClicked;
    private final kotlinx.coroutines.flow.AliKj1I _helpIconClicked;
    private final ItX6BnZf _inviteIconClicked;
    private final ItX6BnZf _isPredefinedTxnIdFlow;
    private final kotlinx.coroutines.flow.AliKj1I _isProcessingAnimPlaying;
    private final kotlinx.coroutines.flow.AliKj1I _isScratchPluginViewReady;
    private final ItX6BnZf _isStickyAnimating;
    private final kotlinx.coroutines.flow.AliKj1I _isStickyHeaderShowing;
    private final kotlinx.coroutines.flow.AliKj1I _openNotificationAlertBS;
    private final ItX6BnZf _postTxnUIData;
    private final kotlinx.coroutines.flow.AliKj1I _primaryCardV2RenderedEvent;
    private final kotlinx.coroutines.flow.AliKj1I _screenshotDetected;
    private final kotlinx.coroutines.flow.AliKj1I _shareCTAClicked;
    private final AfGFIA _shareReceiptData;
    private final kotlinx.coroutines.flow.AliKj1I _showBottomLogosLayout;
    private final ItX6BnZf _showTickAnimation;
    private final kotlinx.coroutines.flow.AliKj1I _silentEnrichEvent;
    private final ItX6BnZf _stickyHeaderData;
    private final ItX6BnZf _successLvAnimationStatus;
    private final ItX6BnZf _timerAndProgressBarFlow;
    private kotlinx.coroutines.flow.AliKj1I _updateNavFooterLayout;
    private final CWlPQz9u arrowTurnedDown;
    private final Qq2TyU2J backIconClicked;
    private final Qq2TyU2J balanceState;
    private SpannableString bankInstrumentDesSpannable;
    private String bankInstrumentDesString;
    private final Qq2TyU2J bottomActionMenuSheetStatus;
    private final Qq2TyU2J bottomSheetStatus;
    private final Qq2TyU2J cashBackStripClicked;
    private HashMap<String, String> cashBackdata;
    private final Qq2TyU2J cashbackPointsData;
    private final Qq2TyU2J checkBalanceCTAClicked;
    private final Qq2TyU2J conversionDetailsSheetStatus;
    private final Qq2TyU2J copiedText;
    private final Qq2TyU2J ctaClicked;
    private Function0<Long> currentTimeMillis;
    private final CWlPQz9u doneIconClicked;
    private boolean hasFullSuccessAnimPlayed;
    private boolean hasOpenedNotificationAlertBS;
    private RocketAnimationStatus hasRibbonAnimationPlayed;
    private boolean hasRiveSuccessAnimationCompleted;
    private boolean hasSuccessActionPlayed;
    private boolean hasUpdateUiMethodCalledFromEndAnim;
    private final Qq2TyU2J helpIconClicked;
    private final int interval;
    private final int intervalTwoSecond;
    private final CWlPQz9u inviteIconClicked;
    private volatile boolean isConversionDetailsSheetOpen;
    private boolean isEnableCollapseBar;
    private boolean isManualCtaClicked;
    private final CWlPQz9u isPredefinedTxnIdFlow;
    private final Qq2TyU2J isProcessingAnimPlaying;
    private boolean isRiveAnimationPlaying;
    private final Qq2TyU2J isScratchPluginViewReady;
    private final CWlPQz9u isStickyAnimating;
    private final Qq2TyU2J isStickyHeaderShowing;
    private long lastClickTime;
    private TransactionStatus lastTxnStatus;
    private volatile PostPaymentTransactionUIDataModel latestPostTxnUiData;
    private Drawable liteMoneyCtaLogoDrawable;
    private View lottieViewLocation;
    private final Qq2TyU2J openNotificationAlertBS;
    private Drawable payeeDrawable;
    private Drawable pcLogoDrawable;
    private final CWlPQz9u postTxnUIData;
    private final Qq2TyU2J primaryCardV2RenderedEvent;
    private final Qq2TyU2J screenshotDetected;
    private final Qq2TyU2J shareCTAClicked;
    private final ZKBAd shareReceiptData;
    private final kotlinx.coroutines.flow.AliKj1I showBottomLogosLayout;
    private final CWlPQz9u showTickAnimation;
    private final Qq2TyU2J silentEnrichEvent;
    private final CWlPQz9u stickyHeaderData;
    private long successAnimationPlayTime;
    private final CWlPQz9u successLvAnimationStatus;
    private final CWlPQz9u timerAndProgressBarFlow;
    private long txnStartTime;
    private long txnTerminalTime;
    private final Qq2TyU2J updateNavFooterLayout;
    private boolean verdictRiveRunActive;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ String $deepLink;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String str, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$deepLink = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PostPaymentEventSharedViewModel.this.new AAnYcst(this.$deepLink, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.AliKj1I aliKj1I = PostPaymentEventSharedViewModel.this._cashBackStripClicked;
                String str = this.$deepLink;
                this.label = 1;
                if (aliKj1I.emit(str, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AXWzg4r extends SuspendLambda implements Function2 {
        final /* synthetic */ Zk.Bv3FS $state;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AXWzg4r(Zk.Bv3FS bv3FS, Continuation<? super AXWzg4r> continuation) {
            super(2, continuation);
            this.$state = bv3FS;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PostPaymentEventSharedViewModel.this.new AXWzg4r(this.$state, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ItX6BnZf itX6BnZf = PostPaymentEventSharedViewModel.this._timerAndProgressBarFlow;
                Zk.Bv3FS bv3FS = this.$state;
                this.label = 1;
                if (itX6BnZf.emit(bv3FS, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AXWzg4r) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AliKj1I extends SuspendLambda implements Function2 {
        final /* synthetic */ PostPaymentTransactionUIDataModel $uiDataModel;
        int label;
        final /* synthetic */ PostPaymentEventSharedViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AliKj1I(PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel, PostPaymentEventSharedViewModel postPaymentEventSharedViewModel, Continuation<? super AliKj1I> continuation) {
            super(2, continuation);
            this.$uiDataModel = postPaymentTransactionUIDataModel;
            this.this$0 = postPaymentEventSharedViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AliKj1I(this.$uiDataModel, this.this$0, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0057, code lost:
        
            if (r7.emit(r1, r6) == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0086, code lost:
        
            if (r7.emit(r1, r6) == r0) goto L19;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1f
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                kotlin.ResultKt.throwOnFailure(r7)
                goto L89
            L13:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1b:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L5a
            L1f:
                kotlin.ResultKt.throwOnFailure(r7)
                net.one97.paytm.postpaymentsdk.util.GMtmhHQ r7 = net.one97.paytm.postpaymentsdk.util.GMtmhHQ.eszJ2B0a
                net.one97.paytm.postpaymentsdk.model.PostPaymentTransactionUIDataModel r1 = r6.$uiDataModel
                r7.eszJ2B0a(r1)
                net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentEventSharedViewModel r7 = r6.this$0
                net.one97.paytm.postpaymentsdk.model.PostPaymentTransactionUIDataModel r1 = r6.$uiDataModel
                boolean r7 = r7.canApplySilentSuccessEnrich$PaytmPps_release(r1)
                if (r7 == 0) goto L5d
                net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentEventSharedViewModel r7 = r6.this$0
                net.one97.paytm.postpaymentsdk.model.PostPaymentTransactionUIDataModel r1 = r6.$uiDataModel
                net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentEventSharedViewModel.access$setLatestPostTxnUiData$p(r7, r1)
                net.one97.paytm.postpaymentsdk.util.AliKj1I r7 = net.one97.paytm.postpaymentsdk.util.AliKj1I.eszJ2B0a
                net.one97.paytm.postpaymentsdk.model.PostPaymentTransactionUIDataModel r1 = r6.$uiDataModel
                net.one97.paytm.postpaymentsdk.util.AliKj1I$MY3jR r2 = net.one97.paytm.postpaymentsdk.util.AliKj1I.MY3jR.SILENT_ENRICH
                net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentEventSharedViewModel r4 = r6.this$0
                boolean r4 = r4.getIsRiveAnimationPlaying()
                r7.eLbhX59K(r1, r2, r4)
                net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentEventSharedViewModel r7 = r6.this$0
                kotlinx.coroutines.flow.AliKj1I r7 = net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentEventSharedViewModel.access$get_silentEnrichEvent$p(r7)
                net.one97.paytm.postpaymentsdk.model.PostPaymentTransactionUIDataModel r1 = r6.$uiDataModel
                r6.label = r3
                java.lang.Object r7 = r7.emit(r1, r6)
                if (r7 != r0) goto L5a
                goto L88
            L5a:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            L5d:
                net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentEventSharedViewModel r7 = r6.this$0
                net.one97.paytm.postpaymentsdk.model.PostPaymentTransactionUIDataModel r1 = r6.$uiDataModel
                net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentEventSharedViewModel.access$setLatestPostTxnUiData$p(r7, r1)
                net.one97.paytm.postpaymentsdk.util.AliKj1I r7 = net.one97.paytm.postpaymentsdk.util.AliKj1I.eszJ2B0a
                net.one97.paytm.postpaymentsdk.model.PostPaymentTransactionUIDataModel r1 = r6.$uiDataModel
                net.one97.paytm.postpaymentsdk.util.AliKj1I$MY3jR r4 = net.one97.paytm.postpaymentsdk.util.AliKj1I.MY3jR.UPDATE_UI_DATA
                net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentEventSharedViewModel r5 = r6.this$0
                boolean r5 = r5.getIsRiveAnimationPlaying()
                r7.eLbhX59K(r1, r4, r5)
                net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentEventSharedViewModel r7 = r6.this$0
                kotlinx.coroutines.flow.ItX6BnZf r7 = net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentEventSharedViewModel.access$get_postTxnUIData$p(r7)
                Zk.JQAVH$MY3jR r1 = new Zk.JQAVH$MY3jR
                net.one97.paytm.postpaymentsdk.model.PostPaymentTransactionUIDataModel r4 = r6.$uiDataModel
                r1.<init>(r4)
                r6.label = r2
                java.lang.Object r7 = r7.emit(r1, r6)
                if (r7 != r0) goto L89
            L88:
                return r0
            L89:
                net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentEventSharedViewModel r7 = r6.this$0
                net.one97.paytm.postpaymentsdk.model.PostPaymentTransactionUIDataModel r0 = r6.$uiDataModel
                boolean r7 = r7.shouldShowSuccessAnimation$PaytmPps_release(r0)
                if (r7 == 0) goto La0
                net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentEventSharedViewModel r7 = r6.this$0
                boolean r7 = r7.getHasSuccessActionPlayed()
                if (r7 != 0) goto La0
                net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentEventSharedViewModel r7 = r6.this$0
                r7.updateSuccessAnimationStatus$PaytmPps_release(r3)
            La0:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentEventSharedViewModel.AliKj1I.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AliKj1I) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $status;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Bv3FS(boolean z10, Continuation<? super Bv3FS> continuation) {
            super(2, continuation);
            this.$status = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PostPaymentEventSharedViewModel.this.new Bv3FS(this.$status, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                PostPaymentEventSharedViewModel.this.setManualCtaClicked$PaytmPps_release(this.$status);
                kotlinx.coroutines.flow.AliKj1I aliKj1I = PostPaymentEventSharedViewModel.this._bottomActionMenuSheetStatus;
                Boolean boolBoxBoolean = Boxing.boxBoolean(this.$status);
                this.label = 1;
                if (aliKj1I.emit(boolBoxBoolean, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Bv3FS) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        int label;

        public GU39Hcg(Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PostPaymentEventSharedViewModel.this.new GU39Hcg(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.AliKj1I aliKj1I = PostPaymentEventSharedViewModel.this._screenshotDetected;
                Boolean boolBoxBoolean = Boxing.boxBoolean(true);
                this.label = 1;
                if (aliKj1I.emit(boolBoxBoolean, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Gyx10a extends SuspendLambda implements Function2 {
        final /* synthetic */ Pair<Boolean, Double> $data;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Gyx10a(Pair<Boolean, Double> pair, Continuation<? super Gyx10a> continuation) {
            super(2, continuation);
            this.$data = pair;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PostPaymentEventSharedViewModel.this.new Gyx10a(this.$data, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Gyx10a) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException(AKXHYEfN.MvpYTatB);
                }
            } else {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.AliKj1I aliKj1I = PostPaymentEventSharedViewModel.this._checkBalanceCTAClicked;
                Pair<Boolean, Double> pair = this.$data;
                this.label = 1;
                if (aliKj1I.emit(pair, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class H8UuVVi extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $status;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public H8UuVVi(boolean z10, Continuation<? super H8UuVVi> continuation) {
            super(2, continuation);
            this.$status = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PostPaymentEventSharedViewModel.this.new H8UuVVi(this.$status, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ItX6BnZf itX6BnZf = PostPaymentEventSharedViewModel.this._showTickAnimation;
                Boolean boolBoxBoolean = Boxing.boxBoolean(this.$status);
                this.label = 1;
                if (itX6BnZf.emit(boolBoxBoolean, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((H8UuVVi) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isClicked;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(boolean z10, Continuation<? super HicDZW> continuation) {
            super(2, continuation);
            this.$isClicked = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PostPaymentEventSharedViewModel.this.new HicDZW(this.$isClicked, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                PostPaymentEventSharedViewModel.this.setManualCtaClicked$PaytmPps_release(true);
                kotlinx.coroutines.flow.AliKj1I aliKj1I = PostPaymentEventSharedViewModel.this._helpIconClicked;
                Boolean boolBoxBoolean = Boxing.boxBoolean(this.$isClicked);
                this.label = 1;
                if (aliKj1I.emit(boolBoxBoolean, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class IMpOqqn extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isShowing;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IMpOqqn(boolean z10, Continuation<? super IMpOqqn> continuation) {
            super(2, continuation);
            this.$isShowing = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PostPaymentEventSharedViewModel.this.new IMpOqqn(this.$isShowing, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.AliKj1I aliKj1I = PostPaymentEventSharedViewModel.this._isStickyHeaderShowing;
                Boolean boolBoxBoolean = Boxing.boxBoolean(this.$isShowing);
                this.label = 1;
                if (aliKj1I.emit(boolBoxBoolean, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((IMpOqqn) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        int label;

        public JQAVH(Continuation<? super JQAVH> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PostPaymentEventSharedViewModel.this.new JQAVH(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.AliKj1I aliKj1I = PostPaymentEventSharedViewModel.this._openNotificationAlertBS;
                Boolean boolBoxBoolean = Boxing.boxBoolean(true);
                this.label = 1;
                if (aliKj1I.emit(boolBoxBoolean, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((JQAVH) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Jg4Z0Io9 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isShowing;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Jg4Z0Io9(boolean z10, Continuation<? super Jg4Z0Io9> continuation) {
            super(2, continuation);
            this.$isShowing = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PostPaymentEventSharedViewModel.this.new Jg4Z0Io9(this.$isShowing, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.AliKj1I aliKj1I = PostPaymentEventSharedViewModel.this._isScratchPluginViewReady;
                Boolean boolBoxBoolean = Boxing.boxBoolean(this.$isShowing);
                this.label = 1;
                if (aliKj1I.emit(boolBoxBoolean, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Jg4Z0Io9) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JmXmcSi extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isPlaying;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JmXmcSi(boolean z10, Continuation<? super JmXmcSi> continuation) {
            super(2, continuation);
            this.$isPlaying = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PostPaymentEventSharedViewModel.this.new JmXmcSi(this.$isPlaying, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.AliKj1I aliKj1I = PostPaymentEventSharedViewModel.this._isProcessingAnimPlaying;
                Boolean boolBoxBoolean = Boxing.boxBoolean(this.$isPlaying);
                this.label = 1;
                if (aliKj1I.emit(boolBoxBoolean, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((JmXmcSi) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ CTA $cta;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(CTA cta, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$cta = cta;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PostPaymentEventSharedViewModel.this.new LNd998w(this.$cta, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.AliKj1I aliKj1I = PostPaymentEventSharedViewModel.this._ctaClicked;
                CTA cta = this.$cta;
                this.label = 1;
                if (aliKj1I.emit(cta, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LksRT6 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isAnimating;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LksRT6(boolean z10, Continuation<? super LksRT6> continuation) {
            super(2, continuation);
            this.$isAnimating = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PostPaymentEventSharedViewModel.this.new LksRT6(this.$isAnimating, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ItX6BnZf itX6BnZf = PostPaymentEventSharedViewModel.this._isStickyAnimating;
                Boolean boolBoxBoolean = Boxing.boxBoolean(this.$isAnimating);
                this.label = 1;
                if (itX6BnZf.emit(boolBoxBoolean, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LksRT6) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends SuspendLambda implements Function2 {
        final /* synthetic */ CTA $cta;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Lx1jI(CTA cta, Continuation<? super Lx1jI> continuation) {
            super(2, continuation);
            this.$cta = cta;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PostPaymentEventSharedViewModel.this.new Lx1jI(this.$cta, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.AliKj1I aliKj1I = PostPaymentEventSharedViewModel.this._shareCTAClicked;
                CTA cta = this.$cta;
                this.label = 1;
                if (aliKj1I.emit(cta, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Lx1jI) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isClicked;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(boolean z10, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$isClicked = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PostPaymentEventSharedViewModel.this.new MY3jR(this.$isClicked, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                PostPaymentEventSharedViewModel.this.setManualCtaClicked$PaytmPps_release(true);
                kotlinx.coroutines.flow.AliKj1I aliKj1I = PostPaymentEventSharedViewModel.this._backIconClicked;
                Boolean boolBoxBoolean = Boxing.boxBoolean(this.$isClicked);
                this.label = 1;
                if (aliKj1I.emit(boolBoxBoolean, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ String $text;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(String str, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$text = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PostPaymentEventSharedViewModel.this.new N1vNRFSd(this.$text, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.AliKj1I aliKj1I = PostPaymentEventSharedViewModel.this._copiedText;
                String str = this.$text;
                this.label = 1;
                if (aliKj1I.emit(str, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class NUIvmoc extends SuspendLambda implements Function2 {
        final /* synthetic */ HashMap<String, String> $data;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NUIvmoc(HashMap<String, String> map, Continuation<? super NUIvmoc> continuation) {
            super(2, continuation);
            this.$data = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PostPaymentEventSharedViewModel.this.new NUIvmoc(this.$data, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.AliKj1I aliKj1I = PostPaymentEventSharedViewModel.this._cashbackPointsData;
                HashMap<String, String> map = this.$data;
                this.label = 1;
                if (aliKj1I.emit(map, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((NUIvmoc) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class O5Z56VT6 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isUpdated;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public O5Z56VT6(boolean z10, Continuation<? super O5Z56VT6> continuation) {
            super(2, continuation);
            this.$isUpdated = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PostPaymentEventSharedViewModel.this.new O5Z56VT6(this.$isUpdated, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.AliKj1I aliKj1I = PostPaymentEventSharedViewModel.this._updateNavFooterLayout;
                Boolean boolBoxBoolean = Boxing.boxBoolean(this.$isUpdated);
                this.label = 1;
                if (aliKj1I.emit(boolBoxBoolean, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((O5Z56VT6) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class PGzD6265 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $status;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PGzD6265(boolean z10, Continuation<? super PGzD6265> continuation) {
            super(2, continuation);
            this.$status = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PostPaymentEventSharedViewModel.this.new PGzD6265(this.$status, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ItX6BnZf itX6BnZf = PostPaymentEventSharedViewModel.this._successLvAnimationStatus;
                Boolean boolBoxBoolean = Boxing.boxBoolean(this.$status);
                this.label = 1;
                if (itX6BnZf.emit(boolBoxBoolean, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((PGzD6265) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ Zk.LNd998w $state;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Zk.LNd998w lNd998w, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$state = lNd998w;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PostPaymentEventSharedViewModel.this.new RFQ3AA8(this.$state, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.AliKj1I aliKj1I = PostPaymentEventSharedViewModel.this._balanceState;
                Zk.LNd998w lNd998w = this.$state;
                this.label = 1;
                if (aliKj1I.emit(lNd998w, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RkdvoZ extends SuspendLambda implements Function2 {
        final /* synthetic */ Zk.HicDZW $data;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RkdvoZ(Zk.HicDZW hicDZW, Continuation<? super RkdvoZ> continuation) {
            super(2, continuation);
            this.$data = hicDZW;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PostPaymentEventSharedViewModel.this.new RkdvoZ(this.$data, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ItX6BnZf itX6BnZf = PostPaymentEventSharedViewModel.this._stickyHeaderData;
                Zk.HicDZW hicDZW = this.$data;
                this.label = 1;
                if (itX6BnZf.emit(hicDZW, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RkdvoZ) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa extends SuspendLambda implements Function2 {
        int label;

        public SFMiYa(Continuation<? super SFMiYa> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PostPaymentEventSharedViewModel.this.new SFMiYa(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                PostPaymentEventSharedViewModel.this.isConversionDetailsSheetOpen = true;
                kotlinx.coroutines.flow.AliKj1I aliKj1I = PostPaymentEventSharedViewModel.this._conversionDetailsSheetStatus;
                Boolean boolBoxBoolean = Boxing.boxBoolean(true);
                this.label = 1;
                if (aliKj1I.emit(boolBoxBoolean, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((SFMiYa) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $message;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public U080F(boolean z10, Continuation<? super U080F> continuation) {
            super(2, continuation);
            this.$message = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PostPaymentEventSharedViewModel.this.new U080F(this.$message, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.AliKj1I aliKj1I = PostPaymentEventSharedViewModel.this._primaryCardV2RenderedEvent;
                Boolean boolBoxBoolean = Boxing.boxBoolean(this.$message);
                this.label = 1;
                if (aliKj1I.emit(boolBoxBoolean, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((U080F) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VI3TfJlk extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $toShow;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VI3TfJlk(boolean z10, Continuation<? super VI3TfJlk> continuation) {
            super(2, continuation);
            this.$toShow = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PostPaymentEventSharedViewModel.this.new VI3TfJlk(this.$toShow, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.AliKj1I aliKj1I = PostPaymentEventSharedViewModel.this._showBottomLogosLayout;
                Boolean boolBoxBoolean = Boxing.boxBoolean(this.$toShow);
                this.label = 1;
                if (aliKj1I.emit(boolBoxBoolean, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((VI3TfJlk) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $status;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VVpVRy(boolean z10, Continuation<? super VVpVRy> continuation) {
            super(2, continuation);
            this.$status = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PostPaymentEventSharedViewModel.this.new VVpVRy(this.$status, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                PostPaymentEventSharedViewModel.this.setManualCtaClicked$PaytmPps_release(this.$status);
                kotlinx.coroutines.flow.AliKj1I aliKj1I = PostPaymentEventSharedViewModel.this._bottomSheetStatus;
                Boolean boolBoxBoolean = Boxing.boxBoolean(this.$status);
                this.label = 1;
                if (aliKj1I.emit(boolBoxBoolean, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((VVpVRy) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isClicked;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(boolean z10, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$isClicked = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PostPaymentEventSharedViewModel.this.new W7Cnq5(this.$isClicked, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException(aOrlEQzSQza.RPJhcTkv);
                }
            } else {
                ResultKt.throwOnFailure(obj);
                PostPaymentEventSharedViewModel.this.setManualCtaClicked$PaytmPps_release(true);
                ItX6BnZf itX6BnZf = PostPaymentEventSharedViewModel.this._doneIconClicked;
                Boolean boolBoxBoolean = Boxing.boxBoolean(this.$isClicked);
                this.label = 1;
                if (itX6BnZf.emit(boolBoxBoolean, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XR9Xco extends SuspendLambda implements Function2 {
        final /* synthetic */ ShareReceipt $shareReceiptData;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XR9Xco(ShareReceipt shareReceipt, Continuation<? super XR9Xco> continuation) {
            super(2, continuation);
            this.$shareReceiptData = shareReceipt;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PostPaymentEventSharedViewModel.this.new XR9Xco(this.$shareReceiptData, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PostPaymentEventSharedViewModel.this._shareReceiptData.postValue(this.$shareReceiptData);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XR9Xco) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ CTA $cta;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(CTA cta, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$cta = cta;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PostPaymentEventSharedViewModel.this.new XbU7b(this.$cta, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                PostPaymentEventSharedViewModel.this.setManualCtaClicked$PaytmPps_release(true);
                kotlinx.coroutines.flow.AliKj1I aliKj1I = PostPaymentEventSharedViewModel.this._ctaClicked;
                CTA cta = this.$cta;
                this.label = 1;
                if (aliKj1I.emit(cta, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public PostPaymentEventSharedViewModel() {
        ItX6BnZf itX6BnZfEszJ2B0a = FsJiNjAN.eszJ2B0a(Zk.JQAVH.AAnYcst.eszJ2B0a);
        this._postTxnUIData = itX6BnZfEszJ2B0a;
        this.postTxnUIData = itX6BnZfEszJ2B0a;
        kotlinx.coroutines.flow.AliKj1I aliKj1IEszJ2B0a = RNKsLmd.eszJ2B0a(0, 1, kotlinx.coroutines.channels.MY3jR.DROP_OLDEST);
        this._silentEnrichEvent = aliKj1IEszJ2B0a;
        this.silentEnrichEvent = aliKj1IEszJ2B0a;
        AfGFIA afGFIA = new AfGFIA();
        this._shareReceiptData = afGFIA;
        this.shareReceiptData = afGFIA;
        Boolean bool = Boolean.FALSE;
        ItX6BnZf itX6BnZfEszJ2B0a2 = FsJiNjAN.eszJ2B0a(bool);
        this._successLvAnimationStatus = itX6BnZfEszJ2B0a2;
        this.successLvAnimationStatus = itX6BnZfEszJ2B0a2;
        kotlinx.coroutines.flow.AliKj1I aliKj1IAXYSYCVY = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this._ctaClicked = aliKj1IAXYSYCVY;
        this.ctaClicked = aliKj1IAXYSYCVY;
        kotlinx.coroutines.flow.AliKj1I aliKj1IAXYSYCVY2 = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this._shareCTAClicked = aliKj1IAXYSYCVY2;
        this.shareCTAClicked = aliKj1IAXYSYCVY2;
        ItX6BnZf itX6BnZfEszJ2B0a3 = FsJiNjAN.eszJ2B0a(Zk.Bv3FS.MY3jR.eszJ2B0a);
        this._timerAndProgressBarFlow = itX6BnZfEszJ2B0a3;
        this.timerAndProgressBarFlow = itX6BnZfEszJ2B0a3;
        kotlinx.coroutines.flow.AliKj1I aliKj1IAXYSYCVY3 = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this._checkBalanceCTAClicked = aliKj1IAXYSYCVY3;
        this.checkBalanceCTAClicked = aliKj1IAXYSYCVY3;
        kotlinx.coroutines.flow.AliKj1I aliKj1IAXYSYCVY4 = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this._helpIconClicked = aliKj1IAXYSYCVY4;
        this.helpIconClicked = aliKj1IAXYSYCVY4;
        kotlinx.coroutines.flow.AliKj1I aliKj1IAXYSYCVY5 = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this._backIconClicked = aliKj1IAXYSYCVY5;
        this.backIconClicked = aliKj1IAXYSYCVY5;
        ItX6BnZf itX6BnZfEszJ2B0a4 = FsJiNjAN.eszJ2B0a(bool);
        this._doneIconClicked = itX6BnZfEszJ2B0a4;
        this.doneIconClicked = itX6BnZfEszJ2B0a4;
        kotlinx.coroutines.flow.AliKj1I aliKj1IAXYSYCVY6 = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this._bottomSheetStatus = aliKj1IAXYSYCVY6;
        this.bottomSheetStatus = aliKj1IAXYSYCVY6;
        kotlinx.coroutines.flow.AliKj1I aliKj1IAXYSYCVY7 = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this._conversionDetailsSheetStatus = aliKj1IAXYSYCVY7;
        this.conversionDetailsSheetStatus = aliKj1IAXYSYCVY7;
        kotlinx.coroutines.flow.AliKj1I aliKj1IAXYSYCVY8 = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this._bottomActionMenuSheetStatus = aliKj1IAXYSYCVY8;
        this.bottomActionMenuSheetStatus = aliKj1IAXYSYCVY8;
        ItX6BnZf itX6BnZfEszJ2B0a5 = FsJiNjAN.eszJ2B0a(bool);
        this._arrowTurnedDown = itX6BnZfEszJ2B0a5;
        this.arrowTurnedDown = itX6BnZfEszJ2B0a5;
        kotlinx.coroutines.flow.AliKj1I aliKj1IAXYSYCVY9 = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this._copiedText = aliKj1IAXYSYCVY9;
        this.copiedText = aliKj1IAXYSYCVY9;
        ItX6BnZf itX6BnZfEszJ2B0a6 = FsJiNjAN.eszJ2B0a(bool);
        this._inviteIconClicked = itX6BnZfEszJ2B0a6;
        this.inviteIconClicked = itX6BnZfEszJ2B0a6;
        ItX6BnZf itX6BnZfEszJ2B0a7 = FsJiNjAN.eszJ2B0a(bool);
        this._isPredefinedTxnIdFlow = itX6BnZfEszJ2B0a7;
        this.isPredefinedTxnIdFlow = itX6BnZfEszJ2B0a7;
        ItX6BnZf itX6BnZfEszJ2B0a8 = FsJiNjAN.eszJ2B0a(bool);
        this._showTickAnimation = itX6BnZfEszJ2B0a8;
        this.showTickAnimation = itX6BnZfEszJ2B0a8;
        kotlinx.coroutines.flow.AliKj1I aliKj1IAXYSYCVY10 = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this._balanceState = aliKj1IAXYSYCVY10;
        this.balanceState = aliKj1IAXYSYCVY10;
        this.interval = 1000;
        this.intervalTwoSecond = 2000;
        this.currentTimeMillis = new Function0() { // from class: net.one97.paytm.postpaymentsdk.viewmodel.LNd998w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Long.valueOf(System.currentTimeMillis());
            }
        };
        this.hasRibbonAnimationPlayed = RocketAnimationStatus.NOTSTARTED;
        this.cashBackdata = new HashMap<>();
        kotlinx.coroutines.flow.AliKj1I aliKj1IAXYSYCVY11 = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this._showBottomLogosLayout = aliKj1IAXYSYCVY11;
        this.showBottomLogosLayout = aliKj1IAXYSYCVY11;
        kotlinx.coroutines.flow.AliKj1I aliKj1IAXYSYCVY12 = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this._updateNavFooterLayout = aliKj1IAXYSYCVY12;
        this.updateNavFooterLayout = aliKj1IAXYSYCVY12;
        kotlinx.coroutines.flow.AliKj1I aliKj1IAXYSYCVY13 = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this._cashbackPointsData = aliKj1IAXYSYCVY13;
        this.cashbackPointsData = aliKj1IAXYSYCVY13;
        kotlinx.coroutines.flow.AliKj1I aliKj1IAXYSYCVY14 = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this._cashBackStripClicked = aliKj1IAXYSYCVY14;
        this.cashBackStripClicked = aliKj1IAXYSYCVY14;
        kotlinx.coroutines.flow.AliKj1I aliKj1IAXYSYCVY15 = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this._screenshotDetected = aliKj1IAXYSYCVY15;
        this.screenshotDetected = aliKj1IAXYSYCVY15;
        kotlinx.coroutines.flow.AliKj1I aliKj1IAXYSYCVY16 = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this._primaryCardV2RenderedEvent = aliKj1IAXYSYCVY16;
        this.primaryCardV2RenderedEvent = aliKj1IAXYSYCVY16;
        ItX6BnZf itX6BnZfEszJ2B0a9 = FsJiNjAN.eszJ2B0a(null);
        this._stickyHeaderData = itX6BnZfEszJ2B0a9;
        this.stickyHeaderData = itX6BnZfEszJ2B0a9;
        ItX6BnZf itX6BnZfEszJ2B0a10 = FsJiNjAN.eszJ2B0a(bool);
        this._isStickyAnimating = itX6BnZfEszJ2B0a10;
        this.isStickyAnimating = itX6BnZfEszJ2B0a10;
        kotlinx.coroutines.flow.AliKj1I aliKj1IAXYSYCVY17 = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this._isStickyHeaderShowing = aliKj1IAXYSYCVY17;
        this.isStickyHeaderShowing = aliKj1IAXYSYCVY17;
        kotlinx.coroutines.flow.AliKj1I aliKj1IAXYSYCVY18 = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this._isScratchPluginViewReady = aliKj1IAXYSYCVY18;
        this.isScratchPluginViewReady = aliKj1IAXYSYCVY18;
        kotlinx.coroutines.flow.AliKj1I aliKj1IAXYSYCVY19 = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this._isProcessingAnimPlaying = aliKj1IAXYSYCVY19;
        this.isProcessingAnimPlaying = aliKj1IAXYSYCVY19;
        kotlinx.coroutines.flow.AliKj1I aliKj1IAXYSYCVY20 = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this._openNotificationAlertBS = aliKj1IAXYSYCVY20;
        this.openNotificationAlertBS = aliKj1IAXYSYCVY20;
    }

    public final void backIconClicked(boolean isClicked) {
        if (isValidateCTAClick$PaytmPps_release()) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new MY3jR(isClicked, null), 3, null);
        }
    }

    public final boolean canApplySilentSuccessEnrich$PaytmPps_release(PostPaymentTransactionUIDataModel uiData) {
        IPostPaymentListener ppsListener;
        TransactionStatus transactionStatus;
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        TransactionStatus txnStatus = uiData.getTxnStatus();
        TransactionStatus transactionStatus2 = TransactionStatus.SUCCESS;
        return txnStatus == transactionStatus2 && !this.hasRiveSuccessAnimationCompleted && this.lastTxnStatus == transactionStatus2 && (ppsListener = PostPaymentAppCommunicator.getPpsListener()) != null && ppsListener.isSSEOrchestrationEnabled() && (transactionStatus = this.lastTxnStatus) != null && transactionStatus == uiData.getTxnStatus();
    }

    public final void cashBackDeepLinkRedirection$PaytmPps_release(String deepLink) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new AAnYcst(deepLink, null), 3, null);
    }

    public final void changeBalanceState(Zk.LNd998w state) {
        Intrinsics.checkNotNullParameter(state, "state");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new RFQ3AA8(state, null), 3, null);
    }

    public final void checkBalanceCTAClicked(CTA cta) {
        Intrinsics.checkNotNullParameter(cta, "cta");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new LNd998w(cta, null), 3, null);
    }

    public final void clearData$PaytmPps_release() {
        this.lottieViewLocation = null;
        this.isRiveAnimationPlaying = false;
        this.verdictRiveRunActive = false;
        this.latestPostTxnUiData = null;
    }

    public final void copyTextToClipBoard(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new N1vNRFSd(text, null), 3, null);
    }

    public final void ctaClicked$PaytmPps_release(CTA cta) {
        Intrinsics.checkNotNullParameter(cta, "cta");
        p297jl.XbU7b.eszJ2B0a.eszJ2B0a(cta);
        if (isValidateCTAClick$PaytmPps_release()) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new XbU7b(cta, null), 3, null);
        }
    }

    public final void doneIconClicked(boolean isClicked) {
        if (isValidateCTAClick$PaytmPps_release()) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new W7Cnq5(isClicked, null), 3, null);
        }
    }

    public final void emitScreenshotDetected() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new GU39Hcg(null), 3, null);
    }

    public final CWlPQz9u getArrowTurnedDown() {
        return this.arrowTurnedDown;
    }

    public final Qq2TyU2J getBackIconClicked() {
        return this.backIconClicked;
    }

    public final Qq2TyU2J getBalanceState() {
        return this.balanceState;
    }

    /* JADX INFO: renamed from: getBankInstrumentDesSpannable$PaytmPps_release, reason: from getter */
    public final SpannableString getBankInstrumentDesSpannable() {
        return this.bankInstrumentDesSpannable;
    }

    /* JADX INFO: renamed from: getBankInstrumentDesString$PaytmPps_release, reason: from getter */
    public final String getBankInstrumentDesString() {
        return this.bankInstrumentDesString;
    }

    public final Qq2TyU2J getBottomActionMenuSheetStatus() {
        return this.bottomActionMenuSheetStatus;
    }

    public final Qq2TyU2J getBottomSheetStatus() {
        return this.bottomSheetStatus;
    }

    public final Qq2TyU2J getCashBackStripClicked() {
        return this.cashBackStripClicked;
    }

    public final HashMap<String, String> getCashBackdata$PaytmPps_release() {
        return this.cashBackdata;
    }

    public final Qq2TyU2J getCashbackPointsData() {
        return this.cashbackPointsData;
    }

    public final Qq2TyU2J getCheckBalanceCTAClicked() {
        return this.checkBalanceCTAClicked;
    }

    public final Qq2TyU2J getConversionDetailsSheetStatus() {
        return this.conversionDetailsSheetStatus;
    }

    public final Qq2TyU2J getCopiedText() {
        return this.copiedText;
    }

    public final Qq2TyU2J getCtaClicked() {
        return this.ctaClicked;
    }

    public final Function0<Long> getCurrentTimeMillis$PaytmPps_release() {
        return this.currentTimeMillis;
    }

    public final CWlPQz9u getDoneIconClicked() {
        return this.doneIconClicked;
    }

    /* JADX INFO: renamed from: getHasFullSuccessAnimPlayed$PaytmPps_release, reason: from getter */
    public final boolean getHasFullSuccessAnimPlayed() {
        return this.hasFullSuccessAnimPlayed;
    }

    /* JADX INFO: renamed from: getHasOpenedNotificationAlertBS$PaytmPps_release, reason: from getter */
    public final boolean getHasOpenedNotificationAlertBS() {
        return this.hasOpenedNotificationAlertBS;
    }

    /* JADX INFO: renamed from: getHasRibbonAnimationPlayed$PaytmPps_release, reason: from getter */
    public final RocketAnimationStatus getHasRibbonAnimationPlayed() {
        return this.hasRibbonAnimationPlayed;
    }

    /* JADX INFO: renamed from: getHasRiveSuccessAnimationCompleted$PaytmPps_release, reason: from getter */
    public final boolean getHasRiveSuccessAnimationCompleted() {
        return this.hasRiveSuccessAnimationCompleted;
    }

    /* JADX INFO: renamed from: getHasSuccessActionPlayed$PaytmPps_release, reason: from getter */
    public final boolean getHasSuccessActionPlayed() {
        return this.hasSuccessActionPlayed;
    }

    /* JADX INFO: renamed from: getHasUpdateUiMethodCalledFromEndAnim$PaytmPps_release, reason: from getter */
    public final boolean getHasUpdateUiMethodCalledFromEndAnim() {
        return this.hasUpdateUiMethodCalledFromEndAnim;
    }

    public final Qq2TyU2J getHelpIconClicked() {
        return this.helpIconClicked;
    }

    public final CWlPQz9u getInviteIconClicked() {
        return this.inviteIconClicked;
    }

    /* JADX INFO: renamed from: getLastTxnStatus$PaytmPps_release, reason: from getter */
    public final TransactionStatus getLastTxnStatus() {
        return this.lastTxnStatus;
    }

    public final PostPaymentTransactionUIDataModel getLatestPostTxnUiData() {
        return this.latestPostTxnUiData;
    }

    /* JADX INFO: renamed from: getLiteMoneyCtaLogoDrawable$PaytmPps_release, reason: from getter */
    public final Drawable getLiteMoneyCtaLogoDrawable() {
        return this.liteMoneyCtaLogoDrawable;
    }

    /* JADX INFO: renamed from: getLottieViewLocation$PaytmPps_release, reason: from getter */
    public final View getLottieViewLocation() {
        return this.lottieViewLocation;
    }

    public final Qq2TyU2J getOpenNotificationAlertBS() {
        return this.openNotificationAlertBS;
    }

    /* JADX INFO: renamed from: getPayeeDrawable$PaytmPps_release, reason: from getter */
    public final Drawable getPayeeDrawable() {
        return this.payeeDrawable;
    }

    /* JADX INFO: renamed from: getPcLogoDrawable$PaytmPps_release, reason: from getter */
    public final Drawable getPcLogoDrawable() {
        return this.pcLogoDrawable;
    }

    public final CWlPQz9u getPostTxnUIData() {
        return this.postTxnUIData;
    }

    public final Qq2TyU2J getPrimaryCardV2RenderedEvent() {
        return this.primaryCardV2RenderedEvent;
    }

    public final Qq2TyU2J getScreenshotDetected() {
        return this.screenshotDetected;
    }

    public final Qq2TyU2J getShareCTAClicked() {
        return this.shareCTAClicked;
    }

    public final ZKBAd getShareReceiptData() {
        return this.shareReceiptData;
    }

    public final kotlinx.coroutines.flow.AliKj1I getShowBottomLogosLayout() {
        return this.showBottomLogosLayout;
    }

    public final CWlPQz9u getShowTickAnimation() {
        return this.showTickAnimation;
    }

    public final Qq2TyU2J getSilentEnrichEvent() {
        return this.silentEnrichEvent;
    }

    public final CWlPQz9u getStickyHeaderData() {
        return this.stickyHeaderData;
    }

    /* JADX INFO: renamed from: getSuccessAnimationPlayTime$PaytmPps_release, reason: from getter */
    public final long getSuccessAnimationPlayTime() {
        return this.successAnimationPlayTime;
    }

    public final CWlPQz9u getSuccessLvAnimationStatus() {
        return this.successLvAnimationStatus;
    }

    public final CWlPQz9u getTimerAndProgressBarFlow() {
        return this.timerAndProgressBarFlow;
    }

    /* JADX INFO: renamed from: getTxnStartTime$PaytmPps_release, reason: from getter */
    public final long getTxnStartTime() {
        return this.txnStartTime;
    }

    /* JADX INFO: renamed from: getTxnTerminalTime$PaytmPps_release, reason: from getter */
    public final long getTxnTerminalTime() {
        return this.txnTerminalTime;
    }

    public final Qq2TyU2J getUpdateNavFooterLayout() {
        return this.updateNavFooterLayout;
    }

    public final boolean hasRiveSuccessAnimationCompleted() {
        return this.hasRiveSuccessAnimationCompleted;
    }

    public final void helpIconClicked(boolean isClicked) {
        if (isValidateCTAClick$PaytmPps_release()) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new HicDZW(isClicked, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: isEnableCollapseBar$PaytmPps_release, reason: from getter */
    public final boolean getIsEnableCollapseBar() {
        return this.isEnableCollapseBar;
    }

    /* JADX INFO: renamed from: isManualCtaClicked$PaytmPps_release, reason: from getter */
    public final boolean getIsManualCtaClicked() {
        return this.isManualCtaClicked;
    }

    /* JADX INFO: renamed from: isPredefinedTxnIdFlow, reason: from getter */
    public final CWlPQz9u getIsPredefinedTxnIdFlow() {
        return this.isPredefinedTxnIdFlow;
    }

    /* JADX INFO: renamed from: isProcessingAnimPlaying, reason: from getter */
    public final Qq2TyU2J getIsProcessingAnimPlaying() {
        return this.isProcessingAnimPlaying;
    }

    /* JADX INFO: renamed from: isRiveAnimationPlaying$PaytmPps_release, reason: from getter */
    public final boolean getIsRiveAnimationPlaying() {
        return this.isRiveAnimationPlaying;
    }

    /* JADX INFO: renamed from: isScratchPluginViewReady, reason: from getter */
    public final Qq2TyU2J getIsScratchPluginViewReady() {
        return this.isScratchPluginViewReady;
    }

    /* JADX INFO: renamed from: isStickyAnimating, reason: from getter */
    public final CWlPQz9u getIsStickyAnimating() {
        return this.isStickyAnimating;
    }

    /* JADX INFO: renamed from: isStickyHeaderShowing, reason: from getter */
    public final Qq2TyU2J getIsStickyHeaderShowing() {
        return this.isStickyHeaderShowing;
    }

    public final boolean isValidateCTAClick$PaytmPps_release() {
        long jLongValue = this.currentTimeMillis.invoke().longValue();
        if (jLongValue - this.lastClickTime < this.interval) {
            return false;
        }
        this.lastClickTime = jLongValue;
        return true;
    }

    public final boolean isValidateCTAClickTwoSecond$PaytmPps_release() {
        long jLongValue = this.currentTimeMillis.invoke().longValue();
        if (jLongValue - this.lastClickTime < this.intervalTwoSecond) {
            return false;
        }
        this.lastClickTime = jLongValue;
        return true;
    }

    public final void notifyRiveAnimationCompleted$PaytmPps_release() {
        this.hasRiveSuccessAnimationCompleted = true;
    }

    public final void onConversionDetailsSheetDismissed$PaytmPps_release() {
        this.isConversionDetailsSheetOpen = false;
    }

    public final void onRiveProcessingDismissed$PaytmPps_release() {
        if (this.verdictRiveRunActive) {
            this.verdictRiveRunActive = false;
            net.one97.paytm.postpaymentsdk.util.AliKj1I.zDWsfFRp(net.one97.paytm.postpaymentsdk.util.AliKj1I.eszJ2B0a, this.latestPostTxnUiData, net.one97.paytm.postpaymentsdk.util.AliKj1I.MY3jR.ANIMATION_DISMISS, false, 4, null);
        }
    }

    public final void requestOpenNotificationAlertBS() {
        if (this.hasOpenedNotificationAlertBS) {
            return;
        }
        this.hasOpenedNotificationAlertBS = true;
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new JQAVH(null), 3, null);
    }

    public final void resetRiveSuccessAnimationCompleted$PaytmPps_release() {
        this.hasRiveSuccessAnimationCompleted = false;
    }

    public final void saveBankInstrumentDesSpannable$PaytmPps_release(SpannableString ss2) {
        Intrinsics.checkNotNullParameter(ss2, "ss");
        this.bankInstrumentDesSpannable = ss2;
    }

    public final void saveBankInstrumentDesString$PaytmPps_release(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        this.bankInstrumentDesString = str;
    }

    public final void saveLiteMoneyCTADrawable$PaytmPps_release(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.liteMoneyCtaLogoDrawable = drawable;
    }

    public final void savePayeeDrawable$PaytmPps_release(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.payeeDrawable = drawable;
    }

    public final void savepcLogoDrawable$PaytmPps_release(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.pcLogoDrawable = drawable;
    }

    public final void setBankInstrumentDesSpannable$PaytmPps_release(SpannableString spannableString) {
        this.bankInstrumentDesSpannable = spannableString;
    }

    public final void setBankInstrumentDesString$PaytmPps_release(String str) {
        this.bankInstrumentDesString = str;
    }

    public final void setCashBackdata$PaytmPps_release(HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.cashBackdata = map;
    }

    public final void setCurrentTimeMillis$PaytmPps_release(Function0<Long> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.currentTimeMillis = function0;
    }

    public final void setEnableCollapseBar$PaytmPps_release(boolean z10) {
        this.isEnableCollapseBar = z10;
    }

    public final void setHasFullSuccessAnimPlayed$PaytmPps_release(boolean z10) {
        this.hasFullSuccessAnimPlayed = z10;
    }

    public final void setHasOpenedNotificationAlertBS$PaytmPps_release(boolean z10) {
        this.hasOpenedNotificationAlertBS = z10;
    }

    public final void setHasRibbonAnimationPlayed$PaytmPps_release(RocketAnimationStatus rocketAnimationStatus) {
        Intrinsics.checkNotNullParameter(rocketAnimationStatus, "<set-?>");
        this.hasRibbonAnimationPlayed = rocketAnimationStatus;
    }

    public final void setHasRiveSuccessAnimationCompleted$PaytmPps_release(boolean z10) {
        this.hasRiveSuccessAnimationCompleted = z10;
    }

    public final void setHasSuccessActionPlayed$PaytmPps_release(boolean z10) {
        this.hasSuccessActionPlayed = z10;
    }

    public final void setHasUpdateUiMethodCalledFromEndAnim$PaytmPps_release(boolean z10) {
        this.hasUpdateUiMethodCalledFromEndAnim = z10;
    }

    public final void setLastTxnStatus$PaytmPps_release(TransactionStatus transactionStatus) {
        this.lastTxnStatus = transactionStatus;
    }

    public final void setLiteMoneyCtaLogoDrawable$PaytmPps_release(Drawable drawable) {
        this.liteMoneyCtaLogoDrawable = drawable;
    }

    public final void setLottieViewLocation$PaytmPps_release(View view) {
        this.lottieViewLocation = view;
    }

    public final void setManualCtaClicked$PaytmPps_release(boolean z10) {
        this.isManualCtaClicked = z10;
    }

    public final void setPayeeDrawable$PaytmPps_release(Drawable drawable) {
        this.payeeDrawable = drawable;
    }

    public final void setPcLogoDrawable$PaytmPps_release(Drawable drawable) {
        this.pcLogoDrawable = drawable;
    }

    public final void setPredefinedTxnIdFlow(boolean isPredefined) {
        this._isPredefinedTxnIdFlow.setValue(Boolean.valueOf(isPredefined));
    }

    public final void setRiveAnimationPlaying$PaytmPps_release(boolean z10) {
        this.isRiveAnimationPlaying = z10;
    }

    public final void setSuccessAnimationPlayTime$PaytmPps_release(long j10) {
        this.successAnimationPlayTime = j10;
    }

    public final void sharedCtaClicked$PaytmPps_release(CTA cta) {
        Intrinsics.checkNotNullParameter(cta, "cta");
        if (isValidateCTAClick$PaytmPps_release()) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new Lx1jI(cta, null), 3, null);
        }
    }

    public final boolean shouldShowSuccessAnimation$PaytmPps_release(PostPaymentTransactionUIDataModel data) {
        TxnMeta txnMeta;
        if (data != null && data.getTxnStatus() == TransactionStatus.SUCCESS) {
            ArrayList<TxnMeta> txnMeta2 = data.getTxnMeta();
            if (((txnMeta2 == null || (txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) txnMeta2)) == null) ? null : txnMeta.getUiTheme()) != PostPaymentSDKUITheme.MINIMILISTIC) {
                return true;
            }
        }
        return false;
    }

    public final void showBottomActionMenuSheet(boolean status) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new Bv3FS(status, null), 3, null);
    }

    public final void showBottomSheet$PaytmPps_release(boolean status) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new VVpVRy(status, null), 3, null);
        this._arrowTurnedDown.setValue(Boolean.valueOf(!status));
    }

    public final void showConversionDetailsSheet$PaytmPps_release() {
        if (this.isConversionDetailsSheetOpen) {
            return;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new SFMiYa(null), 3, null);
    }

    public final void triggerPrimaryCardV2RenderedEvent(boolean message) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new U080F(message, null), 3, null);
    }

    public final void updateBottomLogoVisibility$PaytmPps_release(boolean toShow) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new VI3TfJlk(toShow, null), 3, null);
    }

    public final void updateCTABalance$PaytmPps_release(Pair<Boolean, Double> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new Gyx10a(data, null), 3, null);
    }

    public final void updateCashBackData(HashMap<String, String> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new NUIvmoc(data, null), 3, null);
    }

    public final void updateFullSuccessAnimPlayed$PaytmPps_release(boolean status) {
        this.hasFullSuccessAnimPlayed = status;
    }

    public final void updateHasUpdateUiMethodCalledFromEndAnim$PaytmPps_release(boolean status) {
        this.hasUpdateUiMethodCalledFromEndAnim = status;
    }

    public final void updateLastTxnStatus$PaytmPps_release(PostPaymentTransactionUIDataModel uiDataModel) {
        TransactionStatus transactionStatus = this.lastTxnStatus;
        if (transactionStatus != null) {
            if (transactionStatus == (uiDataModel != null ? uiDataModel.getTxnStatus() : null)) {
                return;
            }
        }
        this.lastTxnStatus = uiDataModel != null ? uiDataModel.getTxnStatus() : null;
    }

    public final void updatePaddingForNavBar$PaytmPps_release(boolean isUpdated) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new O5Z56VT6(isUpdated, null), 3, null);
    }

    public final void updatePollingTimerStatus(Zk.Bv3FS state) {
        Intrinsics.checkNotNullParameter(state, "state");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new AXWzg4r(state, null), 3, null);
    }

    public final void updateProcessingAnimPlayingState$PaytmPps_release(boolean isPlaying) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new JmXmcSi(isPlaying, null), 3, null);
    }

    public final void updateRibbonAnimationStatus$PaytmPps_release(RocketAnimationStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.hasRibbonAnimationPlayed = status;
    }

    public final void updateRiveAnimationPlaying$PaytmPps_release(boolean isPlaying) {
        this.isRiveAnimationPlaying = isPlaying;
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.latestPostTxnUiData;
        if (!isPlaying || this.verdictRiveRunActive || postPaymentTransactionUIDataModel == null) {
            return;
        }
        this.verdictRiveRunActive = true;
        net.one97.paytm.postpaymentsdk.util.AliKj1I.eszJ2B0a.eLbhX59K(postPaymentTransactionUIDataModel, net.one97.paytm.postpaymentsdk.util.AliKj1I.MY3jR.ANIMATION_TICK, true);
    }

    public final void updateScratchPluginState$PaytmPps_release(boolean isShowing) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new Jg4Z0Io9(isShowing, null), 3, null);
    }

    public final void updateShareReceiptData(ShareReceipt shareReceiptData) {
        Intrinsics.checkNotNullParameter(shareReceiptData, "shareReceiptData");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new XR9Xco(shareReceiptData, null), 3, null);
    }

    public final void updateShowTickAnimation$PaytmPps_release(boolean status) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new H8UuVVi(status, null), 3, null);
    }

    public final void updateStickyAnimationState(boolean isAnimating) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new LksRT6(isAnimating, null), 3, null);
    }

    public final void updateStickyHeaderData(Zk.HicDZW data) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new RkdvoZ(data, null), 3, null);
    }

    public final void updateStickyHeaderState$PaytmPps_release(boolean isShowing) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new IMpOqqn(isShowing, null), 3, null);
    }

    public final void updateSuccessActionPlayed$PaytmPps_release(boolean status) {
        this.hasSuccessActionPlayed = status;
    }

    public final void updateSuccessAnimationPlayTime(long time) {
        this.successAnimationPlayTime += time;
    }

    public final void updateSuccessAnimationStatus$PaytmPps_release(boolean status) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new PGzD6265(status, null), 3, null);
    }

    public final void updateTxnStartTime(long time) {
        this.txnStartTime = time;
    }

    public final void updateTxnTerminalTime(long time) {
        if (this.txnTerminalTime == 0) {
            this.txnTerminalTime = time;
        }
    }

    public final void updateUiData(PostPaymentTransactionUIDataModel uiDataModel) {
        Intrinsics.checkNotNullParameter(uiDataModel, "uiDataModel");
        p297jl.XbU7b.eszJ2B0a.eLbhX59K(uiDataModel.getShareReceipt());
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new AliKj1I(uiDataModel, this, null), 3, null);
    }

    public static /* synthetic */ void getCurrentTimeMillis$PaytmPps_release$annotations() {
    }
}
