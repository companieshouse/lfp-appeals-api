package uk.gov.companieshouse.model;

import org.junit.jupiter.api.Test;
import uk.gov.companieshouse.TestUtil;

import static org.junit.jupiter.api.Assertions.assertTrue;

class OtherReasonTest {

    @Test
    void settingNullAttachmentsReplacesExistingAttachmentsWithEmptyList() {
        OtherReason reason = TestUtil.createOtherReason();

        reason.setAttachments(null);

        assertTrue(reason.getAttachments().isEmpty());
    }
}
