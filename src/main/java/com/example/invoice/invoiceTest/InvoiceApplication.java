package com.example.invoice.invoiceTest;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.client.j2se.MatrixToImageConfig;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
public class InvoiceApplication {

    public static void main(String[] args) throws Exception {
        SpringApplication.run(InvoiceApplication.class, args);

        InvoiceApplication app = new InvoiceApplication();

        User user = User.builder()
                .username("Olimjon")
                .phoneNumber("+998940036423")
                .price(564.00)
                .totalPrice(56423.23)
                .qty(23)
                .qrUrl("https://youtu.be/iAPn-IBbmug?si=RKsuB85JiOyVPmty")
                .time(LocalDate.now())
                .tranId(String.valueOf((int) (Math.random() * 1000 + 145)))

                .build();
        Address address = Address.builder()
                .toCity("Tashkent")
                .fromCity("Namangan")
                .build();

        byte[] pdfBytes = app.generateInvoice(user, address);
        java.nio.file.Files.write(
                java.nio.file.Paths.get("/home/martix/Desktop/invoice-result" + (int) (Math.random() * 10 + 1) + ".pdf"),
                pdfBytes
        );

        System.out.println("PDF yaratildi ✅ invoice-result.pdf");

    }

    public byte[] generateInvoice(User user, Address address) throws Exception {
        PDDocument document = PDDocument.load(new File("/home/martix/Downloads/Telegram Desktop/invoice/src/Airplane Invoice.pdf"));

        PDPage page = document.getPage(0);

        PDPageContentStream contentStream = new PDPageContentStream(document, page, PDPageContentStream.AppendMode.APPEND, true);
        contentStream.setFont(PDType1Font.HELVETICA_BOLD, 15);
        contentStream.setNonStrokingColor(0.0f, 0.0f, 165f / 255f);



        ///  username
        contentStream.beginText();
        contentStream.newLineAtOffset(186, 583);
        contentStream.showText(user.getUsername());
        contentStream.endText();

        ///  phone
        contentStream.beginText();
        contentStream.newLineAtOffset(189, 564);
        contentStream.showText(user.getPhoneNumber());
        contentStream.endText();

          ///  date
        contentStream.beginText();
        contentStream.newLineAtOffset(423, 562);
        contentStream.showText(String.valueOf(user.getTime()));
        contentStream.endText();

        ///  trans
        contentStream.beginText();
        contentStream.newLineAtOffset(438, 585);
        contentStream.showText(user.getTranId());
        contentStream.endText();



        ///  City
        contentStream.beginText();
        contentStream.newLineAtOffset(254, 512);
        contentStream.showText("From "+ address.getFromCity() + " To " + address.getToCity());
        contentStream.endText();

        ///  qty
        contentStream.beginText();
        contentStream.newLineAtOffset(284, 414);
        contentStream.showText(String.valueOf(user.getQty()));
        contentStream.endText();

        ///  price
        contentStream.beginText();
        contentStream.newLineAtOffset(354, 411);
        contentStream.showText("$" + String.valueOf(user.getPrice()));
        contentStream.endText();

        ///  total
        contentStream.beginText();
        contentStream.newLineAtOffset(455, 413);
        contentStream.showText("$" + String.valueOf(user.getTotalPrice()));
        contentStream.endText();


        byte[] qrBytes = generateQr(user.getQrUrl());

        PDImageXObject qrImage = PDImageXObject.createFromByteArray(
                document, qrBytes, "qr");

        contentStream.drawImage(qrImage, 362, 89, 156, 145);

        contentStream.close();

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        document.save(outputStream);
        document.close();
        return outputStream.toByteArray();


    }


    private byte[] generateQr(String text) throws Exception {

        int width = 134;
        int height = 133;

        QRCodeWriter qrCodeWriter = new QRCodeWriter();

        Map<EncodeHintType, Object> hints = new HashMap<>();
        hints.put(EncodeHintType.MARGIN, 1); // oq chetini kamaytiradi

        BitMatrix bitMatrix = qrCodeWriter.encode(
                text,
                BarcodeFormat.QR_CODE,
                width,
                height,
                hints
        );

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

        // QR kod rangini oʻzgartirish
        MatrixToImageWriter.writeToStream(
                bitMatrix,
                "PNG",
                outputStream,
                new MatrixToImageConfig(0xFF2B65EC, 0x00000000) // Moviy (0xFF0000FF) va oq (0xFFFFFFFF) ranglar
        );


        return outputStream.toByteArray();
    }

}
