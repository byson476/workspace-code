import type { Metadata } from "next";
import "@/styles/styles.css";
import "@/styles/guest.css";
import Footer from "@/components/footer";
import Header from "@/components/header";
import Navigation from "@/components/navigation";

export const metadata = {
  title: {
    default: "방명록 관리",
    template: "%s | 방명록 관리",
  },
  description: "방명록 관리 웹 애플리케이션",
};
export const viewport = {
  width: "device-width",
  initialScale: 1.0,
};

export default function RootLayout({
  children
}) {
  return (
    <html lang="ko">
      <body style={{ backgroundColor: "#FFFFFF", color: "#000000", margin: 0 }}>
        <div id="container">
            <Header />
            <Navigation />
          <div id="wrapper">
            <div id="content">
              {children}
            </div>
          </div>
           <Footer />
          </div>
      </body>
    </html>
  );
}
