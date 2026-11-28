package com.paytm.sprint.sdk.sdui.actions;

import com.paytm.sprint.sdk.sdui.engine.BindsValue;
import com.paytm.sprint.sdk.sdui.engine.DataProviderConfigKt;
import com.paytm.sprint.sdk.template.BundleInstances;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0000\u001a\u0018\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0002\u001a\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0004H\u0002¨\u0006\t"}, d2 = {"resolveActionParams", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "action", "bindValue", "Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", "resolveActionParamsIn", "resolveConditionWithItems", "", "condition", "sprint-sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ActionParamResolverKt {

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DelegateScope.values().length];
            try {
                iArr[DelegateScope.Global.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DelegateScope.Local.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final Action resolveActionParams(Action action, BindsValue bindValue) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(bindValue, "bindValue");
        if (action.getFromCaller()) {
            bindValue = BundleInstances.INSTANCE.callerView(bindValue);
        }
        Action actionResolveActionParamsIn = resolveActionParamsIn(action, bindValue);
        actionResolveActionParamsIn.setFromCaller(action.getFromCaller());
        return actionResolveActionParamsIn;
    }

    private static final Action resolveActionParamsIn(Action action, BindsValue bindsValue) {
        String str;
        if (action instanceof Action.OpenSprintUI) {
            Action.OpenSprintUI openSprintUI = (Action.OpenSprintUI) action;
            String strResolveString = bindsValue.resolveString(openSprintUI.getLayout().getLayoutUrl());
            String layoutUrlTag = openSprintUI.getLayout().getLayoutUrlTag();
            String strResolveString2 = layoutUrlTag != null ? bindsValue.resolveString(layoutUrlTag) : null;
            String layoutType = openSprintUI.getLayout().getLayoutType();
            String strResolveString3 = layoutType != null ? bindsValue.resolveString(layoutType) : null;
            String layoutCacheTag = openSprintUI.getLayout().getLayoutCacheTag();
            LayoutConfig layoutConfig = new LayoutConfig(strResolveString, strResolveString2, strResolveString3, layoutCacheTag != null ? bindsValue.resolveString(layoutCacheTag) : null, openSprintUI.getLayout().getMetaCommands());
            String strResolveString4 = bindsValue.resolveString(openSprintUI.getData().getDataUrl());
            String dataUrlTag = openSprintUI.getData().getDataUrlTag();
            String strResolveString5 = dataUrlTag != null ? bindsValue.resolveString(dataUrlTag) : null;
            String dataType = openSprintUI.getData().getDataType();
            String strResolveString6 = dataType != null ? bindsValue.resolveString(dataType) : null;
            String dataCacheTag = openSprintUI.getData().getDataCacheTag();
            DataConfig dataConfig = new DataConfig(strResolveString4, strResolveString5, strResolveString6, dataCacheTag != null ? bindsValue.resolveString(dataCacheTag) : null, openSprintUI.getData().getMetaCommands(), null, 32, null);
            String title = openSprintUI.getTitle();
            String strResolveString7 = title != null ? bindsValue.resolveString(title) : null;
            Map<String, String> params = openSprintUI.getParams();
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(params.size()));
            Iterator<T> it2 = params.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                linkedHashMap.put(entry.getKey(), bindsValue.resolveString((String) entry.getValue()));
            }
            String condition = openSprintUI.getCondition();
            String strResolveString8 = condition != null ? bindsValue.resolveString(condition) : null;
            List<Action> onSuccess = openSprintUI.getOnSuccess();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(onSuccess, 10));
            Iterator<T> it3 = onSuccess.iterator();
            while (it3.hasNext()) {
                arrayList.add(resolveActionParams((Action) it3.next(), bindsValue));
            }
            List<Action> onFailure = openSprintUI.getOnFailure();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(onFailure, 10));
            Iterator<T> it4 = onFailure.iterator();
            while (it4.hasNext()) {
                arrayList2.add(resolveActionParams((Action) it4.next(), bindsValue));
            }
            return openSprintUI.copy(layoutConfig, dataConfig, strResolveString7, linkedHashMap, strResolveString8, arrayList, arrayList2);
        }
        if (action instanceof Action.ShowToast) {
            Action.ShowToast showToast = (Action.ShowToast) action;
            return Action.ShowToast.copy$default(showToast, bindsValue.resolveString(showToast.getMessage()), null, null, 6, null);
        }
        if (action instanceof Action.Emit) {
            Action.Emit emit = (Action.Emit) action;
            String strResolveString9 = bindsValue.resolveString(emit.getEvent());
            Map<String, String> payload = emit.getPayload();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(payload.size()));
            Iterator<T> it5 = payload.entrySet().iterator();
            while (it5.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it5.next();
                linkedHashMap2.put(entry2.getKey(), bindsValue.resolveString((String) entry2.getValue()));
            }
            String condition2 = emit.getCondition();
            return emit.copy(strResolveString9, linkedHashMap2, condition2 != null ? bindsValue.resolveString(condition2) : null);
        }
        if (action instanceof Action.SetState) {
            Action.SetState setState = (Action.SetState) action;
            return Action.SetState.copy$default(setState, bindsValue.resolveString(setState.getKey()), bindsValue.resolveString(setState.getValue()), null, 4, null);
        }
        if (action instanceof Action.RequestFocus) {
            Action.RequestFocus requestFocus = (Action.RequestFocus) action;
            String strResolveString10 = bindsValue.resolveString(requestFocus.getComponentId());
            String condition3 = requestFocus.getCondition();
            return requestFocus.copy(strResolveString10, condition3 != null ? bindsValue.resolveString(condition3) : null);
        }
        if (action instanceof Action.Log) {
            Action.Log log = (Action.Log) action;
            return Action.Log.copy$default(log, bindsValue.resolveString(log.getMessage()), null, null, 6, null);
        }
        if (action instanceof Action.CopyToClipboard) {
            Action.CopyToClipboard copyToClipboard = (Action.CopyToClipboard) action;
            return Action.CopyToClipboard.copy$default(copyToClipboard, bindsValue.resolveString(copyToClipboard.getValue()), false, bindsValue.resolveString(copyToClipboard.getToastMessage()), null, 10, null);
        }
        if (action instanceof Action.ShowDialog) {
            Action.ShowDialog showDialog = (Action.ShowDialog) action;
            return Action.ShowDialog.copy$default(showDialog, bindsValue.resolveString(showDialog.getTitle()), bindsValue.resolveString(showDialog.getMessage()), null, null, null, null, null, 124, null);
        }
        if (action instanceof Action.HttpRequest) {
            Action.HttpRequest httpRequest = (Action.HttpRequest) action;
            String strResolveString11 = bindsValue.resolveString(httpRequest.getUrl());
            String body = httpRequest.getBody();
            String strResolveString12 = body != null ? bindsValue.resolveString(body) : null;
            Map<String, String> headers = httpRequest.getHeaders();
            LinkedHashMap linkedHashMap3 = new LinkedHashMap(MapsKt.mapCapacity(headers.size()));
            Iterator<T> it6 = headers.entrySet().iterator();
            while (it6.hasNext()) {
                Map.Entry entry3 = (Map.Entry) it6.next();
                linkedHashMap3.put(entry3.getKey(), bindsValue.resolveString((String) entry3.getValue()));
            }
            return Action.HttpRequest.copy$default(httpRequest, strResolveString11, null, linkedHashMap3, strResolveString12, null, null, null, 114, null);
        }
        if (action instanceof Action.Deeplink) {
            Action.Deeplink deeplink = (Action.Deeplink) action;
            return Action.Deeplink.copy$default(deeplink, bindsValue.resolveString(deeplink.getUrl()), null, 2, null);
        }
        if (action instanceof Action.OpenSprintDeeplink) {
            Action.OpenSprintDeeplink openSprintDeeplink = (Action.OpenSprintDeeplink) action;
            return Action.OpenSprintDeeplink.copy$default(openSprintDeeplink, bindsValue.resolveString(openSprintDeeplink.getDeeplinkUrl()), null, null, null, 14, null);
        }
        if (action instanceof Action.Sequence) {
            Action.Sequence sequence = (Action.Sequence) action;
            List<Action> actions = sequence.getActions();
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(actions, 10));
            Iterator<T> it7 = actions.iterator();
            while (it7.hasNext()) {
                arrayList3.add(resolveActionParams((Action) it7.next(), bindsValue));
            }
            return Action.Sequence.copy$default(sequence, arrayList3, null, 2, null);
        }
        if (action instanceof Action.Parallel) {
            Action.Parallel parallel = (Action.Parallel) action;
            List<Action> actions2 = parallel.getActions();
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(actions2, 10));
            Iterator<T> it8 = actions2.iterator();
            while (it8.hasNext()) {
                arrayList4.add(resolveActionParams((Action) it8.next(), bindsValue));
            }
            return Action.Parallel.copy$default(parallel, arrayList4, null, 2, null);
        }
        if (action instanceof Action.Condition) {
            Action.Condition condition4 = (Action.Condition) action;
            String strResolveConditionWithItems = resolveConditionWithItems(condition4.getCondition(), bindsValue);
            List<Action> thenActions = condition4.getThenActions();
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(thenActions, 10));
            Iterator<T> it9 = thenActions.iterator();
            while (it9.hasNext()) {
                arrayList5.add(resolveActionParams((Action) it9.next(), bindsValue));
            }
            List<Action> elseActions = condition4.getElseActions();
            ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(elseActions, 10));
            Iterator<T> it10 = elseActions.iterator();
            while (it10.hasNext()) {
                arrayList6.add(resolveActionParams((Action) it10.next(), bindsValue));
            }
            return condition4.copy(strResolveConditionWithItems, arrayList5, arrayList6);
        }
        if (action instanceof Action.Switch) {
            Action.Switch r10 = (Action.Switch) action;
            Map<String, List<Action>> cases = r10.getCases();
            LinkedHashMap linkedHashMap4 = new LinkedHashMap(MapsKt.mapCapacity(cases.size()));
            Iterator<T> it11 = cases.entrySet().iterator();
            while (it11.hasNext()) {
                Map.Entry entry4 = (Map.Entry) it11.next();
                Object key = entry4.getKey();
                List list = (List) entry4.getValue();
                ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator it12 = list.iterator();
                while (it12.hasNext()) {
                    arrayList7.add(resolveActionParams((Action) it12.next(), bindsValue));
                }
                linkedHashMap4.put(key, arrayList7);
            }
            List<Action> defaultActions = r10.getDefaultActions();
            ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(defaultActions, 10));
            Iterator<T> it13 = defaultActions.iterator();
            while (it13.hasNext()) {
                arrayList8.add(resolveActionParams((Action) it13.next(), bindsValue));
            }
            return Action.Switch.copy$default(r10, null, linkedHashMap4, arrayList8, null, 9, null);
        }
        if (!(action instanceof Action.CustomSprintAction)) {
            return action;
        }
        Action.CustomSprintAction customSprintAction = (Action.CustomSprintAction) action;
        int i10 = WhenMappings.$EnumSwitchMapping$0[customSprintAction.getDelegateScope().ordinal()];
        if (i10 == 1) {
            str = DataProviderConfigKt.DATASOURCE_TYPE_GLOBAL;
        } else {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            str = DataProviderConfigKt.DATASOURCE_TYPE_LOCAL;
        }
        String strResolveString13 = bindsValue.resolveString(customSprintAction.getDelegate());
        String strResolveString14 = bindsValue.resolveString(customSprintAction.getMethod());
        Map<String, String> args = customSprintAction.getArgs();
        LinkedHashMap linkedHashMap5 = new LinkedHashMap(MapsKt.mapCapacity(args.size()));
        Iterator<T> it14 = args.entrySet().iterator();
        while (it14.hasNext()) {
            Map.Entry entry5 = (Map.Entry) it14.next();
            linkedHashMap5.put(entry5.getKey(), bindsValue.resolveString((String) entry5.getValue()));
        }
        String storeResultIn = customSprintAction.getStoreResultIn();
        String strResolveString15 = storeResultIn != null ? bindsValue.resolveString(storeResultIn) : null;
        String condition5 = customSprintAction.getCondition();
        String strResolveString16 = condition5 != null ? bindsValue.resolveString(condition5) : null;
        List<Action> onSuccess2 = customSprintAction.getOnSuccess();
        ArrayList arrayList9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(onSuccess2, 10));
        Iterator<T> it15 = onSuccess2.iterator();
        while (it15.hasNext()) {
            arrayList9.add(resolveActionParams((Action) it15.next(), bindsValue));
        }
        List<Action> onFailure2 = customSprintAction.getOnFailure();
        ArrayList arrayList10 = new ArrayList(CollectionsKt.collectionSizeOrDefault(onFailure2, 10));
        Iterator<T> it16 = onFailure2.iterator();
        while (it16.hasNext()) {
            arrayList10.add(resolveActionParams((Action) it16.next(), bindsValue));
        }
        return customSprintAction.copy(strResolveString13, strResolveString14, linkedHashMap5, strResolveString15, strResolveString16, arrayList9, arrayList10, ActionParser.INSTANCE.parseDelegateScope(bindsValue.resolveString(str)));
    }

    private static final String resolveConditionWithItems(String str, final BindsValue bindsValue) {
        return new Regex("\\{\\{item\\.([^}]+)\\}\\}").replace(str, new Function1() { // from class: com.paytm.sprint.sdk.sdui.actions.HicDZW
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ActionParamResolverKt.resolveConditionWithItems$lambda$29(bindsValue, (MatchResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence resolveConditionWithItems$lambda$29(BindsValue bindsValue, MatchResult matchResult) {
        Intrinsics.checkNotNullParameter(matchResult, "matchResult");
        String string = StringsKt.trim((CharSequence) matchResult.getGroupValues().get(1)).toString();
        MatchResult matchResultFind$default = Regex.find$default(new Regex("^(\\w+)\\s*(==|!=|>=|<=|>|<)\\s*(.+)$"), string, 0, 2, null);
        String str = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
        if (matchResultFind$default == null) {
            String string2 = StringsKt.trim((CharSequence) bindsValue.resolveString("{item." + string + "}")).toString();
            if (string2.length() == 0) {
                return p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            }
            if (StringsKt.contains$default((CharSequence) string2, (CharSequence) "{", false, 2, (Object) null) && StringsKt.contains$default((CharSequence) string2, (CharSequence) "}", false, 2, (Object) null)) {
                return p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            }
            return "'" + string2 + "'";
        }
        MatchResult.Destructured destructured = matchResultFind$default.getDestructured();
        String str2 = destructured.getMatch().getGroupValues().get(1);
        String str3 = destructured.getMatch().getGroupValues().get(2);
        String str4 = destructured.getMatch().getGroupValues().get(3);
        String string3 = StringsKt.trim((CharSequence) bindsValue.resolveString("{item." + str2 + "}")).toString();
        if (string3.length() != 0 && (!StringsKt.contains$default((CharSequence) string3, (CharSequence) "{", false, 2, (Object) null) || !StringsKt.contains$default((CharSequence) string3, (CharSequence) "}", false, 2, (Object) null))) {
            str = "'" + string3 + "'";
        }
        return str + " " + str3 + " " + str4;
    }
}
