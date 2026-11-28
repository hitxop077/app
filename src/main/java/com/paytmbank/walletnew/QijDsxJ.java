package com.paytmbank.walletnew;

import Oa.zP.COsHXoE;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.passbook.beans.FeeDetails;
import com.paytmbank.walletnew.passbook.beans.PBCJRTransaction;
import com.paytmbank.walletnew.passbook.transactionDetail.PassbookTransactionDetailsActivity;
import com.paytmbank.walletnew.passbook.transactionDetail.RecentTransactionsActivity;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.passbook.utility.PassbookAppUtils;
import com.paytmbank.walletnew.passbook.utility.PassbookType;
import java.io.Serializable;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.ExtendedTxnInfo;
import net.one97.paytm.common.entity.wallet.postcard.data.IconMetaDataModel;
import net.one97.paytm.common.entity.wallet.postcard.data.ThemesIconsDataModel;
import net.one97.paytm.common.entity.wallet.postcard.data.ThemesMetaDataModelPassbook;
import net.one97.paytm.phoenix.provider.zRw.YiyAhAFssd;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\b\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J-\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001d\u0010\u0004J\u000f\u0010\u001e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001e\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\u0005H\u0002¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\u0005H\u0002¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010\"\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\"\u0010\u001cJ\u000f\u0010#\u001a\u00020\u0005H\u0002¢\u0006\u0004\b#\u0010\u0004J\u000f\u0010$\u001a\u00020\u0005H\u0002¢\u0006\u0004\b$\u0010\u0004J\u000f\u0010%\u001a\u00020\u0005H\u0002¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010&\u001a\u00020\u0005H\u0002¢\u0006\u0004\b&\u0010\u0004J\u000f\u0010'\u001a\u00020\u0005H\u0002¢\u0006\u0004\b'\u0010\u0004J\u000f\u0010(\u001a\u00020\u0005H\u0002¢\u0006\u0004\b(\u0010\u0004J\u000f\u0010)\u001a\u00020\u0005H\u0002¢\u0006\u0004\b)\u0010\u0004J\u0017\u0010+\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\fH\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0005H\u0002¢\u0006\u0004\b-\u0010\u0004J\u000f\u0010.\u001a\u00020\u0005H\u0002¢\u0006\u0004\b.\u0010\u0004J\u000f\u0010/\u001a\u00020\u0005H\u0002¢\u0006\u0004\b/\u0010\u0004J\u000f\u00100\u001a\u00020\u0005H\u0002¢\u0006\u0004\b0\u0010\u0004J\u000f\u00101\u001a\u00020\u0005H\u0002¢\u0006\u0004\b1\u0010\u0004J#\u00106\u001a\u00020\u00052\n\u00104\u001a\u000602j\u0002`32\u0006\u00105\u001a\u00020\u001aH\u0002¢\u0006\u0004\b6\u00107J\u0017\u0010:\u001a\u0002082\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b:\u0010;J7\u0010?\u001a\u00020\u00052&\u0010>\u001a\"\u0012\f\u0012\n\u0018\u000102j\u0004\u0018\u0001`30<j\u0010\u0012\f\u0012\n\u0018\u000102j\u0004\u0018\u0001`3`=H\u0002¢\u0006\u0004\b?\u0010@J#\u0010D\u001a\u00020\u00052\b\u0010A\u001a\u0004\u0018\u0001082\b\u0010C\u001a\u0004\u0018\u00010BH\u0002¢\u0006\u0004\bD\u0010EJ+\u0010I\u001a\u00020\u00052\u0006\u0010F\u001a\u0002082\b\u0010G\u001a\u0004\u0018\u00010B2\b\u0010H\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\u0005H\u0002¢\u0006\u0004\bK\u0010\u0004R\u0018\u0010O\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010R\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0018\u0010U\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010W\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010TR\u0018\u0010Y\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010TR\u0018\u0010[\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010TR\u0018\u0010]\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010TR\u0018\u0010_\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010TR\u0018\u0010a\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010TR\u0018\u0010e\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0018\u0010g\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010dR\u0018\u0010i\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010dR\u0018\u0010k\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010TR\u0018\u0010m\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010TR\u0018\u0010o\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010TR\u0018\u0010q\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010TR\u0018\u0010s\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010TR\u0018\u0010u\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010TR\u0018\u0010w\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010TR\u0018\u0010y\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010TR\u0018\u0010{\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010TR\u0018\u0010}\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010TR\u0018\u0010\u007f\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010TR\u0018\u0010\u0081\u0001\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010QR\u001c\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0082\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u001c\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0082\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0084\u0001R\u001c\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0082\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0084\u0001R\u001a\u0010\u008b\u0001\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008a\u0001\u0010TR\u001a\u0010\u008d\u0001\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008c\u0001\u0010TR\u001a\u0010\u008f\u0001\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008e\u0001\u0010TR\u001c\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u0082\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0084\u0001R\u001a\u0010\u0093\u0001\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0092\u0001\u0010TR\u001c\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0094\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u001a\u0010\u0099\u0001\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0098\u0001\u0010TR\u001a\u0010\u009b\u0001\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009a\u0001\u0010TR\u001a\u0010\u009d\u0001\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009c\u0001\u0010TR\u001b\u0010 \u0001\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001R\u001c\u0010¢\u0001\u001a\u0005\u0018\u00010\u0094\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010\u0096\u0001R\u001a\u0010¤\u0001\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b£\u0001\u0010QR\u001b\u0010¦\u0001\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010\u009f\u0001R\u001a\u0010¨\u0001\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b§\u0001\u0010TR\u001c\u0010ª\u0001\u001a\u0005\u0018\u00010\u0082\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0001\u0010\u0084\u0001R\u001a\u0010¬\u0001\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b«\u0001\u0010TR\u001a\u0010®\u0001\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u00ad\u0001\u0010TR\u001a\u0010°\u0001\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¯\u0001\u0010TR\u001a\u0010´\u0001\u001a\u00030±\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b²\u0001\u0010³\u0001R\u001a\u0010¶\u0001\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bµ\u0001\u0010TR\u001a\u0010¸\u0001\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b·\u0001\u0010TR\u001a\u0010º\u0001\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¹\u0001\u0010TR\u001a\u0010¼\u0001\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b»\u0001\u0010TR\u001b\u0010¾\u0001\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b½\u0001\u0010\u009f\u0001R\u001a\u0010À\u0001\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¿\u0001\u0010dR\u001a\u0010Â\u0001\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÁ\u0001\u0010dR\u001a\u0010Ä\u0001\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÃ\u0001\u0010dR\u001a\u0010Æ\u0001\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÅ\u0001\u0010dR\u001a\u0010È\u0001\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÇ\u0001\u0010dR\u001a\u0010Ê\u0001\u001a\u00030\u0094\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÉ\u0001\u0010\u0096\u0001R\u001a\u0010Ì\u0001\u001a\u00030\u0082\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bË\u0001\u0010\u0084\u0001R\u0018\u0010Ð\u0001\u001a\u00030Í\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÎ\u0001\u0010Ï\u0001R\u0016\u0010Ò\u0001\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÑ\u0001\u0010\u001c¨\u0006Ó\u0001"}, d2 = {"Lcom/paytmbank/walletnew/QijDsxJ;", "Lcom/paytmbank/walletnew/W8ZYB;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankFragment;", "<init>", "()V", "", "mEx3H", "dxmdhl6", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/graphics/Bitmap;", "sxFvHXY", "(Landroid/view/View;)Landroid/graphics/Bitmap;", "onPause", "ekiPo", "catQJwg", "", "lF33E", "()Z", "zECWbFJ", "oBgel", "yhZm6", "zHXKq7", "iQdQxA", "eKMa02P", "kizXFy", "eLTtT", "ncaY0ovd", "b2Rm3GCi", "nZA6mbkU", "awwDYus", "l67YuttP", ScanNPayPaymentsConstants.KEY_BUNDLE, "eYV4OT", "(Landroid/os/Bundle;)V", "zQo6G", "tGEOvI2", "ujRx4Hw0", "fNlKEW8", "k1LND7E1", "Lnet/one97/paytm/common/entity/ExtendedTxnInfo;", "Lcom/paytmbank/walletnew/walletlibalias/WalletExtendedTxnInfo;", p497q7.SFMiYa.COUNTLY_EVENT_KEY_TRANSACTION, "isToShowAmount", "verQq", "(Lnet/one97/paytm/common/entity/ExtendedTxnInfo;Z)V", "", "orderId", "gPR8wSDL", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "extendedTxnInfo", "oTNo2", "(Ljava/util/ArrayList;)V", "gstCharge", "Landroid/widget/TextView;", "tvGst", "y2LsG", "(Ljava/lang/String;Landroid/widget/TextView;)V", "convenienceFee", "tvAmt", "layout", "bPMWP", "(Ljava/lang/String;Landroid/widget/TextView;Landroid/view/View;)V", "oXxpXY", "Lcom/paytmbank/walletnew/passbook/beans/PBCJRTransaction;", "njNibPNp", "Lcom/paytmbank/walletnew/passbook/beans/PBCJRTransaction;", "mTransactionInstance", "vo5p9AUA", "Ljava/lang/String;", "mTabName", "gmzPK", "Landroid/widget/TextView;", "mNarrationTv", "zYD7SXW6", "mAmountTv", "xINpNt2d", "mDateTimeTv", "fdmP9GD", "mDescTv", "vskcqLTQ", "mWalletTxnIdTv", "pz7TsV", "mTxt1", "dNE3s", "mTxt4", "Landroid/widget/ImageView;", "i2VlO", "Landroid/widget/ImageView;", "mStatusIcon", "zigsCJW", "mImv1", "ca3iT", "mImv2", "bBHqyf", "mTitle1", "xnFvJEz", "mTxt2", "cOkM2", "mTxt3", "sRtu3PUY", "mTitle2", "ytgMq", "mTxt5", "lw3QOa", "mTxt6", "qLTwSRg", "txtpaymode", "kEFka3", "mTvBuyGv", "nhkrxQ", "imv1Text", "gzG2nSGx", "tv_gst", "aunfN", "mRepeatPaymentTv", "lxTJQA", "lifafaType", "Landroid/widget/RelativeLayout;", "c7YX1WU9", "Landroid/widget/RelativeLayout;", "mNeedHelpRl", "unpHX", "mRecentTransactionRl", "jac3rpKK", "rlAutoAddMoney", "egwiL", "mRecentTransactionTv", "hPPIn", "tvClosingBalance", "tEbMphw", "deviderClosingBalance", "vzUOf", "gvDetailLayout", "tsE7SX", "gvNumber", "Landroid/widget/LinearLayout;", "rNBr2J6", "Landroid/widget/LinearLayout;", "llGvNumberLayout", "gWHlGdCk", "gvExpiry", "mmRtg", "singleGvId", "iAc5tE", "multipleGvHeader", "jjhZYMmG", "Landroid/view/View;", "gv_separator", "xDFeab8G", "mTransactionDetailLayout", "kTQyJgB", "gvTitile", "qfNLGfG", "gvidDevider", "iKLSkMU1", "tvConvenienceFeeAmt", "pl7gz", "gvOrderDetailLayout", "dUMDR3", "tvGvTransactionId", "utI2b6", "tvWalletTranId", "qIFPdAS", "tvGvIssuedBy", "", "rIHX3", "I", "mSubWalletType", "rVVCuD", "tvGvTxnViewAll", "jG3Kcwxd", "mTagTv", "pLwVUFgf", "tvCCFeeNote", "x7Pg0Y", "tvTxnDescription4", "lMYBjm1Z", "separatorViewTop", "fhDfH", "mBackArrow", "xKNXp", "infoIcon", "w8CBmK", "rcTxnArrow", "yTL1Gt", "ivAutoAddArrow", "cYUiV", "ivNeedHelpArrow", "v89owQ", "llConvenienceFee", "pJRO5", "llConvenienceFeeParent", "Ljava/lang/Runnable;", "t6vEnjR", "Ljava/lang/Runnable;", "shareScreenRunnable", "wPmIc", "isPostcard", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QijDsxJ extends W8ZYB {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public TextView mRepeatPaymentTv;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public TextView mTitle1;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public RelativeLayout mNeedHelpRl;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public TextView mTxt3;

    /* JADX INFO: renamed from: cYUiV, reason: from kotlin metadata */
    public ImageView ivNeedHelpArrow;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public ImageView mImv2;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public TextView mTxt4;

    /* JADX INFO: renamed from: dUMDR3, reason: from kotlin metadata */
    public TextView tvGvTransactionId;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public TextView mRecentTransactionTv;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public TextView mDescTv;

    /* JADX INFO: renamed from: fhDfH, reason: from kotlin metadata */
    public ImageView mBackArrow;

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public TextView gvExpiry;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public TextView mNarrationTv;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public TextView tv_gst;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public TextView tvClosingBalance;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public ImageView mStatusIcon;

    /* JADX INFO: renamed from: iAc5tE, reason: from kotlin metadata */
    public TextView multipleGvHeader;

    /* JADX INFO: renamed from: iKLSkMU1, reason: from kotlin metadata */
    public TextView tvConvenienceFeeAmt;

    /* JADX INFO: renamed from: jG3Kcwxd, reason: from kotlin metadata */
    public TextView mTagTv;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public RelativeLayout rlAutoAddMoney;

    /* JADX INFO: renamed from: jjhZYMmG, reason: from kotlin metadata */
    public View gv_separator;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public TextView mTvBuyGv;

    /* JADX INFO: renamed from: kTQyJgB, reason: from kotlin metadata */
    public String gvTitile;

    /* JADX INFO: renamed from: lMYBjm1Z, reason: from kotlin metadata */
    public View separatorViewTop;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public TextView mTxt6;

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public TextView singleGvId;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public TextView imv1Text;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public PBCJRTransaction mTransactionInstance;

    /* JADX INFO: renamed from: pJRO5, reason: from kotlin metadata */
    public RelativeLayout llConvenienceFeeParent;

    /* JADX INFO: renamed from: pLwVUFgf, reason: from kotlin metadata */
    public TextView tvCCFeeNote;

    /* JADX INFO: renamed from: pl7gz, reason: from kotlin metadata */
    public RelativeLayout gvOrderDetailLayout;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public TextView mTxt1;

    /* JADX INFO: renamed from: qIFPdAS, reason: from kotlin metadata */
    public TextView tvGvIssuedBy;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public TextView txtpaymode;

    /* JADX INFO: renamed from: qfNLGfG, reason: from kotlin metadata */
    public View gvidDevider;

    /* JADX INFO: renamed from: rIHX3, reason: from kotlin metadata */
    public int mSubWalletType;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public LinearLayout llGvNumberLayout;

    /* JADX INFO: renamed from: rVVCuD, reason: from kotlin metadata */
    public TextView tvGvTxnViewAll;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public TextView mTitle2;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public TextView deviderClosingBalance;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public TextView gvNumber;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public RelativeLayout mRecentTransactionRl;

    /* JADX INFO: renamed from: utI2b6, reason: from kotlin metadata */
    public TextView tvWalletTranId;

    /* JADX INFO: renamed from: v89owQ, reason: from kotlin metadata */
    public LinearLayout llConvenienceFee;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public String mTabName;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public TextView mWalletTxnIdTv;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public RelativeLayout gvDetailLayout;

    /* JADX INFO: renamed from: w8CBmK, reason: from kotlin metadata */
    public ImageView rcTxnArrow;

    /* JADX INFO: renamed from: x7Pg0Y, reason: from kotlin metadata */
    public TextView tvTxnDescription4;

    /* JADX INFO: renamed from: xDFeab8G, reason: from kotlin metadata */
    public LinearLayout mTransactionDetailLayout;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public TextView mDateTimeTv;

    /* JADX INFO: renamed from: xKNXp, reason: from kotlin metadata */
    public ImageView infoIcon;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public TextView mTxt2;

    /* JADX INFO: renamed from: yTL1Gt, reason: from kotlin metadata */
    public ImageView ivAutoAddArrow;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public TextView mTxt5;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public TextView mAmountTv;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public ImageView mImv1;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public String lifafaType = "SENT";

    /* JADX INFO: renamed from: t6vEnjR, reason: from kotlin metadata */
    public final Runnable shareScreenRunnable = new Runnable() { // from class: com.paytmbank.walletnew.HNP3SN
        @Override // java.lang.Runnable
        public final void run() {
            QijDsxJ.dtqdTx(this.njNibPNp);
        }
    };

    public static final void aDAs2Wj(QijDsxJ qijDsxJ, View view) {
        FragmentActivity activity;
        if (!qijDsxJ.isAdded() || (activity = qijDsxJ.getActivity()) == null) {
            return;
        }
        activity.finish();
    }

    public static final void bbm3Ae8Q(QijDsxJ qijDsxJ, View view) {
        if (qijDsxJ.getActivity() == null || qijDsxJ.requireActivity().isFinishing()) {
            return;
        }
        qijDsxJ.startActivity(new Intent(qijDsxJ.getActivity(), PassbookHelper.getImplListener().getAddMoneyToGVActivity()));
        FragmentActivity activity = qijDsxJ.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public static final void cHqesYC(QijDsxJ qijDsxJ, View view) {
        Intent intent = new Intent(qijDsxJ.getContext(), (Class<?>) RecentTransactionsActivity.class);
        intent.putExtra("data", qijDsxJ.mTransactionInstance);
        qijDsxJ.startActivity(intent);
        if (qijDsxJ.mSubWalletType == PassbookType.GIFT_VOUCHER.getValue()) {
            F2eIDhA8.zDWsfFRp(qijDsxJ.getContext(), "gift_voucher", "gv_added_recent_link_clicked", null, null, null, "/passbook/gift-voucher", "WALLET");
        }
    }

    public static final void dtqdTx(QijDsxJ qijDsxJ) {
        String str;
        try {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("image/png");
            intent.putExtra("android.intent.extra.SUBJECT", qijDsxJ.getString(KOcix7AQ.wallet_passbook_post_payment_share_subject));
            PBCJRTransaction pBCJRTransaction = qijDsxJ.mTransactionInstance;
            if (pBCJRTransaction != null) {
                str = pBCJRTransaction.getMTxnDesc1();
            } else {
                str = "";
            }
            intent.putExtra("android.intent.extra.TEXT", str);
            Bitmap bitmapSxFvHXY = qijDsxJ.sxFvHXY(qijDsxJ.getView());
            if (bitmapSxFvHXY != null) {
                Context contextRequireContext = qijDsxJ.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                Uri uriFromBitmapLegacyOrQ = PassbookAppUtils.getUriFromBitmapLegacyOrQ(contextRequireContext, bitmapSxFvHXY);
                if (uriFromBitmapLegacyOrQ == null) {
                    return;
                }
                intent.putExtra("android.intent.extra.STREAM", uriFromBitmapLegacyOrQ);
                Intent intentCreateChooser = Intent.createChooser(intent, qijDsxJ.getString(KOcix7AQ.wallet_passbook_post_payment_share_title));
                Intrinsics.checkNotNullExpressionValue(intentCreateChooser, "createChooser(...)");
                if (intentCreateChooser.resolveActivity(qijDsxJ.requireContext().getPackageManager()) != null) {
                    qijDsxJ.startActivity(intentCreateChooser);
                } else {
                    Toast.makeText(qijDsxJ.getActivity(), qijDsxJ.getString(KOcix7AQ.wallet_passbook_no_app_found), 1).show();
                }
            }
        } catch (Exception unused) {
        }
    }

    public static final void egPsQi(QijDsxJ qijDsxJ, View view) {
        PassbookHelper.getImplListener().fireDeeplink(NaInibRC.rjljd6i().eLbhX59K(), qijDsxJ.getActivity());
        F2eIDhA8.zDWsfFRp(qijDsxJ.getContext(), "Passbook", "AAM_clicked_L3", null, null, null, "Wallet Passbook", "WALLET");
    }

    public static final void ii763sXT(QijDsxJ qijDsxJ, View view) {
        qijDsxJ.dxmdhl6();
    }

    public static final void k5jtefQd(String str, String str2, String str3, String str4, String str5, QijDsxJ qijDsxJ, View view) {
        Bundle bundle = new Bundle();
        bundle.putString("subHeader", str);
        bundle.putString("conveniencefee", str2);
        bundle.putString("gstCharge", str3);
        bundle.putString("totalFeeAmount", str4);
        bundle.putString("gstPercentage", str5);
        qijDsxJ.eYV4OT(bundle);
    }

    private final void mEx3H() {
        ImageView imageView = this.ivAutoAddArrow;
        if (imageView != null) {
            imageView.setColorFilter(GOEop.wallet_white_500);
        }
        ImageView imageView2 = this.ivNeedHelpArrow;
        if (imageView2 != null) {
            imageView2.setColorFilter(GOEop.wallet_white_500);
        }
        ImageView imageView3 = this.rcTxnArrow;
        if (imageView3 != null) {
            imageView3.setColorFilter(GOEop.wallet_white_500);
        }
    }

    public static final void nixfT0(QijDsxJ qijDsxJ, View view) {
        PBCJRTransaction pBCJRTransaction = qijDsxJ.mTransactionInstance;
        Intrinsics.checkNotNull(pBCJRTransaction);
        ArrayList<ExtendedTxnInfo> extendedTxnInfo = pBCJRTransaction.getExtendedTxnInfo();
        Intrinsics.checkNotNull(extendedTxnInfo);
        qijDsxJ.oTNo2(extendedTxnInfo);
    }

    public static final void rVUZ0kT(String str, String str2, String str3, String str4, QijDsxJ qijDsxJ, View view) {
        Bundle bundle = new Bundle();
        bundle.putString("subHeader", str);
        bundle.putString("conveniencefee", str2);
        bundle.putString("gstCharge", str3);
        bundle.putString("totalFeeAmount", str4);
        qijDsxJ.eYV4OT(bundle);
    }

    public static final void wfoNLtWI(QijDsxJ qijDsxJ, View view) {
        qijDsxJ.oBgel();
    }

    public static final void xUx1Ru(QijDsxJ qijDsxJ, View view) {
        qijDsxJ.zECWbFJ();
    }

    public static final void xdu68(QijDsxJ qijDsxJ) {
        if (qijDsxJ.getActivity() == null || !(qijDsxJ.getActivity() instanceof PassbookTransactionDetailsActivity)) {
            return;
        }
        FragmentActivity activity = qijDsxJ.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.transactionDetail.PassbookTransactionDetailsActivity");
        ((PassbookTransactionDetailsActivity) activity).hideLoader();
    }

    public static final void zqnm7T(QijDsxJ qijDsxJ, View view) {
        Intent intent = new Intent(qijDsxJ.getActivity(), PassbookHelper.getImplListener().getAJROrderSummaryActivityClass());
        intent.putExtra("From", "Order_gv_detail");
        PBCJRTransaction pBCJRTransaction = qijDsxJ.mTransactionInstance;
        Intrinsics.checkNotNull(pBCJRTransaction);
        String mTxnDescription1 = pBCJRTransaction.getMTxnDescription1();
        Intrinsics.checkNotNull(mTxnDescription1);
        intent.putExtra("order_id", qijDsxJ.gPR8wSDL(mTxnDescription1));
        FragmentActivity activity = qijDsxJ.getActivity();
        if (activity != null) {
            activity.startActivity(intent);
        }
    }

    public final void awwDYus() {
        TextView textView;
        TextView textView2 = this.mRepeatPaymentTv;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        TextView textView3 = this.mTitle1;
        if (textView3 != null) {
            textView3.setText(KOcix7AQ.wallet_passbook_from);
        }
        PBCJRTransaction pBCJRTransaction = this.mTransactionInstance;
        String mTxnFrom = pBCJRTransaction != null ? pBCJRTransaction.getMTxnFrom() : null;
        if (mTxnFrom != null && (textView = this.mTxt1) != null) {
            textView.setText(mTxnFrom);
        }
        PBCJRTransaction pBCJRTransaction2 = this.mTransactionInstance;
        String mTxnDesc1 = pBCJRTransaction2 != null ? pBCJRTransaction2.getMTxnDesc1() : null;
        TextView textView4 = this.mTxt2;
        if (textView4 != null) {
            textView4.setText(mTxnDesc1);
        }
        TextView textView5 = this.mTxt3;
        if (textView5 != null) {
            textView5.setVisibility(8);
        }
        TextView textView6 = this.mTitle2;
        if (textView6 != null) {
            textView6.setText(KOcix7AQ.wallet_passbook_in_your);
        }
        TextView textView7 = this.mTxt4;
        if (textView7 != null) {
            textView7.setText(KOcix7AQ.wallet_passbook_paytm_wallet);
        }
        TextView textView8 = this.mTxt5;
        if (textView8 != null) {
            textView8.setVisibility(8);
        }
        TextView textView9 = this.mTxt6;
        if (textView9 != null) {
            String string = getString(KOcix7AQ.wallet_passbook_dtl_wallet_transaction_id);
            PBCJRTransaction pBCJRTransaction3 = this.mTransactionInstance;
            textView9.setText(String.format(string, pBCJRTransaction3 != null ? pBCJRTransaction3.getMWalletOrderId() : null));
        }
        PassbookTransactionDetailsActivity.Companion companion = PassbookTransactionDetailsActivity.INSTANCE;
        Context context = getContext();
        TextView textView10 = this.mTxt6;
        PBCJRTransaction pBCJRTransaction4 = this.mTransactionInstance;
        companion.zDWsfFRp(context, textView10, pBCJRTransaction4 != null ? pBCJRTransaction4.getMWalletOrderId() : null, getString(KOcix7AQ.wallet_passbook_transaction_id_copied));
        ImageView imageView = this.mImv2;
        Intrinsics.checkNotNull(imageView);
        Context context2 = getContext();
        imageView.setImageDrawable(context2 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context2, VxC6IxVA.wallet_pass_ic_wallet) : null);
        Context context3 = getContext();
        Drawable drawableOsx7Pl0E = context3 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context3, VxC6IxVA.wallet_pass_passbook_summary_item_icon_bg) : null;
        ImageView imageView2 = this.mImv2;
        Intrinsics.checkNotNull(imageView2);
        imageView2.setBackground(drawableOsx7Pl0E);
        TextView textView11 = this.mDescTv;
        if (textView11 != null) {
            textView11.setVisibility(8);
        }
    }

    public final void b2Rm3GCi() {
        if (getContext() == null) {
            return;
        }
        TextView textView = this.mRepeatPaymentTv;
        if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView2 = this.mTitle1;
        if (textView2 != null) {
            textView2.setText(KOcix7AQ.wallet_passbook_from);
        }
        PBCJRTransaction pBCJRTransaction = this.mTransactionInstance;
        String mTxnDescription1 = pBCJRTransaction != null ? pBCJRTransaction.getMTxnDescription1() : null;
        TextView textView3 = this.mTxt1;
        if (textView3 != null) {
            textView3.setText(mTxnDescription1);
        }
        TextView textView4 = this.mTxt2;
        if (textView4 != null) {
            PBCJRTransaction pBCJRTransaction2 = this.mTransactionInstance;
            textView4.setText(pBCJRTransaction2 != null ? pBCJRTransaction2.getMTxnDesc2() : null);
        }
        TextView textView5 = this.mTxt3;
        if (textView5 != null) {
            PBCJRTransaction pBCJRTransaction3 = this.mTransactionInstance;
            textView5.setText(pBCJRTransaction3 != null ? pBCJRTransaction3.getMTxnDesc4() : null);
        }
        TextView textView6 = this.mDescTv;
        if (textView6 != null) {
            textView6.setVisibility(8);
        }
        PBCJRTransaction pBCJRTransaction4 = this.mTransactionInstance;
        String mImageUrl = pBCJRTransaction4 != null ? pBCJRTransaction4.getMImageUrl() : null;
        ImageView imageView = this.mImv1;
        Intrinsics.checkNotNull(imageView);
        imageView.setPadding(0, 0, 0, 0);
        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
        ImageView imageView2 = this.mImv1;
        Intrinsics.checkNotNull(imageView2);
        Context context = imageView2.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), mImageUrl, null, 2, null), this.mImv1, null, 2, null);
        TextView textView7 = this.mTitle2;
        if (textView7 != null) {
            textView7.setText(KOcix7AQ.wallet_passbook_in_your);
        }
        TextView textView8 = this.mTxt4;
        if (textView8 != null) {
            textView8.setText(KOcix7AQ.wallet_passbook_paytm_wallet);
        }
        String string = getString(KOcix7AQ.wallet_passbook_dtl_wallet_transaction_id);
        PBCJRTransaction pBCJRTransaction5 = this.mTransactionInstance;
        String str = String.format(string, pBCJRTransaction5 != null ? pBCJRTransaction5.getMWalletOrderId() : null);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        TextView textView9 = this.mTxt5;
        if (textView9 != null) {
            textView9.setText(str);
        }
        String string2 = getString(KOcix7AQ.wallet_passbook_bank_txn_id_text);
        PBCJRTransaction pBCJRTransaction6 = this.mTransactionInstance;
        String str2 = string2 + ": " + (pBCJRTransaction6 != null ? pBCJRTransaction6.getMTxnDescription3() : null);
        TextView textView10 = this.mTxt6;
        if (textView10 != null) {
            textView10.setText(str2);
        }
        PassbookTransactionDetailsActivity.Companion companion = PassbookTransactionDetailsActivity.INSTANCE;
        Context context2 = getContext();
        TextView textView11 = this.mTxt6;
        PBCJRTransaction pBCJRTransaction7 = this.mTransactionInstance;
        companion.zDWsfFRp(context2, textView11, pBCJRTransaction7 != null ? pBCJRTransaction7.getMWalletOrderId() : null, getString(KOcix7AQ.wallet_passbook_transaction_id_copied));
        ImageView imageView3 = this.mImv2;
        Intrinsics.checkNotNull(imageView3);
        Context context3 = getContext();
        imageView3.setImageDrawable(context3 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context3, VxC6IxVA.wallet_pass_ic_wallet) : null);
        Context context4 = getContext();
        Drawable drawableOsx7Pl0E = context4 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context4, VxC6IxVA.wallet_pass_passbook_summary_item_icon_bg) : null;
        ImageView imageView4 = this.mImv2;
        Intrinsics.checkNotNull(imageView4);
        imageView4.setBackground(drawableOsx7Pl0E);
    }

    public final void bPMWP(String convenienceFee, TextView tvAmt, View layout) {
        Double doubleOrNull = convenienceFee != null ? StringsKt.toDoubleOrNull(convenienceFee) : null;
        if (doubleOrNull == null || doubleOrNull.doubleValue() <= 0.0d || StringsKt.isBlank(convenienceFee)) {
            if (layout != null) {
                layout.setVisibility(8);
            }
        } else {
            if (tvAmt != null) {
                tvAmt.setText(V5yw5Kcl.eszJ2B0a(convenienceFee));
            }
            if (layout != null) {
                layout.setVisibility(0);
            }
        }
    }

    public final void catQJwg() {
        PBCJRTransaction pBCJRTransaction = this.mTransactionInstance;
        if (StringsKt.equals(pBCJRTransaction != null ? pBCJRTransaction.getMType() : null, p497q7.SFMiYa.ORDER_ITEM_STATUS_SUCCESSFUL, true)) {
            PBCJRTransaction pBCJRTransaction2 = this.mTransactionInstance;
            if (!TextUtils.isEmpty(pBCJRTransaction2 != null ? pBCJRTransaction2.getTxnHeading3() : null) && !lF33E()) {
                TextView textView = this.tvCCFeeNote;
                if (textView != null) {
                    textView.setVisibility(0);
                }
                TextView textView2 = this.tvCCFeeNote;
                if (textView2 != null) {
                    PBCJRTransaction pBCJRTransaction3 = this.mTransactionInstance;
                    textView2.setText(pBCJRTransaction3 != null ? pBCJRTransaction3.getTxnHeading3() : null);
                    return;
                }
                return;
            }
        }
        TextView textView3 = this.tvCCFeeNote;
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
    }

    public final boolean eKMa02P() {
        ThemesMetaDataModelPassbook themeInfo;
        ThemesIconsDataModel themes;
        ArrayList<IconMetaDataModel> thumbnailView;
        IconMetaDataModel iconMetaDataModel;
        try {
            PBCJRTransaction pBCJRTransaction = this.mTransactionInstance;
            String url1 = (pBCJRTransaction == null || (themeInfo = pBCJRTransaction.getThemeInfo()) == null || (themes = themeInfo.getThemes()) == null || (thumbnailView = themes.getThumbnailView()) == null || (iconMetaDataModel = thumbnailView.get(4)) == null) ? null : iconMetaDataModel.getUrl1();
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
            ImageView imageView = this.mImv1;
            Intrinsics.checkNotNull(imageView);
            Context context = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), url1, null, 2, null), this.mImv1, null, 2, null);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public final void eYV4OT(Bundle bundle) {
        N1vNRFSd n1vNRFSd = new N1vNRFSd();
        n1vNRFSd.setArguments(bundle);
        n1vNRFSd.show(getChildFragmentManager(), "ChargesBottomSheet");
    }

    public final void ekiPo() {
        PBCJRTransaction pBCJRTransaction = this.mTransactionInstance;
        if (StringsKt.equals(pBCJRTransaction != null ? pBCJRTransaction.getMType() : null, "53", true)) {
            PBCJRTransaction pBCJRTransaction2 = this.mTransactionInstance;
            if (TextUtils.isEmpty(pBCJRTransaction2 != null ? pBCJRTransaction2.getMTxnDescription4() : null)) {
                return;
            }
            TextView textView = this.tvTxnDescription4;
            if (textView != null) {
                textView.setVisibility(0);
            }
            View view = this.separatorViewTop;
            Intrinsics.checkNotNull(view);
            view.setVisibility(0);
            TextView textView2 = this.tvTxnDescription4;
            if (textView2 != null) {
                PBCJRTransaction pBCJRTransaction3 = this.mTransactionInstance;
                textView2.setText(pBCJRTransaction3 != null ? pBCJRTransaction3.getMTxnDescription4() : null);
            }
        }
    }

    public final void fNlKEW8() {
        RelativeLayout relativeLayout;
        boolean booleanFromGTM = PassbookHelper.getImplListener().getBooleanFromGTM(Mjg9EEu.eszJ2B0a.aXYSYCVY(), true);
        if (PassbookHelper.getImplListener().isWalletAutoAddMoneyCTAEnabled() && booleanFromGTM) {
            PBCJRTransaction pBCJRTransaction = this.mTransactionInstance;
            if (!StringsKt.equals(pBCJRTransaction != null ? pBCJRTransaction.getMType() : null, p497q7.SFMiYa.ORDER_ITEM_STATUS_SUCCESSFUL, true) || (relativeLayout = this.rlAutoAddMoney) == null) {
                return;
            }
            relativeLayout.setVisibility(0);
        }
    }

    public final String gPR8wSDL(String orderId) {
        try {
            Long.parseLong(orderId);
            return orderId;
        } catch (Exception unused) {
            String strSubstring = orderId.substring(StringsKt.indexOf$default((CharSequence) orderId, Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, 0, false, 6, (Object) null) + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0045  */
    public final void iQdQxA() {
        if (getContext() == null) {
            return;
        }
        PBCJRTransaction pBCJRTransaction = this.mTransactionInstance;
        String mType = pBCJRTransaction != null ? pBCJRTransaction.getMType() : null;
        if (mType != null) {
            int iHashCode = mType.hashCode();
            if (iHashCode != 53) {
                if (iHashCode != 56) {
                    if (iHashCode == 1691 && mType.equals("50")) {
                        this.lifafaType = "SENT";
                    }
                } else if (mType.equals("8")) {
                    this.lifafaType = p497q7.SFMiYa.TYPE_DIGITAL_GOLD_RECEIVED_UPPER;
                }
            } else if (mType.equals("5")) {
                this.lifafaType = p497q7.SFMiYa.TYPE_DIGITAL_GOLD_RECEIVED_UPPER;
            }
        }
        TextView textView = this.mTitle1;
        if (textView != null) {
            textView.setText(KOcix7AQ.wallet_passbook_sent_to);
        }
        TextView textView2 = this.mTxt1;
        if (textView2 != null) {
            PBCJRTransaction pBCJRTransaction2 = this.mTransactionInstance;
            textView2.setText(pBCJRTransaction2 != null ? pBCJRTransaction2.getMTxnDesc1() : null);
        }
        TextView textView3 = this.mTxt2;
        if (textView3 != null) {
            PBCJRTransaction pBCJRTransaction3 = this.mTransactionInstance;
            textView3.setText(pBCJRTransaction3 != null ? pBCJRTransaction3.getMTxnDesc3() : null);
        }
        PBCJRTransaction pBCJRTransaction4 = this.mTransactionInstance;
        String mImageUrl = pBCJRTransaction4 != null ? pBCJRTransaction4.getMImageUrl() : null;
        ImageView imageView = this.mImv1;
        Intrinsics.checkNotNull(imageView);
        imageView.setPadding(0, 0, 0, 0);
        if (!eKMa02P()) {
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
            ImageView imageView2 = this.mImv1;
            Intrinsics.checkNotNull(imageView2);
            Context context = imageView2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), mImageUrl, null, 2, null), this.mImv1, null, 2, null);
        }
        TextView textView4 = this.mTxt3;
        if (textView4 != null) {
            textView4.setVisibility(8);
        }
        TextView textView5 = this.mTitle2;
        if (textView5 != null) {
            textView5.setText(KOcix7AQ.wallet_passbook_sent_from1);
        }
        TextView textView6 = this.mTxt4;
        if (textView6 != null) {
            textView6.setText(KOcix7AQ.wallet_passbook_your_paytm_wallet);
        }
        String string = getString(KOcix7AQ.wallet_passbook_dtl_wallet_transaction_id);
        PBCJRTransaction pBCJRTransaction5 = this.mTransactionInstance;
        String str = String.format(string, pBCJRTransaction5 != null ? pBCJRTransaction5.getMWalletOrderId() : null);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        TextView textView7 = this.mTxt5;
        if (textView7 != null) {
            textView7.setText(str);
        }
        PassbookTransactionDetailsActivity.Companion companion = PassbookTransactionDetailsActivity.INSTANCE;
        Context context2 = getContext();
        TextView textView8 = this.mTxt5;
        PBCJRTransaction pBCJRTransaction6 = this.mTransactionInstance;
        companion.zDWsfFRp(context2, textView8, pBCJRTransaction6 != null ? pBCJRTransaction6.getMWalletOrderId() : null, getString(KOcix7AQ.wallet_passbook_transaction_id_copied));
        TextView textView9 = this.mTxt6;
        if (textView9 != null) {
            textView9.setVisibility(8);
        }
        TextView textView10 = this.mDescTv;
        if (textView10 != null) {
            textView10.setVisibility(8);
        }
        ImageView imageView3 = this.mImv2;
        Intrinsics.checkNotNull(imageView3);
        imageView3.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(requireContext(), VxC6IxVA.wallet_pass_ic_wallet));
        Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(requireContext(), VxC6IxVA.wallet_pass_passbook_summary_item_icon_bg);
        ImageView imageView4 = this.mImv2;
        Intrinsics.checkNotNull(imageView4);
        imageView4.setBackground(drawableOsx7Pl0E);
    }

    public final void k1LND7E1() {
        PBCJRTransaction pBCJRTransaction;
        RelativeLayout relativeLayout = this.mRecentTransactionRl;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        RelativeLayout relativeLayout2 = this.mRecentTransactionRl;
        if (relativeLayout2 != null) {
            relativeLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.O4802q
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    QijDsxJ.cHqesYC(this.njNibPNp, view);
                }
            });
        }
        Context context = getContext();
        String strZDWsfFRp = (context == null || (pBCJRTransaction = this.mTransactionInstance) == null) ? null : IY86dI.eszJ2B0a.zDWsfFRp(context, pBCJRTransaction);
        TextView textView = this.mRecentTransactionTv;
        if (textView != null) {
            textView.setText(strZDWsfFRp);
        }
    }

    /* JADX WARN: Code duplicated, block: B:241:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:244:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:247:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:250:0x0420  */
    /* JADX WARN: Code duplicated, block: B:253:0x0427  */
    /* JADX WARN: Instruction removed from duplicated block: B:247:0x03e7, please report this as an issue */
    public final void kizXFy() {
        String upperCase;
        String mTxnFromImageUrl;
        TextView textView;
        String str;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        TextView textView5;
        ArrayList<ExtendedTxnInfo> extendedTxnInfo;
        ExtendedTxnInfo extendedTxnInfo2;
        ArrayList<ExtendedTxnInfo> extendedTxnInfo3;
        String upperCase2;
        String mTxnFromImageUrl2;
        TextView textView6;
        PBCJRTransaction pBCJRTransaction = this.mTransactionInstance;
        String mTxnStatus = pBCJRTransaction != null ? pBCJRTransaction.getMTxnStatus() : null;
        String giftVoucherTitleNew = PassbookHelper.getImplListener().getGiftVoucherTitleNew(getActivity());
        if (giftVoucherTitleNew == null) {
            giftVoucherTitleNew = "";
        }
        this.gvTitile = giftVoucherTitleNew;
        View view = this.gvidDevider;
        Intrinsics.checkNotNull(view);
        view.setVisibility(0);
        TextView textView7 = this.mTitle1;
        if (textView7 != null) {
            PBCJRTransaction pBCJRTransaction2 = this.mTransactionInstance;
            textView7.setText(pBCJRTransaction2 != null ? pBCJRTransaction2.getMTxnDesc2() : null);
        }
        TextView textView8 = this.mTxt1;
        if (textView8 != null) {
            PBCJRTransaction pBCJRTransaction3 = this.mTransactionInstance;
            textView8.setText(pBCJRTransaction3 != null ? pBCJRTransaction3.getMTxnFrom() : null);
        }
        PBCJRTransaction pBCJRTransaction4 = this.mTransactionInstance;
        if (!TextUtils.isEmpty(pBCJRTransaction4 != null ? pBCJRTransaction4.getMTxnDesc4() : null) && (textView6 = this.mTxt2) != null) {
            PBCJRTransaction pBCJRTransaction5 = this.mTransactionInstance;
            textView6.setText((pBCJRTransaction5 != null ? pBCJRTransaction5.getMTxnDesc4() : null));
        }
        TextView textView9 = this.mTxt3;
        if (textView9 != null) {
            textView9.setVisibility(8);
        }
        PBCJRTransaction pBCJRTransaction6 = this.mTransactionInstance;
        String mImageUrl = pBCJRTransaction6 != null ? pBCJRTransaction6.getMImageUrl() : null;
        PBCJRTransaction pBCJRTransaction7 = this.mTransactionInstance;
        if (!TextUtils.isEmpty(pBCJRTransaction7 != null ? pBCJRTransaction7.getTxnHeading2() : null)) {
            PBCJRTransaction pBCJRTransaction8 = this.mTransactionInstance;
            if (!TextUtils.isEmpty(pBCJRTransaction8 != null ? pBCJRTransaction8.getMTxnFromImageUrl() : null)) {
                TextView textView10 = this.imv1Text;
                if (textView10 != null) {
                    textView10.setVisibility(0);
                }
                TextView textView11 = this.imv1Text;
                if (textView11 != null) {
                    PBCJRTransaction pBCJRTransaction9 = this.mTransactionInstance;
                    if (pBCJRTransaction9 == null || (mTxnFromImageUrl = pBCJRTransaction9.getMTxnFromImageUrl()) == null) {
                        upperCase = null;
                    } else {
                        Locale locale = Locale.getDefault();
                        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                        upperCase = mTxnFromImageUrl.toUpperCase(locale);
                        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    }
                    textView11.setText(upperCase);
                }
            }
        } else if (TextUtils.isEmpty(mImageUrl)) {
            PBCJRTransaction pBCJRTransaction10 = this.mTransactionInstance;
            if (!TextUtils.isEmpty(pBCJRTransaction10 != null ? pBCJRTransaction10.getMTxnFromImageUrl() : null)) {
                TextView textView12 = this.imv1Text;
                if (textView12 != null) {
                    textView12.setVisibility(0);
                }
                TextView textView13 = this.imv1Text;
                if (textView13 != null) {
                    PBCJRTransaction pBCJRTransaction11 = this.mTransactionInstance;
                    if (pBCJRTransaction11 == null || (mTxnFromImageUrl2 = pBCJRTransaction11.getMTxnFromImageUrl()) == null) {
                        upperCase2 = null;
                    } else {
                        Locale locale2 = Locale.getDefault();
                        Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
                        upperCase2 = mTxnFromImageUrl2.toUpperCase(locale2);
                        Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                    }
                    textView13.setText(upperCase2);
                }
            }
        } else {
            ImageView imageView = this.mImv1;
            Intrinsics.checkNotNull(imageView);
            imageView.setPadding(0, 0, 0, 0);
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
            ImageView imageView2 = this.mImv1;
            Intrinsics.checkNotNull(imageView2);
            Context context = imageView2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), mImageUrl, null, 2, null), this.mImv1, null, 2, null);
        }
        TextView textView14 = this.mTitle2;
        if (textView14 != null) {
            PBCJRTransaction pBCJRTransaction12 = this.mTransactionInstance;
            textView14.setText(pBCJRTransaction12 != null ? pBCJRTransaction12.getMTxnDesc3() : null);
        }
        PBCJRTransaction pBCJRTransaction13 = this.mTransactionInstance;
        String mTxnTo = pBCJRTransaction13 != null ? pBCJRTransaction13.getMTxnTo() : null;
        TextView textView15 = this.mTxt4;
        if (textView15 != null) {
            textView15.setVisibility(0);
        }
        TextView textView16 = this.mTxt4;
        if (textView16 != null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            if (mTxnTo == null) {
                mTxnTo = "";
            }
            String str2 = String.format(mTxnTo, Arrays.copyOf(new Object[]{this.gvTitile}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            textView16.setText(str2);
        }
        TextView textView17 = this.mTxt5;
        if (textView17 != null) {
            PBCJRTransaction pBCJRTransaction14 = this.mTransactionInstance;
            textView17.setText(pBCJRTransaction14 != null ? pBCJRTransaction14.getMTxnDesc1() : null);
        }
        TextView textView18 = this.mDescTv;
        if (textView18 != null) {
            textView18.setVisibility(8);
        }
        TextView textView19 = this.mTxt6;
        if (textView19 != null) {
            textView19.setVisibility(8);
        }
        PBCJRTransaction pBCJRTransaction15 = this.mTransactionInstance;
        String mTxnToImageUrl = pBCJRTransaction15 != null ? pBCJRTransaction15.getMTxnToImageUrl() : null;
        if (TextUtils.isEmpty(mTxnToImageUrl)) {
            ImageView imageView3 = this.mImv2;
            Intrinsics.checkNotNull(imageView3);
            imageView3.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(requireContext(), VxC6IxVA.wallet_pass_gift_voucher_success_icon));
            Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(requireContext(), VxC6IxVA.wallet_pass_passbook_summary_item_icon_bg);
            ImageView imageView4 = this.mImv2;
            Intrinsics.checkNotNull(imageView4);
            imageView4.setBackground(drawableOsx7Pl0E);
        } else {
            ImageView imageView5 = this.mImv2;
            Intrinsics.checkNotNull(imageView5);
            imageView5.setPadding(0, 0, 0, 0);
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR2 = com.paytm.utility.imagelib.VVpVRy.dhljW;
            ImageView imageView6 = this.mImv2;
            Intrinsics.checkNotNull(imageView6);
            Context context2 = imageView6.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR2.eszJ2B0a(context2), mTxnToImageUrl, null, 2, null), this.mImv2, null, 2, null);
        }
        RelativeLayout relativeLayout = this.gvDetailLayout;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        TextView textView20 = this.singleGvId;
        if (textView20 != null) {
            textView20.setVisibility(8);
        }
        if (StringsKt.equals("FAILURE", mTxnStatus, true)) {
            TextView textView21 = this.mTxt6;
            if (textView21 != null) {
                textView21.setVisibility(8);
            }
        } else {
            TextView textView22 = this.mTxt6;
            if (textView22 != null) {
                textView22.setVisibility(0);
            }
        }
        TextView textView23 = this.gvExpiry;
        if (textView23 != null) {
            textView23.setVisibility(8);
        }
        PBCJRTransaction pBCJRTransaction16 = this.mTransactionInstance;
        Integer numValueOf = (pBCJRTransaction16 == null || (extendedTxnInfo3 = pBCJRTransaction16.getExtendedTxnInfo()) == null) ? null : Integer.valueOf(extendedTxnInfo3.size());
        Intrinsics.checkNotNull(numValueOf);
        if (numValueOf.intValue() > 0) {
            PBCJRTransaction pBCJRTransaction17 = this.mTransactionInstance;
            String expiryTimeStamp = (pBCJRTransaction17 == null || (extendedTxnInfo = pBCJRTransaction17.getExtendedTxnInfo()) == null || (extendedTxnInfo2 = extendedTxnInfo.get(0)) == null) ? null : extendedTxnInfo2.getExpiryTimeStamp();
            TextView textView24 = this.mTxt6;
            if (textView24 != null) {
                textView24.setVisibility(0);
            }
            TextView textView25 = this.mTxt6;
            if (textView25 != null) {
                textView25.setText(String.format(getString(KOcix7AQ.wallet_passbook_gv_expiry), F2eIDhA8.osx7Pl0E(expiryTimeStamp, "yyyy-MM-dd", "dd MMM yyyy")));
            }
        }
        PBCJRTransaction pBCJRTransaction18 = this.mTransactionInstance;
        if (!TextUtils.isEmpty(pBCJRTransaction18 != null ? pBCJRTransaction18.getTxnHeading2() : null)) {
            TextView textView26 = this.mTvBuyGv;
            if (textView26 != null) {
                textView26.setVisibility(8);
            }
        } else if (PassbookHelper.getImplListener().isWalletBuySendGVCTAEnabled()) {
            PBCJRTransaction pBCJRTransaction19 = this.mTransactionInstance;
            if (TextUtils.isEmpty(pBCJRTransaction19 != null ? pBCJRTransaction19.getTxnHeading2() : null) && (textView5 = this.mTvBuyGv) != null) {
                textView5.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.JAqdjbz
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        QijDsxJ.bbm3Ae8Q(this.njNibPNp, view2);
                    }
                });
            }
        }
        RelativeLayout relativeLayout2 = this.gvOrderDetailLayout;
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(0);
        }
        String string = getString(KOcix7AQ.wallet_passbook_gv_order_id);
        PBCJRTransaction pBCJRTransaction20 = this.mTransactionInstance;
        String str3 = String.format(string, pBCJRTransaction20 != null ? pBCJRTransaction20.getMTxnDescription1() : null);
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        PBCJRTransaction pBCJRTransaction21 = this.mTransactionInstance;
        String mTxnDescription1 = pBCJRTransaction21 != null ? pBCJRTransaction21.getMTxnDescription1() : null;
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str3, mTxnDescription1 == null ? "" : mTxnDescription1, 0, false, 6, (Object) null);
        PBCJRTransaction pBCJRTransaction22 = this.mTransactionInstance;
        if (TextUtils.isEmpty(pBCJRTransaction22 != null ? pBCJRTransaction22.getTxnHeading2() : null)) {
            SpannableString spannableString = new SpannableString(str3);
            StyleSpan styleSpan = new StyleSpan(1);
            Intrinsics.checkNotNull(mTxnDescription1);
            spannableString.setSpan(styleSpan, iIndexOf$default, mTxnDescription1.length() + iIndexOf$default, 0);
            spannableString.setSpan(new ForegroundColorSpan(getResources().getColor(GOEop.color_00b9f5)), iIndexOf$default, mTxnDescription1.length() + iIndexOf$default, 0);
            TextView textView27 = this.mTxt5;
            if (textView27 != null) {
                textView27.setText(spannableString);
            }
            TextView textView28 = this.mTxt5;
            if (textView28 != null) {
                textView28.setMovementMethod(LinkMovementMethod.getInstance());
            }
        } else {
            TextView textView29 = this.mTxt5;
            if (textView29 != null) {
                textView29.setVisibility(8);
            }
        }
        TextView textView30 = this.tvGvTransactionId;
        if (textView30 != null) {
            textView30.setVisibility(0);
        }
        PBCJRTransaction pBCJRTransaction23 = this.mTransactionInstance;
        if (pBCJRTransaction23 != null && pBCJRTransaction23.getExtendedTxnInfo() != null) {
            PBCJRTransaction pBCJRTransaction24 = this.mTransactionInstance;
            if (pBCJRTransaction24 == null || pBCJRTransaction24.getExtendedTxnInfo() == null) {
                String giftVoucherTitleNew2 = PassbookHelper.getImplListener().getGiftVoucherTitleNew(getContext());
                str = giftVoucherTitleNew2 != null ? giftVoucherTitleNew2 : "";
                textView2 = this.tvGvTransactionId;
                if (textView2 != null) {
                    String string2 = getString(KOcix7AQ.wallet_passbook_no_of);
                    PBCJRTransaction pBCJRTransaction25 = this.mTransactionInstance;
                    Intrinsics.checkNotNull(pBCJRTransaction25);
                    ArrayList<ExtendedTxnInfo> extendedTxnInfo4 = pBCJRTransaction25.getExtendedTxnInfo();
                    Intrinsics.checkNotNull(extendedTxnInfo4);
                    textView2.setText(string2 + " " + str + ": " + extendedTxnInfo4.size());
                }
                textView3 = this.tvGvTxnViewAll;
                if (textView3 != null) {
                    textView3.setVisibility(0);
                }
                textView4 = this.tvGvTxnViewAll;
                if (textView4 != null) {
                    textView4.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.FjZwupG8
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            QijDsxJ.nixfT0(this.njNibPNp, view2);
                        }
                    });
                }
            } else {
                PBCJRTransaction pBCJRTransaction26 = this.mTransactionInstance;
                Intrinsics.checkNotNull(pBCJRTransaction26);
                ArrayList<ExtendedTxnInfo> extendedTxnInfo5 = pBCJRTransaction26.getExtendedTxnInfo();
                Intrinsics.checkNotNull(extendedTxnInfo5);
                if (extendedTxnInfo5.size() <= 1) {
                    PBCJRTransaction pBCJRTransaction27 = this.mTransactionInstance;
                    Intrinsics.checkNotNull(pBCJRTransaction27);
                    ArrayList<ExtendedTxnInfo> extendedTxnInfo6 = pBCJRTransaction27.getExtendedTxnInfo();
                    Intrinsics.checkNotNull(extendedTxnInfo6);
                    ExtendedTxnInfo extendedTxnInfo7 = extendedTxnInfo6.get(0);
                    if (TextUtils.isEmpty(extendedTxnInfo7 != null ? extendedTxnInfo7.getWalletId() : null)) {
                        TextView textView31 = this.tvGvTransactionId;
                        if (textView31 != null) {
                            textView31.setVisibility(8);
                        }
                    } else {
                        TextView textView32 = this.tvGvTransactionId;
                        if (textView32 != null) {
                            String string3 = getString(KOcix7AQ.wallet_passbook_giftv_id);
                            PBCJRTransaction pBCJRTransaction28 = this.mTransactionInstance;
                            Intrinsics.checkNotNull(pBCJRTransaction28);
                            String txnHeading1 = pBCJRTransaction28.getTxnHeading1();
                            PBCJRTransaction pBCJRTransaction29 = this.mTransactionInstance;
                            Intrinsics.checkNotNull(pBCJRTransaction29);
                            ArrayList<ExtendedTxnInfo> extendedTxnInfo8 = pBCJRTransaction29.getExtendedTxnInfo();
                            Intrinsics.checkNotNull(extendedTxnInfo8);
                            ExtendedTxnInfo extendedTxnInfo9 = extendedTxnInfo8.get(0);
                            Intrinsics.checkNotNull(extendedTxnInfo9);
                            textView32.setText(String.format(string3, txnHeading1, extendedTxnInfo9.getWalletId()));
                        }
                    }
                } else {
                    String giftVoucherTitleNew3 = PassbookHelper.getImplListener().getGiftVoucherTitleNew(getContext());
                    if (giftVoucherTitleNew3 != null) {
                    }
                    textView2 = this.tvGvTransactionId;
                    if (textView2 != null) {
                        String string4 = getString(KOcix7AQ.wallet_passbook_no_of);
                        PBCJRTransaction pBCJRTransaction210 = this.mTransactionInstance;
                        Intrinsics.checkNotNull(pBCJRTransaction210);
                        ArrayList<ExtendedTxnInfo> extendedTxnInfo10 = pBCJRTransaction210.getExtendedTxnInfo();
                        Intrinsics.checkNotNull(extendedTxnInfo10);
                        textView2.setText(string4 + " " + str + ": " + extendedTxnInfo10.size());
                    }
                    textView3 = this.tvGvTxnViewAll;
                    if (textView3 != null) {
                        textView3.setVisibility(0);
                    }
                    textView4 = this.tvGvTxnViewAll;
                    if (textView4 != null) {
                        textView4.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.FjZwupG8
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                QijDsxJ.nixfT0(this.njNibPNp, view2);
                            }
                        });
                    }
                }
            }
        }
        PBCJRTransaction pBCJRTransaction30 = this.mTransactionInstance;
        if (pBCJRTransaction30 != null) {
            Intrinsics.checkNotNull(pBCJRTransaction30);
            if (TextUtils.isEmpty(pBCJRTransaction30.getTxnHeading2()) && (textView = this.mTxt5) != null) {
                textView.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.YyEXxj
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        QijDsxJ.zqnm7T(this.njNibPNp, view2);
                    }
                });
            }
        }
        if (this.mTransactionInstance != null) {
            if (this.mSubWalletType == PassbookType.GIFT_VOUCHER.getValue()) {
                TextView textView33 = this.tvWalletTranId;
                if (textView33 != null) {
                    String string5 = getString(KOcix7AQ.wallet_passbook_gv_wallet_tran_id);
                    PBCJRTransaction pBCJRTransaction31 = this.mTransactionInstance;
                    Intrinsics.checkNotNull(pBCJRTransaction31);
                    textView33.setText(String.format(string5, pBCJRTransaction31.getMWalletOrderId()));
                }
            } else {
                TextView textView34 = this.tvWalletTranId;
                if (textView34 != null) {
                    String string6 = getString(KOcix7AQ.wallet_passbook_gv_wallet_id);
                    PBCJRTransaction pBCJRTransaction32 = this.mTransactionInstance;
                    Intrinsics.checkNotNull(pBCJRTransaction32);
                    textView34.setText(String.format(string6, pBCJRTransaction32.getMWalletOrderId()));
                }
            }
            TextView textView35 = this.tvGvIssuedBy;
            if (textView35 != null) {
                PBCJRTransaction pBCJRTransaction33 = this.mTransactionInstance;
                Intrinsics.checkNotNull(pBCJRTransaction33);
                textView35.setText(pBCJRTransaction33.getMTxnDesc1());
            }
        }
    }

    public final void l67YuttP() {
        String mPayModeName;
        String upperCase;
        String convenienceFee;
        final String totalFeeAmount;
        FeeDetails feeDetails;
        String totalGstCharge;
        FeeDetails feeDetails2;
        FeeDetails feeDetails3;
        String string;
        PBCJRTransaction pBCJRTransaction = this.mTransactionInstance;
        View view = null;
        String mTxnStatus = pBCJRTransaction != null ? pBCJRTransaction.getMTxnStatus() : null;
        if (!StringsKt.equals("SUCCESS", mTxnStatus, true) && !StringsKt.equals("PENDING", mTxnStatus, true)) {
            if (StringsKt.equals("REFUNDED_INIT", mTxnStatus, true)) {
                ImageView imageView = this.mStatusIcon;
                Intrinsics.checkNotNull(imageView);
                imageView.setImageResource(VxC6IxVA.wallet_pending_themed);
            } else if (StringsKt.equals("REFUNDED_PENDING", mTxnStatus, true) || StringsKt.equals("REFUND_PENDING", mTxnStatus, true)) {
                ImageView imageView2 = this.mStatusIcon;
                Intrinsics.checkNotNull(imageView2);
                imageView2.setImageResource(VxC6IxVA.wallet_pending_themed);
            } else if (StringsKt.equals("REFUNDED_SUCCESS", mTxnStatus, true)) {
                ImageView imageView3 = this.mStatusIcon;
                Intrinsics.checkNotNull(imageView3);
                imageView3.setImageResource(VxC6IxVA.wallet_success_themed);
            } else {
                ImageView imageView4 = this.mStatusIcon;
                Intrinsics.checkNotNull(imageView4);
                imageView4.setImageResource(VxC6IxVA.wallet_failed_themed);
            }
        }
        TextView textView = this.mRepeatPaymentTv;
        if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView2 = this.mTitle1;
        if (textView2 != null) {
            textView2.setText(KOcix7AQ.wallet_passbook_from);
        }
        PBCJRTransaction pBCJRTransaction2 = this.mTransactionInstance;
        String mTxnDesc1 = pBCJRTransaction2 != null ? pBCJRTransaction2.getMTxnDesc1() : null;
        if (mTxnDesc1 == null) {
            PBCJRTransaction pBCJRTransaction3 = this.mTransactionInstance;
            if (StringsKt.equals(p497q7.SFMiYa.ORDER_ITEM_STATUS_SUCCESSFUL, pBCJRTransaction3 != null ? pBCJRTransaction3.getMType() : null, true)) {
                TextView textView3 = this.mTxt1;
                if (textView3 != null) {
                    textView3.setText(getString(KOcix7AQ.wallet_passbook_upi1));
                }
            } else {
                TextView textView4 = this.mTxt1;
                if (textView4 != null) {
                    textView4.setVisibility(8);
                }
            }
        } else {
            if (StringsKt.startsWith$default(mTxnDesc1, "From:", false, 2, (Object) null)) {
                String strReplace$default = StringsKt.replace$default(mTxnDesc1, "From:", "", false, 4, (Object) null);
                int length = strReplace$default.length() - 1;
                int i10 = 0;
                boolean z10 = false;
                while (i10 <= length) {
                    boolean z11 = Intrinsics.compare((int) strReplace$default.charAt(!z10 ? i10 : length), 32) <= 0;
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
                mTxnDesc1 = strReplace$default.subSequence(i10, length + 1).toString();
            }
            TextView textView5 = this.mTxt1;
            if (textView5 != null) {
                textView5.setText(mTxnDesc1);
            }
        }
        PBCJRTransaction pBCJRTransaction4 = this.mTransactionInstance;
        String mTxnDesc2 = pBCJRTransaction4 != null ? pBCJRTransaction4.getMTxnDesc2() : null;
        if (mTxnDesc2 == null) {
            TextView textView6 = this.mTxt2;
            if (textView6 != null) {
                textView6.setVisibility(8);
            }
        } else if (StringsKt.startsWith$default(mTxnDesc2, "Bank Txn ID:", false, 2, (Object) null)) {
            String strReplace$default2 = StringsKt.replace$default(mTxnDesc2, "Bank Txn ID:", "", false, 4, (Object) null);
            int length2 = strReplace$default2.length() - 1;
            int i11 = 0;
            boolean z12 = false;
            while (i11 <= length2) {
                boolean z13 = Intrinsics.compare((int) strReplace$default2.charAt(!z12 ? i11 : length2), 32) <= 0;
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
            mTxnDesc2 = strReplace$default2.subSequence(i11, length2 + 1).toString();
        }
        PBCJRTransaction pBCJRTransaction5 = this.mTransactionInstance;
        String mTxnDesc3 = pBCJRTransaction5 != null ? pBCJRTransaction5.getMTxnDesc2() : null;
        if (mTxnDesc3 != null) {
            StringsKt.isBlank(mTxnDesc3);
        }
        TextView textView7 = this.mTxt2;
        if (textView7 != null) {
            textView7.setText(String.format(getString(KOcix7AQ.wallet_passbook_bank_txn_id_with_value), mTxnDesc2));
        }
        PassbookTransactionDetailsActivity.Companion companion = PassbookTransactionDetailsActivity.INSTANCE;
        Context context = getContext();
        TextView textView8 = this.mTxt2;
        PBCJRTransaction pBCJRTransaction6 = this.mTransactionInstance;
        String mWalletOrderId = pBCJRTransaction6 != null ? pBCJRTransaction6.getMWalletOrderId() : null;
        int i12 = KOcix7AQ.wallet_passbook_transaction_id_copied;
        companion.zDWsfFRp(context, textView8, mWalletOrderId, getString(i12));
        TextView textView9 = this.mTxt3;
        if (textView9 != null) {
            textView9.setVisibility(8);
        }
        TextView textView10 = this.mDescTv;
        if (textView10 != null) {
            textView10.setVisibility(8);
        }
        TextView textView11 = this.mTitle2;
        if (textView11 != null) {
            textView11.setText(KOcix7AQ.wallet_passbook_in_your);
        }
        TextView textView12 = this.mTxt4;
        if (textView12 != null) {
            textView12.setText(KOcix7AQ.pb_wallet_passbook_paytm_wallet);
        }
        TextView textView13 = this.mTxt5;
        if (textView13 != null) {
            textView13.setVisibility(8);
        }
        TextView textView14 = this.mTxt6;
        if (textView14 != null) {
            String string2 = getString(KOcix7AQ.wallet_passbook_dtl_wallet_transaction_id);
            PBCJRTransaction pBCJRTransaction7 = this.mTransactionInstance;
            textView14.setText(String.format(string2, pBCJRTransaction7 != null ? pBCJRTransaction7.getMWalletOrderId() : null));
        }
        Context context2 = getContext();
        TextView textView15 = this.mTxt6;
        PBCJRTransaction pBCJRTransaction8 = this.mTransactionInstance;
        companion.zDWsfFRp(context2, textView15, pBCJRTransaction8 != null ? pBCJRTransaction8.getMWalletOrderId() : null, getString(i12));
        ImageView imageView5 = this.mImv2;
        Intrinsics.checkNotNull(imageView5);
        Context context3 = getContext();
        imageView5.setImageDrawable(context3 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context3, VxC6IxVA.wallet_pass_ic_wallet) : null);
        Context context4 = getContext();
        Drawable drawableOsx7Pl0E = context4 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context4, VxC6IxVA.wallet_pass_passbook_summary_item_icon_bg) : null;
        ImageView imageView6 = this.mImv2;
        Intrinsics.checkNotNull(imageView6);
        imageView6.setBackground(drawableOsx7Pl0E);
        PBCJRTransaction pBCJRTransaction9 = this.mTransactionInstance;
        final String str = "";
        if (pBCJRTransaction9 == null || (mPayModeName = pBCJRTransaction9.getMPayModeName()) == null) {
            mPayModeName = "";
        }
        final String string3 = getString(KOcix7AQ.wallet_add_money_subheader, mPayModeName);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        if (mTxnStatus == null || (string = StringsKt.trim((CharSequence) mTxnStatus).toString()) == null) {
            upperCase = null;
        } else {
            upperCase = string.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        }
        PBCJRTransaction pBCJRTransaction10 = this.mTransactionInstance;
        if ((pBCJRTransaction10 != null ? pBCJRTransaction10.getFeeDetails() : null) == null || Intrinsics.areEqual(upperCase, "FAILURE")) {
            RelativeLayout relativeLayout = this.llConvenienceFeeParent;
            if (relativeLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llConvenienceFeeParent");
            } else {
                view = relativeLayout;
            }
            view.setVisibility(8);
            return;
        }
        PBCJRTransaction pBCJRTransaction11 = this.mTransactionInstance;
        if (pBCJRTransaction11 == null || (feeDetails3 = pBCJRTransaction11.getFeeDetails()) == null || (convenienceFee = feeDetails3.getConvenienceFee()) == null) {
            convenienceFee = "";
        }
        PBCJRTransaction pBCJRTransaction12 = this.mTransactionInstance;
        if (pBCJRTransaction12 == null || (feeDetails2 = pBCJRTransaction12.getFeeDetails()) == null || (totalFeeAmount = feeDetails2.getTotalFeeAmount()) == null) {
            totalFeeAmount = "";
        }
        PBCJRTransaction pBCJRTransaction13 = this.mTransactionInstance;
        if (pBCJRTransaction13 != null && (feeDetails = pBCJRTransaction13.getFeeDetails()) != null && (totalGstCharge = feeDetails.getTotalGstCharge()) != null) {
            str = totalGstCharge;
        }
        y2LsG(str, this.tv_gst);
        TextView textView16 = this.tvConvenienceFeeAmt;
        LinearLayout linearLayout = this.llConvenienceFee;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llConvenienceFee");
        } else {
            view = linearLayout;
        }
        bPMWP(convenienceFee, textView16, view);
        ImageView imageView7 = this.infoIcon;
        if (imageView7 != null) {
            final String str2 = convenienceFee;
            imageView7.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.MkDAk
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    QijDsxJ.rVUZ0kT(string3, str2, str, totalFeeAmount, this, view2);
                }
            });
        }
    }

    public final boolean lF33E() {
        FeeDetails feeDetails;
        String totalGstCharge;
        Double doubleOrNull;
        FeeDetails feeDetails2;
        String convenienceFee;
        Double doubleOrNull2;
        PBCJRTransaction pBCJRTransaction = this.mTransactionInstance;
        if ((pBCJRTransaction != null ? pBCJRTransaction.getFeeDetails() : null) == null) {
            return false;
        }
        PBCJRTransaction pBCJRTransaction2 = this.mTransactionInstance;
        if (((pBCJRTransaction2 == null || (feeDetails2 = pBCJRTransaction2.getFeeDetails()) == null || (convenienceFee = feeDetails2.getConvenienceFee()) == null || (doubleOrNull2 = StringsKt.toDoubleOrNull(convenienceFee)) == null) ? 0.0d : doubleOrNull2.doubleValue()) > 0.0d) {
            return true;
        }
        PBCJRTransaction pBCJRTransaction3 = this.mTransactionInstance;
        return ((pBCJRTransaction3 == null || (feeDetails = pBCJRTransaction3.getFeeDetails()) == null || (totalGstCharge = feeDetails.getTotalGstCharge()) == null || (doubleOrNull = StringsKt.toDoubleOrNull(totalGstCharge)) == null) ? 0.0d : doubleOrNull.doubleValue()) > 0.0d;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void nZA6mbkU() {
        ExtendedTxnInfo extendedTxnInfo;
        ArrayList<ExtendedTxnInfo> extendedTxnInfo2;
        ExtendedTxnInfo extendedTxnInfo3;
        String subWalletType;
        String subWalletType2;
        if (getContext() == null) {
            return;
        }
        TextView textView = this.mRepeatPaymentTv;
        if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView2 = this.mTitle1;
        if (textView2 != null) {
            textView2.setText(KOcix7AQ.wallet_passbook_from);
        }
        TextView textView3 = this.mTxt1;
        if (textView3 != null) {
            PBCJRTransaction pBCJRTransaction = this.mTransactionInstance;
            textView3.setText(pBCJRTransaction != null ? pBCJRTransaction.getMTxnFrom() : null);
        }
        PBCJRTransaction pBCJRTransaction2 = this.mTransactionInstance;
        String mTxnDescription1 = pBCJRTransaction2 != null ? pBCJRTransaction2.getMTxnDescription1() : null;
        TextView textView4 = this.mTxt2;
        if (textView4 != null) {
            textView4.setText(String.format(getString(KOcix7AQ.wallet_passbook_order_id_merchant), mTxnDescription1));
        }
        TextView textView5 = this.mTxt3;
        if (textView5 != null) {
            textView5.setVisibility(8);
        }
        TextView textView6 = this.mDescTv;
        if (textView6 != null) {
            textView6.setVisibility(8);
        }
        PBCJRTransaction pBCJRTransaction3 = this.mTransactionInstance;
        String mImageUrl = pBCJRTransaction3 != null ? pBCJRTransaction3.getMImageUrl() : null;
        ImageView imageView = this.mImv1;
        Intrinsics.checkNotNull(imageView);
        imageView.setPadding(0, 0, 0, 0);
        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
        ImageView imageView2 = this.mImv1;
        Intrinsics.checkNotNull(imageView2);
        Context context = imageView2.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), mImageUrl, null, 2, null), this.mImv1, null, 2, null);
        TextView textView7 = this.mTitle2;
        if (textView7 != null) {
            textView7.setText(KOcix7AQ.wallet_passbook_in_your);
        }
        TextView textView8 = this.mTxt4;
        if (textView8 != null) {
            textView8.setText(KOcix7AQ.wallet_passbook_paytm_wallet);
        }
        PBCJRTransaction pBCJRTransaction4 = this.mTransactionInstance;
        if (pBCJRTransaction4 != null) {
            if (pBCJRTransaction4.getExtendedTxnInfo() != null) {
                PBCJRTransaction pBCJRTransaction5 = this.mTransactionInstance;
                Intrinsics.checkNotNull(pBCJRTransaction5);
                ArrayList<ExtendedTxnInfo> extendedTxnInfo4 = pBCJRTransaction5.getExtendedTxnInfo();
                Intrinsics.checkNotNull(extendedTxnInfo4);
                if (extendedTxnInfo4.size() > 1) {
                    TextView textView9 = this.mTxt4;
                    if (textView9 != null) {
                        textView9.setVisibility(8);
                    }
                    ImageView imageView3 = this.mImv2;
                    Intrinsics.checkNotNull(imageView3);
                    imageView3.setVisibility(8);
                    PBCJRTransaction pBCJRTransaction6 = this.mTransactionInstance;
                    if (pBCJRTransaction6 != null) {
                        Intrinsics.checkNotNull(pBCJRTransaction6);
                        if (pBCJRTransaction6.getExtendedTxnInfo() != null) {
                            PBCJRTransaction pBCJRTransaction7 = this.mTransactionInstance;
                            Intrinsics.checkNotNull(pBCJRTransaction7);
                            ArrayList<ExtendedTxnInfo> extendedTxnInfo5 = pBCJRTransaction7.getExtendedTxnInfo();
                            Intrinsics.checkNotNull(extendedTxnInfo5);
                            int size = extendedTxnInfo5.size();
                            for (int i10 = 0; i10 < size; i10++) {
                                PBCJRTransaction pBCJRTransaction8 = this.mTransactionInstance;
                                Intrinsics.checkNotNull(pBCJRTransaction8);
                                ArrayList<ExtendedTxnInfo> extendedTxnInfo6 = pBCJRTransaction8.getExtendedTxnInfo();
                                ExtendedTxnInfo extendedTxnInfo7 = extendedTxnInfo6 != null ? extendedTxnInfo6.get(i10) : null;
                                Intrinsics.checkNotNull(extendedTxnInfo7);
                                PBCJRTransaction pBCJRTransaction9 = this.mTransactionInstance;
                                Intrinsics.checkNotNull(pBCJRTransaction9);
                                ArrayList<ExtendedTxnInfo> extendedTxnInfo8 = pBCJRTransaction9.getExtendedTxnInfo();
                                Integer numValueOf = extendedTxnInfo8 != null ? Integer.valueOf(extendedTxnInfo8.size()) : null;
                                Intrinsics.checkNotNull(numValueOf);
                                verQq(extendedTxnInfo7, numValueOf.intValue() > 1);
                            }
                        }
                    }
                    if (this.mSubWalletType == PassbookType.GIFT_VOUCHER.getValue()) {
                        TextView textView10 = this.mTxt5;
                        if (textView10 != null) {
                            String string = getString(KOcix7AQ.wallet_passbook_gv_wallet_tran_id);
                            PBCJRTransaction pBCJRTransaction10 = this.mTransactionInstance;
                            textView10.setText(String.format(string, pBCJRTransaction10 != null ? pBCJRTransaction10.getMWalletOrderId() : null));
                        }
                    } else {
                        TextView textView11 = this.mTxt5;
                        if (textView11 != null) {
                            String string2 = getString(KOcix7AQ.wallet_passbook_dtl_wallet_transaction_id);
                            PBCJRTransaction pBCJRTransaction11 = this.mTransactionInstance;
                            textView11.setText(String.format(string2, pBCJRTransaction11 != null ? pBCJRTransaction11.getMWalletOrderId() : null));
                        }
                    }
                    PassbookTransactionDetailsActivity.Companion companion = PassbookTransactionDetailsActivity.INSTANCE;
                    Context context2 = getContext();
                    TextView textView12 = this.mTxt5;
                    PBCJRTransaction pBCJRTransaction12 = this.mTransactionInstance;
                    companion.zDWsfFRp(context2, textView12, pBCJRTransaction12 != null ? pBCJRTransaction12.getMWalletOrderId() : null, getString(KOcix7AQ.wallet_passbook_transaction_id_copied));
                    TextView textView13 = this.mTxt6;
                    if (textView13 != null) {
                        textView13.setVisibility(8);
                        return;
                    }
                    return;
                }
            }
            TextView textView14 = this.mTxt5;
            if (textView14 != null) {
                textView14.setVisibility(8);
            }
            TextView textView15 = this.mTxt4;
            if (textView15 != null) {
                PBCJRTransaction pBCJRTransaction13 = this.mTransactionInstance;
                Intrinsics.checkNotNull(pBCJRTransaction13);
                ArrayList<ExtendedTxnInfo> extendedTxnInfo9 = pBCJRTransaction13.getExtendedTxnInfo();
                Intrinsics.checkNotNull(extendedTxnInfo9);
                ExtendedTxnInfo extendedTxnInfo10 = extendedTxnInfo9.get(0);
                Intrinsics.checkNotNull(extendedTxnInfo10);
                textView15.setText(extendedTxnInfo10.getDisplayName());
            }
            PBCJRTransaction pBCJRTransaction14 = this.mTransactionInstance;
            Intrinsics.checkNotNull(pBCJRTransaction14);
            ArrayList<ExtendedTxnInfo> extendedTxnInfo11 = pBCJRTransaction14.getExtendedTxnInfo();
            Intrinsics.checkNotNull(extendedTxnInfo11);
            ExtendedTxnInfo extendedTxnInfo12 = extendedTxnInfo11.get(0);
            if (extendedTxnInfo12 == null || (subWalletType2 = extendedTxnInfo12.getSubWalletType()) == null || PassbookType.GIFT_VOUCHER.getValue() != Integer.parseInt(subWalletType2)) {
                TextView textView16 = this.mTxt4;
                if (textView16 != null) {
                    PBCJRTransaction pBCJRTransaction15 = this.mTransactionInstance;
                    Intrinsics.checkNotNull(pBCJRTransaction15);
                    ArrayList<ExtendedTxnInfo> extendedTxnInfo13 = pBCJRTransaction15.getExtendedTxnInfo();
                    textView16.setText((extendedTxnInfo13 == null || (extendedTxnInfo = extendedTxnInfo13.get(0)) == null) ? null : extendedTxnInfo.getDisplayName());
                }
                TextView textView17 = this.mTxt6;
                if (textView17 != null) {
                    String string3 = getString(KOcix7AQ.wallet_passbook_dtl_wallet_transaction_id);
                    PBCJRTransaction pBCJRTransaction16 = this.mTransactionInstance;
                    textView17.setText(String.format(string3, pBCJRTransaction16 != null ? pBCJRTransaction16.getMWalletOrderId() : null));
                }
            } else {
                TextView textView18 = this.mTxt6;
                if (textView18 != null) {
                    String string4 = getString(KOcix7AQ.wallet_passbook_gv_wallet_tran_id);
                    PBCJRTransaction pBCJRTransaction17 = this.mTransactionInstance;
                    Intrinsics.checkNotNull(pBCJRTransaction17);
                    textView18.setText(String.format(string4, pBCJRTransaction17.getMWalletOrderId()));
                }
                TextView textView19 = this.mTxt4;
                if (textView19 != null) {
                    String string5 = getString(KOcix7AQ.wallet_passbook_gv_id);
                    PBCJRTransaction pBCJRTransaction18 = this.mTransactionInstance;
                    Intrinsics.checkNotNull(pBCJRTransaction18);
                    ArrayList<ExtendedTxnInfo> extendedTxnInfo14 = pBCJRTransaction18.getExtendedTxnInfo();
                    Intrinsics.checkNotNull(extendedTxnInfo14);
                    ExtendedTxnInfo extendedTxnInfo15 = extendedTxnInfo14.get(0);
                    String displayName = extendedTxnInfo15 != null ? extendedTxnInfo15.getDisplayName() : null;
                    PBCJRTransaction pBCJRTransaction19 = this.mTransactionInstance;
                    Intrinsics.checkNotNull(pBCJRTransaction19);
                    ArrayList<ExtendedTxnInfo> extendedTxnInfo16 = pBCJRTransaction19.getExtendedTxnInfo();
                    Intrinsics.checkNotNull(extendedTxnInfo16);
                    ExtendedTxnInfo extendedTxnInfo17 = extendedTxnInfo16.get(0);
                    textView19.setText(String.format(string5, displayName, extendedTxnInfo17 != null ? extendedTxnInfo17.getWalletId() : null));
                }
            }
            PassbookTransactionDetailsActivity.Companion companion2 = PassbookTransactionDetailsActivity.INSTANCE;
            Context context3 = getContext();
            TextView textView20 = this.mTxt6;
            PBCJRTransaction pBCJRTransaction20 = this.mTransactionInstance;
            companion2.zDWsfFRp(context3, textView20, pBCJRTransaction20 != null ? pBCJRTransaction20.getMWalletOrderId() : null, getString(KOcix7AQ.wallet_passbook_transaction_id_copied));
            PBCJRTransaction pBCJRTransaction21 = this.mTransactionInstance;
            if (pBCJRTransaction21 == null || (extendedTxnInfo2 = pBCJRTransaction21.getExtendedTxnInfo()) == null || (extendedTxnInfo3 = extendedTxnInfo2.get(0)) == null || (subWalletType = extendedTxnInfo3.getSubWalletType()) == null || PassbookType.GIFT_VOUCHER.getValue() != Integer.parseInt(subWalletType)) {
                ImageView imageView4 = this.mImv2;
                Intrinsics.checkNotNull(imageView4);
                Context context4 = getContext();
                imageView4.setImageDrawable(context4 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context4, VxC6IxVA.wallet_pass_ic_wallet) : null);
            } else {
                ImageView imageView5 = this.mImv2;
                Intrinsics.checkNotNull(imageView5);
                Context context5 = getContext();
                imageView5.setImageDrawable(context5 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context5, VxC6IxVA.wallet_pass_gift_voucher_success_icon) : null);
            }
            Context context6 = getContext();
            Drawable drawableOsx7Pl0E = context6 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context6, VxC6IxVA.wallet_pass_passbook_summary_item_icon_bg) : null;
            ImageView imageView6 = this.mImv2;
            Intrinsics.checkNotNull(imageView6);
            imageView6.setBackground(drawableOsx7Pl0E);
        }
    }

    public final void ncaY0ovd() {
        String string;
        String strReplace$default;
        if (getContext() == null) {
            return;
        }
        TextView textView = this.mTitle1;
        if (textView != null) {
            textView.setText(getString(KOcix7AQ.wallet_passbook_issued_by));
        }
        TextView textView2 = this.mTxt1;
        if (textView2 != null) {
            PBCJRTransaction pBCJRTransaction = this.mTransactionInstance;
            textView2.setText(pBCJRTransaction != null ? pBCJRTransaction.getMTxnFrom() : null);
        }
        TextView textView3 = this.mTxt2;
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
        TextView textView4 = this.mTxt3;
        if (textView4 != null) {
            PBCJRTransaction pBCJRTransaction2 = this.mTransactionInstance;
            textView4.setText(pBCJRTransaction2 != null ? pBCJRTransaction2.getMTxnDescription1() : null);
        }
        TextView textView5 = this.mDescTv;
        if (textView5 != null) {
            textView5.setVisibility(8);
        }
        ImageView imageView = this.mImv1;
        Intrinsics.checkNotNull(imageView);
        imageView.setPadding(0, 0, 0, 0);
        PBCJRTransaction pBCJRTransaction3 = this.mTransactionInstance;
        String mImageUrl = pBCJRTransaction3 != null ? pBCJRTransaction3.getMImageUrl() : null;
        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
        ImageView imageView2 = this.mImv1;
        Intrinsics.checkNotNull(imageView2);
        Context context = imageView2.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), mImageUrl, null, 2, null), this.mImv1, null, 2, null);
        TextView textView6 = this.mTitle2;
        if (textView6 != null) {
            textView6.setText(KOcix7AQ.wallet_passbook_in_your);
        }
        PBCJRTransaction pBCJRTransaction4 = this.mTransactionInstance;
        String mNarration = pBCJRTransaction4 != null ? pBCJRTransaction4.getMNarration() : null;
        if (mNarration == null || (strReplace$default = StringsKt.replace$default(mNarration, "Added to", "", false, 4, (Object) null)) == null) {
            string = null;
        } else {
            int length = strReplace$default.length() - 1;
            int i10 = 0;
            boolean z10 = false;
            while (i10 <= length) {
                boolean z11 = Intrinsics.compare((int) strReplace$default.charAt(!z10 ? i10 : length), 32) <= 0;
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
            string = strReplace$default.subSequence(i10, length + 1).toString();
        }
        TextView textView7 = this.mTxt4;
        if (textView7 != null) {
            textView7.setText(string);
        }
        TextView textView8 = this.mTxt5;
        if (textView8 != null) {
            textView8.setVisibility(8);
        }
        String string2 = getString(KOcix7AQ.wallet_passbook_dtl_wallet_transaction_id);
        PBCJRTransaction pBCJRTransaction5 = this.mTransactionInstance;
        String str = String.format(string2, pBCJRTransaction5 != null ? pBCJRTransaction5.getMWalletOrderId() : null);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        TextView textView9 = this.mTxt6;
        if (textView9 != null) {
            textView9.setText(str);
        }
        PassbookTransactionDetailsActivity.Companion companion = PassbookTransactionDetailsActivity.INSTANCE;
        Context context2 = getContext();
        TextView textView10 = this.mTxt6;
        PBCJRTransaction pBCJRTransaction6 = this.mTransactionInstance;
        companion.zDWsfFRp(context2, textView10, pBCJRTransaction6 != null ? pBCJRTransaction6.getMWalletOrderId() : null, getString(KOcix7AQ.wallet_passbook_transaction_id_copied));
        ImageView imageView3 = this.mImv2;
        Intrinsics.checkNotNull(imageView3);
        Context context3 = getContext();
        imageView3.setImageDrawable(context3 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context3, VxC6IxVA.wallet_pass_ic_wallet) : null);
        Context context4 = getContext();
        Drawable drawableOsx7Pl0E = context4 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context4, VxC6IxVA.wallet_pass_passbook_summary_item_icon_bg) : null;
        ImageView imageView4 = this.mImv2;
        Intrinsics.checkNotNull(imageView4);
        imageView4.setBackground(drawableOsx7Pl0E);
    }

    public final void oBgel() {
        if (isAdded() && getActivity() != null && (getActivity() instanceof PassbookTransactionDetailsActivity)) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.transactionDetail.PassbookTransactionDetailsActivity");
            ((PassbookTransactionDetailsActivity) activity).nimiGA(this.shareScreenRunnable);
        }
    }

    public final void oTNo2(ArrayList extendedTxnInfo) {
        new CWbvF3(extendedTxnInfo).show(getChildFragmentManager().rtsRj(), CWbvF3.class.getSimpleName());
    }

    public final void oXxpXY() {
        String mPayModeName;
        String upperCase;
        FeeDetails feeDetails;
        String totalGstPercentage;
        FeeDetails feeDetails2;
        String totalGstCharge;
        FeeDetails feeDetails3;
        String totalFeeAmount;
        FeeDetails feeDetails4;
        String convenienceFee;
        String string;
        TextView textView;
        PBCJRTransaction pBCJRTransaction = this.mTransactionInstance;
        View view = null;
        String mPayModeName2 = pBCJRTransaction != null ? pBCJRTransaction.getMPayModeName() : null;
        if (mPayModeName2 != null) {
            if (StringsKt.isBlank(mPayModeName2)) {
                mPayModeName2 = null;
            }
            if (mPayModeName2 != null && (textView = this.txtpaymode) != null) {
                textView.setText("(" + mPayModeName2 + ")");
            }
        }
        PBCJRTransaction pBCJRTransaction2 = this.mTransactionInstance;
        String mTxnStatus = pBCJRTransaction2 != null ? pBCJRTransaction2.getMTxnStatus() : null;
        PBCJRTransaction pBCJRTransaction3 = this.mTransactionInstance;
        if (pBCJRTransaction3 == null || (mPayModeName = pBCJRTransaction3.getMPayModeName()) == null) {
            mPayModeName = "";
        }
        final String string2 = getString(KOcix7AQ.wallet_add_money_subheader, mPayModeName);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        if (mTxnStatus == null || (string = StringsKt.trim((CharSequence) mTxnStatus).toString()) == null) {
            upperCase = null;
        } else {
            upperCase = string.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        }
        PBCJRTransaction pBCJRTransaction4 = this.mTransactionInstance;
        if ((pBCJRTransaction4 != null ? pBCJRTransaction4.getFeeDetails() : null) == null || Intrinsics.areEqual(upperCase, "FAILURE")) {
            RelativeLayout relativeLayout = this.llConvenienceFeeParent;
            if (relativeLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llConvenienceFeeParent");
            } else {
                view = relativeLayout;
            }
            view.setVisibility(8);
            return;
        }
        PBCJRTransaction pBCJRTransaction5 = this.mTransactionInstance;
        final String str = (pBCJRTransaction5 == null || (feeDetails4 = pBCJRTransaction5.getFeeDetails()) == null || (convenienceFee = feeDetails4.getConvenienceFee()) == null) ? "" : convenienceFee;
        PBCJRTransaction pBCJRTransaction6 = this.mTransactionInstance;
        final String str2 = (pBCJRTransaction6 == null || (feeDetails3 = pBCJRTransaction6.getFeeDetails()) == null || (totalFeeAmount = feeDetails3.getTotalFeeAmount()) == null) ? "" : totalFeeAmount;
        PBCJRTransaction pBCJRTransaction7 = this.mTransactionInstance;
        final String str3 = (pBCJRTransaction7 == null || (feeDetails2 = pBCJRTransaction7.getFeeDetails()) == null || (totalGstCharge = feeDetails2.getTotalGstCharge()) == null) ? "" : totalGstCharge;
        PBCJRTransaction pBCJRTransaction8 = this.mTransactionInstance;
        final String str4 = (pBCJRTransaction8 == null || (feeDetails = pBCJRTransaction8.getFeeDetails()) == null || (totalGstPercentage = feeDetails.getTotalGstPercentage()) == null) ? "" : totalGstPercentage;
        if ((str.length() > 0 && Double.parseDouble(str) > 0.0d) || (str3.length() > 0 && Double.parseDouble(str3) > 0.0d)) {
            RelativeLayout relativeLayout2 = this.llConvenienceFeeParent;
            if (relativeLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llConvenienceFeeParent");
                relativeLayout2 = null;
            }
            relativeLayout2.setVisibility(0);
        }
        y2LsG(str3, this.tv_gst);
        TextView textView2 = this.tvConvenienceFeeAmt;
        LinearLayout linearLayout = this.llConvenienceFee;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llConvenienceFee");
        } else {
            view = linearLayout;
        }
        bPMWP(str, textView2, view);
        ImageView imageView = this.infoIcon;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.CitxYSJ
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    QijDsxJ.k5jtefQd(string2, str, str3, str2, str4, this, view2);
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(UpCEL.wallet_pass_fragment_transaction_detail_add_money, (ViewGroup) null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        new Handler().postDelayed(new Runnable() { // from class: com.paytmbank.walletnew.DGR3YH
            @Override // java.lang.Runnable
            public final void run() {
                QijDsxJ.xdu68(this.njNibPNp);
            }
        }, 1000L);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        int i10 = IN53Wicu.back_arrow_imv;
        view.findViewById(i10).setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.T1nRB
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                QijDsxJ.aDAs2Wj(this.njNibPNp, view2);
            }
        });
        String giftVoucherTitleNew = PassbookHelper.getImplListener().getGiftVoucherTitleNew(getActivity());
        if (giftVoucherTitleNew == null) {
            giftVoucherTitleNew = "";
        }
        this.gvTitile = giftVoucherTitleNew;
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("passbook_detail_data") : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.beans.PBCJRTransaction");
        this.mTransactionInstance = (PBCJRTransaction) serializable;
        Serializable serializable2 = arguments != null ? arguments.getSerializable("EXTENDED_TXN_INFO") : null;
        this.mTabName = serializable2 instanceof String ? (String) serializable2 : null;
        this.mSubWalletType = arguments.getInt("sub_wallet_type", -1);
        this.mNarrationTv = (TextView) view.findViewById(IN53Wicu.status_tv);
        this.mAmountTv = (TextView) view.findViewById(IN53Wicu.amount_tv);
        this.mDateTimeTv = (TextView) view.findViewById(IN53Wicu.date_time_tv);
        this.mTagTv = (TextView) view.findViewById(IN53Wicu.tagTv);
        this.mDescTv = (TextView) view.findViewById(IN53Wicu.desc_tv);
        int i11 = IN53Wicu.txt3;
        this.mWalletTxnIdTv = (TextView) view.findViewById(i11);
        this.mStatusIcon = (ImageView) view.findViewById(IN53Wicu.status_icon);
        this.mTitle1 = (TextView) view.findViewById(IN53Wicu.title1_tv);
        this.mTitle2 = (TextView) view.findViewById(IN53Wicu.title2_tv);
        this.gvidDevider = view.findViewById(IN53Wicu.gvidDevider);
        this.mRecentTransactionTv = (TextView) view.findViewById(IN53Wicu.recent_transaction_tv);
        this.mRecentTransactionRl = (RelativeLayout) view.findViewById(IN53Wicu.recent_transaction_rl);
        this.rlAutoAddMoney = (RelativeLayout) view.findViewById(IN53Wicu.rlAutoAddMoney);
        this.ivAutoAddArrow = (ImageView) view.findViewById(IN53Wicu.iv_auto_add_arrow);
        this.ivNeedHelpArrow = (ImageView) view.findViewById(IN53Wicu.iv_need_help_arrow);
        view.findViewById(IN53Wicu.share_imv).setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.UvHVO
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                QijDsxJ.wfoNLtWI(this.njNibPNp, view2);
            }
        });
        this.imv1Text = (TextView) view.findViewById(IN53Wicu.imv1Text);
        this.mImv1 = (ImageView) view.findViewById(IN53Wicu.imv1);
        this.infoIcon = (ImageView) view.findViewById(IN53Wicu.iv_info_icon);
        this.mImv2 = (ImageView) view.findViewById(IN53Wicu.imv2);
        this.mTxt1 = (TextView) view.findViewById(IN53Wicu.txt1);
        this.mTxt2 = (TextView) view.findViewById(IN53Wicu.txt2);
        this.mTxt3 = (TextView) view.findViewById(i11);
        this.mTxt4 = (TextView) view.findViewById(IN53Wicu.txt4);
        this.mTxt5 = (TextView) view.findViewById(IN53Wicu.txt5);
        this.mTxt6 = (TextView) view.findViewById(IN53Wicu.txt6);
        this.txtpaymode = (TextView) view.findViewById(IN53Wicu.txtpaymode);
        this.tv_gst = (TextView) view.findViewById(IN53Wicu.tv_gst);
        this.tvConvenienceFeeAmt = (TextView) view.findViewById(IN53Wicu.tv_convenience_fee_amt);
        this.llConvenienceFee = (LinearLayout) view.findViewById(IN53Wicu.ll_convenience_fee);
        this.llConvenienceFeeParent = (RelativeLayout) view.findViewById(IN53Wicu.parent1);
        this.gvDetailLayout = (RelativeLayout) view.findViewById(IN53Wicu.gvDetailLayout);
        this.gvNumber = (TextView) view.findViewById(IN53Wicu.gv_number);
        this.llGvNumberLayout = (LinearLayout) view.findViewById(IN53Wicu.llGvNumberLayout);
        this.gv_separator = view.findViewById(IN53Wicu.gv_separator);
        this.gvExpiry = (TextView) view.findViewById(IN53Wicu.gv_expiry);
        TextView textView = (TextView) view.findViewById(IN53Wicu.tv_buy_gv);
        this.mTvBuyGv = textView;
        if (textView != null) {
            textView.setText(String.format(getString(KOcix7AQ.wallet_passbook_gv_buy), this.gvTitile));
        }
        this.singleGvId = (TextView) view.findViewById(IN53Wicu.singleGvId);
        TextView textView2 = (TextView) view.findViewById(IN53Wicu.multipleGvHeader);
        this.multipleGvHeader = textView2;
        if (textView2 != null) {
            textView2.setText(String.format(getString(KOcix7AQ.wallet_passbook_gv_number), this.gvTitile));
        }
        this.gvOrderDetailLayout = (RelativeLayout) view.findViewById(IN53Wicu.gvOrderDetailLayout);
        this.tvGvTransactionId = (TextView) view.findViewById(IN53Wicu.tvGvTxnId);
        this.tvGvTxnViewAll = (TextView) view.findViewById(IN53Wicu.gvTxnViewAllTv);
        this.tvWalletTranId = (TextView) view.findViewById(IN53Wicu.tvWalletTranId);
        this.tvGvIssuedBy = (TextView) view.findViewById(IN53Wicu.tvGvIssuedBy);
        this.mNeedHelpRl = (RelativeLayout) view.findViewById(IN53Wicu.need_help_rl);
        this.mRepeatPaymentTv = (TextView) view.findViewById(IN53Wicu.repeat_payment_tv);
        this.tvClosingBalance = (TextView) view.findViewById(IN53Wicu.tvClosingBalance);
        this.deviderClosingBalance = (TextView) view.findViewById(IN53Wicu.deviderClosingBalance);
        this.mTransactionDetailLayout = (LinearLayout) view.findViewById(IN53Wicu.transaction_details_layout);
        this.tvCCFeeNote = (TextView) view.findViewById(IN53Wicu.tvCCFeeNote);
        this.tvTxnDescription4 = (TextView) view.findViewById(IN53Wicu.tvTxnDescription4);
        this.separatorViewTop = view.findViewById(IN53Wicu.separator_view_top);
        this.mBackArrow = (ImageView) view.findViewById(i10);
        this.rcTxnArrow = (ImageView) view.findViewById(IN53Wicu.rc_txn_arrow_imv);
        RelativeLayout relativeLayout = this.mNeedHelpRl;
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.NirTNuLI
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    QijDsxJ.ii763sXT(this.njNibPNp, view2);
                }
            });
        }
        RelativeLayout relativeLayout2 = this.rlAutoAddMoney;
        if (relativeLayout2 != null) {
            relativeLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.U9qpao
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    QijDsxJ.egPsQi(this.njNibPNp, view2);
                }
            });
        }
        mEx3H();
        try {
            yhZm6();
        } catch (Exception unused) {
        }
        catQJwg();
        TextView textView3 = this.tvCCFeeNote;
        if (textView3 != null) {
            textView3.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.TnIq6a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    QijDsxJ.xUx1Ru(this.njNibPNp, view2);
                }
            });
        }
        ekiPo();
    }

    public final Bitmap sxFvHXY(View view) {
        if (view == null) {
            return null;
        }
        ImageView imageView = this.mBackArrow;
        Intrinsics.checkNotNull(imageView);
        imageView.setVisibility(8);
        TextView textView = this.deviderClosingBalance;
        Integer numValueOf = textView != null ? Integer.valueOf(textView.getVisibility()) : null;
        TextView textView2 = this.deviderClosingBalance;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        TextView textView3 = this.tvClosingBalance;
        Integer numValueOf2 = textView3 != null ? Integer.valueOf(textView3.getVisibility()) : null;
        TextView textView4 = this.tvClosingBalance;
        if (textView4 != null) {
            textView4.setVisibility(8);
        }
        int i10 = IN53Wicu.share_imv;
        View viewFindViewById = view.findViewById(i10);
        Integer numValueOf3 = viewFindViewById != null ? Integer.valueOf(viewFindViewById.getVisibility()) : null;
        View viewFindViewById2 = view.findViewById(i10);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        int i11 = IN53Wicu.bottom_btn_ll;
        View viewFindViewById3 = view.findViewById(i11);
        Integer numValueOf4 = viewFindViewById3 != null ? Integer.valueOf(viewFindViewById3.getVisibility()) : null;
        View viewFindViewById4 = view.findViewById(i11);
        if (viewFindViewById4 != null) {
            viewFindViewById4.setVisibility(8);
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        view.draw(new Canvas(bitmapCreateBitmap));
        View viewFindViewById5 = view.findViewById(i10);
        if (viewFindViewById5 != null) {
            Intrinsics.checkNotNull(numValueOf3);
            viewFindViewById5.setVisibility(numValueOf3.intValue());
        }
        View viewFindViewById6 = view.findViewById(i11);
        if (viewFindViewById6 != null) {
            Intrinsics.checkNotNull(numValueOf4);
            viewFindViewById6.setVisibility(numValueOf4.intValue());
        }
        ImageView imageView2 = this.mBackArrow;
        Intrinsics.checkNotNull(imageView2);
        imageView2.setVisibility(0);
        TextView textView5 = this.deviderClosingBalance;
        if (textView5 != null) {
            textView5.setVisibility(numValueOf != null ? numValueOf.intValue() : 0);
        }
        TextView textView6 = this.tvClosingBalance;
        if (textView6 != null) {
            textView6.setVisibility(numValueOf2 != null ? numValueOf2.intValue() : 0);
        }
        if (getActivity() != null && (getActivity() instanceof PassbookTransactionDetailsActivity)) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.transactionDetail.PassbookTransactionDetailsActivity");
            ((PassbookTransactionDetailsActivity) activity).hideLoader();
        }
        return bitmapCreateBitmap;
    }

    public final void tGEOvI2() {
        TextView textView;
        PBCJRTransaction pBCJRTransaction = this.mTransactionInstance;
        if (StringsKt.equals("SUCCESS", pBCJRTransaction != null ? pBCJRTransaction.getMTxnStatus() : null, true)) {
            ImageView imageView = this.mStatusIcon;
            Intrinsics.checkNotNull(imageView);
            imageView.setImageResource(VxC6IxVA.wallet_pending_themed);
        }
        TextView textView2 = this.mRepeatPaymentTv;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        TextView textView3 = this.mTitle1;
        if (textView3 != null) {
            textView3.setText(KOcix7AQ.wallet_passbook_to);
        }
        TextView textView4 = this.mTxt1;
        if (textView4 != null) {
            PBCJRTransaction pBCJRTransaction2 = this.mTransactionInstance;
            textView4.setText(pBCJRTransaction2 != null ? pBCJRTransaction2.getMTxnTo() : null);
        }
        PBCJRTransaction pBCJRTransaction3 = this.mTransactionInstance;
        if (p497q7.IJQvNt.aXYSYCVY(pBCJRTransaction3 != null ? pBCJRTransaction3.getMTxnDescription1() : null)) {
            TextView textView5 = this.mTxt2;
            if (textView5 != null) {
                textView5.setVisibility(8);
            }
        } else {
            String string = getString(KOcix7AQ.wallet_passbook_for_order_id);
            PBCJRTransaction pBCJRTransaction4 = this.mTransactionInstance;
            String str = string + " " + (pBCJRTransaction4 != null ? pBCJRTransaction4.getMTxnDescription1() : null);
            TextView textView6 = this.mTxt2;
            if (textView6 != null) {
                textView6.setText(str);
            }
            TextView textView7 = this.mTxt2;
            if (textView7 != null) {
                textView7.setVisibility(0);
            }
        }
        PBCJRTransaction pBCJRTransaction5 = this.mTransactionInstance;
        String mImageUrl = pBCJRTransaction5 != null ? pBCJRTransaction5.getMImageUrl() : null;
        ImageView imageView2 = this.mImv1;
        Intrinsics.checkNotNull(imageView2);
        imageView2.setPadding(0, 0, 0, 0);
        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
        ImageView imageView3 = this.mImv1;
        Intrinsics.checkNotNull(imageView3);
        Context context = imageView3.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), mImageUrl, null, 2, null), this.mImv1, null, 2, null);
        TextView textView8 = this.mTxt3;
        if (textView8 != null) {
            textView8.setVisibility(0);
        }
        TextView textView9 = this.mTxt3;
        if (textView9 != null) {
            PBCJRTransaction pBCJRTransaction6 = this.mTransactionInstance;
            textView9.setText(pBCJRTransaction6 != null ? pBCJRTransaction6.getMTxnDescription2() : null);
        }
        TextView textView10 = this.mTitle2;
        if (textView10 != null) {
            textView10.setText(getString(KOcix7AQ.wallet_passbook_from_your));
        }
        TextView textView11 = this.mTxt4;
        if (textView11 != null) {
            textView11.setText(KOcix7AQ.wallet_passbook_paytm_wallet);
        }
        PBCJRTransaction pBCJRTransaction7 = this.mTransactionInstance;
        if (StringsKt.equals("wallet", pBCJRTransaction7 != null ? pBCJRTransaction7.getMTxnTo() : null, true)) {
            ImageView imageView4 = this.mImv2;
            Intrinsics.checkNotNull(imageView4);
            Context context2 = getContext();
            imageView4.setImageDrawable(context2 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context2, VxC6IxVA.wallet_pass_ic_wallet) : null);
            Context context3 = getContext();
            Drawable drawableOsx7Pl0E = context3 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context3, VxC6IxVA.wallet_pass_passbook_summary_item_icon_bg) : null;
            ImageView imageView5 = this.mImv2;
            Intrinsics.checkNotNull(imageView5);
            imageView5.setBackground(drawableOsx7Pl0E);
        }
        PBCJRTransaction pBCJRTransaction8 = this.mTransactionInstance;
        if (StringsKt.equals("wallet", pBCJRTransaction8 != null ? pBCJRTransaction8.getMTxnTo() : null, true) && (textView = this.mTxt4) != null) {
            textView.setText(getString(KOcix7AQ.wallet_passbook_paytm_wallet));
        }
        TextView textView12 = this.mTxt5;
        if (textView12 != null) {
            textView12.setVisibility(8);
        }
        TextView textView13 = this.mTxt6;
        if (textView13 != null) {
            String string2 = getString(KOcix7AQ.wallet_passbook_dtl_wallet_transaction_id);
            PBCJRTransaction pBCJRTransaction9 = this.mTransactionInstance;
            textView13.setText(String.format(string2, pBCJRTransaction9 != null ? pBCJRTransaction9.getMWalletOrderId() : null));
        }
        PassbookTransactionDetailsActivity.Companion companion = PassbookTransactionDetailsActivity.INSTANCE;
        Context context4 = getContext();
        TextView textView14 = this.mTxt6;
        PBCJRTransaction pBCJRTransaction10 = this.mTransactionInstance;
        companion.zDWsfFRp(context4, textView14, pBCJRTransaction10 != null ? pBCJRTransaction10.getMWalletOrderId() : null, getString(KOcix7AQ.wallet_passbook_transaction_id_copied));
        TextView textView15 = this.mDescTv;
        if (textView15 != null) {
            textView15.setVisibility(8);
        }
        ImageView imageView6 = this.mImv2;
        Intrinsics.checkNotNull(imageView6);
        Context context5 = getContext();
        imageView6.setImageDrawable(context5 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context5, VxC6IxVA.wallet_pass_ic_wallet) : null);
        Context context6 = getContext();
        Drawable drawableOsx7Pl0E2 = context6 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context6, VxC6IxVA.wallet_pass_passbook_summary_item_icon_bg) : null;
        ImageView imageView7 = this.mImv2;
        Intrinsics.checkNotNull(imageView7);
        imageView7.setBackground(drawableOsx7Pl0E2);
    }

    public final void ujRx4Hw0() {
        TextView textView;
        TextView textView2 = this.mRepeatPaymentTv;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        TextView textView3 = this.mTitle1;
        if (textView3 != null) {
            textView3.setText(KOcix7AQ.wallet_passbook_from);
        }
        TextView textView4 = this.mTxt1;
        if (textView4 != null) {
            PBCJRTransaction pBCJRTransaction = this.mTransactionInstance;
            textView4.setText(pBCJRTransaction != null ? pBCJRTransaction.getMTxnFrom() : null);
        }
        TextView textView5 = this.mTxt2;
        if (textView5 != null) {
            textView5.setVisibility(8);
        }
        TextView textView6 = this.mTxt3;
        if (textView6 != null) {
            PBCJRTransaction pBCJRTransaction2 = this.mTransactionInstance;
            textView6.setText(pBCJRTransaction2 != null ? pBCJRTransaction2.getMTxnDescription2() : null);
        }
        PBCJRTransaction pBCJRTransaction3 = this.mTransactionInstance;
        String mImageUrl = pBCJRTransaction3 != null ? pBCJRTransaction3.getMImageUrl() : null;
        ImageView imageView = this.mImv1;
        Intrinsics.checkNotNull(imageView);
        imageView.setPadding(0, 0, 0, 0);
        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
        ImageView imageView2 = this.mImv1;
        Intrinsics.checkNotNull(imageView2);
        Context context = imageView2.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), mImageUrl, null, 2, null), this.mImv1, null, 2, null);
        TextView textView7 = this.mTitle2;
        if (textView7 != null) {
            textView7.setText(KOcix7AQ.wallet_passbook_in_your);
        }
        PBCJRTransaction pBCJRTransaction4 = this.mTransactionInstance;
        String mTxnTo = pBCJRTransaction4 != null ? pBCJRTransaction4.getMTxnTo() : null;
        TextView textView8 = this.mTxt4;
        if (textView8 != null) {
            textView8.setText(mTxnTo);
        }
        PBCJRTransaction pBCJRTransaction5 = this.mTransactionInstance;
        if (StringsKt.equals("wallet", pBCJRTransaction5 != null ? pBCJRTransaction5.getMTxnTo() : null, true) && (textView = this.mTxt4) != null) {
            textView.setText(getString(KOcix7AQ.wallet_passbook_accept_payment_paytm_wallet));
        }
        TextView textView9 = this.mTxt5;
        if (textView9 != null) {
            String string = getString(KOcix7AQ.wallet_passbook_dtl_wallet_transaction_id);
            PBCJRTransaction pBCJRTransaction6 = this.mTransactionInstance;
            textView9.setText(String.format(string, pBCJRTransaction6 != null ? pBCJRTransaction6.getMWalletOrderId() : null));
        }
        PassbookTransactionDetailsActivity.Companion companion = PassbookTransactionDetailsActivity.INSTANCE;
        Context context2 = getContext();
        TextView textView10 = this.mTxt5;
        PBCJRTransaction pBCJRTransaction7 = this.mTransactionInstance;
        companion.zDWsfFRp(context2, textView10, pBCJRTransaction7 != null ? pBCJRTransaction7.getMWalletOrderId() : null, getString(KOcix7AQ.wallet_passbook_transaction_id_copied));
        TextView textView11 = this.mTxt6;
        if (textView11 != null) {
            textView11.setVisibility(8);
        }
        if (StringsKt.equals("wallet", mTxnTo, true)) {
            ImageView imageView3 = this.mImv2;
            Intrinsics.checkNotNull(imageView3);
            Context context3 = getContext();
            imageView3.setImageDrawable(context3 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context3, VxC6IxVA.wallet_pass_ic_wallet) : null);
            Context context4 = getContext();
            Drawable drawableOsx7Pl0E = context4 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context4, VxC6IxVA.wallet_pass_passbook_summary_item_icon_bg) : null;
            ImageView imageView4 = this.mImv2;
            Intrinsics.checkNotNull(imageView4);
            imageView4.setBackground(drawableOsx7Pl0E);
        }
        TextView textView12 = this.mDescTv;
        if (textView12 != null) {
            textView12.setVisibility(8);
        }
    }

    public final void verQq(ExtendedTxnInfo transactions, boolean isToShowAmount) {
        View viewInflate = LayoutInflater.from(getContext()).inflate(UpCEL.wallet_pass_transaction_breakups_layout, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        LinearLayout linearLayout = this.mTransactionDetailLayout;
        if (linearLayout != null) {
            linearLayout.addView(viewInflate);
        }
        View viewFindViewById = viewInflate.findViewById(IN53Wicu.transaction_type_name_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        int value = PassbookType.GIFT_VOUCHER.getValue();
        String subWalletType = transactions.getSubWalletType();
        Intrinsics.checkNotNullExpressionValue(subWalletType, "getSubWalletType(...)");
        if (value == Integer.parseInt(subWalletType)) {
            textView.setText(String.format(getString(KOcix7AQ.wallet_passbook_gv_id), transactions.getDisplayName(), transactions.getWalletId()));
        } else {
            textView.setText(transactions.getDisplayName());
        }
        View viewFindViewById2 = viewInflate.findViewById(IN53Wicu.amount_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById2;
        if (!isToShowAmount) {
            textView2.setVisibility(8);
            return;
        }
        textView2.setVisibility(0);
        try {
            textView2.setText(String.format(getString(KOcix7AQ.wallet_passbook_rupee), p497q7.Lx1jI.wtGiK9b(transactions.getAmount())));
        } catch (NumberFormatException unused) {
            String string = getString(KOcix7AQ.wallet_passbook_rupee);
            double amount = transactions.getAmount();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(amount);
            textView2.setText(String.format(string, sb2.toString()));
        }
    }

    public final boolean wPmIc() {
        PBCJRTransaction pBCJRTransaction = this.mTransactionInstance;
        if (TextUtils.isEmpty(pBCJRTransaction != null ? pBCJRTransaction.getMTxnDesc4() : null)) {
            return false;
        }
        PBCJRTransaction pBCJRTransaction2 = this.mTransactionInstance;
        return (pBCJRTransaction2 != null ? pBCJRTransaction2.getThemeInfo() : null) != null;
    }

    public final void y2LsG(String gstCharge, TextView tvGst) {
        Double doubleOrNull = gstCharge != null ? StringsKt.toDoubleOrNull(gstCharge) : null;
        if (doubleOrNull == null || doubleOrNull.doubleValue() <= 0.0d) {
            if (tvGst != null) {
                tvGst.setVisibility(8);
                return;
            }
            return;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%.2f", Arrays.copyOf(new Object[]{doubleOrNull}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String strEszJ2B0a = V5yw5Kcl.eszJ2B0a(str);
        if (tvGst != null) {
            tvGst.setText("GST: " + strEszJ2B0a);
            tvGst.setVisibility(0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:138:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:161:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:71:0x01bd A[EDGE_INSN: B:71:0x01bd->B:72:0x01be BREAK  A[LOOP:0: B:54:0x011b->B:70:0x01ba]] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void yhZm6() {
        String str;
        ArrayList<ExtendedTxnInfo> extendedTxnInfo;
        ExtendedTxnInfo extendedTxnInfo2;
        String closingBalance;
        zHXKq7();
        if (this.mTransactionInstance == null) {
            return;
        }
        String string = getString(KOcix7AQ.wallet_passbook_closing_balance_rs);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        PBCJRTransaction pBCJRTransaction = this.mTransactionInstance;
        Intrinsics.checkNotNull(pBCJRTransaction);
        String mTxnStatus = pBCJRTransaction.getMTxnStatus();
        if (StringsKt.equals("SUCCESS", mTxnStatus, true)) {
            ImageView imageView = this.mStatusIcon;
            Intrinsics.checkNotNull(imageView);
            imageView.setImageResource(VxC6IxVA.wallet_success_themed);
            ImageView imageView2 = this.mStatusIcon;
            Intrinsics.checkNotNull(imageView2);
            imageView2.setVisibility(8);
        } else if (StringsKt.equals("PENDING", mTxnStatus, true) || StringsKt.equals(CJRConstants.STATUS_REFUND_BACK, mTxnStatus, true) || StringsKt.equals("REFUND_PENDING", mTxnStatus, true)) {
            ImageView imageView3 = this.mStatusIcon;
            Intrinsics.checkNotNull(imageView3);
            imageView3.setImageResource(VxC6IxVA.wallet_pending_themed);
        } else {
            ImageView imageView4 = this.mStatusIcon;
            Intrinsics.checkNotNull(imageView4);
            imageView4.setImageResource(VxC6IxVA.wallet_failed_themed);
        }
        PBCJRTransaction pBCJRTransaction2 = this.mTransactionInstance;
        Intrinsics.checkNotNull(pBCJRTransaction2);
        p497q7.Lx1jI.ovlLw(PassbookTransactionDetailsActivity.INSTANCE.eLbhX59K(pBCJRTransaction2.getMTxnAmount()), this.mAmountTv);
        TextView textView = this.mDateTimeTv;
        if (textView != null) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.transactionDetail.PassbookTransactionDetailsActivity");
            textView.setText(((PassbookTransactionDetailsActivity) activity).z4RQA(this.mTransactionInstance));
        }
        PBCJRTransaction pBCJRTransaction3 = this.mTransactionInstance;
        if ((pBCJRTransaction3 != null ? pBCJRTransaction3.getTagInfo() : null) != null) {
            PBCJRTransaction pBCJRTransaction4 = this.mTransactionInstance;
            Intrinsics.checkNotNull(pBCJRTransaction4);
            PBCJRTransaction.MY3jR tagInfo = pBCJRTransaction4.getTagInfo();
            if (!TextUtils.isEmpty(tagInfo != null ? tagInfo.getTag() : null)) {
                TextView textView2 = this.mTagTv;
                if (textView2 != null) {
                    PBCJRTransaction pBCJRTransaction5 = this.mTransactionInstance;
                    Intrinsics.checkNotNull(pBCJRTransaction5);
                    PBCJRTransaction.MY3jR tagInfo2 = pBCJRTransaction5.getTagInfo();
                    textView2.setText(tagInfo2 != null ? tagInfo2.getTag() : null);
                }
                TextView textView3 = this.mTagTv;
                if (textView3 != null) {
                    textView3.setVisibility(0);
                }
            }
        }
        boolean zRJCQt16 = NaInibRC.rjljd6i().rJCQt16();
        PBCJRTransaction pBCJRTransaction6 = this.mTransactionInstance;
        if ((pBCJRTransaction6 != null ? pBCJRTransaction6.getExtendedTxnInfo() : null) == null) {
            str = null;
            break;
        }
        PBCJRTransaction pBCJRTransaction7 = this.mTransactionInstance;
        Intrinsics.checkNotNull(pBCJRTransaction7);
        ArrayList<ExtendedTxnInfo> extendedTxnInfo3 = pBCJRTransaction7.getExtendedTxnInfo();
        Integer numValueOf = extendedTxnInfo3 != null ? Integer.valueOf(extendedTxnInfo3.size()) : null;
        Intrinsics.checkNotNull(numValueOf);
        if (numValueOf.intValue() <= 0) {
            str = null;
            break;
        }
        PBCJRTransaction pBCJRTransaction8 = this.mTransactionInstance;
        Intrinsics.checkNotNull(pBCJRTransaction8);
        ArrayList<ExtendedTxnInfo> extendedTxnInfo4 = pBCJRTransaction8.getExtendedTxnInfo();
        Intrinsics.checkNotNull(extendedTxnInfo4);
        int size = extendedTxnInfo4.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                str = null;
                break;
            }
            PBCJRTransaction pBCJRTransaction9 = this.mTransactionInstance;
            Intrinsics.checkNotNull(pBCJRTransaction9);
            ArrayList<ExtendedTxnInfo> extendedTxnInfo5 = pBCJRTransaction9.getExtendedTxnInfo();
            Intrinsics.checkNotNull(extendedTxnInfo5);
            ExtendedTxnInfo extendedTxnInfo6 = extendedTxnInfo5.get(i10);
            Intrinsics.checkNotNull(extendedTxnInfo6);
            if (!TextUtils.isEmpty(extendedTxnInfo6.getClosingBalance())) {
                int i11 = this.mSubWalletType;
                PBCJRTransaction pBCJRTransaction10 = this.mTransactionInstance;
                Intrinsics.checkNotNull(pBCJRTransaction10);
                ArrayList<ExtendedTxnInfo> extendedTxnInfo7 = pBCJRTransaction10.getExtendedTxnInfo();
                Intrinsics.checkNotNull(extendedTxnInfo7);
                ExtendedTxnInfo extendedTxnInfo8 = extendedTxnInfo7.get(i10);
                Intrinsics.checkNotNull(extendedTxnInfo8);
                String subWalletType = extendedTxnInfo8.getSubWalletType();
                Intrinsics.checkNotNullExpressionValue(subWalletType, "getSubWalletType(...)");
                if (i11 == Integer.parseInt(subWalletType)) {
                    PBCJRTransaction pBCJRTransaction11 = this.mTransactionInstance;
                    Intrinsics.checkNotNull(pBCJRTransaction11);
                    ArrayList<ExtendedTxnInfo> extendedTxnInfo9 = pBCJRTransaction11.getExtendedTxnInfo();
                    Intrinsics.checkNotNull(extendedTxnInfo9);
                    ExtendedTxnInfo extendedTxnInfo10 = extendedTxnInfo9.get(i10);
                    Intrinsics.checkNotNull(extendedTxnInfo10);
                    String closingBalance2 = extendedTxnInfo10.getClosingBalance();
                    Intrinsics.checkNotNullExpressionValue(closingBalance2, "getClosingBalance(...)");
                    DecimalFormat decimalFormat = new DecimalFormat(F2eIDhA8.aXYSYCVY(Double.parseDouble(closingBalance2)), DecimalFormatSymbols.getInstance(Locale.ENGLISH));
                    PBCJRTransaction pBCJRTransaction12 = this.mTransactionInstance;
                    str = decimalFormat.format((pBCJRTransaction12 == null || (extendedTxnInfo = pBCJRTransaction12.getExtendedTxnInfo()) == null || (extendedTxnInfo2 = extendedTxnInfo.get(i10)) == null || (closingBalance = extendedTxnInfo2.getClosingBalance()) == null) ? null : Double.valueOf(Double.parseDouble(closingBalance)));
                    break;
                }
            }
            i10++;
        }
        if (!zRJCQt16 || this.mSubWalletType == -1) {
            TextView textView4 = this.deviderClosingBalance;
            if (textView4 != null) {
                textView4.setVisibility(8);
            }
            TextView textView5 = this.tvClosingBalance;
            if (textView5 != null) {
                textView5.setVisibility(8);
            }
        } else {
            TextView textView6 = this.tvClosingBalance;
            if (textView6 != null) {
                textView6.setVisibility(0);
            }
            TextView textView7 = this.deviderClosingBalance;
            if (textView7 != null) {
                textView7.setVisibility(0);
            }
            if (TextUtils.isEmpty(str)) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str2 = String.format(string, Arrays.copyOf(new Object[]{"--.--"}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                TextView textView8 = this.tvClosingBalance;
                if (textView8 != null) {
                    textView8.setText(str2);
                }
            } else {
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                String str3 = String.format(string, Arrays.copyOf(new Object[]{str}, 1));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                TextView textView9 = this.tvClosingBalance;
                if (textView9 != null) {
                    textView9.setText(str3);
                }
            }
        }
        PBCJRTransaction pBCJRTransaction13 = this.mTransactionInstance;
        String mType = pBCJRTransaction13 != null ? pBCJRTransaction13.getMType() : null;
        if (mType != null) {
            switch (mType.hashCode()) {
                case 50:
                    if (mType.equals("2")) {
                        nZA6mbkU();
                    }
                    break;
                case 52:
                    if (mType.equals("4")) {
                        l67YuttP();
                    }
                    break;
                case 55:
                    if (mType.equals("7")) {
                        ujRx4Hw0();
                    }
                    break;
                case 1598:
                    if (mType.equals(p497q7.SFMiYa.ORDER_ITEM_STATUS_SUCCESSFUL)) {
                        l67YuttP();
                    }
                    break;
                case 1606:
                    if (mType.equals("28")) {
                        tGEOvI2();
                    }
                    break;
                case 1635:
                    if (mType.equals("36")) {
                        awwDYus();
                    }
                    break;
                case 1664:
                    if (mType.equals("44")) {
                        zQo6G();
                    }
                    break;
                case 1665:
                    if (mType.equals("45")) {
                        ncaY0ovd();
                    }
                    break;
                case 1666:
                    if (mType.equals("46")) {
                        ncaY0ovd();
                    }
                    break;
                case 1669:
                    if (mType.equals("49")) {
                        ncaY0ovd();
                    }
                    break;
                case 1691:
                    if (mType.equals("50")) {
                        if (!wPmIc()) {
                            eLTtT();
                        } else {
                            iQdQxA();
                        }
                    }
                    break;
                case 1694:
                    if (mType.equals("53")) {
                        b2Rm3GCi();
                    }
                    break;
                case 1696:
                    if (mType.equals("55")) {
                        ncaY0ovd();
                    }
                    break;
                case 1697:
                    if (mType.equals("56")) {
                        ncaY0ovd();
                    }
                    break;
                case 1698:
                    if (mType.equals("57")) {
                        ncaY0ovd();
                    }
                    break;
                case 1730:
                    if (mType.equals("68")) {
                        kizXFy();
                    }
                    break;
                case 1756:
                    if (mType.equals(p497q7.SFMiYa.EVENTS_VERTICAL_ID)) {
                        ncaY0ovd();
                    }
                    break;
            }
        }
        oXxpXY();
        k1LND7E1();
        fNlKEW8();
    }

    public final void zECWbFJ() {
        Bundle bundle = new Bundle();
        bundle.putSerializable(getString(KOcix7AQ.wallet_passbook_transaction), this.mTransactionInstance);
        VjecUJh vjecUJh = new VjecUJh();
        vjecUJh.setArguments(bundle);
        vjecUJh.show(getChildFragmentManager().rtsRj(), "");
    }

    public final void zHXKq7() {
        PBCJRTransaction pBCJRTransaction = this.mTransactionInstance;
        String mNarration2 = null;
        if (TextUtils.isEmpty(pBCJRTransaction != null ? pBCJRTransaction.getMNarration2() : null)) {
            PBCJRTransaction pBCJRTransaction2 = this.mTransactionInstance;
            mNarration2 = StringsKt.equals("CR", pBCJRTransaction2 != null ? pBCJRTransaction2.getMTxnType() : null, true) ? getString(KOcix7AQ.wallet_passbook_money_received) : getString(KOcix7AQ.wallet_passbook_money_sent);
        } else {
            PBCJRTransaction pBCJRTransaction3 = this.mTransactionInstance;
            if (pBCJRTransaction3 != null) {
                mNarration2 = pBCJRTransaction3.getMNarration2();
            }
        }
        TextView textView = this.mNarrationTv;
        if (textView != null) {
            textView.setText(mNarration2);
        }
    }

    public final void zQo6G() {
        TextView textView = this.mRepeatPaymentTv;
        if (textView != null) {
            textView.setVisibility(8);
        }
        PBCJRTransaction pBCJRTransaction = this.mTransactionInstance;
        String mImageUrl = pBCJRTransaction != null ? pBCJRTransaction.getMImageUrl() : null;
        ImageView imageView = this.mImv2;
        Intrinsics.checkNotNull(imageView);
        imageView.setPadding(0, 0, 0, 0);
        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
        ImageView imageView2 = this.mImv2;
        Intrinsics.checkNotNull(imageView2);
        Context context = imageView2.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), mImageUrl, null, 2, null), this.mImv2, null, 2, null);
        PBCJRTransaction pBCJRTransaction2 = this.mTransactionInstance;
        if (p497q7.IJQvNt.aXYSYCVY(pBCJRTransaction2 != null ? pBCJRTransaction2.getMTxnDescription1() : null)) {
            TextView textView2 = this.mTxt6;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
        } else {
            String string = getString(KOcix7AQ.wallet_passbook_for_order_id);
            PBCJRTransaction pBCJRTransaction3 = this.mTransactionInstance;
            String str = string + " " + (pBCJRTransaction3 != null ? pBCJRTransaction3.getMTxnDescription1() : null);
            TextView textView3 = this.mTxt6;
            if (textView3 != null) {
                textView3.setText(str);
            }
            TextView textView4 = this.mTxt6;
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
        }
        TextView textView5 = this.mTxt4;
        if (textView5 != null) {
            PBCJRTransaction pBCJRTransaction4 = this.mTransactionInstance;
            textView5.setText(pBCJRTransaction4 != null ? pBCJRTransaction4.getMTxnTo() : null);
        }
        PBCJRTransaction pBCJRTransaction5 = this.mTransactionInstance;
        if (StringsKt.equals("wallet", pBCJRTransaction5 != null ? pBCJRTransaction5.getMTxnTo() : null, true)) {
            ImageView imageView3 = this.mImv1;
            Intrinsics.checkNotNull(imageView3);
            Context context2 = getContext();
            imageView3.setImageDrawable(context2 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context2, VxC6IxVA.wallet_pass_ic_wallet) : null);
            Context context3 = getContext();
            Drawable drawableOsx7Pl0E = context3 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context3, VxC6IxVA.wallet_pass_passbook_summary_item_icon_bg) : null;
            ImageView imageView4 = this.mImv1;
            Intrinsics.checkNotNull(imageView4);
            imageView4.setBackground(drawableOsx7Pl0E);
        }
        TextView textView6 = this.mTitle1;
        if (textView6 != null) {
            textView6.setText(getString(KOcix7AQ.wallet_passbook_from));
        }
        TextView textView7 = this.mTxt1;
        if (textView7 != null) {
            PBCJRTransaction pBCJRTransaction6 = this.mTransactionInstance;
            textView7.setText(pBCJRTransaction6 != null ? pBCJRTransaction6.getMTxnFrom() : null);
        }
        TextView textView8 = this.mTxt2;
        if (textView8 != null) {
            textView8.setVisibility(8);
        }
        TextView textView9 = this.mTxt3;
        if (textView9 != null) {
            String string2 = getString(KOcix7AQ.wallet_passbook_for_order_id);
            PBCJRTransaction pBCJRTransaction7 = this.mTransactionInstance;
            textView9.setText(string2 + " " + (pBCJRTransaction7 != null ? pBCJRTransaction7.getMTxnDescription1() : null));
        }
        TextView textView10 = this.mTxt5;
        if (textView10 != null) {
            textView10.setVisibility(8);
        }
        TextView textView11 = this.mDescTv;
        if (textView11 != null) {
            textView11.setVisibility(0);
        }
        TextView textView12 = this.mDescTv;
        if (textView12 != null) {
            PBCJRTransaction pBCJRTransaction8 = this.mTransactionInstance;
            textView12.setText(pBCJRTransaction8 != null ? pBCJRTransaction8.getMTxnDescription2() : null);
        }
        TextView textView13 = this.mTitle2;
        if (textView13 != null) {
            textView13.setText(KOcix7AQ.wallet_passbook_in_your);
        }
        TextView textView14 = this.mTxt4;
        if (textView14 != null) {
            textView14.setText(KOcix7AQ.wallet_passbook_paytm_wallet);
        }
        TextView textView15 = this.mTxt5;
        if (textView15 != null) {
            int i10 = KOcix7AQ.wallet_passbook_dtl_wallet_transaction_id;
            PBCJRTransaction pBCJRTransaction9 = this.mTransactionInstance;
            textView15.setText(getString(i10, pBCJRTransaction9 != null ? pBCJRTransaction9.getMWalletOrderId() : null));
        }
        PassbookTransactionDetailsActivity.Companion companion = PassbookTransactionDetailsActivity.INSTANCE;
        Context context4 = getContext();
        TextView textView16 = this.mTxt5;
        PBCJRTransaction pBCJRTransaction10 = this.mTransactionInstance;
        companion.zDWsfFRp(context4, textView16, pBCJRTransaction10 != null ? pBCJRTransaction10.getMWalletOrderId() : null, getString(KOcix7AQ.wallet_passbook_transaction_id_copied));
        ImageView imageView5 = this.mImv2;
        Intrinsics.checkNotNull(imageView5);
        Context context5 = getContext();
        imageView5.setImageDrawable(context5 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context5, VxC6IxVA.wallet_pass_ic_wallet) : null);
        Context context6 = getContext();
        Drawable drawableOsx7Pl0E2 = context6 != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context6, VxC6IxVA.wallet_pass_passbook_summary_item_icon_bg) : null;
        ImageView imageView6 = this.mImv2;
        Intrinsics.checkNotNull(imageView6);
        imageView6.setBackground(drawableOsx7Pl0E2);
    }

    private final void dxmdhl6() {
        if (getActivity() != null && (getActivity() instanceof PassbookTransactionDetailsActivity) && isAdded()) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, YiyAhAFssd.GNKEvk);
            ((PassbookTransactionDetailsActivity) activity).xINpNt2d();
        }
    }

    public final void eLTtT() {
        String mTxnFrom;
        String mWalletOrderId;
        String mWalletOrderId2;
        if (getContext() != null) {
            TextView textView = this.mTitle1;
            if (textView != null) {
                textView.setText(KOcix7AQ.wallet_passbook_to);
            }
            PBCJRTransaction pBCJRTransaction = this.mTransactionInstance;
            String mTxnDesc1 = null;
            if (pBCJRTransaction != null) {
                mTxnFrom = pBCJRTransaction.getMTxnFrom();
            } else {
                mTxnFrom = null;
            }
            String str = mTxnFrom + COsHXoE.WXVKI + getString(KOcix7AQ.wallet_passbook_wallet);
            TextView textView2 = this.mTxt1;
            if (textView2 != null) {
                textView2.setText(str);
            }
            TextView textView3 = this.mTxt2;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            String string = getString(KOcix7AQ.wallet_passbook_dtl_wallet_transaction_id);
            PBCJRTransaction pBCJRTransaction2 = this.mTransactionInstance;
            if (pBCJRTransaction2 != null) {
                mWalletOrderId = pBCJRTransaction2.getMWalletOrderId();
            } else {
                mWalletOrderId = null;
            }
            String str2 = String.format(string, mWalletOrderId);
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            TextView textView4 = this.mTxt3;
            if (textView4 != null) {
                textView4.setText(str2);
            }
            PassbookTransactionDetailsActivity.Companion companion = PassbookTransactionDetailsActivity.INSTANCE;
            Context context = getContext();
            TextView textView5 = this.mTxt3;
            PBCJRTransaction pBCJRTransaction3 = this.mTransactionInstance;
            if (pBCJRTransaction3 != null) {
                mWalletOrderId2 = pBCJRTransaction3.getMWalletOrderId();
            } else {
                mWalletOrderId2 = null;
            }
            companion.zDWsfFRp(context, textView5, mWalletOrderId2, getString(KOcix7AQ.wallet_passbook_transaction_id_copied));
            ImageView imageView = this.mImv1;
            Intrinsics.checkNotNull(imageView);
            imageView.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(requireContext(), VxC6IxVA.wallet_pass_ic_wallet));
            Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(requireContext(), VxC6IxVA.wallet_pass_passbook_summary_item_icon_bg);
            ImageView imageView2 = this.mImv1;
            Intrinsics.checkNotNull(imageView2);
            imageView2.setBackground(drawableOsx7Pl0E);
            TextView textView6 = this.mTitle2;
            if (textView6 != null) {
                textView6.setText(KOcix7AQ.wallet_passbook_from_your);
            }
            TextView textView7 = this.mTxt4;
            if (textView7 != null) {
                textView7.setText(KOcix7AQ.wallet_passbook_paytm_wallet);
            }
            TextView textView8 = this.mTxt5;
            if (textView8 != null) {
                PBCJRTransaction pBCJRTransaction4 = this.mTransactionInstance;
                if (pBCJRTransaction4 != null) {
                    mTxnDesc1 = pBCJRTransaction4.getMTxnDesc1();
                }
                textView8.setText(mTxnDesc1);
            }
            TextView textView9 = this.mTxt6;
            if (textView9 != null) {
                textView9.setVisibility(8);
            }
            TextView textView10 = this.mDescTv;
            if (textView10 != null) {
                textView10.setVisibility(8);
            }
        }
    }
}
