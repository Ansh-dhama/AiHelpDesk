package com.example.AiHelpDesk.Tools;

import com.example.AiHelpDesk.Service.AiService;
import com.example.AiHelpDesk.Service.LoadData;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;

public class LoadDataTool {
    private LoadData loadData;
    LoadDataTool(LoadData loadData){
        this.loadData = loadData;
    }
    @Value("classpath:company.pdf")
    private Resource data;

    @Tool(description = "use to load the data of company we you thing any data is not or user send tehat load tah data then load it")
    public void loadData(){
        loadData.loadData(data);
    }
}
