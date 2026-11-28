package com.paytmbank.walletnew.p2b.listener;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentManager;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkError;
import com.paytmbank.walletnew.coreModel.PBPGTokenList;
import com.paytmbank.walletnew.coreModel.PBRechargePayment;
import com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.PBServiceDelegate;
import com.paytmbank.walletnew.utilitycommon.WalletPasscodeSetStatus;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import net.one97.paytm.DuA2vx;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.widgets.blueprints.IStaticWidget;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000þ\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010%\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\bg\u0018\u00002\u00020\u0001J3\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\u0010\b\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\f\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\r\u0010\u0010J\u001b\u0010\u0013\u001a\u0004\u0018\u00010\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0017\u0010\u0016J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0018\u0010\u0016J\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0019\u0010\u0016J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u001a\u0010\u0016J\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u001b\u0010\u0016J\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u001c\u0010\u0016J\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u001d\u0010\u0016J_\u0010%\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u001e\u001a\u0004\u0018\u00010\u00022\b\u0010\u001f\u001a\u0004\u0018\u00010\u00022\b\u0010 \u001a\u0004\u0018\u00010\u00022\b\u0010!\u001a\u0004\u0018\u00010\u00022\b\u0010\"\u001a\u0004\u0018\u00010\u00022\b\u0010#\u001a\u0004\u0018\u00010\u00022\b\u0010$\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b%\u0010&J;\u0010*\u001a\u00020\t2\b\u0010'\u001a\u0004\u0018\u00010\u00022\u0016\u0010)\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010(2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H&¢\u0006\u0004\b*\u0010+J\u0011\u0010,\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b,\u0010\u0016J\u0011\u0010-\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b-\u0010\u0016J\u0011\u0010.\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b.\u0010\u0016J3\u00105\u001a\u00020\t2\b\u0010/\u001a\u0004\u0018\u00010\u00112\u000e\u00102\u001a\n\u0018\u000100j\u0004\u0018\u0001`12\b\u00104\u001a\u0004\u0018\u000103H&¢\u0006\u0004\b5\u00106J\u0011\u00107\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b7\u0010\u0016J\u0011\u00108\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b8\u0010\u0016J\u001b\u0010:\u001a\u0004\u0018\u00010\u00022\b\u00109\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b:\u0010\u000eJ\u0011\u0010;\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b;\u0010\u0016J\u001d\u0010?\u001a\u0004\u0018\u00010\u00022\n\u0010>\u001a\u00060<j\u0002`=H&¢\u0006\u0004\b?\u0010@J%\u0010B\u001a\u0004\u0018\u00010\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010A\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\bB\u0010CJM\u0010M\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00042\b\u0010D\u001a\u0004\u0018\u00010\u00022\b\u0010F\u001a\u0004\u0018\u00010E2\u000e\u0010I\u001a\n\u0018\u00010Gj\u0004\u0018\u0001`H2\u0006\u0010K\u001a\u00020J2\u0006\u0010L\u001a\u00020JH&¢\u0006\u0004\bM\u0010NJ\u0019\u0010P\u001a\u00020\t2\b\u0010O\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\bP\u0010QJ\u0011\u0010R\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\bR\u0010\u0016J\u0017\u0010U\u001a\u00020\t2\u0006\u0010T\u001a\u00020SH&¢\u0006\u0004\bU\u0010VJ\u0011\u0010W\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\bW\u0010\u0016J\u001b\u0010Z\u001a\u0004\u0018\u00010Y2\b\u0010X\u001a\u0004\u0018\u00010\u0011H&¢\u0006\u0004\bZ\u0010[J3\u0010_\u001a\u00020\t2\b\u0010O\u001a\u0004\u0018\u00010\u00042\b\u0010F\u001a\u0004\u0018\u00010E2\u000e\u0010^\u001a\n\u0018\u00010\\j\u0004\u0018\u0001`]H&¢\u0006\u0004\b_\u0010`J-\u0010e\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010b\u001a\u0004\u0018\u00010a2\b\u0010d\u001a\u0004\u0018\u00010cH&¢\u0006\u0004\be\u0010fJ\u001f\u0010k\u001a\u00020\t2\u0006\u0010h\u001a\u00020g2\u0006\u0010j\u001a\u00020iH&¢\u0006\u0004\bk\u0010lJ#\u0010m\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00042\b\u0010F\u001a\u0004\u0018\u00010EH&¢\u0006\u0004\bm\u0010nJ#\u0010o\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00042\b\u0010F\u001a\u0004\u0018\u00010EH&¢\u0006\u0004\bo\u0010nJ/\u0010s\u001a\u0004\u0018\u00010r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010p\u001a\u0004\u0018\u00010E2\b\u0010q\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\bs\u0010tJ\u001b\u0010v\u001a\u0004\u0018\u00010\u00022\b\u0010u\u001a\u0004\u0018\u00010\u0001H&¢\u0006\u0004\bv\u0010wJ\u001b\u0010x\u001a\u0004\u0018\u00010r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H&¢\u0006\u0004\bx\u0010yJK\u0010{\u001a\u00020\t2\b\u0010'\u001a\u0004\u0018\u00010\u00022\b\u0010z\u001a\u0004\u0018\u00010\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u00022\b\u0010\"\u001a\u0004\u0018\u00010\u00022\b\u0010$\u001a\u0004\u0018\u00010\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H&¢\u0006\u0004\b{\u0010|J2\u0010\u0082\u0001\u001a\f\u0018\u00010\u0080\u0001j\u0005\u0018\u0001`\u0081\u00012\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\u0010\u007f\u001a\u00060}j\u0002`~H&¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J0\u0010\u0084\u0001\u001a\f\u0018\u00010\u0080\u0001j\u0005\u0018\u0001`\u0081\u00012\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u007f\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J6\u0010\u0086\u0001\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u000e\u0010\u007f\u001a\n\u0018\u00010}j\u0004\u0018\u0001`~2\b\u0010I\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u0013\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0005\b\u0088\u0001\u0010\u0016J\u001a\u0010\u0089\u0001\u001a\u00020J2\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J(\u0010\u008d\u0001\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u008b\u0001H&¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u0012\u0010\u008f\u0001\u001a\u00020\tH&¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J.\u0010\u0091\u0001\u001a\u0004\u0018\u00010J2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u000e\u0010I\u001a\n\u0018\u00010Gj\u0004\u0018\u0001`HH&¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001JH\u0010\u0095\u0001\u001a\u00020\t2\b\u0010O\u001a\u0004\u0018\u00010\u00042\u000b\u0010\u0093\u0001\u001a\u00060Gj\u0002`H2\b\u0010D\u001a\u0004\u0018\u00010\u00022\b\u0010F\u001a\u0004\u0018\u00010E2\t\u0010\u0094\u0001\u001a\u0004\u0018\u00010JH&¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J1\u0010\u009a\u0001\u001a\u00020\t2\t\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u00022\u0007\u0010\u0098\u0001\u001a\u00020J2\t\u0010\u0099\u0001\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J5\u0010\u009d\u0001\u001a\u00020r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0007\u0010\u009c\u0001\u001a\u00020J2\u000e\u00102\u001a\n\u0018\u000100j\u0004\u0018\u0001`1H&¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J\u0012\u0010\u009f\u0001\u001a\u00020\u0011H&¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J\"\u0010¡\u0001\u001a\u00020i2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020iH&¢\u0006\u0006\b¡\u0001\u0010¢\u0001J\"\u0010£\u0001\u001a\u00020J2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020JH&¢\u0006\u0006\b£\u0001\u0010¤\u0001J\u0011\u0010¥\u0001\u001a\u00020\u0002H&¢\u0006\u0005\b¥\u0001\u0010\u0016J%\u0010§\u0001\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0007\u0010¦\u0001\u001a\u00020\u0002H&¢\u0006\u0006\b§\u0001\u0010¨\u0001J\u0012\u0010©\u0001\u001a\u00020JH&¢\u0006\u0006\b©\u0001\u0010ª\u0001J\u0012\u0010«\u0001\u001a\u00020iH&¢\u0006\u0006\b«\u0001\u0010¬\u0001Jb\u0010³\u0001\u001a\u00020\t2\u0011\u0010¯\u0001\u001a\f\u0018\u00010\u00ad\u0001j\u0005\u0018\u0001`®\u00012\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010h\u001a\u0004\u0018\u00010g2\t\u0010°\u0001\u001a\u0004\u0018\u00010\u00022\t\u0010±\u0001\u001a\u0004\u0018\u00010\u00022\t\u0010²\u0001\u001a\u0004\u0018\u00010\u00022\u0006\u0010$\u001a\u00020\u0002H&¢\u0006\u0006\b³\u0001\u0010´\u0001JH\u0010»\u0001\u001a\u00020\t2\u0011\u0010·\u0001\u001a\f\u0018\u00010µ\u0001j\u0005\u0018\u0001`¶\u00012\u0007\u0010¸\u0001\u001a\u00020i2\u0007\u0010¹\u0001\u001a\u00020J2\u0007\u0010º\u0001\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\u0002H&¢\u0006\u0006\b»\u0001\u0010¼\u0001J1\u0010À\u0001\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00042\t\u0010½\u0001\u001a\u0004\u0018\u00010E2\n\u0010¿\u0001\u001a\u0005\u0018\u00010¾\u0001H&¢\u0006\u0006\bÀ\u0001\u0010Á\u0001JD\u0010Å\u0001\u001a\u00020\t2\b\u0010O\u001a\u0004\u0018\u00010\u00042\u0007\u0010Â\u0001\u001a\u00020i2\u0007\u0010Ã\u0001\u001a\u00020J2\t\u0010Ä\u0001\u001a\u0004\u0018\u00010\u00022\t\u0010½\u0001\u001a\u0004\u0018\u00010EH&¢\u0006\u0006\bÅ\u0001\u0010Æ\u0001J\u0012\u0010Ç\u0001\u001a\u00020JH&¢\u0006\u0006\bÇ\u0001\u0010ª\u0001J$\u0010Ê\u0001\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010É\u0001\u001a\u00030È\u0001H&¢\u0006\u0006\bÊ\u0001\u0010Ë\u0001J1\u0010Ï\u0001\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\u0015\u0010Î\u0001\u001a\u0010\u0012\u0005\u0012\u00030Í\u0001\u0012\u0004\u0012\u00020\t0Ì\u0001H&¢\u0006\u0006\bÏ\u0001\u0010Ð\u0001J\u0013\u0010Ñ\u0001\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0005\bÑ\u0001\u0010\u0016J\u0013\u0010Ò\u0001\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0005\bÒ\u0001\u0010\u0016J\u0013\u0010Ó\u0001\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0005\bÓ\u0001\u0010\u0016J\u0013\u0010Ô\u0001\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0005\bÔ\u0001\u0010\u0016J\u0013\u0010Õ\u0001\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0005\bÕ\u0001\u0010\u0016J\u0013\u0010Ö\u0001\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0005\bÖ\u0001\u0010\u0016J\u0013\u0010×\u0001\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0005\b×\u0001\u0010\u0016J\u0013\u0010Ø\u0001\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0005\bØ\u0001\u0010\u0016J\u0013\u0010Ù\u0001\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0005\bÙ\u0001\u0010\u0016J\u0013\u0010Ú\u0001\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0005\bÚ\u0001\u0010\u0016J\u0013\u0010Û\u0001\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0005\bÛ\u0001\u0010\u0016J\u0013\u0010Ü\u0001\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0005\bÜ\u0001\u0010\u0016J\u0013\u0010Ý\u0001\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0005\bÝ\u0001\u0010\u0016J\u0013\u0010Þ\u0001\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0005\bÞ\u0001\u0010\u0016J\u0013\u0010ß\u0001\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0005\bß\u0001\u0010\u0016J\u0013\u0010à\u0001\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0005\bà\u0001\u0010\u0016¨\u0006á\u0001"}, d2 = {"Lcom/paytmbank/walletnew/p2b/listener/IP2bInteractionListener;", "", "", SDKConstants.KEY_SSO_TOKEN, "Landroid/app/Activity;", "mActivity", "Lcom/paytmbank/networkmodule/listener/PBNetworkCommonApiListener;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankCommonApiListener;", "callbackListener", "", "fetchWalletSSOToken", "(Ljava/lang/String;Landroid/app/Activity;Lcom/paytmbank/networkmodule/listener/PBNetworkCommonApiListener;)V", "key", "getStringfromGTM", "(Ljava/lang/String;)Ljava/lang/String;", "default", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Landroid/content/Context;", "context", "getSSOToken", "(Landroid/content/Context;)Ljava/lang/String;", "getP2PLimitStatusUrl", "()Ljava/lang/String;", "getValidateBeneficiaryUrl", "getSearchUserTransactionHistoryUrl", "getEditBeneficiaryUrl", "getCheckUserBalanceServiceUrl", "getAddBeneficiaryUrl", "getBeneficiaryURL", "getBeneficiaryListUrl", TxnTagBottomSheetV3.EVENT_CATEGORY, "eventAction", "eventLabel", "label2", "value", "screenName", SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "sendGTMEvents", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", GAUtil.EVENT, "", Item.CTA_URL_TYPE_MAP, "sendCustomEventWithMap", "(Ljava/lang/String;Ljava/util/Map;Landroid/content/Context;)V", "getBankUrl", "getTransferToBankUrl", "getP2BStatusUrl", "mContext", "Lcom/paytmbank/walletnew/coreModel/PBRechargePayment;", "Lcom/paytmbank/walletnew/walletlibalias/WalletCJRRechargePayment;", "rechargePayment", "Lcom/paytmbank/walletnew/p2b/data/source/SendMoneyToBankDataSource$PaymentOptionsCallBack;", "callBack", "callFetchPay", "(Landroid/content/Context;Lcom/paytmbank/walletnew/coreModel/PBRechargePayment;Lcom/paytmbank/walletnew/p2b/data/source/SendMoneyToBankDataSource$PaymentOptionsCallBack;)V", "getOrderDetailUrl", "getCartCheckout", "url", "initPreVerifyNativePGFlow", "getP2bCcProductId", "Lcom/paytmbank/walletnew/coreModel/PBPGTokenList;", "Lcom/paytmbank/walletnew/walletlibalias/WalletCJRPGTokenList;", "tokenList", "getPgToken", "(Lcom/paytmbank/walletnew/coreModel/PBPGTokenList;)Ljava/lang/String;", "ifscCode", "getBankIconUrl", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "targetClassName", "Landroid/os/Bundle;", ScanNPayPaymentsConstants.KEY_BUNDLE, "Ljava/lang/Exception;", "Lkotlin/Exception;", AddMoneyConstants.THIRD_PARTY_ERROR, "", "finishCurrent", "startActivityforResult", "showSessionTimeoutAlert", "(Landroid/app/Activity;Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/Exception;ZZ)V", "activity", "openKycDeeplink", "(Landroid/app/Activity;)V", "getCachedWalletKycState", "Lcom/paytmbank/walletnew/p2b/listener/P2bWalletKycStateListener;", "kycStateListener", "getWalletKycStateFromAPI", "(Lcom/paytmbank/walletnew/p2b/listener/P2bWalletKycStateListener;)V", "getP2BBlockedStateStatus", "newBase", "Landroid/content/ContextWrapper;", "restringBase", "(Landroid/content/Context;)Landroid/content/ContextWrapper;", "Lnet/one97/paytm/DuA2vx;", "Lcom/paytmbank/walletnew/walletlibalias/WalletIJRCSTProgressBarHandler;", "callback", "openH5", "(Landroid/app/Activity;Landroid/os/Bundle;Lnet/one97/paytm/DuA2vx;)V", "Landroid/widget/LinearLayout;", "tabContainer", "Landroid/view/View$OnClickListener;", "viewClickListener", "addBottomBarTab", "(Landroid/content/Context;Landroid/widget/LinearLayout;Landroid/view/View$OnClickListener;)V", "Landroidx/fragment/app/FragmentManager;", "supportFragmentManager", "", "deals_fragment_container", "loadPostPaymentDealFragment", "(Landroidx/fragment/app/FragmentManager;I)V", "openAddMoneyViaDeepLink", "(Landroid/app/Activity;Landroid/os/Bundle;)V", "openPassBookViaDeepLink", "inLoadPageBundle", "homePageScreen", "Landroid/content/Intent;", "getIntentForHome", "(Landroid/content/Context;Landroid/os/Bundle;Ljava/lang/String;)Landroid/content/Intent;", "objects", "getHomeTabUrL", "(Ljava/lang/Object;)Ljava/lang/String;", "getIntentforAJRIfscActivity", "(Landroid/content/Context;)Landroid/content/Intent;", "screenValue", "sendCustomEventScreenWithMap", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V", "Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;", "Lcom/paytmbank/walletnew/walletlibalias/WalletNetworkCustomError;", "volleyError", "Lcom/paytmbank/networkmodule/model/PBNetworkError;", "Lcom/paytmbank/walletnew/walletlibalias/WalletCJRError;", "getError", "(Landroid/content/Context;Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;)Lcom/paytmbank/networkmodule/model/PBNetworkError;", "getDataDisplayError", "(Landroid/content/Context;Ljava/lang/String;)Lcom/paytmbank/networkmodule/model/PBNetworkError;", "reportError", "(Landroid/content/Context;Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;Ljava/lang/String;)V", "getP2BInfoPopup", "checkIsMainActivity", "(Landroid/app/Activity;)Z", "Lcom/paytmbank/walletnew/p2b/listener/P2bAddMoneyInteractionListener;", "p2bAddMoneyInteractionListener", "onAttachToFragmentForAddMoneyP2b", "(Landroid/app/Activity;Lcom/paytmbank/walletnew/p2b/listener/P2bAddMoneyInteractionListener;)V", "onDetachFromFragment", "()V", "checkErrorCode", "(Landroid/content/Context;Ljava/lang/Exception;)Ljava/lang/Boolean;", "error1", "isPreProcess", "handleError", "(Landroid/app/Activity;Ljava/lang/Exception;Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/Boolean;)V", SDKConstants.ADD_MONEY_AMOUNT, "inSendMoneyInsufficientBalanceError", "uniqRef", "addMoneyForInsufficientBalanceError", "(Ljava/lang/String;ZLjava/lang/String;)V", "isViaCC", "getIntentForAJRRechargePayment", "(Landroid/content/Context;ZLcom/paytmbank/walletnew/coreModel/PBRechargePayment;)Landroid/content/Intent;", "getApplicationContext", "()Landroid/content/Context;", "getIntFromGtm", "(Ljava/lang/String;I)I", "getBooleanFromGtm", "(Ljava/lang/String;Z)Z", "getApplicationId", "deeplink", "fireDeplink", "(Landroid/content/Context;Ljava/lang/String;)V", "getIsMinKyc", "()Z", "getKYCUserStatus", "()I", "Lnet/one97/storefront/widgets/blueprints/IStaticWidget;", "Lcom/paytmbank/walletnew/walletlibalias/WalletIStaticWidget;", "iStaticWidget", "mBankTransactionId", "mWalletTransactionId", "orderId", "onTransactionComplete", "(Lnet/one97/storefront/widgets/blueprints/IStaticWidget;Landroid/content/Context;Landroidx/fragment/app/FragmentManager;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lnet/one97/storefront/modal/sfcommon/Item;", "Lcom/paytmbank/walletnew/walletlibalias/WalletItem;", TooltipItemAddressModel.TYPE_ITEM, "position", "isItemClick", "classNameForAnalytics", "onP2bAdSlotItemClick", "(Lnet/one97/storefront/modal/sfcommon/Item;IZLjava/lang/String;Ljava/lang/String;)V", SFMiYa.KEY_SEATS_INFO, "Lcom/paytmbank/walletnew/p2b/listener/TwoFADeviceBindingListener;", "deviceBindingListener", "checkForDeviceBinding", "(Landroid/app/Activity;Landroid/os/Bundle;Lcom/paytmbank/walletnew/p2b/listener/TwoFADeviceBindingListener;)V", "requestId", SDKConstants.AUTH_PASS_CODE_EXIST, "amount", "startPasscodeVerification", "(Landroid/app/Activity;IZLjava/lang/String;Landroid/os/Bundle;)V", "isWalletAddMoneyCTAEnabled", "Lcom/paytmbank/walletnew/utilitycommon/PBServiceDelegate;", "pbServiceDelegate", "perform2fa", "(Landroid/content/Context;Lcom/paytmbank/walletnew/utilitycommon/PBServiceDelegate;)V", "Lkotlin/Function1;", "Lcom/paytmbank/walletnew/utilitycommon/WalletPasscodeSetStatus;", "onResponseReceived", "getPasscodeStatus", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V", "getBankSSOToken", "getFastTagURL", "getFoodWalletURL", "getCheckUserBalanceAssociationURLProd", "getCheckUserBalanceAssociationURLStaging", "getOnHoldBlogURL", "getAboutLoyaltyPointURL", "getAboutGiftVouchers", "getKnowMoreFixedURL", "getOrderCheckOutURL", "getOrderVerifyURL", "getFetchPaymentOptionURL", "getBeneficiaryListStagingURL", "getBeneficiaryListProdURL", "getPaytmCheckUserBalanceURL", "getPaytmSecureCheckUserBalanceURL", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface IP2bInteractionListener {
    void addBottomBarTab(Context context, LinearLayout tabContainer, View.OnClickListener viewClickListener);

    void addMoneyForInsufficientBalanceError(String addMoneyAmount, boolean inSendMoneyInsufficientBalanceError, String uniqRef);

    void callFetchPay(Context mContext, PBRechargePayment rechargePayment, SendMoneyToBankDataSource.PaymentOptionsCallBack callBack);

    Boolean checkErrorCode(Context context, Exception error);

    void checkForDeviceBinding(Activity context, Bundle info, TwoFADeviceBindingListener deviceBindingListener);

    boolean checkIsMainActivity(Activity mActivity);

    void fetchWalletSSOToken(String ssoToken, Activity mActivity, PBNetworkCommonApiListener callbackListener);

    void fireDeplink(Context context, String deeplink);

    String getAboutGiftVouchers();

    String getAboutLoyaltyPointURL();

    String getAddBeneficiaryUrl();

    Context getApplicationContext();

    String getApplicationId();

    String getBankIconUrl(Context context, String ifscCode);

    String getBankSSOToken();

    String getBankUrl();

    String getBeneficiaryListProdURL();

    String getBeneficiaryListStagingURL();

    String getBeneficiaryListUrl();

    String getBeneficiaryURL();

    boolean getBooleanFromGtm(String key, boolean z10);

    String getCachedWalletKycState();

    String getCartCheckout();

    String getCheckUserBalanceAssociationURLProd();

    String getCheckUserBalanceAssociationURLStaging();

    String getCheckUserBalanceServiceUrl();

    PBNetworkError getDataDisplayError(Context context, String volleyError);

    String getEditBeneficiaryUrl();

    PBNetworkError getError(Context context, PBNetworkCustomError volleyError);

    String getFastTagURL();

    String getFetchPaymentOptionURL();

    String getFoodWalletURL();

    String getHomeTabUrL(Object objects);

    int getIntFromGtm(String key, int i10);

    Intent getIntentForAJRRechargePayment(Context context, boolean isViaCC, PBRechargePayment rechargePayment);

    Intent getIntentForHome(Context context, Bundle inLoadPageBundle, String homePageScreen);

    Intent getIntentforAJRIfscActivity(Context context);

    boolean getIsMinKyc();

    int getKYCUserStatus();

    String getKnowMoreFixedURL();

    String getOnHoldBlogURL();

    String getOrderCheckOutURL();

    String getOrderDetailUrl();

    String getOrderVerifyURL();

    String getP2BBlockedStateStatus();

    String getP2BInfoPopup();

    String getP2BStatusUrl();

    String getP2PLimitStatusUrl();

    String getP2bCcProductId();

    void getPasscodeStatus(Context context, Function1<? super WalletPasscodeSetStatus, Unit> onResponseReceived);

    String getPaytmCheckUserBalanceURL();

    String getPaytmSecureCheckUserBalanceURL();

    String getPgToken(PBPGTokenList tokenList);

    String getSSOToken(Context context);

    String getSearchUserTransactionHistoryUrl();

    String getStringfromGTM(String key);

    String getStringfromGTM(String key, String str);

    String getTransferToBankUrl();

    String getValidateBeneficiaryUrl();

    void getWalletKycStateFromAPI(P2bWalletKycStateListener kycStateListener);

    void handleError(Activity activity, Exception error1, String targetClassName, Bundle bundle, Boolean isPreProcess);

    String initPreVerifyNativePGFlow(String url);

    boolean isWalletAddMoneyCTAEnabled();

    void loadPostPaymentDealFragment(FragmentManager supportFragmentManager, int deals_fragment_container);

    void onAttachToFragmentForAddMoneyP2b(Activity mActivity, P2bAddMoneyInteractionListener p2bAddMoneyInteractionListener);

    void onDetachFromFragment();

    void onP2bAdSlotItemClick(Item item, int position, boolean isItemClick, String classNameForAnalytics, String verticalId);

    void onTransactionComplete(IStaticWidget iStaticWidget, Context context, FragmentManager supportFragmentManager, String mBankTransactionId, String mWalletTransactionId, String orderId, String verticalId);

    void openAddMoneyViaDeepLink(Activity context, Bundle bundle);

    void openH5(Activity activity, Bundle bundle, DuA2vx callback);

    void openKycDeeplink(Activity activity);

    void openPassBookViaDeepLink(Activity context, Bundle bundle);

    void perform2fa(Context context, PBServiceDelegate pbServiceDelegate);

    void reportError(Context context, PBNetworkCustomError volleyError, String error);

    ContextWrapper restringBase(Context newBase);

    void sendCustomEventScreenWithMap(String event, String screenValue, String key, String value, String verticalId, Context context);

    void sendCustomEventWithMap(String event, Map<String, Object> map, Context context);

    void sendGTMEvents(Context context, String eventCategory, String eventAction, String eventLabel, String label2, String value, String screenName, String verticalId);

    void showSessionTimeoutAlert(Activity context, String targetClassName, Bundle bundle, Exception error, boolean finishCurrent, boolean startActivityforResult);

    void startPasscodeVerification(Activity activity, int requestId, boolean isPasscodeExist, String amount, Bundle info);
}
