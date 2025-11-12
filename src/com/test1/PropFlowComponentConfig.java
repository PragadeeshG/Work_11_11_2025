package com.test1;

public class PropFlowComponentConfig {
	private long componentId;
	private long flowId;
	private String componentType;
	private String label;
	private String placeholder;
	private String defaultValue;
	private boolean isRequired;
	private long orderIndex;
	private String configJson;

	public PropFlowComponentConfig() {

	}

	public PropFlowComponentConfig(long componentId, long flowId, String componentType, String label,
			String placeholder, String defaultValue, boolean isRequired, long orderIndex, String configJson) {
		super();
		this.componentId = componentId;
		this.flowId = flowId;
		this.componentType = componentType;
		this.label = label;
		this.placeholder = placeholder;
		this.defaultValue = defaultValue;
		this.isRequired = isRequired;
		this.orderIndex = orderIndex;
		this.configJson = configJson;
	}

	public long getComponentId() {
		return componentId;
	}

	public void setComponentId(long componentId) {
		this.componentId = componentId;
	}

	public long getFlowId() {
		return flowId;
	}

	public void setFlowId(long flowId) {
		this.flowId = flowId;
	}

	public String getComponentType() {
		return componentType;
	}

	public void setComponentType(String componentType) {
		this.componentType = componentType;
	}

	public String getLabel() {
		return label;
	}

	public void setLabel(String label) {
		this.label = label;
	}

	public String getPlaceholder() {
		return placeholder;
	}

	public void setPlaceholder(String placeholder) {
		this.placeholder = placeholder;
	}

	public String getDefaultValue() {
		return defaultValue;
	}

	public void setDefaultValue(String defaultValue) {
		this.defaultValue = defaultValue;
	}

	public boolean isRequired() {
		return isRequired;
	}

	public void setRequired(boolean isRequired) {
		this.isRequired = isRequired;
	}

	public long getOrderIndex() {
		return orderIndex;
	}

	public void setOrderIndex(long orderIndex) {
		this.orderIndex = orderIndex;
	}

	public String getConfigJson() {
		return configJson;
	}

	public void setConfigJson(String configJson) {
		this.configJson = configJson;
	}

}
