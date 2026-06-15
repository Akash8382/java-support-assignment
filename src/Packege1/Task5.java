package Packege1;

public class Task5 {
/*
 

public class DocumentValidator {

    private static final Logger logger =
            LoggerFactory.getLogger(DocumentValidator.class);

    public ValidationResult validate(Document doc) {

        try {

            if (doc == null) {

               
                logger.warn("Validation failed: Document is null");

                return null;
            }

            String content = doc.extractContent();

            if (content == null || content.isEmpty()) {

               
                logger.warn("Validation failed: Empty content");

                return null;
            }

            return runValidationRules(content);

        } catch (Exception e) {

            // FIX: Replace printStackTrace() with proper application logging
            logger.error("Unexpected error during document validation", e);

            // FIX: Preserve existing contract and avoid swallowing exception details
            return null;
        }
    }

    public void validateBatch(List<Document> docs) {

        for (Document doc : docs) {

            try {

                ValidationResult r = validate(doc);

                // FIX: Prevent NullPointerException when validate() returns null
                if (r != null && r.isValid()) {
                    saveResult(r);
                }

            } catch (Exception e) {

  
                logger.error("Error processing document during batch validation", e);
            }
        }
    }
}
 */
}
