import React, { useEffect, useState } from "react";
import {
  Table,
  Dropdown,
  Button,
  Modal,
  Form,
  Input,
  Flex,
  Card,
  Alert,
  Select,
} from "antd";
import { MoreOutlined, ExclamationCircleFilled } from "@ant-design/icons";
import api from "../services/api";
import { Typography } from "antd";
import { useLocation, useNavigate } from "react-router-dom";
import { TiArrowBack } from "react-icons/ti";

export default function Categories() {
  const [data, setData] = useState([]);
  const [selected, setSelected] = useState(null);
  const [viewOpen, setViewOpen] = useState(false);
  const [editOpen, setEditOpen] = useState(false);
  const [addCategory, setAddCategory] = useState(false);
  const [form] = Form.useForm();
  const [searchText, setSearchText] = useState("");
  const location = useLocation();
  const navigate = useNavigate();
  const [showConfirmDelete, setShowConfirmDelete] = useState(false);
  const [addProductForm, setAddProductForm] = useState(false);

  const queryParams = new URLSearchParams(location.search);
  const warehouseId = queryParams.get("warehouseId");
  const warehouseName = queryParams.get("warehouseName");

  useEffect(() => {
    loadCategories();
  }, []);

  const loadCategories = async () => {
    try {
      const res = await api.get("/categories", {
        params: {
          warehouseId: warehouseId,
        },
      });
      setData(res.data); // your API response array
    } catch (err) {
      console.log(err);
    }
  };

  const handleAction = (key, record) => {
    setSelected(record);
    if (key === "view") {
      setViewOpen(true);
    }
    if (key === "edit") {
      setEditOpen(true);
      form.setFieldsValue(record);
    }
    if (key === "delete") {
      setShowConfirmDelete(true);
    }
    if (key === "add") {
      setAddProductForm(true);
    }
  };

  const updateCategory = async (values) => {
    try {
      await api.put(`/categories/${selected?.categoryId}`, {
        ...values,
        warehouseId,
      });
      loadCategories();
      setEditOpen(false);
    } catch (err) {
      console.log(err);
    }
  };

  const submitAddCategory = async (values) => {
    try {
      await api.post(`/categories`, [values], {
        params: {
          warehouseName: warehouseId,
        },
      });
      loadCategories();
      setAddCategory(false);
    } catch (err) {
      console.log(err);
    }
  };

  const handleConfirmDelete = async () => {
    try {
      await api.delete(`/categories/${selected?.categoryId}`);
      setShowConfirmDelete(false);
      loadCategories();
    } catch (err) {
      console.log(err, "error");
    }
  };

  const filteredData = data
    .filter((item) => {
      return item.categoryName.toLowerCase().includes(searchText.toLowerCase());
    })
    .sort((a, b) => a.categoryName.localeCompare(b.categoryName));

  const columns = [
    { title: "ID", dataIndex: "categoryId" },
    {
      title: "Category Name",
      dataIndex: "categoryName",
      sorter: (a, b) => a.categoryName.localeCompare(b.categoryName),
    },
    { title: "Description", dataIndex: "description" },
    {
      title: "Actions",
      render: (_, record) => (
        <Dropdown
          trigger={["hover"]}
          menu={{
            items: [
              { key: "add", label: "Add Product" },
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

  const productColumns = [
    {
      title: "Product ID",
      dataIndex: "productId",
    },
    {
      title: "Product Name",
      dataIndex: "productName",
    },
    {
      title: "Quantity",
      dataIndex: "quantity",
    },
    {
      title: "Price",
      dataIndex: "price",
    },
    {
      title: "Actions",
      render: (_, record) => (
        <Dropdown
          trigger={["hover"]}
          menu={{
            items: [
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

  const addProductFormFn = async (values) => {
    try {
      await api.post(`/products/${selected?.categoryId}`, [
        {
          ...values,
          price: Number(values.price),
          quantity: Number(values.quantity),
        },
      ]);
      loadCategories();
      setAddProductForm(false);
    } catch (err) {
      console.log(err);
    }
  };
  return (
    <div>
      <Flex onClick={() => navigate(-1)} style={{ cursor: "pointer" }}>
        <TiArrowBack size={34} />
        <div style={{ margin: "auto 0" }}>Go Back</div>
      </Flex>
      <Typography.Title
        level={1}
        style={{ margin: "16px 0px 32px", color: "#0e2c53" }}
      >
        {warehouseName}
      </Typography.Title>
      <Flex justify="space-between">
        <Input
          placeholder="Search by category name"
          value={searchText}
          onChange={(e) => setSearchText(e.target.value)}
          style={{ marginBottom: 20, width: 300, padding: 8 }}
        />
        <Button
          type="primary"
          size="large"
          onClick={() => setAddCategory(true)}
        >
          + Add Category
        </Button>
      </Flex>

      <Table
        columns={columns}
        dataSource={filteredData}
        rowKey="categoryId"
        expandable={{
          expandedRowRender: (record) => (
            <Table
              columns={productColumns}
              dataSource={record.products}
              rowKey="productId"
              pagination={false}
            />
          ),
        }}
      />

      {/* VIEW */}
      <Modal
        open={viewOpen}
        title="Category Details"
        footer={null}
        onCancel={() => setViewOpen(false)}
      >
        {selected && (
          <>
            <p>ID: {selected.categoryId}</p>
            <p>Name: {selected.categoryName}</p>
            <p>Description: {selected.description}</p>
            <p>
              Warehouse:{" "}
              {selected.warehouse
                ? `${selected.warehouse.warehouseName} (${selected.warehouse.location})`
                : "-"}
            </p>
          </>
        )}
      </Modal>
      {/* Add */}
      <Modal
        open={addCategory}
        title="Add Category"
        onCancel={() => setAddCategory(false)}
        onOk={() => form.submit()}
      >
        <Form form={form} onFinish={submitAddCategory} layout="vertical">
          <Form.Item
            name="categoryName"
            label="Category Name"
            rules={[{ required: true }]}
          >
            <Input />
          </Form.Item>

          <Form.Item name="description" label="Description">
            <Input.TextArea />
          </Form.Item>
        </Form>
      </Modal>

      {/* Update */}
      <Modal
        open={editOpen}
        title="Edit Category"
        onCancel={() => setEditOpen(false)}
        onOk={() => form.submit()}
      >
        <Form form={form} onFinish={updateCategory} layout="vertical">
          <Form.Item
            name="categoryName"
            label="Category Name"
            rules={[{ required: true }]}
          >
            <Input />
          </Form.Item>

          <Form.Item name="description" label="Description">
            <Input.TextArea />
          </Form.Item>
        </Form>
      </Modal>

      {/* ================= DELETE CONFIRM ================= */}
      <Modal
        open={showConfirmDelete}
        onOk={handleConfirmDelete}
        onCancel={() => setShowConfirmDelete(false)}
        okText="Delete"
        cancelText="Cancel"
      >
        <Card p={4}>
          <Alert
            message="Are you sure you want to delete this category?"
            type="error"
            showIcon
          />
        </Card>
      </Modal>

      {/* Add product form */}
      <Modal
        open={addProductForm}
        title="Add Product"
        onCancel={() => setEditOpen(false)}
        onOk={() => form.submit()}
      >
        <Form form={form} layout="vertical" onFinish={addProductFormFn}>
          <Form.Item
            name="productName"
            label="Product Name"
            rules={[{ required: true }]}
          >
            <Input />
          </Form.Item>
          <Form.Item name="price" label="Price">
            <Input />
          </Form.Item>
          <Form.Item name="quantity" label="Stock">
            <Input />
          </Form.Item>
          <Form.Item name="productStatus" label="Status">
            <Select>
              <Select.Option value="AVAILABLE">Available</Select.Option>
              <Select.Option value="OUT_OF_STOCK">Out Of Stock</Select.Option>
            </Select>
          </Form.Item>
        </Form>
      </Modal>
    </div>
  );
}
