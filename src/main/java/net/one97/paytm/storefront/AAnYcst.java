package net.one97.paytm.storefront;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.storefront.listeners.IVerticalCallbackListener;
import net.one97.storefront.mapper.source.NetworkDataSource;
import net.one97.storefront.modal.SFVerticalDataModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AAnYcst {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {

        /* JADX INFO: renamed from: net.one97.paytm.storefront.AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2037MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ IVerticalCallbackListener<List<Item>> $callbackListener;
            final /* synthetic */ Context $uiContext;
            final /* synthetic */ SFVerticalDataModel $verticalDataModel;
            int I$0;
            Object L$0;
            Object L$1;
            Object L$2;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C2037MY3jR(SFVerticalDataModel sFVerticalDataModel, Context context, IVerticalCallbackListener<List<Item>> iVerticalCallbackListener, Continuation<? super C2037MY3jR> continuation) {
                super(2, continuation);
                this.$verticalDataModel = sFVerticalDataModel;
                this.$uiContext = context;
                this.$callbackListener = iVerticalCallbackListener;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C2037MY3jR(this.$verticalDataModel, this.$uiContext, this.$callbackListener, continuation);
            }

            /* JADX WARN: Code duplicated, block: B:37:0x00cc A[Catch: Exception -> 0x018c, TryCatch #0 {Exception -> 0x018c, blocks: (B:6:0x0022, B:34:0x00bd, B:35:0x00c0, B:37:0x00cc, B:39:0x00d3, B:41:0x00dd, B:43:0x00e9, B:45:0x00ef, B:46:0x00f2, B:47:0x00f5, B:49:0x00ff, B:51:0x0103, B:53:0x010a, B:55:0x010e, B:67:0x0150, B:56:0x0116, B:58:0x011c, B:60:0x0126, B:66:0x014d, B:61:0x012e, B:63:0x0138, B:65:0x0146, B:68:0x0156, B:11:0x0032, B:13:0x0048, B:15:0x004e, B:17:0x0058, B:20:0x005e, B:23:0x0066, B:25:0x0074, B:28:0x007c, B:30:0x00a2, B:69:0x015c, B:71:0x0166, B:74:0x016c, B:75:0x0171, B:77:0x0174, B:79:0x017e, B:82:0x0184, B:83:0x0189), top: B:94:0x0010 }] */
            /* JADX WARN: Code duplicated, block: B:39:0x00d3 A[Catch: Exception -> 0x018c, TryCatch #0 {Exception -> 0x018c, blocks: (B:6:0x0022, B:34:0x00bd, B:35:0x00c0, B:37:0x00cc, B:39:0x00d3, B:41:0x00dd, B:43:0x00e9, B:45:0x00ef, B:46:0x00f2, B:47:0x00f5, B:49:0x00ff, B:51:0x0103, B:53:0x010a, B:55:0x010e, B:67:0x0150, B:56:0x0116, B:58:0x011c, B:60:0x0126, B:66:0x014d, B:61:0x012e, B:63:0x0138, B:65:0x0146, B:68:0x0156, B:11:0x0032, B:13:0x0048, B:15:0x004e, B:17:0x0058, B:20:0x005e, B:23:0x0066, B:25:0x0074, B:28:0x007c, B:30:0x00a2, B:69:0x015c, B:71:0x0166, B:74:0x016c, B:75:0x0171, B:77:0x0174, B:79:0x017e, B:82:0x0184, B:83:0x0189), top: B:94:0x0010 }] */
            /* JADX WARN: Code duplicated, block: B:41:0x00dd A[Catch: Exception -> 0x018c, TryCatch #0 {Exception -> 0x018c, blocks: (B:6:0x0022, B:34:0x00bd, B:35:0x00c0, B:37:0x00cc, B:39:0x00d3, B:41:0x00dd, B:43:0x00e9, B:45:0x00ef, B:46:0x00f2, B:47:0x00f5, B:49:0x00ff, B:51:0x0103, B:53:0x010a, B:55:0x010e, B:67:0x0150, B:56:0x0116, B:58:0x011c, B:60:0x0126, B:66:0x014d, B:61:0x012e, B:63:0x0138, B:65:0x0146, B:68:0x0156, B:11:0x0032, B:13:0x0048, B:15:0x004e, B:17:0x0058, B:20:0x005e, B:23:0x0066, B:25:0x0074, B:28:0x007c, B:30:0x00a2, B:69:0x015c, B:71:0x0166, B:74:0x016c, B:75:0x0171, B:77:0x0174, B:79:0x017e, B:82:0x0184, B:83:0x0189), top: B:94:0x0010 }] */
            /* JADX WARN: Code duplicated, block: B:43:0x00e9 A[Catch: Exception -> 0x018c, TryCatch #0 {Exception -> 0x018c, blocks: (B:6:0x0022, B:34:0x00bd, B:35:0x00c0, B:37:0x00cc, B:39:0x00d3, B:41:0x00dd, B:43:0x00e9, B:45:0x00ef, B:46:0x00f2, B:47:0x00f5, B:49:0x00ff, B:51:0x0103, B:53:0x010a, B:55:0x010e, B:67:0x0150, B:56:0x0116, B:58:0x011c, B:60:0x0126, B:66:0x014d, B:61:0x012e, B:63:0x0138, B:65:0x0146, B:68:0x0156, B:11:0x0032, B:13:0x0048, B:15:0x004e, B:17:0x0058, B:20:0x005e, B:23:0x0066, B:25:0x0074, B:28:0x007c, B:30:0x00a2, B:69:0x015c, B:71:0x0166, B:74:0x016c, B:75:0x0171, B:77:0x0174, B:79:0x017e, B:82:0x0184, B:83:0x0189), top: B:94:0x0010 }] */
            /* JADX WARN: Code duplicated, block: B:44:0x00ee  */
            /* JADX WARN: Code duplicated, block: B:49:0x00ff A[Catch: Exception -> 0x018c, TryCatch #0 {Exception -> 0x018c, blocks: (B:6:0x0022, B:34:0x00bd, B:35:0x00c0, B:37:0x00cc, B:39:0x00d3, B:41:0x00dd, B:43:0x00e9, B:45:0x00ef, B:46:0x00f2, B:47:0x00f5, B:49:0x00ff, B:51:0x0103, B:53:0x010a, B:55:0x010e, B:67:0x0150, B:56:0x0116, B:58:0x011c, B:60:0x0126, B:66:0x014d, B:61:0x012e, B:63:0x0138, B:65:0x0146, B:68:0x0156, B:11:0x0032, B:13:0x0048, B:15:0x004e, B:17:0x0058, B:20:0x005e, B:23:0x0066, B:25:0x0074, B:28:0x007c, B:30:0x00a2, B:69:0x015c, B:71:0x0166, B:74:0x016c, B:75:0x0171, B:77:0x0174, B:79:0x017e, B:82:0x0184, B:83:0x0189), top: B:94:0x0010 }] */
            /* JADX WARN: Code duplicated, block: B:50:0x0102  */
            /* JADX WARN: Code duplicated, block: B:53:0x010a A[Catch: Exception -> 0x018c, TryCatch #0 {Exception -> 0x018c, blocks: (B:6:0x0022, B:34:0x00bd, B:35:0x00c0, B:37:0x00cc, B:39:0x00d3, B:41:0x00dd, B:43:0x00e9, B:45:0x00ef, B:46:0x00f2, B:47:0x00f5, B:49:0x00ff, B:51:0x0103, B:53:0x010a, B:55:0x010e, B:67:0x0150, B:56:0x0116, B:58:0x011c, B:60:0x0126, B:66:0x014d, B:61:0x012e, B:63:0x0138, B:65:0x0146, B:68:0x0156, B:11:0x0032, B:13:0x0048, B:15:0x004e, B:17:0x0058, B:20:0x005e, B:23:0x0066, B:25:0x0074, B:28:0x007c, B:30:0x00a2, B:69:0x015c, B:71:0x0166, B:74:0x016c, B:75:0x0171, B:77:0x0174, B:79:0x017e, B:82:0x0184, B:83:0x0189), top: B:94:0x0010 }] */
            /* JADX WARN: Code duplicated, block: B:55:0x010e A[Catch: Exception -> 0x018c, TryCatch #0 {Exception -> 0x018c, blocks: (B:6:0x0022, B:34:0x00bd, B:35:0x00c0, B:37:0x00cc, B:39:0x00d3, B:41:0x00dd, B:43:0x00e9, B:45:0x00ef, B:46:0x00f2, B:47:0x00f5, B:49:0x00ff, B:51:0x0103, B:53:0x010a, B:55:0x010e, B:67:0x0150, B:56:0x0116, B:58:0x011c, B:60:0x0126, B:66:0x014d, B:61:0x012e, B:63:0x0138, B:65:0x0146, B:68:0x0156, B:11:0x0032, B:13:0x0048, B:15:0x004e, B:17:0x0058, B:20:0x005e, B:23:0x0066, B:25:0x0074, B:28:0x007c, B:30:0x00a2, B:69:0x015c, B:71:0x0166, B:74:0x016c, B:75:0x0171, B:77:0x0174, B:79:0x017e, B:82:0x0184, B:83:0x0189), top: B:94:0x0010 }] */
            /* JADX WARN: Code duplicated, block: B:56:0x0116 A[Catch: Exception -> 0x018c, TryCatch #0 {Exception -> 0x018c, blocks: (B:6:0x0022, B:34:0x00bd, B:35:0x00c0, B:37:0x00cc, B:39:0x00d3, B:41:0x00dd, B:43:0x00e9, B:45:0x00ef, B:46:0x00f2, B:47:0x00f5, B:49:0x00ff, B:51:0x0103, B:53:0x010a, B:55:0x010e, B:67:0x0150, B:56:0x0116, B:58:0x011c, B:60:0x0126, B:66:0x014d, B:61:0x012e, B:63:0x0138, B:65:0x0146, B:68:0x0156, B:11:0x0032, B:13:0x0048, B:15:0x004e, B:17:0x0058, B:20:0x005e, B:23:0x0066, B:25:0x0074, B:28:0x007c, B:30:0x00a2, B:69:0x015c, B:71:0x0166, B:74:0x016c, B:75:0x0171, B:77:0x0174, B:79:0x017e, B:82:0x0184, B:83:0x0189), top: B:94:0x0010 }] */
            /* JADX WARN: Code duplicated, block: B:58:0x011c A[Catch: Exception -> 0x018c, TryCatch #0 {Exception -> 0x018c, blocks: (B:6:0x0022, B:34:0x00bd, B:35:0x00c0, B:37:0x00cc, B:39:0x00d3, B:41:0x00dd, B:43:0x00e9, B:45:0x00ef, B:46:0x00f2, B:47:0x00f5, B:49:0x00ff, B:51:0x0103, B:53:0x010a, B:55:0x010e, B:67:0x0150, B:56:0x0116, B:58:0x011c, B:60:0x0126, B:66:0x014d, B:61:0x012e, B:63:0x0138, B:65:0x0146, B:68:0x0156, B:11:0x0032, B:13:0x0048, B:15:0x004e, B:17:0x0058, B:20:0x005e, B:23:0x0066, B:25:0x0074, B:28:0x007c, B:30:0x00a2, B:69:0x015c, B:71:0x0166, B:74:0x016c, B:75:0x0171, B:77:0x0174, B:79:0x017e, B:82:0x0184, B:83:0x0189), top: B:94:0x0010 }] */
            /* JADX WARN: Code duplicated, block: B:60:0x0126 A[Catch: Exception -> 0x018c, TryCatch #0 {Exception -> 0x018c, blocks: (B:6:0x0022, B:34:0x00bd, B:35:0x00c0, B:37:0x00cc, B:39:0x00d3, B:41:0x00dd, B:43:0x00e9, B:45:0x00ef, B:46:0x00f2, B:47:0x00f5, B:49:0x00ff, B:51:0x0103, B:53:0x010a, B:55:0x010e, B:67:0x0150, B:56:0x0116, B:58:0x011c, B:60:0x0126, B:66:0x014d, B:61:0x012e, B:63:0x0138, B:65:0x0146, B:68:0x0156, B:11:0x0032, B:13:0x0048, B:15:0x004e, B:17:0x0058, B:20:0x005e, B:23:0x0066, B:25:0x0074, B:28:0x007c, B:30:0x00a2, B:69:0x015c, B:71:0x0166, B:74:0x016c, B:75:0x0171, B:77:0x0174, B:79:0x017e, B:82:0x0184, B:83:0x0189), top: B:94:0x0010 }] */
            /* JADX WARN: Code duplicated, block: B:61:0x012e A[Catch: Exception -> 0x018c, TryCatch #0 {Exception -> 0x018c, blocks: (B:6:0x0022, B:34:0x00bd, B:35:0x00c0, B:37:0x00cc, B:39:0x00d3, B:41:0x00dd, B:43:0x00e9, B:45:0x00ef, B:46:0x00f2, B:47:0x00f5, B:49:0x00ff, B:51:0x0103, B:53:0x010a, B:55:0x010e, B:67:0x0150, B:56:0x0116, B:58:0x011c, B:60:0x0126, B:66:0x014d, B:61:0x012e, B:63:0x0138, B:65:0x0146, B:68:0x0156, B:11:0x0032, B:13:0x0048, B:15:0x004e, B:17:0x0058, B:20:0x005e, B:23:0x0066, B:25:0x0074, B:28:0x007c, B:30:0x00a2, B:69:0x015c, B:71:0x0166, B:74:0x016c, B:75:0x0171, B:77:0x0174, B:79:0x017e, B:82:0x0184, B:83:0x0189), top: B:94:0x0010 }] */
            /* JADX WARN: Code duplicated, block: B:68:0x0156 A[Catch: Exception -> 0x018c, TryCatch #0 {Exception -> 0x018c, blocks: (B:6:0x0022, B:34:0x00bd, B:35:0x00c0, B:37:0x00cc, B:39:0x00d3, B:41:0x00dd, B:43:0x00e9, B:45:0x00ef, B:46:0x00f2, B:47:0x00f5, B:49:0x00ff, B:51:0x0103, B:53:0x010a, B:55:0x010e, B:67:0x0150, B:56:0x0116, B:58:0x011c, B:60:0x0126, B:66:0x014d, B:61:0x012e, B:63:0x0138, B:65:0x0146, B:68:0x0156, B:11:0x0032, B:13:0x0048, B:15:0x004e, B:17:0x0058, B:20:0x005e, B:23:0x0066, B:25:0x0074, B:28:0x007c, B:30:0x00a2, B:69:0x015c, B:71:0x0166, B:74:0x016c, B:75:0x0171, B:77:0x0174, B:79:0x017e, B:82:0x0184, B:83:0x0189), top: B:94:0x0010 }] */
            /* JADX WARN: Code duplicated, block: B:97:0x00f2 A[SYNTHETIC] */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r5v2, types: [T, java.util.ArrayList] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                int i10;
                String string;
                Ref.ObjectRef objectRef;
                int i11;
                Ref.ObjectRef objectRef2;
                Ref.IntRef intRef;
                List list;
                int i12;
                Object destinationItemList;
                ArrayList arrayList;
                ArrayList arrayList2;
                int size;
                int size2;
                int i13;
                List<Item> list2;
                int size3;
                T t10;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i14 = this.label;
                try {
                    if (i14 == 0) {
                        ResultKt.throwOnFailure(obj);
                        SFJsonObject verticalProperties = this.$verticalDataModel.getVerticalProperties();
                        Intrinsics.checkNotNull(verticalProperties, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                        JSONObject jSONObject = new JSONObject(verticalProperties);
                        if (jSONObject.has(SFConstants.API_INFO) && jSONObject.has(SFConstants.FILTER_INFO)) {
                            Object destinationItemList2 = this.$verticalDataModel.getDestinationItemList();
                            ArrayList arrayList3 = destinationItemList2 instanceof ArrayList ? (ArrayList) destinationItemList2 : null;
                            if (arrayList3 == null || arrayList3.size() != 0) {
                                JSONObject jSONObject2 = jSONObject.getJSONObject(SFConstants.API_INFO);
                                JSONObject jSONObject3 = jSONObject.getJSONObject(SFConstants.FILTER_INFO);
                                if (jSONObject3.has("count") && jSONObject3.has(SFConstants.FILTER_KEY)) {
                                    i10 = jSONObject3.getInt("count");
                                    string = jSONObject3.getString(SFConstants.FILTER_KEY);
                                    View view = new View();
                                    view.setId(Boxing.boxLong(1L));
                                    objectRef = new Ref.ObjectRef();
                                    objectRef.element = new ArrayList();
                                    Context context = this.$uiContext;
                                    if (context != null) {
                                        NetworkDataSource networkDataSource = new NetworkDataSource();
                                        Intrinsics.checkNotNull(jSONObject2);
                                        this.L$0 = string;
                                        this.L$1 = objectRef;
                                        this.L$2 = objectRef;
                                        this.I$0 = i10;
                                        this.label = 1;
                                        Object processedOutput = networkDataSource.getProcessedOutput(view, context, jSONObject2, this);
                                        if (processedOutput == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        i11 = i10;
                                        objectRef2 = objectRef;
                                        t10 = processedOutput;
                                    } else {
                                        intRef = new Ref.IntRef();
                                        list = (List) objectRef.element;
                                        if (list != null) {
                                            size2 = list.size();
                                            for (i13 = 0; i13 < size2; i13++) {
                                                if (((View) list.get(i13)).mItems != null) {
                                                    int i15 = intRef.element;
                                                    list2 = ((View) list.get(i13)).mItems;
                                                    if (list2 != null) {
                                                        size3 = list2.size();
                                                    } else {
                                                        size3 = 0;
                                                    }
                                                    intRef.element = i15 + size3;
                                                }
                                            }
                                        }
                                        destinationItemList = this.$verticalDataModel.getDestinationItemList();
                                        if (destinationItemList instanceof ArrayList) {
                                            arrayList = (ArrayList) destinationItemList;
                                        } else {
                                            arrayList = null;
                                        }
                                        arrayList2 = new ArrayList();
                                        if (arrayList != null) {
                                            if (intRef.element >= i10) {
                                                Boxing.boxBoolean(arrayList2.addAll(arrayList));
                                            } else {
                                                size = arrayList.size();
                                                for (i12 = 0; i12 < size; i12++) {
                                                    if (((Item) arrayList.get(i12)).mTag == null) {
                                                        arrayList2.add(arrayList.get(i12));
                                                    } else if (((Item) arrayList.get(i12)).mTag == null && !((Item) arrayList.get(i12)).mTag.equals(string)) {
                                                        arrayList2.add(arrayList.get(i12));
                                                    }
                                                }
                                            }
                                            this.$callbackListener.onSuccess(arrayList2);
                                        } else {
                                            this.$callbackListener.onSuccess(arrayList2);
                                        }
                                    }
                                    return Unit.INSTANCE;
                                }
                                Object destinationItemList3 = this.$verticalDataModel.getDestinationItemList();
                                ArrayList arrayList4 = destinationItemList3 instanceof ArrayList ? (ArrayList) destinationItemList3 : null;
                                if (arrayList4 != null) {
                                    this.$callbackListener.onSuccess(arrayList4);
                                }
                                return Unit.INSTANCE;
                            }
                        }
                        Object destinationItemList4 = this.$verticalDataModel.getDestinationItemList();
                        ArrayList arrayList5 = destinationItemList4 instanceof ArrayList ? (ArrayList) destinationItemList4 : null;
                        if (arrayList5 != null) {
                            this.$callbackListener.onSuccess(arrayList5);
                        }
                        return Unit.INSTANCE;
                    }
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i11 = this.I$0;
                    objectRef2 = (Ref.ObjectRef) this.L$2;
                    objectRef = (Ref.ObjectRef) this.L$1;
                    string = (String) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    t10 = obj;
                    objectRef2.element = t10;
                    i10 = i11;
                    intRef = new Ref.IntRef();
                    list = (List) objectRef.element;
                    if (list != null) {
                        size2 = list.size();
                        while (i13 < size2) {
                            if (((View) list.get(i13)).mItems != null) {
                                int i16 = intRef.element;
                                list2 = ((View) list.get(i13)).mItems;
                                if (list2 != null) {
                                    size3 = list2.size();
                                } else {
                                    size3 = 0;
                                }
                                intRef.element = i16 + size3;
                            }
                        }
                    }
                    destinationItemList = this.$verticalDataModel.getDestinationItemList();
                    if (destinationItemList instanceof ArrayList) {
                        arrayList = (ArrayList) destinationItemList;
                    } else {
                        arrayList = null;
                    }
                    arrayList2 = new ArrayList();
                    if (arrayList != null) {
                        if (intRef.element >= i10) {
                            Boxing.boxBoolean(arrayList2.addAll(arrayList));
                        } else {
                            size = arrayList.size();
                            while (i12 < size) {
                                if (((Item) arrayList.get(i12)).mTag == null) {
                                    arrayList2.add(arrayList.get(i12));
                                } else if (((Item) arrayList.get(i12)).mTag == null) {
                                }
                            }
                        }
                        this.$callbackListener.onSuccess(arrayList2);
                    } else {
                        this.$callbackListener.onSuccess(arrayList2);
                    }
                } catch (Exception unused) {
                    Object destinationItemList5 = this.$verticalDataModel.getDestinationItemList();
                    ArrayList arrayList6 = destinationItemList5 instanceof ArrayList ? (ArrayList) destinationItemList5 : null;
                    ArrayList arrayList7 = new ArrayList();
                    if (arrayList6 != null) {
                        arrayList7.addAll(arrayList6);
                    }
                    this.$callbackListener.onSuccess(arrayList7);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C2037MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(SFVerticalDataModel verticalDataModel, IVerticalCallbackListener callbackListener, Context context) {
            Intrinsics.checkNotNullParameter(verticalDataModel, "verticalDataModel");
            Intrinsics.checkNotNullParameter(callbackListener, "callbackListener");
            kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new C2037MY3jR(verticalDataModel, context, callbackListener, null), 3, null);
        }

        public MY3jR() {
        }
    }

    public static final void eszJ2B0a(SFVerticalDataModel sFVerticalDataModel, IVerticalCallbackListener iVerticalCallbackListener, Context context) {
        eszJ2B0a.eszJ2B0a(sFVerticalDataModel, iVerticalCallbackListener, context);
    }
}
