package com.laiketui.domain.vo.goods;

import com.laiketui.domain.vo.MainVo;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * 商品批量操作请求参数
 *
 * @author AI Assistant
 * @date 2023-10-10
 */
@ApiModel(description = "商品批量操作请求参数")
public class BatchOperationVo extends MainVo {

    @ApiModelProperty(value = "操作类型: 1-修改库存, 2-修改价格, 3-修改标签, 4-混合操作", required = true)
    private Integer operationType;

    @ApiModelProperty(value = "SKU筛选条件")
    private Map<String, Object> skuFilters;

    @ApiModelProperty(value = "商品ID列表")
    private List<Integer> goodsIds;

    @ApiModelProperty(value = "SKU ID列表")
    private List<Integer> skuIds;

    @ApiModelProperty(value = "新库存数量")
    private Integer newStock;

    @ApiModelProperty(value = "库存修改数量(增量)")
    private Integer stockChange;

    @ApiModelProperty(value = "新价格")
    private BigDecimal newPrice;

    @ApiModelProperty(value = "新标签列表")
    private List<String> newTags;

    @ApiModelProperty(value = "是否允许超卖", example = "false")
    private Boolean allowOverSell;

    // getter和setter方法
    public Integer getOperationType() {
        return operationType;
    }

    public void setOperationType(Integer operationType) {
        this.operationType = operationType;
    }

    public Map<String, Object> getSkuFilters() {
        return skuFilters;
    }

    public void setSkuFilters(Map<String, Object> skuFilters) {
        this.skuFilters = skuFilters;
    }

    public List<Integer> getGoodsIds() {
        return goodsIds;
    }

    public void setGoodsIds(List<Integer> goodsIds) {
        this.goodsIds = goodsIds;
    }

    public List<Integer> getSkuIds() {
        return skuIds;
    }

    public void setSkuIds(List<Integer> skuIds) {
        this.skuIds = skuIds;
    }

    public Integer getNewStock() {
        return newStock;
    }

    public void setNewStock(Integer newStock) {
        this.newStock = newStock;
    }

    public Integer getStockChange() {
        return stockChange;
    }

    public void setStockChange(Integer stockChange) {
        this.stockChange = stockChange;
    }

    public BigDecimal getNewPrice() {
        return newPrice;
    }

    public void setNewPrice(BigDecimal newPrice) {
        this.newPrice = newPrice;
    }

    public List<String> getNewTags() {
        return newTags;
    }

    public void setNewTags(List<String> newTags) {
        this.newTags = newTags;
    }

    public Boolean getAllowOverSell() {
        return allowOverSell;
    }

    public void setAllowOverSell(Boolean allowOverSell) {
        this.allowOverSell = allowOverSell;
    }
}