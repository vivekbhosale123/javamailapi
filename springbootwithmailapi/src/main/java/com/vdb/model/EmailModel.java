package com.vdb.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmailModel {

    private String toEmail;

    private String ccEmail;

    private String emailSub;

    private String emailBody;

    private String emailAttachment;

}
