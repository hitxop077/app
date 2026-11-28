package com.paytmbank.walletnew.passbook.beans;

import com.google.gson.annotations.SerializedName;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.CJRButton;
import net.one97.paytm.common.entity.ExtendedTxnInfo;
import net.one97.paytm.common.entity.wallet.postcard.data.ThemesMetaDataModelPassbook;
import net.one97.storefront.modal.sfcommon.Item;
import p497q7.SFMiYa;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b7\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b9\n\u0002\u0018\u0002\n\u0002\b\t\b\u0017\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0002Ê\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u0004J\u0011\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0007J\u0019\u0010\u0015\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u000bJ\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0007J\u0019\u0010\u0018\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u000bJ\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\u0007J\u0019\u0010\u001b\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u001b\u0010\u000bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001cH\u0016¢\u0006\u0004\b \u0010!J\u0011\u0010\"\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\"\u0010\u0007J\u0019\u0010$\u001a\u00020\t2\b\u0010#\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b$\u0010\u000bJ\u0011\u0010%\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b%\u0010\u0007J\u0019\u0010'\u001a\u00020\t2\b\u0010&\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b'\u0010\u000bJ\u0011\u0010(\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b(\u0010\u0007J\u0019\u0010*\u001a\u00020\t2\b\u0010)\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b*\u0010\u000bJ\u0011\u0010+\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b+\u0010\u0007J\u0019\u0010-\u001a\u00020\t2\b\u0010,\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b-\u0010\u000bJ\u0011\u0010.\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b.\u0010\u0007J\u0019\u00100\u001a\u00020\t2\b\u0010/\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b0\u0010\u000bJ\u0011\u00101\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b1\u0010\u0007J\u0019\u00103\u001a\u00020\t2\b\u00102\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b3\u0010\u000bJ\u0011\u00104\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b4\u0010\u0007J\u0019\u00106\u001a\u00020\t2\b\u00105\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b6\u0010\u000bJ\u0011\u00107\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b7\u00108J\u0019\u0010:\u001a\u00020\t2\b\u00109\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b:\u0010;J\u0011\u0010<\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b<\u0010\u0007J\u0019\u0010>\u001a\u00020\t2\b\u0010=\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b>\u0010\u000bJ\u0011\u0010?\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b?\u0010\u0007J\u0019\u0010A\u001a\u00020\t2\b\u0010@\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bA\u0010\u000bJ\u0011\u0010B\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bB\u0010\u0007J\u0019\u0010D\u001a\u00020\t2\b\u0010C\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bD\u0010\u000bJ\u0011\u0010E\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bE\u0010\u0007J\u0019\u0010G\u001a\u00020\t2\b\u0010F\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bG\u0010\u000bJ\u000f\u0010H\u001a\u00020\u001cH\u0016¢\u0006\u0004\bH\u0010\u001eJ\u0011\u0010I\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bI\u0010\u0007J\u0011\u0010J\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bJ\u0010\u0007J\u0011\u0010K\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bK\u0010\u0007J\u0011\u0010L\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bL\u0010\u0007J\u0011\u0010M\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bM\u0010\u0007J\u0011\u0010N\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bN\u0010\u0007J\u0011\u0010O\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bO\u0010\u0007J\u0011\u0010P\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bP\u0010\u0007J\u0011\u0010Q\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bQ\u0010\u0007J\u0011\u0010R\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bR\u0010\u0007J\u000f\u0010S\u001a\u00020\u001cH\u0016¢\u0006\u0004\bS\u0010\u001eJ3\u0010X\u001a&\u0012\f\u0012\n\u0018\u00010Uj\u0004\u0018\u0001`V\u0018\u00010Tj\u0012\u0012\f\u0012\n\u0018\u00010Uj\u0004\u0018\u0001`V\u0018\u0001`WH\u0016¢\u0006\u0004\bX\u0010YJ\u0011\u0010Z\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bZ\u0010\u0007J\u0011\u0010[\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b[\u0010\u0007J\u0011\u0010\\\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\\\u0010\u0007J\u0011\u0010]\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b]\u0010\u0007J\u0019\u0010_\u001a\u00020\t2\b\u0010^\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b_\u0010\u000bJ\u0011\u0010`\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b`\u0010\u0007J\u0011\u0010a\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\ba\u0010\u0007J\u0011\u0010b\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bb\u0010\u0007J\u0019\u0010d\u001a\u00020\t2\b\u0010c\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bd\u0010\u000bJ\u0019\u0010f\u001a\u00020\t2\b\u0010e\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bf\u0010\u000bJ\u0019\u0010h\u001a\u00020\t2\b\u0010g\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bh\u0010\u000bJ3\u0010k\u001a&\u0012\f\u0012\n\u0018\u00010ij\u0004\u0018\u0001`j\u0018\u00010Tj\u0012\u0012\f\u0012\n\u0018\u00010ij\u0004\u0018\u0001`j\u0018\u0001`WH\u0016¢\u0006\u0004\bk\u0010YJ;\u0010m\u001a\u00020\t2*\u0010l\u001a&\u0012\f\u0012\n\u0018\u00010ij\u0004\u0018\u0001`j\u0018\u00010Tj\u0012\u0012\f\u0012\n\u0018\u00010ij\u0004\u0018\u0001`j\u0018\u0001`WH\u0016¢\u0006\u0004\bm\u0010nJ\u0019\u0010p\u001a\u00020\t2\b\u0010o\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bp\u0010\u000bJ\u0019\u0010r\u001a\u00020\t2\b\u0010q\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\br\u0010\u000bJ\u0019\u0010t\u001a\u00020\t2\b\u0010s\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bt\u0010\u000bJ\u0019\u0010v\u001a\u00020\t2\b\u0010u\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bv\u0010\u000bJ\u0019\u0010x\u001a\u00020\t2\b\u0010w\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bx\u0010\u000bJ\u0019\u0010z\u001a\u00020\t2\b\u0010y\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bz\u0010\u000bJ\u001f\u0010}\u001a\n\u0018\u00010Uj\u0004\u0018\u0001`V2\u0006\u0010|\u001a\u00020{H\u0016¢\u0006\u0004\b}\u0010~J\u0011\u0010\u007f\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u007f\u0010\u0007J\u0013\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0005\b\u0080\u0001\u0010\u0007J\u001c\u0010\u0082\u0001\u001a\u00020\t2\t\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0005\b\u0082\u0001\u0010\u000bJ\u001c\u0010\u0084\u0001\u001a\u00020\t2\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0005\b\u0084\u0001\u0010\u000bJ\u001c\u0010\u0086\u0001\u001a\u00020\t2\t\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0005\b\u0086\u0001\u0010\u000bJ\u001c\u0010\u0089\u0001\u001a\f\u0018\u00010\u0087\u0001j\u0005\u0018\u0001`\u0088\u0001H\u0016¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u0013\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0005\b\u008b\u0001\u0010\u0007J\u001c\u0010\u008d\u0001\u001a\u00020\t2\t\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0005\b\u008d\u0001\u0010\u000bJ\u0013\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0005\b\u008e\u0001\u0010\u0007J\u001c\u0010\u0090\u0001\u001a\u00020\t2\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0005\b\u0090\u0001\u0010\u000bJ\u0013\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0005\b\u0091\u0001\u0010\u0007J\u001c\u0010\u0093\u0001\u001a\u00020\t2\t\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0005\b\u0093\u0001\u0010\u000bJ\u0013\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0005\b\u0094\u0001\u0010\u0007J\u001c\u0010\u0096\u0001\u001a\u00020\t2\t\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0005\b\u0096\u0001\u0010\u000bJ\u0013\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0005\b\u0097\u0001\u0010\u0007J\u001c\u0010\u0099\u0001\u001a\u00020\t2\t\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0005\b\u0099\u0001\u0010\u000bJ\u0013\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0005\b\u009a\u0001\u0010\u0007J\u001c\u0010\u009c\u0001\u001a\u00020\t2\t\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0005\b\u009c\u0001\u0010\u000bJ\u0013\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0005\b\u009d\u0001\u0010\u0007J\u001c\u0010\u009f\u0001\u001a\u00020\t2\t\u0010\u009e\u0001\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0005\b\u009f\u0001\u0010\u000bJ\u0013\u0010 \u0001\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0005\b \u0001\u0010\u0007J\u001c\u0010¢\u0001\u001a\u00020\t2\t\u0010¡\u0001\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0005\b¢\u0001\u0010\u000bJ\u001c\u0010¤\u0001\u001a\u00020\t2\t\u0010£\u0001\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0005\b¤\u0001\u0010\u000bJ\u0013\u0010¥\u0001\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0005\b¥\u0001\u0010\u0007J\u001c\u0010§\u0001\u001a\u00020\t2\t\u0010¦\u0001\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0005\b§\u0001\u0010\u000bJ\u001c\u0010©\u0001\u001a\u00020\t2\t\u0010¨\u0001\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0005\b©\u0001\u0010\u000bJ\u0013\u0010ª\u0001\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0005\bª\u0001\u0010\u0007J\u001c\u0010¬\u0001\u001a\u00020\t2\t\u0010«\u0001\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0005\b¬\u0001\u0010\u000bJ\u0013\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0005\b\u00ad\u0001\u0010\u0007J\u001c\u0010¯\u0001\u001a\u00020\t2\t\u0010®\u0001\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0005\b¯\u0001\u0010\u000bJ\u0013\u0010°\u0001\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0005\b°\u0001\u0010\u0007J\u001c\u0010²\u0001\u001a\u00020\t2\t\u0010±\u0001\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0005\b²\u0001\u0010\u000bJ\u0013\u0010³\u0001\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0005\b³\u0001\u0010\u0007J\u001c\u0010µ\u0001\u001a\u00020\t2\t\u0010´\u0001\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0005\bµ\u0001\u0010\u000bR\u001b\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010¶\u0001R!\u0010·\u0001\u001a\f\u0018\u00010\u0087\u0001j\u0005\u0018\u0001`\u0088\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b·\u0001\u0010¸\u0001R\u0019\u0010y\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\by\u0010¶\u0001R\u0019\u0010c\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\bc\u0010¶\u0001R\u0019\u0010g\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\bg\u0010¶\u0001R\u001b\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010¶\u0001R\u0019\u0010e\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\be\u0010¶\u0001R\u001b\u0010£\u0001\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b£\u0001\u0010¶\u0001R\u001b\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010¶\u0001R\u001b\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010¶\u0001R\u001b\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010¶\u0001R\u001b\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u0098\u0001\u0010¶\u0001R\u001b\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u009b\u0001\u0010¶\u0001R\u001b\u0010\u009e\u0001\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u009e\u0001\u0010¶\u0001R\u0019\u0010s\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\bs\u0010¶\u0001R\u001b\u0010¡\u0001\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010¶\u0001R\u001b\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010¶\u0001R\u0019\u0010o\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\bo\u0010¶\u0001R\u0019\u0010q\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\bq\u0010¶\u0001R\u001b\u0010¦\u0001\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010¶\u0001R\u0019\u0010¹\u0001\u001a\u0004\u0018\u00010\u00058\u0002X\u0083\u0004¢\u0006\b\n\u0006\b¹\u0001\u0010¶\u0001R\u001b\u0010º\u0001\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\bº\u0001\u0010¶\u0001R\u0019\u0010»\u0001\u001a\u0004\u0018\u00010\u00058\u0002X\u0083\u0004¢\u0006\b\n\u0006\b»\u0001\u0010¶\u0001R\u0017\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b\u001f\u0010¼\u0001R7\u0010½\u0001\u001a\"\u0012\f\u0012\n\u0018\u00010Uj\u0004\u0018\u0001`V0Tj\u0010\u0012\f\u0012\n\u0018\u00010Uj\u0004\u0018\u0001`V`W8\u0002X\u0083\u0004¢\u0006\b\n\u0006\b½\u0001\u0010¾\u0001R\u001b\u0010¨\u0001\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010¶\u0001R\u0019\u0010w\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\bw\u0010¶\u0001R\u0019\u0010u\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\bu\u0010¶\u0001R\u0019\u0010^\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b^\u0010¶\u0001R\u0019\u0010¿\u0001\u001a\u0004\u0018\u00010\u00058\u0002X\u0083\u0004¢\u0006\b\n\u0006\b¿\u0001\u0010¶\u0001R\u0019\u0010À\u0001\u001a\u0004\u0018\u00010\u00058\u0002X\u0083\u0004¢\u0006\b\n\u0006\bÀ\u0001\u0010¶\u0001R\u001b\u0010«\u0001\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b«\u0001\u0010¶\u0001R\u001b\u0010®\u0001\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b®\u0001\u0010¶\u0001R;\u0010l\u001a&\u0012\f\u0012\n\u0018\u00010ij\u0004\u0018\u0001`j\u0018\u00010Tj\u0012\u0012\f\u0012\n\u0018\u00010ij\u0004\u0018\u0001`j\u0018\u0001`W8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\bl\u0010¾\u0001R\u001b\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010¶\u0001R\u0015\u0010H\u001a\u00020\u001c8\u0002X\u0083D¢\u0006\u0007\n\u0005\bH\u0010¼\u0001R\u001b\u0010±\u0001\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b±\u0001\u0010¶\u0001R\u001b\u0010´\u0001\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b´\u0001\u0010¶\u0001R\u0019\u0010=\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b=\u0010¶\u0001R\u0019\u0010@\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b@\u0010¶\u0001R\u0019\u0010C\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\bC\u0010¶\u0001R\u0019\u0010F\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\bF\u0010¶\u0001R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b\u0010\u0010Á\u0001R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b\u0014\u0010¶\u0001R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b\u001a\u0010¶\u0001R\u0019\u0010#\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b#\u0010¶\u0001R,\u0010Ã\u0001\u001a\u0005\u0018\u00010Â\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0006\bÃ\u0001\u0010Ä\u0001\u001a\u0006\bÅ\u0001\u0010Æ\u0001\"\u0006\bÇ\u0001\u0010È\u0001R\u0019\u0010&\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b&\u0010¶\u0001R\u0019\u0010)\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b)\u0010¶\u0001R\u0019\u0010,\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b,\u0010¶\u0001R\u0019\u0010/\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b/\u0010¶\u0001R\u0019\u00102\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b2\u0010¶\u0001R\u0019\u00105\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b5\u0010¶\u0001R\u0019\u00109\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b9\u0010É\u0001R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\b\u0010¶\u0001¨\u0006Ë\u0001"}, d2 = {"Lcom/paytmbank/walletnew/passbook/beans/PBCJRTransaction;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/walletnew/walletlibalias/WalletIJRPaytmBankDataModel;", "<init>", "()V", "", "getFormattedTxnTime", "()Ljava/lang/String;", "formattedTxnTime", "", "setFormattedTxnTime", "(Ljava/lang/String;)V", "PBCJRTransaction", "Lcom/paytmbank/walletnew/passbook/beans/PBCJRTransaction$MY3jR;", "getTagInfo", "()Lcom/paytmbank/walletnew/passbook/beans/PBCJRTransaction$MY3jR;", "tagInfo", "setTagInfo", "(Lcom/paytmbank/walletnew/passbook/beans/PBCJRTransaction$MY3jR;)V", "getRecentName", "recentName", "setRecentName", "getPayModeName", "payModeName", "setPayModeName", "getPayeeInitials", "payeeInitials", "setPayeeInitials", "", "ismIsBtnEnabled", "()Z", "mIsBtnEnabled", "setmIsBtnEnabled", "(Z)V", "getmListingNarration", "mListingNarration", "setmListingNarration", "getRecentListingName", "recentListingName", "setRecentListingName", "getmNarration2", "mNarration2", "setmNarration2", "getStatusIcon", "statusIcon", "setStatusIcon", "getTxnHeading3", "txnHeading3", "setTxnHeading3", "getmTxnDescription4", "mTxnDescription4", "setmTxnDescription4", "getQrId", "qrId", "setQrId", "getTxnRepeatBtnEnable", "()Ljava/lang/Boolean;", "txnRepeatBtnEnable", "setTxnRepeatBtnEnable", "(Ljava/lang/Boolean;)V", "getTxnHeading2", "txnHeading2", "setTxnHeading2", "getTxnHeading1", "txnHeading1", "setTxnHeading1", "getmTxnFromImageUrl", "mTxnFromImageUrl", "setmTxnFromImageUrl", "getmTxnToImageUrl", "mTxnToImageUrl", "setmTxnToImageUrl", "isInvoiceProcessed", "getTxnDate", "getWalletOrderId", "getNarration", "getTxnType", "getCurrencyCode", "getTxnAmount", "getTxnStatus", "getTxnDesc1", "getTxnDesc2", "getTxnDesc3", "isBtnEnabled", "Ljava/util/ArrayList;", "Lnet/one97/paytm/common/entity/CJRButton;", "Lcom/paytmbank/walletnew/walletlibalias/WalletCJRButton;", "Lkotlin/collections/ArrayList;", "getButtonList", "()Ljava/util/ArrayList;", "getImageUrl", "getTxnFrom", "getTxnTo", "getType", "mType", "setmType", "getLabel", "getTxnDesc4", "getNewNarration", "mNewNarration", "setNewNarration", "mCurrencyCode", "setmCurrencyCode", "mNarration", "setmNarration", "Lnet/one97/paytm/common/entity/ExtendedTxnInfo;", "Lcom/paytmbank/walletnew/walletlibalias/WalletExtendedTxnInfo;", "getExtendedTxnInfo", "extendedTxnInfo", "setExtendedTxnInfo", "(Ljava/util/ArrayList;)V", "mTxnDesc1", "setmTxnDesc1", "mTxnDesc2", "setmTxnDesc2", "mTxnStatus", "setmTxnStatus", "mTxnTo", "setmTxnTo", "mTxnFrom", "setmTxnFrom", "mWalletOrderId", "setmWalletOrderId", "", Item.KEY_TAG, "getButtonWithTag", "(I)Lnet/one97/paytm/common/entity/CJRButton;", "getTxnDescription1", "getTextForShare", "mTxnType", "setmTxnType", "mTxnDate", "setmTxnDate", "textForShare", "setTextForShare", "Lnet/one97/paytm/common/entity/wallet/postcard/data/ThemesMetaDataModelPassbook;", "Lcom/paytmbank/walletnew/walletlibalias/WalletThemesMetaDataModelPassbook;", "getThemeInfo", "()Lnet/one97/paytm/common/entity/wallet/postcard/data/ThemesMetaDataModelPassbook;", "getTxnDescMain", "mTxnDescMain", "setTxnDescMain", "getmAmountValue", "mAmountValue", "setmAmountValue", "getmTxnDatePaymentBank", "mTxnDatePaymentBank", "setmTxnDatePaymentBank", "getmTxnTypePaymentBank", "mTxnTypePaymentBank", "setmTxnTypePaymentBank", "getTxnCategory", HicDZW.KEY_TXN_CATEGORY, "setTxnCategory", "getTxnId", "txnId", "setTxnId", "getTxnPostDate", "txnPostDate", "setTxnPostDate", "getmTxnSerialNumber", "mTxnSerialNumber", "setmTxnSerialNumber", "mTxnAmount", "setmTxnAmount", "getReportCode", "reportCode", "setReportCode", "mImageUrl", "setmImageUrl", "getmTxnDescription2", "mTxnDescription2", "setmTxnDescription2", "getmTxnDescription3", "mTxnDescription3", "setmTxnDescription3", "getPayeeId", "payeeId", "setPayeeId", "getPayerId", "payerId", "setPayerId", "Ljava/lang/String;", "themeInfo", "Lnet/one97/paytm/common/entity/wallet/postcard/data/ThemesMetaDataModelPassbook;", "mTxnDesc3", "mPayModeName", "mTxnDesc4", "Z", "mButtonList", "Ljava/util/ArrayList;", "mLabel", "mTxnDescription1", "Lcom/paytmbank/walletnew/passbook/beans/PBCJRTransaction$MY3jR;", "Lcom/paytmbank/walletnew/passbook/beans/FeeDetails;", "feeDetails", "Lcom/paytmbank/walletnew/passbook/beans/FeeDetails;", "getFeeDetails", "()Lcom/paytmbank/walletnew/passbook/beans/FeeDetails;", "setFeeDetails", "(Lcom/paytmbank/walletnew/passbook/beans/FeeDetails;)V", "Ljava/lang/Boolean;", "MY3jR", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class PBCJRTransaction extends PBNetworkDataModel {

    @SerializedName("extendedTxnInfo")
    private ArrayList<ExtendedTxnInfo> extendedTxnInfo;

    @SerializedName("feeDetails")
    private FeeDetails feeDetails;
    private String formattedTxnTime;

    @SerializedName("invoiceProcessed")
    private final boolean isInvoiceProcessed;

    @SerializedName("amountValue")
    private String mAmountValue;

    @SerializedName("buttonList")
    private final ArrayList<CJRButton> mButtonList = new ArrayList<>();

    @SerializedName("currencyCode")
    private String mCurrencyCode;

    @SerializedName(SFMiYa.KEY_CONTACT_IMAGEURL)
    private String mImageUrl;

    @SerializedName("isBtnEnabled")
    private boolean mIsBtnEnabled;

    @SerializedName("label")
    private final String mLabel;

    @SerializedName("listingNarration")
    private String mListingNarration;

    @SerializedName("narration")
    private String mNarration;

    @SerializedName("narration2")
    private String mNarration2;

    @SerializedName("newNarration")
    private String mNewNarration;

    @SerializedName("payModeName")
    private String mPayModeName;

    @SerializedName("txnamount")
    private String mTxnAmount;

    @SerializedName("txndate")
    private String mTxnDate;

    @SerializedName("txnDate")
    private String mTxnDatePaymentBank;

    @SerializedName("txnDesc1")
    private String mTxnDesc1;

    @SerializedName("txnDesc2")
    private String mTxnDesc2;

    @SerializedName("txnDesc3")
    private final String mTxnDesc3;

    @SerializedName("txnDesc4")
    private final String mTxnDesc4;

    @SerializedName("txnDesc")
    private String mTxnDescMain;

    @SerializedName("txnDescription1")
    private final String mTxnDescription1;

    @SerializedName("txnDescription2")
    private String mTxnDescription2;

    @SerializedName("txnDescription3")
    private String mTxnDescription3;

    @SerializedName("txnDescription4")
    private String mTxnDescription4;

    @SerializedName("txnFrom")
    private String mTxnFrom;

    @SerializedName("txnFromImageUrl")
    private String mTxnFromImageUrl;

    @SerializedName("txnSerialNumber")
    private String mTxnSerialNumber;

    @SerializedName("txnStatus")
    private String mTxnStatus;

    @SerializedName("txnTo")
    private String mTxnTo;

    @SerializedName("txnToImageUrl")
    private String mTxnToImageUrl;

    @SerializedName("txntype")
    private String mTxnType;

    @SerializedName("txnType")
    private String mTxnTypePaymentBank;

    @SerializedName("type")
    private String mType;

    @SerializedName("walletOrderId")
    private String mWalletOrderId;

    @SerializedName("payeeId")
    private String payeeId;

    @SerializedName("payeeInitials")
    private String payeeInitials;

    @SerializedName("payerId")
    private String payerId;

    @SerializedName("qrId")
    private String qrId;

    @SerializedName("recentListingName")
    private String recentListingName;

    @SerializedName("recentName")
    private String recentName;

    @SerializedName("reportCode")
    private String reportCode;

    @SerializedName("statusIcon")
    private String statusIcon;

    @SerializedName("tagInfo")
    private MY3jR tagInfo;

    @SerializedName("textForShare")
    private String textForShare;

    @SerializedName("themeInfo")
    private final ThemesMetaDataModelPassbook themeInfo;

    @SerializedName(HicDZW.KEY_TXN_CATEGORY)
    private String txnCategory;

    @SerializedName("txnHeading1")
    private String txnHeading1;

    @SerializedName("txnHeading2")
    private String txnHeading2;

    @SerializedName("txnHeading3")
    private String txnHeading3;

    @SerializedName("txnId")
    private String txnId;

    @SerializedName("txnPostDate")
    private String txnPostDate;

    @SerializedName("txnRepeatBtnEnable")
    private Boolean txnRepeatBtnEnable;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R$\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\u0006\u0010\nR\"\u0010\u0010\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010\r\u001a\u0004\b\u0006\u0010\u000e\"\u0004\b\u0006\u0010\u000fR$\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\t\"\u0004\b\u0013\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/paytmbank/walletnew/passbook/beans/PBCJRTransaction$MY3jR;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/walletnew/walletlibalias/WalletIJRPaytmBankDataModel;", "<init>", "()V", "", SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "Ljava/lang/String;", "b", "()Ljava/lang/String;", "(Ljava/lang/String;)V", Item.KEY_TAG, "", "I", "()I", "(I)V", "count", "c", "getTs", "setTs", "ts", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class MY3jR extends PBNetworkDataModel {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        @SerializedName(Item.KEY_TAG)
        private String tag;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        @SerializedName("count")
        private int count;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        @SerializedName("ts")
        private String ts;

        public final void a(String str) {
            this.tag = str;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getTag() {
            return this.tag;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getCount() {
            return this.count;
        }

        public final void a(int i10) {
            this.count = i10;
        }
    }

    public ArrayList<CJRButton> getButtonList() {
        return this.mButtonList;
    }

    public CJRButton getButtonWithTag(int tag) {
        Iterator<CJRButton> it2 = this.mButtonList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            CJRButton next = it2.next();
            Intrinsics.checkNotNull(next, "null cannot be cast to non-null type net.one97.paytm.common.entity.CJRButton");
            CJRButton cJRButton = next;
            if (cJRButton.getButtonTag() == tag) {
                return cJRButton;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: getCurrencyCode, reason: from getter */
    public String getMCurrencyCode() {
        return this.mCurrencyCode;
    }

    public ArrayList<ExtendedTxnInfo> getExtendedTxnInfo() {
        return this.extendedTxnInfo;
    }

    public final FeeDetails getFeeDetails() {
        return this.feeDetails;
    }

    public String getFormattedTxnTime() {
        return this.formattedTxnTime;
    }

    /* JADX INFO: renamed from: getImageUrl, reason: from getter */
    public String getMImageUrl() {
        return this.mImageUrl;
    }

    /* JADX INFO: renamed from: getLabel, reason: from getter */
    public String getMLabel() {
        return this.mLabel;
    }

    /* JADX INFO: renamed from: getNarration, reason: from getter */
    public String getMNarration() {
        return this.mNarration;
    }

    /* JADX INFO: renamed from: getNewNarration, reason: from getter */
    public String getMNewNarration() {
        return this.mNewNarration;
    }

    /* JADX INFO: renamed from: getPayModeName, reason: from getter */
    public String getMPayModeName() {
        return this.mPayModeName;
    }

    public String getPayeeId() {
        return this.payeeId;
    }

    public String getPayeeInitials() {
        return this.payeeInitials;
    }

    public String getPayerId() {
        return this.payerId;
    }

    public String getQrId() {
        return this.qrId;
    }

    public String getRecentListingName() {
        return this.recentListingName;
    }

    public String getRecentName() {
        return this.recentName;
    }

    public String getReportCode() {
        return this.reportCode;
    }

    public String getStatusIcon() {
        return this.statusIcon;
    }

    public MY3jR getTagInfo() {
        return this.tagInfo;
    }

    public String getTextForShare() {
        return this.textForShare;
    }

    public ThemesMetaDataModelPassbook getThemeInfo() {
        return this.themeInfo;
    }

    /* JADX INFO: renamed from: getTxnAmount, reason: from getter */
    public String getMTxnAmount() {
        return this.mTxnAmount;
    }

    public String getTxnCategory() {
        return this.txnCategory;
    }

    /* JADX INFO: renamed from: getTxnDate, reason: from getter */
    public String getMTxnDate() {
        return this.mTxnDate;
    }

    /* JADX INFO: renamed from: getTxnDesc1, reason: from getter */
    public String getMTxnDesc1() {
        return this.mTxnDesc1;
    }

    /* JADX INFO: renamed from: getTxnDesc2, reason: from getter */
    public String getMTxnDesc2() {
        return this.mTxnDesc2;
    }

    /* JADX INFO: renamed from: getTxnDesc3, reason: from getter */
    public String getMTxnDesc3() {
        return this.mTxnDesc3;
    }

    /* JADX INFO: renamed from: getTxnDesc4, reason: from getter */
    public String getMTxnDesc4() {
        return this.mTxnDesc4;
    }

    /* JADX INFO: renamed from: getTxnDescMain, reason: from getter */
    public String getMTxnDescMain() {
        return this.mTxnDescMain;
    }

    /* JADX INFO: renamed from: getTxnDescription1, reason: from getter */
    public String getMTxnDescription1() {
        return this.mTxnDescription1;
    }

    /* JADX INFO: renamed from: getTxnFrom, reason: from getter */
    public String getMTxnFrom() {
        return this.mTxnFrom;
    }

    public String getTxnHeading1() {
        return this.txnHeading1;
    }

    public String getTxnHeading2() {
        return this.txnHeading2;
    }

    public String getTxnHeading3() {
        return this.txnHeading3;
    }

    public String getTxnId() {
        return this.txnId;
    }

    public String getTxnPostDate() {
        return this.txnPostDate;
    }

    public Boolean getTxnRepeatBtnEnable() {
        return this.txnRepeatBtnEnable;
    }

    /* JADX INFO: renamed from: getTxnStatus, reason: from getter */
    public String getMTxnStatus() {
        return this.mTxnStatus;
    }

    /* JADX INFO: renamed from: getTxnTo, reason: from getter */
    public String getMTxnTo() {
        return this.mTxnTo;
    }

    /* JADX INFO: renamed from: getTxnType, reason: from getter */
    public String getMTxnType() {
        return this.mTxnType;
    }

    /* JADX INFO: renamed from: getType, reason: from getter */
    public String getMType() {
        return this.mType;
    }

    /* JADX INFO: renamed from: getWalletOrderId, reason: from getter */
    public String getMWalletOrderId() {
        return this.mWalletOrderId;
    }

    /* JADX INFO: renamed from: getmAmountValue, reason: from getter */
    public String getMAmountValue() {
        return this.mAmountValue;
    }

    /* JADX INFO: renamed from: getmListingNarration, reason: from getter */
    public String getMListingNarration() {
        return this.mListingNarration;
    }

    /* JADX INFO: renamed from: getmNarration2, reason: from getter */
    public String getMNarration2() {
        return this.mNarration2;
    }

    /* JADX INFO: renamed from: getmTxnDatePaymentBank, reason: from getter */
    public String getMTxnDatePaymentBank() {
        return this.mTxnDatePaymentBank;
    }

    /* JADX INFO: renamed from: getmTxnDescription2, reason: from getter */
    public String getMTxnDescription2() {
        return this.mTxnDescription2;
    }

    /* JADX INFO: renamed from: getmTxnDescription3, reason: from getter */
    public String getMTxnDescription3() {
        return this.mTxnDescription3;
    }

    /* JADX INFO: renamed from: getmTxnDescription4, reason: from getter */
    public String getMTxnDescription4() {
        return this.mTxnDescription4;
    }

    /* JADX INFO: renamed from: getmTxnFromImageUrl, reason: from getter */
    public String getMTxnFromImageUrl() {
        return this.mTxnFromImageUrl;
    }

    /* JADX INFO: renamed from: getmTxnSerialNumber, reason: from getter */
    public String getMTxnSerialNumber() {
        return this.mTxnSerialNumber;
    }

    /* JADX INFO: renamed from: getmTxnToImageUrl, reason: from getter */
    public String getMTxnToImageUrl() {
        return this.mTxnToImageUrl;
    }

    /* JADX INFO: renamed from: getmTxnTypePaymentBank, reason: from getter */
    public String getMTxnTypePaymentBank() {
        return this.mTxnTypePaymentBank;
    }

    /* JADX INFO: renamed from: isBtnEnabled, reason: from getter */
    public boolean getMIsBtnEnabled() {
        return this.mIsBtnEnabled;
    }

    /* JADX INFO: renamed from: isInvoiceProcessed, reason: from getter */
    public boolean getIsInvoiceProcessed() {
        return this.isInvoiceProcessed;
    }

    public boolean ismIsBtnEnabled() {
        return this.mIsBtnEnabled;
    }

    public void setExtendedTxnInfo(ArrayList<ExtendedTxnInfo> extendedTxnInfo) {
        this.extendedTxnInfo = extendedTxnInfo;
    }

    public final void setFeeDetails(FeeDetails feeDetails) {
        this.feeDetails = feeDetails;
    }

    public void setFormattedTxnTime(String formattedTxnTime) {
        this.formattedTxnTime = formattedTxnTime;
    }

    public void setNewNarration(String mNewNarration) {
        this.mNewNarration = mNewNarration;
    }

    public void setPayModeName(String payModeName) {
        this.mPayModeName = payModeName;
    }

    public void setPayeeId(String payeeId) {
        this.payeeId = payeeId;
    }

    public void setPayeeInitials(String payeeInitials) {
        this.payeeInitials = payeeInitials;
    }

    public void setPayerId(String payerId) {
        this.payerId = payerId;
    }

    public void setQrId(String qrId) {
        this.qrId = qrId;
    }

    public void setRecentListingName(String recentListingName) {
        this.recentListingName = recentListingName;
    }

    public void setRecentName(String recentName) {
        this.recentName = recentName;
    }

    public void setReportCode(String reportCode) {
        this.reportCode = reportCode;
    }

    public void setStatusIcon(String statusIcon) {
        this.statusIcon = statusIcon;
    }

    public void setTagInfo(MY3jR tagInfo) {
        this.tagInfo = tagInfo;
    }

    public void setTextForShare(String textForShare) {
        this.textForShare = textForShare;
    }

    public void setTxnCategory(String txnCategory) {
        this.txnCategory = txnCategory;
    }

    public void setTxnDescMain(String mTxnDescMain) {
        this.mTxnDescMain = mTxnDescMain;
    }

    public void setTxnHeading1(String txnHeading1) {
        this.txnHeading1 = txnHeading1;
    }

    public void setTxnHeading2(String txnHeading2) {
        this.txnHeading2 = txnHeading2;
    }

    public void setTxnHeading3(String txnHeading3) {
        this.txnHeading3 = txnHeading3;
    }

    public void setTxnId(String txnId) {
        this.txnId = txnId;
    }

    public void setTxnPostDate(String txnPostDate) {
        this.txnPostDate = txnPostDate;
    }

    public void setTxnRepeatBtnEnable(Boolean txnRepeatBtnEnable) {
        this.txnRepeatBtnEnable = txnRepeatBtnEnable;
    }

    public void setmAmountValue(String mAmountValue) {
        this.mAmountValue = mAmountValue;
    }

    public void setmCurrencyCode(String mCurrencyCode) {
        this.mCurrencyCode = mCurrencyCode;
    }

    public void setmImageUrl(String mImageUrl) {
        this.mImageUrl = mImageUrl;
    }

    public void setmIsBtnEnabled(boolean mIsBtnEnabled) {
        this.mIsBtnEnabled = mIsBtnEnabled;
    }

    public void setmListingNarration(String mListingNarration) {
        this.mListingNarration = mListingNarration;
    }

    public void setmNarration(String mNarration) {
        this.mNarration = mNarration;
    }

    public void setmNarration2(String mNarration2) {
        this.mNarration2 = mNarration2;
    }

    public void setmTxnAmount(String mTxnAmount) {
        this.mTxnAmount = mTxnAmount;
    }

    public void setmTxnDate(String mTxnDate) {
        this.mTxnDate = mTxnDate;
    }

    public void setmTxnDatePaymentBank(String mTxnDatePaymentBank) {
        this.mTxnDatePaymentBank = mTxnDatePaymentBank;
    }

    public void setmTxnDesc1(String mTxnDesc1) {
        this.mTxnDesc1 = mTxnDesc1;
    }

    public void setmTxnDesc2(String mTxnDesc2) {
        this.mTxnDesc2 = mTxnDesc2;
    }

    public void setmTxnDescription2(String mTxnDescription2) {
        this.mTxnDescription2 = mTxnDescription2;
    }

    public void setmTxnDescription3(String mTxnDescription3) {
        this.mTxnDescription3 = mTxnDescription3;
    }

    public void setmTxnDescription4(String mTxnDescription4) {
        this.mTxnDescription4 = mTxnDescription4;
    }

    public void setmTxnFrom(String mTxnFrom) {
        this.mTxnFrom = mTxnFrom;
    }

    public void setmTxnFromImageUrl(String mTxnFromImageUrl) {
        this.mTxnFromImageUrl = mTxnFromImageUrl;
    }

    public void setmTxnSerialNumber(String mTxnSerialNumber) {
        this.mTxnSerialNumber = mTxnSerialNumber;
    }

    public void setmTxnStatus(String mTxnStatus) {
        this.mTxnStatus = mTxnStatus;
    }

    public void setmTxnTo(String mTxnTo) {
        this.mTxnTo = mTxnTo;
    }

    public void setmTxnToImageUrl(String mTxnToImageUrl) {
        this.mTxnToImageUrl = mTxnToImageUrl;
    }

    public void setmTxnType(String mTxnType) {
        this.mTxnType = mTxnType;
    }

    public void setmTxnTypePaymentBank(String mTxnTypePaymentBank) {
        this.mTxnTypePaymentBank = mTxnTypePaymentBank;
    }

    public void setmType(String mType) {
        this.mType = mType;
    }

    public void setmWalletOrderId(String mWalletOrderId) {
        this.mWalletOrderId = mWalletOrderId;
    }

    public void PBCJRTransaction() {
    }
}
