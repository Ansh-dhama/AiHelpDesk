package com.example.AiHelpDesk.Service;

import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.document.Document;
import org.springframework.ai.model.transformer.SummaryMetadataEnricher;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.ai.reader.pdf.config.PdfDocumentReaderConfig;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LoadDataImpl implements LoadData {


private VectorStore vectorStore;

  LoadDataImpl(VectorStore vectorStore) {
      this.vectorStore = vectorStore;
  }

    @Override
    public void loadData(Resource resource) {
        var documents = pdfLoad(resource);
        var splitdoc = documentsSplit(documents);
        vectorStore.add(splitdoc);


    }

    private List<Document> pdfLoad(Resource resource) {
        var result = new PagePdfDocumentReader(resource, PdfDocumentReaderConfig.builder().withPagesPerDocument(1).build());
       return  result.get();
    }
    private List<Document> documentsSplit(List<Document> documents) {
        var splitter =  TokenTextSplitter.builder().build();
        var result = splitter.split(documents);
        return result;
    }
}
