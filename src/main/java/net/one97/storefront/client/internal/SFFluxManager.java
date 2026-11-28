package net.one97.storefront.client.internal;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.eventflux.model.SFEventModel;
import net.one97.paytm.eventflux.model.SFEventType;
import net.one97.paytm.eventflux.model.permission.PermissionEvent;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.client.SFContainer;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.listeners.ISFCommunicationListener;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.LevelUpUtils;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.view.viewmodel.HomeResponse;
import org.json.JSONObject;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000I\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001)\b\u0007\u0018\u0000 12\u00020\u0001:\u00011B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJK\u0010\u0014\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J7\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001a\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u0019\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\b¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\b¢\u0006\u0004\b \u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!R\u001c\u0010#\u001a\n \"*\u0004\u0018\u00010\u000b0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010$R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010-\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u0010/\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010$R\u0016\u00100\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010$¨\u00062"}, d2 = {"Lnet/one97/storefront/client/internal/SFFluxManager;", "", "Lnet/one97/storefront/client/internal/BaseFluxAction;", "fluxActionImpl", "<init>", "(Lnet/one97/storefront/client/internal/BaseFluxAction;)V", "Lcom/google/gson/JsonObject;", "jsonObject", "", "logPayloadOnKibana", "(Lcom/google/gson/JsonObject;)V", "", "flowName", SFConstants.PAGE_ID, "itemId", "", "isFound", "publisherName", "publisherTag", "sfMetaData", "sendCustomEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "found", "generateCustomMessage", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)Ljava/lang/String;", "logPrefix", "extractRefreshTagAndRefresh", "(Ljava/lang/String;Ljava/lang/String;)V", "setPageId", "(Ljava/lang/String;)V", p497q7.SFMiYa.AUTOMATIC_SUBSCRIBE, "()V", "stopSubscribe", "Lnet/one97/storefront/client/internal/BaseFluxAction;", "kotlin.jvm.PlatformType", RkpDetection.RKP_TAG, "Ljava/lang/String;", "", "Lnet/one97/paytm/eventflux/EventType;", "subEventTypes", "Ljava/util/List;", "net/one97/storefront/client/internal/SFFluxManager$subscriber$1", "subscriber", "Lnet/one97/storefront/client/internal/SFFluxManager$subscriber$1;", "Lkotlinx/coroutines/IDClkQ0;", "job", "Lkotlinx/coroutines/IDClkQ0;", "journeyTag", "refreshTag", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFFluxManager {
    public static final String VERTICAL_NAME = "Storefront";
    private final String TAG;
    private final BaseFluxAction fluxActionImpl;
    private IDClkQ0 job;
    private String journeyTag;
    private String pageId;
    private String refreshTag;
    private final List<EventType> subEventTypes;
    private final SFFluxManager$subscriber$1 subscriber;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: net.one97.storefront.client.internal.SFFluxManager$subscribe$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"net/one97/storefront/client/internal/SFFluxManager$subscribe$1", "Lnet/one97/storefront/client/internal/EventFLuxHelper$EventFluxCallbackListener;", "Lcom/paytm/eventflux/sdk/MY3jR;", GAUtil.EVENT, "", "onFilter", "(Lcom/paytm/eventflux/sdk/MY3jR;)Z", "onCollect", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass1 implements EventFLuxHelper.EventFluxCallbackListener {

        /* JADX INFO: renamed from: net.one97.storefront.client.internal.SFFluxManager$subscribe$1$WhenMappings */
        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes8.dex */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[PermissionEvent.EventType.values().length];
                try {
                    iArr[PermissionEvent.EventType.GRANTED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PermissionEvent.EventType.DENIED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[PermissionEvent.EventType.BLOCKED.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onCollect$lambda$1$lambda$0(JsonObject jsonObject, SFFluxManager sFFluxManager, String str, String str2, String str3, String str4, SFEventModel sFEventModel, boolean z10) {
            jsonObject.addProperty("customMessage", sFFluxManager.generateCustomMessage(str, str2, str3, z10, str4));
            sFFluxManager.logPayloadOnKibana(jsonObject);
            sFFluxManager.sendCustomEvent(str, str2, str3, z10, str4, sFEventModel.getSfViewTag(), sFEventModel.getSfMetaData());
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:107:0x03c5  */
        @Override // net.one97.storefront.client.internal.EventFLuxHelper.EventFluxCallbackListener
        public boolean onCollect(com.paytm.eventflux.sdk.MY3jR event) {
            HomeResponse previousHomeResponse;
            Long pageId;
            String string;
            String sfMetaData;
            String str;
            HomeResponse previousHomeResponse2;
            Long pageId2;
            String string2;
            LogUtils.e(SFFluxManager.this.TAG, "beginSubscribe subscriber :: collect " + event);
            com.paytm.eventflux.sdk.GU39Hcg gU39HcgEszJ2B0a = event != null ? event.eszJ2B0a() : null;
            if (gU39HcgEszJ2B0a instanceof SFEventModel) {
                if (event.eLbhX59K() != EventType.STOREFRONT_EVENT) {
                    return false;
                }
                LogUtils.e(SFFluxManager.this.TAG, "beginSubscribe SFEventModel : " + event.eszJ2B0a() + " : " + event.eLbhX59K() + " ");
                com.paytm.eventflux.sdk.GU39Hcg gU39HcgEszJ2B0a2 = event.eszJ2B0a();
                Intrinsics.checkNotNull(gU39HcgEszJ2B0a2, "null cannot be cast to non-null type net.one97.paytm.eventflux.model.SFEventModel");
                final SFEventModel sFEventModel = (SFEventModel) gU39HcgEszJ2B0a2;
                LogUtils.d(SFFluxManager.this.TAG, "SFEventModel :: event :: tag is " + event + " || pageId -> " + sFEventModel.getSfPageId());
                if (TextUtils.isEmpty(SFFluxManager.this.pageId) || TextUtils.isEmpty(sFEventModel.getSfPageId()) || Intrinsics.areEqual(sFEventModel.getSfPageId(), SFFluxManager.this.pageId)) {
                    SFEventType sfEventType = sFEventModel.getSfEventType();
                    if (Intrinsics.areEqual(sfEventType, SFEventType.SF_WIDGET_REFRESH.INSTANCE)) {
                        if (SFFluxManager.this.fluxActionImpl instanceof SFFluxActions) {
                            String str2 = (!(SFFluxManager.this.fluxActionImpl instanceof SFContainer) || (previousHomeResponse2 = ((SFContainer) SFFluxManager.this.fluxActionImpl).getPreviousHomeResponse()) == null || (pageId2 = previousHomeResponse2.getPageId()) == null || (string2 = pageId2.toString()) == null) ? "" : string2;
                            String publisherName = event.aXYSYCVY().getPublisherName();
                            if (Intrinsics.areEqual(sFEventModel.getSfViewTag(), SFConstants.SF_REFRESH_LOCAL)) {
                                ((SFFluxActions) SFFluxManager.this.fluxActionImpl).refreshSfLocalWidget(sFEventModel.getSfPageId(), sFEventModel.getSfMetaData());
                            } else if (Intrinsics.areEqual(sFEventModel.getSfViewTag(), SFConstants.SF_SHORTCUT_LOCAL_REFRESH)) {
                                ((SFFluxActions) SFFluxManager.this.fluxActionImpl).refreshShortcutLocal(sFEventModel.getSfPageId(), sFEventModel.getSfMetaData());
                            } else if (Intrinsics.areEqual(sFEventModel.getSfViewTag(), SFConstants.SF_RESET_WIDGET_STATE)) {
                                ((SFFluxActions) SFFluxManager.this.fluxActionImpl).resetSfWidgetState();
                            } else if (Intrinsics.areEqual(sFEventModel.getSfViewTag(), SFConstants.SF_TOOLTIP_DISMISS)) {
                                ((SFFluxActions) SFFluxManager.this.fluxActionImpl).resetWalkthorugh();
                            } else if (Intrinsics.areEqual(sFEventModel.getSfViewTag(), SFConstants.SF_REFRESH_PROGRESS)) {
                                ((SFFluxActions) SFFluxManager.this.fluxActionImpl).refreshSfProgressWidgetLocal(sFEventModel.getSfPageId(), sFEventModel.getSfMetaData());
                            } else if (Intrinsics.areEqual(sFEventModel.getSfViewTag(), SFConstants.SF_FULL_REFRESH)) {
                                ((SFFluxActions) SFFluxManager.this.fluxActionImpl).makeStorefrontApiCall();
                            } else if (sFEventModel.getSfViewTag() != null) {
                                String sfViewTag = sFEventModel.getSfViewTag();
                                Intrinsics.checkNotNull(sfViewTag);
                                String sfViewTag2 = sFEventModel.getSfViewTag();
                                Intrinsics.checkNotNull(sfViewTag2);
                                if (sfViewTag2.length() <= 0 || StringsKt.equals$default(sFEventModel.getSfViewTag(), SFFluxManager.this.journeyTag, false, 2, null) || StringsKt.equals$default(sFEventModel.getSfViewTag(), SFFluxManager.this.refreshTag, false, 2, null)) {
                                    str = SFFluxManager.this.journeyTag;
                                } else {
                                    str = sfViewTag + "," + SFFluxManager.this.journeyTag;
                                }
                                ((SFFluxActions) SFFluxManager.this.fluxActionImpl).refreshClientStorefront(str);
                                SFFluxManager sFFluxManager = SFFluxManager.this;
                                sFFluxManager.sendCustomEvent("SF_WIDGET_REFRESH", str2, sFFluxManager.refreshTag + "," + str, true, publisherName, sFEventModel.getSfViewTag(), sFEventModel.getSfMetaData());
                            } else if (((SFFluxActions) SFFluxManager.this.fluxActionImpl).refreshClientStorefront(SFFluxManager.this.journeyTag)) {
                                SFFluxManager sFFluxManager2 = SFFluxManager.this;
                                sFFluxManager2.sendCustomEvent("SF_WIDGET_REFRESH", str2, sFFluxManager2.refreshTag + "," + SFFluxManager.this.journeyTag, true, publisherName, sFEventModel.getSfViewTag(), sFEventModel.getSfMetaData());
                            }
                        }
                    } else if (Intrinsics.areEqual(sfEventType, SFEventType.SF_WIDGET_LOCAL_REFRESH.INSTANCE)) {
                        LevelUpUtils levelUpUtils = LevelUpUtils.INSTANCE;
                        levelUpUtils.print("LOCAL REFRESH CALLED");
                        if (SFFluxManager.this.fluxActionImpl instanceof SFFluxActions) {
                            levelUpUtils.print("LOCAL REFRESH locally called");
                            ((SFFluxActions) SFFluxManager.this.fluxActionImpl).refreshWidgetLocally(sFEventModel.getSfViewTag(), sFEventModel.getSfMetaData());
                        }
                    } else if (Intrinsics.areEqual(sfEventType, SFEventType.SF_REMINDER_REMOVE_ITEM.INSTANCE)) {
                        if (StringsKt.equals$default(sFEventModel.getSfViewTag(), SFConstants.SF_REFRESH_REMINDER, false, 2, null)) {
                            if ((SFFluxManager.this.fluxActionImpl instanceof SFReminderFluxActions) && (sfMetaData = sFEventModel.getSfMetaData()) != null && sfMetaData.length() != 0) {
                                try {
                                    String sfMetaData2 = sFEventModel.getSfMetaData();
                                    Intrinsics.checkNotNull(sfMetaData2);
                                    String strOptString = new JSONObject(sfMetaData2).optString(SFConstants.SF_VH_HASH_CODE, "");
                                    Intrinsics.checkNotNull(strOptString);
                                    if (strOptString.length() > 0) {
                                        String unused = SFFluxManager.this.TAG;
                                        ((SFReminderFluxActions) SFFluxManager.this.fluxActionImpl).refreshReminder(strOptString);
                                    }
                                } catch (Exception e10) {
                                    String unused2 = SFFluxManager.this.TAG;
                                    e10.getMessage();
                                }
                            }
                            SFFluxManager.extractRefreshTagAndRefresh$default(SFFluxManager.this, sFEventModel.getSfMetaData(), null, 2, null);
                        } else {
                            String sfItemUID = sFEventModel.getSfItemUID();
                            String str3 = sfItemUID == null ? "" : sfItemUID;
                            String str4 = (!(SFFluxManager.this.fluxActionImpl instanceof SFContainer) || (previousHomeResponse = ((SFContainer) SFFluxManager.this.fluxActionImpl).getPreviousHomeResponse()) == null || (pageId = previousHomeResponse.getPageId()) == null || (string = pageId.toString()) == null) ? "" : string;
                            final String publisherName2 = event.aXYSYCVY().getPublisherName();
                            final JsonObject jsonObject = new JsonObject();
                            final String str5 = "SF_REMINDER_REMOVE_ITEM";
                            jsonObject.addProperty("flowName", "SF_REMINDER_REMOVE_ITEM");
                            String sfItemUID2 = sFEventModel.getSfItemUID();
                            if (sfItemUID2 != null) {
                                final SFFluxManager sFFluxManager3 = SFFluxManager.this;
                                if (sFFluxManager3.fluxActionImpl instanceof SFReminderFluxActions) {
                                    final String str6 = str4;
                                    final String str7 = str3;
                                    ((SFReminderFluxActions) sFFluxManager3.fluxActionImpl).removeReminder(sfItemUID2, new Function1() { // from class: net.one97.storefront.client.internal.U080F
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return SFFluxManager.AnonymousClass1.onCollect$lambda$1$lambda$0(jsonObject, sFFluxManager3, str5, str6, str7, publisherName2, sFEventModel, ((Boolean) obj).booleanValue());
                                        }
                                    });
                                }
                            }
                            SFFluxManager.this.extractRefreshTagAndRefresh(sFEventModel.getSfMetaData(), "sfItemUID case");
                            if (sFEventModel.getSfItemUID() == null) {
                                jsonObject.addProperty("customMessage", SFFluxManager.this.generateCustomMessage(str5, str4, str3, false, publisherName2));
                                SFFluxManager.this.logPayloadOnKibana(jsonObject);
                                SFFluxManager.this.sendCustomEvent("SF_REMINDER_REMOVE_ITEM", str4, str3, false, publisherName2, sFEventModel.getSfViewTag(), sFEventModel.getSfMetaData());
                            }
                        }
                    } else if (Intrinsics.areEqual(sfEventType, SFEventType.SF_ACTION_UPDATE_CLP.INSTANCE)) {
                        if (SFFluxManager.this.fluxActionImpl instanceof SFCartFluxActions) {
                            ((SFCartFluxActions) SFFluxManager.this.fluxActionImpl).updateSF();
                        }
                    } else if (Intrinsics.areEqual(sfEventType, SFEventType.SF_ONSTART_CART_UPDATE.INSTANCE)) {
                        if (SFFluxManager.this.fluxActionImpl instanceof SFCartFluxActions) {
                            ((SFCartFluxActions) SFFluxManager.this.fluxActionImpl).startCartUpdate();
                        }
                    } else if (Intrinsics.areEqual(sfEventType, SFEventType.SF_ONSUCCESS_CART_UPDATE.INSTANCE)) {
                        if (SFFluxManager.this.fluxActionImpl instanceof SFCartFluxActions) {
                            ((SFCartFluxActions) SFFluxManager.this.fluxActionImpl).successCartUpdate();
                        }
                    } else if (Intrinsics.areEqual(sfEventType, SFEventType.SF_ONFAILED_CART_UPDATE.INSTANCE)) {
                        if (SFFluxManager.this.fluxActionImpl instanceof SFCartFluxActions) {
                            ((SFCartFluxActions) SFFluxManager.this.fluxActionImpl).failedCartUpdate();
                        }
                    } else if (Intrinsics.areEqual(sfEventType, SFEventType.SF_REMOVE_URGENT_COMMS.INSTANCE) && (SFFluxManager.this.fluxActionImpl instanceof SFUrgenCommsFluxActions)) {
                        String publisherName3 = event.aXYSYCVY().getPublisherName();
                        JsonObject jsonObject2 = new JsonObject();
                        String sfItemUID3 = sFEventModel.getSfItemUID();
                        String str8 = sfItemUID3 == null ? "" : sfItemUID3;
                        jsonObject2.addProperty("flowName", "SF_URGENT_COMMS_REMOVE_ITEM");
                        sFEventModel.getSfItemUID();
                        SFFluxManager sFFluxManager4 = SFFluxManager.this;
                        jsonObject2.addProperty("customMessage", sFFluxManager4.generateCustomMessage("SF_URGENT_COMMS_REMOVE_ITEM", "", str8, true, publisherName3));
                        sFFluxManager4.logPayloadOnKibana(jsonObject2);
                        ((SFUrgenCommsFluxActions) sFFluxManager4.fluxActionImpl).removeItem(sFEventModel.getSfItemUID());
                        if (sFEventModel.getSfItemUID() == null) {
                            jsonObject2.addProperty("customMessage", SFFluxManager.this.generateCustomMessage("SF_URGENT_COMMS_REMOVE_ITEM", "", str8, false, publisherName3));
                            SFFluxManager.this.logPayloadOnKibana(jsonObject2);
                        }
                    }
                } else {
                    JsonObject jsonObject3 = new JsonObject();
                    jsonObject3.addProperty("flowName", "SF_EVENT");
                    jsonObject3.addProperty("customMessage", SFFluxManager.this.generateCustomMessage("SF_EVENT", "", "", false, event.aXYSYCVY().getPublisherName()));
                    SFFluxManager.this.logPayloadOnKibana(jsonObject3);
                }
            } else if (gU39HcgEszJ2B0a instanceof PermissionEvent) {
                com.paytm.eventflux.sdk.GU39Hcg gU39HcgEszJ2B0a3 = event.eszJ2B0a();
                Intrinsics.checkNotNull(gU39HcgEszJ2B0a3, "null cannot be cast to non-null type net.one97.paytm.eventflux.model.permission.PermissionEvent");
                PermissionEvent permissionEvent = (PermissionEvent) gU39HcgEszJ2B0a3;
                if (permissionEvent.getPermissions().contains("android.permission.READ_CONTACTS")) {
                    int i10 = WhenMappings.$EnumSwitchMapping$0[permissionEvent.getType().ordinal()];
                    if (i10 != 1) {
                        if (i10 != 2) {
                            if (i10 != 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                            if (SFFluxManager.this.fluxActionImpl instanceof SFPermissionFluxActions) {
                                ((SFPermissionFluxActions) SFFluxManager.this.fluxActionImpl).onPermissionDenied();
                            }
                        } else if (SFFluxManager.this.fluxActionImpl instanceof SFPermissionFluxActions) {
                            ((SFPermissionFluxActions) SFFluxManager.this.fluxActionImpl).onPermissionDenied();
                        }
                    } else if (SFFluxManager.this.fluxActionImpl instanceof SFPermissionFluxActions) {
                        ((SFPermissionFluxActions) SFFluxManager.this.fluxActionImpl).onPermissionGranted();
                    }
                }
            }
            return false;
        }

        @Override // net.one97.storefront.client.internal.EventFLuxHelper.EventFluxCallbackListener
        public boolean onFilter(com.paytm.eventflux.sdk.MY3jR event) {
            return true;
        }
    }

    /* JADX WARN: Type inference failed for: r2v6, types: [net.one97.storefront.client.internal.SFFluxManager$subscriber$1] */
    public SFFluxManager(BaseFluxAction fluxActionImpl) {
        Intrinsics.checkNotNullParameter(fluxActionImpl, "fluxActionImpl");
        this.fluxActionImpl = fluxActionImpl;
        this.TAG = SFFluxManager.class.getSimpleName();
        this.subEventTypes = CollectionsKt.listOf((Object[]) new EventType[]{EventType.STOREFRONT_EVENT, EventType.PERMISSIONS_STATE_CHANGE});
        this.subscriber = new com.paytm.eventflux.sdk.Lx1jI() { // from class: net.one97.storefront.client.internal.SFFluxManager$subscriber$1
            @Override // com.paytm.eventflux.sdk.Lx1jI
            public String getSubscriberName() {
                return SFFluxManager.VERTICAL_NAME;
            }
        };
        this.journeyTag = "journey";
        this.refreshTag = SFContainerImpl.REFRESH_TAG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void extractRefreshTagAndRefresh(String sfMetaData, String logPrefix) {
        if (sfMetaData == null || sfMetaData.length() == 0) {
            return;
        }
        BaseFluxAction baseFluxAction = this.fluxActionImpl;
        if (!(baseFluxAction instanceof SFFluxActions)) {
            Objects.toString(baseFluxAction);
            return;
        }
        try {
            String strOptString = new JSONObject(sfMetaData).optString(SFConstants.SF_DISMISS_REFRESH_TAG, "");
            if (strOptString.length() <= 0) {
                Objects.toString(this.fluxActionImpl);
            } else {
                Objects.toString(this.fluxActionImpl);
                ((SFFluxActions) this.fluxActionImpl).refreshClientStorefront(strOptString);
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static /* synthetic */ void extractRefreshTagAndRefresh$default(SFFluxManager sFFluxManager, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        sFFluxManager.extractRefreshTagAndRefresh(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String generateCustomMessage(String flowName, String pageId, String itemId, boolean found, String publisherName) {
        String str;
        if (found) {
            str = "YES";
        } else {
            str = "NO publisher " + publisherName;
        }
        return "Event received: " + flowName + ", PageId: " + pageId + ", sfItemUID: " + itemId + ", item found: " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logPayloadOnKibana(JsonObject jsonObject) {
        SFArtifact.getInstance().getCommunicationListener().logPayloadOnKibana(jsonObject.toString(), SDKConstants.EventType.LocalError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendCustomEvent(String flowName, String pageId, String itemId, boolean isFound, String publisherName, String publisherTag, String sfMetaData) {
        SFArtifact sFArtifact;
        boolean zOptBoolean = true;
        if (sfMetaData != null && sfMetaData.length() != 0) {
            try {
                Intrinsics.checkNotNull(sfMetaData);
                JSONObject jSONObject = new JSONObject(sfMetaData);
                if (jSONObject.has(SFConstants.PULSE_REQUIRED)) {
                    zOptBoolean = jSONObject.optBoolean(SFConstants.PULSE_REQUIRED, true);
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
        if (!zOptBoolean || (sFArtifact = SFArtifact.getInstance()) == null) {
            return;
        }
        Context context = sFArtifact.getContext();
        ISFCommunicationListener communicationListener = sFArtifact.getCommunicationListener();
        if (communicationListener != null) {
            HashMap<String, Object> map = new HashMap<>();
            map.put("event_action", flowName);
            map.put("vertical_name", "/");
            map.put(GAUtil.EVENT, "custom_event");
            map.put(GAUtil.CUSTOMER_ID, p497q7.LNd998w.gOqrBax(context));
            map.put("event_label", itemId);
            map.put("event_label2", isFound ? "YES" : "NO");
            map.put(GAUtil.STOREFRONT_ID, pageId);
            map.put("event_label3", publisherName);
            map.put("event_value", publisherTag);
            Unit unit = Unit.INSTANCE;
            communicationListener.sendCustomEventWithMap("custom_event", map, context);
        }
    }

    public final void setPageId(String pageId) {
        this.pageId = pageId;
    }

    public final void stopSubscribe() {
        LogUtils.d(this.TAG, "stop Subscribe");
        IDClkQ0 iDClkQ0 = this.job;
        if (iDClkQ0 != null) {
            if (iDClkQ0 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("job");
                iDClkQ0 = null;
            }
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
    }

    public final void subscribe() {
        LogUtils.d(this.TAG, "beginSubscribe");
        this.job = EventFLuxHelper.subscribe(this.subscriber, this.subEventTypes, new AnonymousClass1());
    }
}
