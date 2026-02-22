import React, { useEffect, useState } from "react";
import { Layout, Menu, Flex } from "antd";
import { Outlet, useNavigate, useLocation } from "react-router-dom";

const { Header, Content, Footer } = Layout;

export default function App() {
  const navigate = useNavigate();
  const location = useLocation();
  const [selectedMenu, setSelectedMenu] = useState("warehouse");

  const onChangeMenu = (value) => {
    setSelectedMenu(value);
    navigate(`/${value}`);
  };

  useEffect(() => {
    setSelectedMenu(
      location?.pathname?.split("/")[1]?.length
        ? location?.pathname?.split("/")[1]
        : "warehouse",
    );
  }, [location.pathname]);

  return (
    <Layout>
      <Header>
        <Flex>
          <img
            src="https://web.mydtdc.in/logo.png"
            width={160}
            height={60}
            style={{ background: "white", margin: "auto 0", padding: "0" }}
          />
          <Menu
            style={{
              width: "300px",
            }}
            theme="dark"
            mode="horizontal"
            selectedKeys={selectedMenu}
            defaultSelectedKeys={[selectedMenu]}
            onClick={(e) => onChangeMenu(e.key)}
            items={[
              { key: "warehouse", label: "Warehouse" },
            ]}
          />
        </Flex>
      </Header>

      <Content style={{ padding: 30 }}>
        <Outlet />
      </Content>

      <Footer style={{ textAlign: "center" }}>InventoryHub ©2026</Footer>
    </Layout>
  );
}
