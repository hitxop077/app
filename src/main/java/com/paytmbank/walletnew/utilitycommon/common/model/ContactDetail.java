package com.paytmbank.walletnew.utilitycommon.common.model;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.paytm.contactsSdk.constant.ContactsConstant;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.walletwrapper.WalletIJRDataModel;
import easypay.manager.Constants;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\bp\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0002Á\u0001B\u00ad\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\b\u0012\u001c\b\u0002\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0016\u0010¯\u0001\u001a\u00020\u00122\n\u0010°\u0001\u001a\u0005\u0018\u00010±\u0001H\u0096\u0002J\t\u0010²\u0001\u001a\u00020\u000eH\u0016J\f\u0010³\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\f\u0010´\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u001e\u0010µ\u0001\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\bHÆ\u0003J\u001e\u0010¶\u0001\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\bHÆ\u0003J\f\u0010·\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\f\u0010¸\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\f\u0010¹\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\n\u0010º\u0001\u001a\u00020\u000eHÆ\u0003J\f\u0010»\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\f\u0010¼\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0011\u0010½\u0001\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010/J¶\u0001\u0010¾\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\b2\u001c\b\u0002\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001¢\u0006\u0003\u0010¿\u0001J\n\u0010À\u0001\u001a\u00020\u0004HÖ\u0001R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R \u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u0018R2\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR2\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001c\"\u0004\b \u0010\u001eR \u0010\n\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0016\"\u0004\b\"\u0010\u0018R \u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0016\"\u0004\b$\u0010\u0018R \u0010\f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0016\"\u0004\b&\u0010\u0018R\u001e\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R \u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0016\"\u0004\b,\u0010\u0018R \u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0016\"\u0004\b.\u0010\u0018R\"\u0010\u0011\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u00102\u001a\u0004\b\u0011\u0010/\"\u0004\b0\u00101R\u001e\u00103\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R \u00107\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u0016\"\u0004\b9\u0010\u0018R \u0010:\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u0016\"\u0004\b<\u0010\u0018R \u0010=\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u0016\"\u0004\b?\u0010\u0018R \u0010@\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u0016\"\u0004\bB\u0010\u0018R \u0010C\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010\u0016\"\u0004\bE\u0010\u0018R \u0010F\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010\u0016\"\u0004\bH\u0010\u0018R \u0010I\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010\u0016\"\u0004\bK\u0010\u0018R \u0010L\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010\u0016\"\u0004\bN\u0010\u0018R \u0010O\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010\u0016\"\u0004\bQ\u0010\u0018R \u0010R\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010\u0016\"\u0004\bT\u0010\u0018R \u0010U\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010\u0016\"\u0004\bW\u0010\u0018R \u0010X\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010\u0016\"\u0004\bZ\u0010\u0018R \u0010[\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010\u0016\"\u0004\b]\u0010\u0018R \u0010^\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010\u0016\"\u0004\b`\u0010\u0018R \u0010a\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010\u0016\"\u0004\bc\u0010\u0018R \u0010d\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010\u0016\"\u0004\bf\u0010\u0018R \u0010g\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010\u0016\"\u0004\bi\u0010\u0018R \u0010j\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bk\u0010\u0016\"\u0004\bl\u0010\u0018R \u0010m\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bn\u0010\u0016\"\u0004\bo\u0010\u0018R \u0010p\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bq\u0010\u0016\"\u0004\br\u0010\u0018R\u001e\u0010s\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bs\u00104\"\u0004\bt\u00106R \u0010u\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bv\u0010\u0016\"\u0004\bw\u0010\u0018R \u0010x\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\by\u0010\u0016\"\u0004\bz\u0010\u0018R \u0010{\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b|\u0010\u0016\"\u0004\b}\u0010\u0018R\u001e\u0010~\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b~\u00104\"\u0004\b\u007f\u00106R!\u0010\u0080\u0001\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0080\u0001\u00104\"\u0005\b\u0081\u0001\u00106R$\u0010\u0082\u0001\u001a\u00030\u0083\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\"\u0006\b\u0086\u0001\u0010\u0087\u0001R#\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0089\u0001\u0010\u0016\"\u0005\b\u008a\u0001\u0010\u0018R#\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008c\u0001\u0010\u0016\"\u0005\b\u008d\u0001\u0010\u0018R#\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008f\u0001\u0010\u0016\"\u0005\b\u0090\u0001\u0010\u0018R#\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0092\u0001\u0010\u0016\"\u0005\b\u0093\u0001\u0010\u0018R!\u0010\u0094\u0001\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0094\u0001\u00104\"\u0005\b\u0095\u0001\u00106R#\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0097\u0001\u0010\u0016\"\u0005\b\u0098\u0001\u0010\u0018R#\u0010\u0099\u0001\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009a\u0001\u0010\u0016\"\u0005\b\u009b\u0001\u0010\u0018R#\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009d\u0001\u0010\u0016\"\u0005\b\u009e\u0001\u0010\u0018R%\u0010\u009f\u0001\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0002\u00102\u001a\u0005\b\u009f\u0001\u0010/\"\u0005\b \u0001\u00101R#\u0010¡\u0001\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¢\u0001\u0010\u0016\"\u0005\b£\u0001\u0010\u0018R#\u0010¤\u0001\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¥\u0001\u0010\u0016\"\u0005\b¦\u0001\u0010\u0018R#\u0010§\u0001\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¨\u0001\u0010\u0016\"\u0005\b©\u0001\u0010\u0018R%\u0010ª\u0001\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0002\u00102\u001a\u0005\bª\u0001\u0010/\"\u0005\b«\u0001\u00101R%\u0010¬\u0001\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0002\u00102\u001a\u0005\b\u00ad\u0001\u0010/\"\u0005\b®\u0001\u00101¨\u0006Â\u0001"}, d2 = {"Lcom/paytmbank/walletnew/utilitycommon/common/model/ContactDetail;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/walletnew/walletwrapper/WalletIJRDataModel;", "contactName", "", "contactNickName", "allPhoneNumberList", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "emailIdList", SDKConstants.KEY_MERCHANT_ID, "contactId", "primaryPhoneNumber", "contactType", "", "paymentInstrumentId", "version", "isDirty", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/HashSet;Ljava/util/HashSet;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getContactName", "()Ljava/lang/String;", "setContactName", "(Ljava/lang/String;)V", "getContactNickName", "setContactNickName", "getAllPhoneNumberList", "()Ljava/util/HashSet;", "setAllPhoneNumberList", "(Ljava/util/HashSet;)V", "getEmailIdList", "setEmailIdList", "getMerchantId", "setMerchantId", "getContactId", "setContactId", "getPrimaryPhoneNumber", "setPrimaryPhoneNumber", "getContactType", "()I", "setContactType", "(I)V", "getPaymentInstrumentId", "setPaymentInstrumentId", "getVersion", "setVersion", "()Ljava/lang/Boolean;", "setDirty", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "isSelected", "()Z", "setSelected", "(Z)V", SFMiYa.KEY_CONTACT_IMAGEURL, "getImageUrl", "setImageUrl", "localImageUrl", "getLocalImageUrl", "setLocalImageUrl", "contactDisplayDetail", "getContactDisplayDetail", "setContactDisplayDetail", "contactStatus", "getContactStatus", "setContactStatus", "contactScore", "getContactScore", "setContactScore", "contactNewTime", "getContactNewTime", "setContactNewTime", "uId", "getUId", "setUId", "mode", "getMode", "setMode", "ifsc", "getIfsc", "setIfsc", "contactNewAddedTimeLocal", "getContactNewAddedTimeLocal", "setContactNewAddedTimeLocal", SFMiYa.KEY_CAMEL_CASE_CUSTOMER_ID, "getCustomerId", "setCustomerId", Constants.EVENTS_BANK_NAME, "getBankName", "setBankName", "bankAccount", "getBankAccount", "setBankAccount", "vpa", "getVpa", "setVpa", "accountRefId", "getAccountRefId", "setAccountRefId", "displayName", "getDisplayName", "setDisplayName", "lastTxnTimeStamp", "getLastTxnTimeStamp", "setLastTxnTimeStamp", "lastTxnAmount", "getLastTxnAmount", "setLastTxnAmount", "bankingName", "getBankingName", "setBankingName", "recentPaidAmount", "getRecentPaidAmount", "setRecentPaidAmount", "isPaytmUser", "setPaytmUser", "displayProfileHex", "getDisplayProfileHex", "setDisplayProfileHex", "localName", "getLocalName", "setLocalName", "displayImageUrl", "getDisplayImageUrl", "setDisplayImageUrl", "isPinned", "setPinned", "isNewTagVisible", "setNewTagVisible", "imageSource", "Lcom/paytmbank/walletnew/utilitycommon/common/model/ContactDetail$ImageSource;", "getImageSource", "()Lcom/paytmbank/walletnew/utilitycommon/common/model/ContactDetail$ImageSource;", "setImageSource", "(Lcom/paytmbank/walletnew/utilitycommon/common/model/ContactDetail$ImageSource;)V", "lastTxnHistoryMsg", "getLastTxnHistoryMsg", "setLastTxnHistoryMsg", "paymentInstrumentType", "getPaymentInstrumentType", "setPaymentInstrumentType", "vpaType", "getVpaType", "setVpaType", "mobileWithCountryCode", "getMobileWithCountryCode", "setMobileWithCountryCode", "isNewFlagVisible", "setNewFlagVisible", "cmId", "getCmId", "setCmId", "inputStringCheck", "getInputStringCheck", "setInputStringCheck", "instrumentImageUrl", "getInstrumentImageUrl", "setInstrumentImageUrl", "isEnteredMobileNo", "setEnteredMobileNo", "mccCode", "getMccCode", "setMccCode", "receiverType", "getReceiverType", "setReceiverType", "subText2", "getSubText2", "setSubText2", "isReceiverItem", "setReceiverItem", "showContactDataInMapperResult", "getShowContactDataInMapperResult", "setShowContactDataInMapperResult", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/HashSet;Ljava/util/HashSet;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/paytmbank/walletnew/utilitycommon/common/model/ContactDetail;", "toString", "ImageSource", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ContactDetail extends PBNetworkDataModel implements WalletIJRDataModel {

    @SerializedName("accountRefId")
    private String accountRefId;

    @SerializedName("allPhoneNumberList")
    private HashSet<String> allPhoneNumberList;

    @SerializedName("bankAccount")
    private String bankAccount;

    @SerializedName(Constants.EVENTS_BANK_NAME)
    private String bankName;

    @SerializedName("bankingName")
    private String bankingName;

    @SerializedName("cmId")
    private String cmId;

    @SerializedName("contactDisplayDetail")
    private String contactDisplayDetail;

    @SerializedName("contactId")
    private String contactId;

    @SerializedName("contactName")
    private String contactName;

    @SerializedName("contactNewAddedTimeLocal")
    private String contactNewAddedTimeLocal;

    @SerializedName("contactNewTime")
    private String contactNewTime;

    @SerializedName("contactNickName")
    private String contactNickName;

    @SerializedName("contactScore")
    private String contactScore;

    @SerializedName("contactStatus")
    private String contactStatus;

    @SerializedName("contactType")
    private int contactType;

    @SerializedName(SFMiYa.KEY_CAMEL_CASE_CUSTOMER_ID)
    private String customerId;

    @SerializedName("displayImageUrl")
    private String displayImageUrl;

    @SerializedName("displayName")
    private String displayName;

    @SerializedName("displayProfileHex")
    private String displayProfileHex;

    @SerializedName("emailIdList")
    private HashSet<String> emailIdList;

    @SerializedName("ifsc")
    private String ifsc;

    @SerializedName("imageSource")
    private ImageSource imageSource;

    @SerializedName(SFMiYa.KEY_CONTACT_IMAGEURL)
    private String imageUrl;

    @SerializedName("inputStringCheck")
    private String inputStringCheck;

    @SerializedName("instrumentImageUrl")
    private String instrumentImageUrl;

    @SerializedName("isDirty")
    private Boolean isDirty;

    @SerializedName("isEnteredMobileNo")
    private Boolean isEnteredMobileNo;

    @SerializedName("isNewFlagVisible")
    private boolean isNewFlagVisible;

    @SerializedName("isNewTagVisible")
    private boolean isNewTagVisible;

    @SerializedName("isPaytmUser")
    private boolean isPaytmUser;

    @SerializedName("isPinned")
    private boolean isPinned;

    @SerializedName("isReceiverItem")
    private Boolean isReceiverItem;

    @SerializedName("isSelected")
    private boolean isSelected;

    @SerializedName("lastTxnAmount")
    private String lastTxnAmount;

    @SerializedName("lastTxnHistoryMsg")
    private String lastTxnHistoryMsg;

    @SerializedName("lastTxnTimeStamp")
    private String lastTxnTimeStamp;

    @SerializedName("localImageUrl")
    private String localImageUrl;

    @SerializedName("localName")
    private String localName;

    @SerializedName("mccCode")
    private String mccCode;

    @SerializedName(SDKConstants.KEY_MERCHANT_ID)
    private String merchantId;

    @SerializedName("mobileWithCountryCode")
    private String mobileWithCountryCode;

    @SerializedName("mode")
    private String mode;

    @SerializedName("paymentInstrumentId")
    private String paymentInstrumentId;

    @SerializedName("paymentInstrumentType")
    private String paymentInstrumentType;

    @SerializedName("primaryPhoneNumber")
    private String primaryPhoneNumber;

    @SerializedName("receiverType")
    private String receiverType;

    @SerializedName("recentPaidAmount")
    private String recentPaidAmount;

    @SerializedName("showContactDataInMapperResult")
    private Boolean showContactDataInMapperResult;

    @SerializedName("subText2")
    private String subText2;

    @SerializedName("uId")
    private String uId;

    @SerializedName("version")
    private String version;

    @SerializedName("vpa")
    private String vpa;

    @SerializedName("vpaType")
    private String vpaType;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/paytmbank/walletnew/utilitycommon/common/model/ContactDetail$ImageSource;", "", "source", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getSource", "()Ljava/lang/String;", "OAUTH", ContactsConstant.CONTACT_TYPE_VALUE, "NONE", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum ImageSource {
        OAUTH("oauth"),
        PHONEBOOK("phonebook"),
        NONE("none");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String source;

        ImageSource(String str) {
            this.source = str;
        }

        public static EnumEntries<ImageSource> getEntries() {
            return $ENTRIES;
        }

        public final String getSource() {
            return this.source;
        }
    }

    public ContactDetail() {
        this(null, null, null, null, null, null, null, 0, null, null, null, 2047, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ContactDetail copy$default(ContactDetail contactDetail, String str, String str2, HashSet hashSet, HashSet hashSet2, String str3, String str4, String str5, int i10, String str6, String str7, Boolean bool, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = contactDetail.contactName;
        }
        if ((i11 & 2) != 0) {
            str2 = contactDetail.contactNickName;
        }
        if ((i11 & 4) != 0) {
            hashSet = contactDetail.allPhoneNumberList;
        }
        if ((i11 & 8) != 0) {
            hashSet2 = contactDetail.emailIdList;
        }
        if ((i11 & 16) != 0) {
            str3 = contactDetail.merchantId;
        }
        if ((i11 & 32) != 0) {
            str4 = contactDetail.contactId;
        }
        if ((i11 & 64) != 0) {
            str5 = contactDetail.primaryPhoneNumber;
        }
        if ((i11 & 128) != 0) {
            i10 = contactDetail.contactType;
        }
        if ((i11 & 256) != 0) {
            str6 = contactDetail.paymentInstrumentId;
        }
        if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            str7 = contactDetail.version;
        }
        if ((i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            bool = contactDetail.isDirty;
        }
        String str8 = str7;
        Boolean bool2 = bool;
        int i12 = i10;
        String str9 = str6;
        String str10 = str4;
        String str11 = str5;
        String str12 = str3;
        HashSet hashSet3 = hashSet;
        return contactDetail.copy(str, str2, hashSet3, hashSet2, str12, str10, str11, i12, str9, str8, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getContactName() {
        return this.contactName;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Boolean getIsDirty() {
        return this.isDirty;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContactNickName() {
        return this.contactNickName;
    }

    public final HashSet<String> component3() {
        return this.allPhoneNumberList;
    }

    public final HashSet<String> component4() {
        return this.emailIdList;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMerchantId() {
        return this.merchantId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getContactId() {
        return this.contactId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPrimaryPhoneNumber() {
        return this.primaryPhoneNumber;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getContactType() {
        return this.contactType;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPaymentInstrumentId() {
        return this.paymentInstrumentId;
    }

    public final ContactDetail copy(String contactName, String contactNickName, HashSet<String> allPhoneNumberList, HashSet<String> emailIdList, String merchantId, String contactId, String primaryPhoneNumber, int contactType, String paymentInstrumentId, String version, Boolean isDirty) {
        return new ContactDetail(contactName, contactNickName, allPhoneNumberList, emailIdList, merchantId, contactId, primaryPhoneNumber, contactType, paymentInstrumentId, version, isDirty);
    }

    public boolean equals(Object other) {
        ContactDetail contactDetail = other instanceof ContactDetail ? (ContactDetail) other : null;
        if (contactDetail == null) {
            return false;
        }
        if (!TextUtils.isEmpty(this.contactName) && !TextUtils.isEmpty(this.primaryPhoneNumber)) {
            return StringsKt.equals(this.contactName, contactDetail.contactName, true) && StringsKt.equals(this.primaryPhoneNumber, contactDetail.primaryPhoneNumber, false);
        }
        if (TextUtils.isEmpty(this.contactId) || TextUtils.isEmpty(this.primaryPhoneNumber)) {
            return StringsKt.equals(contactDetail.contactId, this.contactId, false);
        }
        return StringsKt.equals(this.contactId, contactDetail.contactId, false) && StringsKt.equals(this.primaryPhoneNumber, contactDetail.primaryPhoneNumber, false);
    }

    public final String getAccountRefId() {
        return this.accountRefId;
    }

    public final HashSet<String> getAllPhoneNumberList() {
        return this.allPhoneNumberList;
    }

    public final String getBankAccount() {
        return this.bankAccount;
    }

    public final String getBankName() {
        return this.bankName;
    }

    public final String getBankingName() {
        return this.bankingName;
    }

    public final String getCmId() {
        return this.cmId;
    }

    public final String getContactDisplayDetail() {
        return this.contactDisplayDetail;
    }

    public final String getContactId() {
        return this.contactId;
    }

    public final String getContactName() {
        return this.contactName;
    }

    public final String getContactNewAddedTimeLocal() {
        return this.contactNewAddedTimeLocal;
    }

    public final String getContactNewTime() {
        return this.contactNewTime;
    }

    public final String getContactNickName() {
        return this.contactNickName;
    }

    public final String getContactScore() {
        return this.contactScore;
    }

    public final String getContactStatus() {
        return this.contactStatus;
    }

    public final int getContactType() {
        return this.contactType;
    }

    public final String getCustomerId() {
        return this.customerId;
    }

    public final String getDisplayImageUrl() {
        return this.displayImageUrl;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getDisplayProfileHex() {
        return this.displayProfileHex;
    }

    public final HashSet<String> getEmailIdList() {
        return this.emailIdList;
    }

    public final String getIfsc() {
        return this.ifsc;
    }

    public final ImageSource getImageSource() {
        return this.imageSource;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getInputStringCheck() {
        return this.inputStringCheck;
    }

    public final String getInstrumentImageUrl() {
        return this.instrumentImageUrl;
    }

    public final String getLastTxnAmount() {
        return this.lastTxnAmount;
    }

    public final String getLastTxnHistoryMsg() {
        return this.lastTxnHistoryMsg;
    }

    public final String getLastTxnTimeStamp() {
        return this.lastTxnTimeStamp;
    }

    public final String getLocalImageUrl() {
        return this.localImageUrl;
    }

    public final String getLocalName() {
        return this.localName;
    }

    public final String getMccCode() {
        return this.mccCode;
    }

    public final String getMerchantId() {
        return this.merchantId;
    }

    public final String getMobileWithCountryCode() {
        return this.mobileWithCountryCode;
    }

    public final String getMode() {
        return this.mode;
    }

    public final String getPaymentInstrumentId() {
        return this.paymentInstrumentId;
    }

    public final String getPaymentInstrumentType() {
        return this.paymentInstrumentType;
    }

    public final String getPrimaryPhoneNumber() {
        return this.primaryPhoneNumber;
    }

    public final String getReceiverType() {
        return this.receiverType;
    }

    public final String getRecentPaidAmount() {
        return this.recentPaidAmount;
    }

    public final Boolean getShowContactDataInMapperResult() {
        return this.showContactDataInMapperResult;
    }

    public final String getSubText2() {
        return this.subText2;
    }

    public final String getUId() {
        return this.uId;
    }

    public final String getVersion() {
        return this.version;
    }

    public final String getVpa() {
        return this.vpa;
    }

    public final String getVpaType() {
        return this.vpaType;
    }

    public int hashCode() {
        if (!TextUtils.isEmpty(this.contactName) && !TextUtils.isEmpty(this.primaryPhoneNumber)) {
            String str = this.contactName;
            int iHashCode = str != null ? str.hashCode() : 0;
            String str2 = this.primaryPhoneNumber;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }
        if (!TextUtils.isEmpty(this.contactId) && !TextUtils.isEmpty(this.primaryPhoneNumber)) {
            String str3 = this.contactId;
            int iHashCode2 = str3 != null ? str3.hashCode() : 0;
            String str4 = this.primaryPhoneNumber;
            return iHashCode2 + (str4 != null ? str4.hashCode() : 0);
        }
        if (TextUtils.isEmpty(this.contactId)) {
            return super.hashCode();
        }
        String str5 = this.contactId;
        if (str5 != null) {
            return str5.hashCode();
        }
        return 0;
    }

    public final Boolean isDirty() {
        return this.isDirty;
    }

    /* JADX INFO: renamed from: isEnteredMobileNo, reason: from getter */
    public final Boolean getIsEnteredMobileNo() {
        return this.isEnteredMobileNo;
    }

    /* JADX INFO: renamed from: isNewFlagVisible, reason: from getter */
    public final boolean getIsNewFlagVisible() {
        return this.isNewFlagVisible;
    }

    /* JADX INFO: renamed from: isNewTagVisible, reason: from getter */
    public final boolean getIsNewTagVisible() {
        return this.isNewTagVisible;
    }

    /* JADX INFO: renamed from: isPaytmUser, reason: from getter */
    public final boolean getIsPaytmUser() {
        return this.isPaytmUser;
    }

    /* JADX INFO: renamed from: isPinned, reason: from getter */
    public final boolean getIsPinned() {
        return this.isPinned;
    }

    /* JADX INFO: renamed from: isReceiverItem, reason: from getter */
    public final Boolean getIsReceiverItem() {
        return this.isReceiverItem;
    }

    /* JADX INFO: renamed from: isSelected, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public final void setAccountRefId(String str) {
        this.accountRefId = str;
    }

    public final void setAllPhoneNumberList(HashSet<String> hashSet) {
        this.allPhoneNumberList = hashSet;
    }

    public final void setBankAccount(String str) {
        this.bankAccount = str;
    }

    public final void setBankName(String str) {
        this.bankName = str;
    }

    public final void setBankingName(String str) {
        this.bankingName = str;
    }

    public final void setCmId(String str) {
        this.cmId = str;
    }

    public final void setContactDisplayDetail(String str) {
        this.contactDisplayDetail = str;
    }

    public final void setContactId(String str) {
        this.contactId = str;
    }

    public final void setContactName(String str) {
        this.contactName = str;
    }

    public final void setContactNewAddedTimeLocal(String str) {
        this.contactNewAddedTimeLocal = str;
    }

    public final void setContactNewTime(String str) {
        this.contactNewTime = str;
    }

    public final void setContactNickName(String str) {
        this.contactNickName = str;
    }

    public final void setContactScore(String str) {
        this.contactScore = str;
    }

    public final void setContactStatus(String str) {
        this.contactStatus = str;
    }

    public final void setContactType(int i10) {
        this.contactType = i10;
    }

    public final void setCustomerId(String str) {
        this.customerId = str;
    }

    public final void setDirty(Boolean bool) {
        this.isDirty = bool;
    }

    public final void setDisplayImageUrl(String str) {
        this.displayImageUrl = str;
    }

    public final void setDisplayName(String str) {
        this.displayName = str;
    }

    public final void setDisplayProfileHex(String str) {
        this.displayProfileHex = str;
    }

    public final void setEmailIdList(HashSet<String> hashSet) {
        this.emailIdList = hashSet;
    }

    public final void setEnteredMobileNo(Boolean bool) {
        this.isEnteredMobileNo = bool;
    }

    public final void setIfsc(String str) {
        this.ifsc = str;
    }

    public final void setImageSource(ImageSource imageSource) {
        Intrinsics.checkNotNullParameter(imageSource, "<set-?>");
        this.imageSource = imageSource;
    }

    public final void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public final void setInputStringCheck(String str) {
        this.inputStringCheck = str;
    }

    public final void setInstrumentImageUrl(String str) {
        this.instrumentImageUrl = str;
    }

    public final void setLastTxnAmount(String str) {
        this.lastTxnAmount = str;
    }

    public final void setLastTxnHistoryMsg(String str) {
        this.lastTxnHistoryMsg = str;
    }

    public final void setLastTxnTimeStamp(String str) {
        this.lastTxnTimeStamp = str;
    }

    public final void setLocalImageUrl(String str) {
        this.localImageUrl = str;
    }

    public final void setLocalName(String str) {
        this.localName = str;
    }

    public final void setMccCode(String str) {
        this.mccCode = str;
    }

    public final void setMerchantId(String str) {
        this.merchantId = str;
    }

    public final void setMobileWithCountryCode(String str) {
        this.mobileWithCountryCode = str;
    }

    public final void setMode(String str) {
        this.mode = str;
    }

    public final void setNewFlagVisible(boolean z10) {
        this.isNewFlagVisible = z10;
    }

    public final void setNewTagVisible(boolean z10) {
        this.isNewTagVisible = z10;
    }

    public final void setPaymentInstrumentId(String str) {
        this.paymentInstrumentId = str;
    }

    public final void setPaymentInstrumentType(String str) {
        this.paymentInstrumentType = str;
    }

    public final void setPaytmUser(boolean z10) {
        this.isPaytmUser = z10;
    }

    public final void setPinned(boolean z10) {
        this.isPinned = z10;
    }

    public final void setPrimaryPhoneNumber(String str) {
        this.primaryPhoneNumber = str;
    }

    public final void setReceiverItem(Boolean bool) {
        this.isReceiverItem = bool;
    }

    public final void setReceiverType(String str) {
        this.receiverType = str;
    }

    public final void setRecentPaidAmount(String str) {
        this.recentPaidAmount = str;
    }

    public final void setSelected(boolean z10) {
        this.isSelected = z10;
    }

    public final void setShowContactDataInMapperResult(Boolean bool) {
        this.showContactDataInMapperResult = bool;
    }

    public final void setSubText2(String str) {
        this.subText2 = str;
    }

    public final void setUId(String str) {
        this.uId = str;
    }

    public final void setVersion(String str) {
        this.version = str;
    }

    public final void setVpa(String str) {
        this.vpa = str;
    }

    public final void setVpaType(String str) {
        this.vpaType = str;
    }

    public String toString() {
        return "ContactDetail(contactName=" + this.contactName + ", contactNickName=" + this.contactNickName + ", allPhoneNumberList=" + this.allPhoneNumberList + ", emailIdList=" + this.emailIdList + ", merchantId=" + this.merchantId + ", contactId=" + this.contactId + ", primaryPhoneNumber=" + this.primaryPhoneNumber + ", contactType=" + this.contactType + ", paymentInstrumentId=" + this.paymentInstrumentId + ", version=" + this.version + ", isDirty=" + this.isDirty + ")";
    }

    public /* synthetic */ ContactDetail(String str, String str2, HashSet hashSet, HashSet hashSet2, String str3, String str4, String str5, int i10, String str6, String str7, Boolean bool, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? new HashSet() : hashSet, (i11 & 8) != 0 ? new HashSet() : hashSet2, (i11 & 16) != 0 ? null : str3, (i11 & 32) != 0 ? null : str4, (i11 & 64) != 0 ? null : str5, (i11 & 128) != 0 ? 1 : i10, (i11 & 256) != 0 ? null : str6, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? "-1" : str7, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? Boolean.FALSE : bool);
    }

    public ContactDetail(String str, String str2, HashSet<String> hashSet, HashSet<String> hashSet2, String str3, String str4, String str5, int i10, String str6, String str7, Boolean bool) {
        this.contactName = str;
        this.contactNickName = str2;
        this.allPhoneNumberList = hashSet;
        this.emailIdList = hashSet2;
        this.merchantId = str3;
        this.contactId = str4;
        this.primaryPhoneNumber = str5;
        this.contactType = i10;
        this.paymentInstrumentId = str6;
        this.version = str7;
        this.isDirty = bool;
        this.uId = str4 + str5;
        this.isPaytmUser = true;
        this.imageSource = ImageSource.NONE;
        this.isReceiverItem = Boolean.FALSE;
    }
}
