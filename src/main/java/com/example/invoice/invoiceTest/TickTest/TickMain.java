package com.example.invoice.invoiceTest.TickTest;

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
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.awt.*;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
public class TickMain {
    public static void main(String[] args) throws Exception {
        TickMain tickMain = new TickMain();

        User user = User.builder()
                .username("Mayk Toms ")
                .build();

        AirInfo airInfo = AirInfo.builder()
                .gate("A14")
                .terminal("2B")
                .airlineName("FR 0123")
                .seat("12 F")
                .position("FIRST")
                .build();


        /*String toStr = "2026-02-18 19:22";
        String toStr1 = "2026-02-18 20:22";
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM dd yyyy hh : mm , s");
        LocalDateTime formatterDate = LocalDateTime.parse(toStr, formatter);
        LocalDateTime formatterDate1 = LocalDateTime.parse(toStr1, formatter);*/


        Address address = Address.builder()
                .to("New York ")
                .from("Paris ")
                .toTime(LocalDateTime.now())
                .fromTime(LocalDateTime.now())
                .duration("45 minute")
                .qrUrl("https://youtu.be/lZSf4SnynJw?si=fuhbfj1BXQG7vc-M")
                .build();


        byte[] pdfBytes = tickMain.generateTicked(user, address, airInfo);
        java.nio.file.Files.write(
                java.nio.file.Paths.get("/home/martix/Desktop/ticked-result" + (int) (Math.random() * 10 + 1) + ".pdf"),
                pdfBytes
        );

        System.out.println("PDF yaratildi ✅ ticked-result.pdf");


    }

    public byte[] generateTicked(User user, Address address, AirInfo airInfo) throws Exception {
        PDDocument document = PDDocument.load(new File("/home/martix/Downloads/Telegram Desktop/invoice/src/TiketFix.pdf"));

        PDPage page = document.getPage(0);

        PDPageContentStream contentStream = new PDPageContentStream(document, page, PDPageContentStream.AppendMode.APPEND, true);
        contentStream.setFont(PDType1Font.TIMES_BOLD, 6.8F);//HELVETICA //TIMES_BOLD
        contentStream.setNonStrokingColor(Color.black);


        ///  leftUsername
        contentStream.beginText();
        contentStream.newLineAtOffset(522, 132);
        contentStream.showText(user.getUsername());
        contentStream.setFont(PDType1Font.TIMES_BOLD , 8.8F);
        contentStream.endText();

        ///  rightUsername
        contentStream.beginText();
        contentStream.newLineAtOffset(34, 159);
        contentStream.showText(user.getUsername());
        contentStream.setFont(PDType1Font.TIMES_BOLD , 8.8F);
        contentStream.endText();

        ///  MidToTime
        contentStream.beginText();
        contentStream.newLineAtOffset(114, 122);
        contentStream.showText("Jan 25, 2026 ");
        contentStream.setFont(PDType1Font.TIMES_BOLD , 8);
        contentStream.endText();


        ///  MidToTime
        contentStream.beginText();
        contentStream.newLineAtOffset(114, 112);
        contentStream.showText("05 : 30 PM ");
        contentStream.setFont(PDType1Font.TIMES_BOLD , 8);
        contentStream.endText();



        ///MidFromTime
        contentStream.beginText();
        contentStream.newLineAtOffset(375, 114);
        contentStream.showText("Jan 25, 2026  ");
        contentStream.setFont(PDType1Font.TIMES_BOLD , 8);
        contentStream.endText();


        ///MidFromTime
        contentStream.beginText();
        contentStream.newLineAtOffset(375, 102);
        contentStream.showText("06 : 20 PM ");
        contentStream.setFont(PDType1Font.TIMES_BOLD , 8);
        contentStream.endText();



        ///  midFrom
        contentStream.beginText();
        contentStream.newLineAtOffset(141, 137);
        contentStream.showText("Nyu York ");
        contentStream.setFont(PDType1Font.TIMES_BOLD , 8.9F);
        contentStream.endText();

        ///  midTo
        contentStream.beginText();
        contentStream.newLineAtOffset(386, 128);
        contentStream.showText("Toshkent ");
        contentStream.setFont(PDType1Font.TIMES_BOLD , 8.9F);
        contentStream.endText();

        ///  midBoarding
        contentStream.beginText();
        contentStream.newLineAtOffset(269, 50);
        contentStream.showText("05 : 30 PM ");
        contentStream.setFont(PDType1Font.TIMES_BOLD , 8.9F);
        contentStream.endText();


        ///  leftGate
        contentStream.beginText();
        contentStream.newLineAtOffset(547, 59);
        contentStream.showText(airInfo.getGate());
        contentStream.endText();

        ///  flyBoots
        contentStream.beginText();
        contentStream.newLineAtOffset(576, 59);
        contentStream.showText("FR 0123");
        contentStream.endText();

        ///  TimeBoots
        contentStream.beginText();
        contentStream.newLineAtOffset(486, 59);
        contentStream.showText("05 : 30 PM ");
        contentStream.endText();

        ///  FromBoots
        contentStream.beginText();
        contentStream.newLineAtOffset(484, 19);
        contentStream.showText("Nyu York  ");
        contentStream.endText();

        ///  TOBoots
        contentStream.beginText();
        contentStream.newLineAtOffset(552, 19);
        contentStream.showText("Toshkent");
        contentStream.endText();


        ///  leftTera
        contentStream.beginText();
        contentStream.newLineAtOffset(521, 120);
        contentStream.showText(airInfo.getTerminal());
        contentStream.endText();

        ///  nameAIr
        contentStream.beginText();
        contentStream.newLineAtOffset(400, 169);
        contentStream.showText(airInfo.getAirlineName());
        contentStream.setFont(PDType1Font.TIMES_BOLD , 8);
        contentStream.endText();

        ///  midDate
        contentStream.beginText();
        contentStream.newLineAtOffset(164, 169);
        contentStream.showText("Jan 25, 2026 ");
        contentStream.setFont(PDType1Font.TIMES_BOLD , 8);
        contentStream.endText();

        ///  MidSeat
        contentStream.beginText();
        contentStream.newLineAtOffset(280, 169);
        contentStream.showText(airInfo.getSeat());
        contentStream.setFont(PDType1Font.TIMES_BOLD , 8);
        contentStream.endText();


        ///  midPosition
        contentStream.beginText();
        contentStream.newLineAtOffset(405, 27);
        contentStream.showText(airInfo.getPosition());
        contentStream.endText();

        ///  LeftTo
        contentStream.beginText();
        contentStream.newLineAtOffset(354, 411);
        contentStream.showText(address.getTo());
        contentStream.endText();

        ///  LeftFrom
        contentStream.beginText();
        contentStream.newLineAtOffset(455, 413);
        contentStream.showText(address.getFrom());
        contentStream.endText();


        ///  leftDuration
        contentStream.beginText();
        contentStream.newLineAtOffset(520, 106);
        contentStream.showText(address.getDuration());
        contentStream.endText();


        byte[] qrBytes = generateQr(address.getQrUrl());

        PDImageXObject qrImage = PDImageXObject.createFromByteArray(
                document, qrBytes, "qr");

       // {"page":1,"x":20,"y":11,"width":83,"height":67}
        contentStream.drawImage(qrImage, 22, 16, 64, 63);

        contentStream.close();

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        document.save(outputStream);
        document.close();
        return outputStream.toByteArray();


    }


    private byte[] generateQr(String text) throws Exception {

        int width = 125;
        int height = 130;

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
