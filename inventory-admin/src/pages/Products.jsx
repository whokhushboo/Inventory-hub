import React, { useEffect, useState } from "react";
import { Table, Input, Button, Dropdown, Modal, Form, Select } from "antd";
import { MoreOutlined, ExclamationCircleFilled } from "@ant-design/icons";
import api from "../services/api";
import { Typography } from "antd";


export default function Products() {
  // ================= STATES =================
  const [data, setData] = useState([]);

  const [searchText, setSearchText] = useState("");
  const [selectedProduct, setSelectedProduct] = useState(null);
  const [viewOpen, setViewOpen] = useState(false);
  const [editOpen, setEditOpen] = useState(false);
  const [form] = Form.useForm();

  useEffect( () => {
  loadProducts()
  }, []);

  const loadProducts =  async()=>{
      try {
      const res = await api.get("/products");
      setData(res.data);
    } catch (err) {
      console.log(err);
    }
  }
  // ================= SEARCH ================
//   const filteredData = data.filter((item) =>
//     item.name.toLowerCase().includes(searchText.toLowerCase()),
//   );

  // ================= ACTION HANDLER =================
  const handleAction = (key, record) => {
    if (key === "view") {
      setSelectedProduct(record);
      setViewOpen(true);
    }

    if (key === "edit") {
      Modal.confirm({
        title: "Are you sure you want to update?",
        icon: <ExclamationCircleFilled style={{ color: "red" }} />,
        okType: "danger",
        onOk() {
          setSelectedProduct(record);
          setEditOpen(true);
          form.setFieldsValue(record);
        },
      });
    }

    if (key === "delete") {
      Modal.confirm({
        title: "Are you sure you want to delete?",
        icon: <ExclamationCircleFilled style={{ color: "red" }} />,
        okType: "danger",
        onOk() {
          setData(data.filter((p) => p.id !== record.id));
        },
      });
    }
  };

  // ================= UPDATE =================
  const updateProduct = (values) => {
    const updated = data.map((p) =>
      p.id === selectedProduct.id ? { ...p, ...values } : p,
    );
    setData(updated);
    setEditOpen(false);
  };

  // ================= TABLE COLUMNS =================
  const columns = [
    {
      title: "ID",
      dataIndex: "productId",
    },
    {
      title: "Product Name",
      dataIndex: "productName",
      sorter: (a, b) => a.name.localeCompare(b.name), // alphabetical
    },
    
    {
      title: "Price (₹)",
      dataIndex: "price",
    },
    {
      title: "Stock",
      dataIndex: "quantity",
    },
    {
      title: "Status",
      dataIndex: "status",
    },
    {
      title: "Actions",
      render: (_, record) => (
        <Dropdown
          trigger={["hover"]}
          menu={{
            items: [
              { key: "view", label: "View" },
              { key: "edit", label: "Edit" },
              { key: "delete", label: "Delete" },
            ],
            onClick: ({ key }) => handleAction(key, record),
          }}
        >
          <Button icon={<MoreOutlined />} />
        </Dropdown>
      ),
    },
  ];

  // ================= UI =================
  return (
    <div>
      <Typography.Title level={1} style={{ margin: "32px 0px", color: "#0e2c53" }}>
        Products
      </Typography.Title>

      {/* SEARCH */}
      <Input
        placeholder="Search product by name..."
        style={{ width: 300, marginBottom: 20 }}
        value={searchText}
        onChange={(e) => setSearchText(e.target.value)}
      />

      <Table columns={columns} dataSource={data} rowKey="id" />

      {/* VIEW */}
      <Modal
        open={viewOpen}
        title="Product Details"
        footer={null}
        onCancel={() => setViewOpen(false)}
      >
        {selectedProduct && (
          <>
            <p>
              <b>ID:</b> {selectedProduct.id}
            </p>
            <p>
              <b>Name:</b> {selectedProduct.name}
            </p>
            <p>
              <b>Category:</b> {selectedProduct.category}
            </p>
            <p>
              <b>Price:</b> ₹{selectedProduct.price}
            </p>
            <p>
              <b>Stock:</b> {selectedProduct.stock}
            </p>
            <p>
              <b>Status:</b> {selectedProduct.status}
            </p>
          </>
        )}
      </Modal>

      {/* EDIT */}
      <Modal
        open={editOpen}
        title="Edit Product"
        onCancel={() => setEditOpen(false)}
        onOk={() => form.submit()}
      >
        <Form form={form} layout="vertical" onFinish={updateProduct}>
          <Form.Item
            name="name"
            label="Product Name"
            rules={[{ required: true }]}
          >
            <Input />
          </Form.Item>

          <Form.Item name="category" label="Category">
            <Input />
          </Form.Item>

          <Form.Item name="price" label="Price">
            <Input />
          </Form.Item>

          <Form.Item name="stock" label="Stock">
            <Input />
          </Form.Item>

          <Form.Item name="status" label="Status">
            <Select>
              <Select.Option value="Available">Available</Select.Option>
              <Select.Option value="Out Of Stock">Out Of Stock</Select.Option>
            </Select>
          </Form.Item>
        </Form>
      </Modal>
    </div>
  );
}
