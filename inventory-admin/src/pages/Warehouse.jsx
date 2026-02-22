import React, { useState, useEffect } from "react";
import {
  Table,
  Dropdown,
  Button,
  Modal,
  Form,
  Input,
  Alert,
  Descriptions,
  Select,
  Menu,
  Flex,
  notification,
  Card,
} from "antd";
import { MoreOutlined } from "@ant-design/icons";
import api from "../services/api";
import { Typography } from "antd";
import { DownOutlined } from "@ant-design/icons";
import { useNavigate } from "react-router-dom";

const { Option } = Select;

const Warehouse = () => {
  const [data, setData] = useState([]);
  const [filterData, setFilterData] = useState([]);
  const [categories, setCategories] = useState([]); // all categories from API
  const [selectedWarehouse, setSelectedWarehouse] = useState(null);
  const [showConfirmEdit, setShowConfirmEdit] = useState(false);
  const [showConfirmDelete, setShowConfirmDelete] = useState(false);
  const [isEditModalOpen, setIsEditModalOpen] = useState(false);
  const [isViewModalOpen, setIsViewModalOpen] = useState(false);
  const [form] = Form.useForm();
  const [searchText, setSearchText] = useState("");
  const [addModalOpen, setAddModalOpen] = useState(false);
  const navigate = useNavigate();

  const [notificationApi, contextHolder] = notification.useNotification();
  const openNotificationWithIcon = (type, title) => {
    notificationApi[type]({
      title: title,
      description: "",
    });
  };

  useEffect(() => {
    loadWarehouses();
    openNotificationWithIcon("success", "Successfully updated the warehouse");
  }, []);

  // load warehouses
  const loadWarehouses = async () => {
    try {
      const res = await api.get("/warehouses");
      setData(res.data);
      setFilterData(res.data);
    } catch (err) {
      console.log(err);
    }
  };

  // ================== ACTIONS ==================
  const handleEditClick = (record) => {
    setSelectedWarehouse(record);
    setShowConfirmEdit(true);
    form.setFieldsValue(record);
  };

  const handleUpdate = async (values) => {
    try {
      await api.put(`/warehouses/${selectedWarehouse?.warehouseId}`, {
        ...selectedWarehouse,
        ...values,
        noOfProducts: Number(values.noOfProducts) ?? 0,
        noOfCategories: Number(values.noOfCategories) ?? 0,
      });
      openNotificationWithIcon("success", "Successfully updated the warehouse");
      setIsEditModalOpen(false);
      loadWarehouses();
    } catch (err) {
      console.log(err, "error");
      openNotificationWithIcon("error", err?.message);
    }
  };

  const handleAdd = async (values) => {
    try {
      await api.post(`/warehouses`, [
        {
          ...values,
        },
      ]);
      openNotificationWithIcon("success", "Successfully updated the warehouse");
      setAddModalOpen(false);
      loadWarehouses();
    } catch (err) {
      console.log(err, "error");
      openNotificationWithIcon("error", err?.message);
    }
  };

  const handleView = (record) => {
    setSelectedWarehouse(record);
    setIsViewModalOpen(true);
  };

  const handleDeleteClick = (record) => {
    setSelectedWarehouse(record);
    setShowConfirmDelete(true);
  };

  const handleConfirmDelete = async () => {
    try {
      await api.delete(`/warehouses/${selectedWarehouse?.warehouseId}`, {});
      openNotificationWithIcon("success", "Successfully updated the warehouse");
      setShowConfirmDelete(false);
    } catch (err) {
      console.log(err, "error");
      openNotificationWithIcon("error", err?.message);
    }
  };

  console.log(data, "data");

  const onSearchChange = (event) => {
    const value = event.target.value.toLowerCase();

    const filteredData = data?.filter(
      (item) =>
        item?.warehouseName?.toLowerCase()?.includes(value) ||
        item?.categories?.some(
          (cat) => cat?.categoryName?.toLowerCase()?.includes(value), //khdse add ki
        ),
    );

    setFilterData(filteredData);
  };

  const columns = [
    { title: "ID", dataIndex: "warehouseId" },
    {
      title: "Warehouse Name",
      dataIndex: "warehouseName",
      sorter: (a, b) => a.warehouseName.localeCompare(b.warehouseName),
    },
    {
      title: "Location",
      dataIndex: "location",
      sorter: (a, b) => a.warehouseName.localeCompare(b.warehouseName),
    },
    { title: "No of Categories", dataIndex: "noOfCategories" },
    { title: "No of Products", dataIndex: "noOfProducts" },
    { title: "Phone Number", dataIndex: "phoneNumber" },
    {
      title: "Actions",
      render: (_, record) => {
        const items = [
          {
            key: "1",
            label: "Go to Warehouse",
            onClick: (event) => {
              navigate(
                `/categories?warehouseId=${record?.warehouseId}&warehouseName=${record.warehouseName}`,
              );
            },
          },
          {
            key: "2",
            label: "Edit",
            onClick: () => {
              setIsEditModalOpen(true);
              handleEditClick(record);
            },
          },
          {
            key: "3",
            label: "Delete",
            onClick: () => {
              handleDeleteClick(record);
            },
          },
        ];

        return (
          <Dropdown menu={{ items }}>
            <a>
              <Button icon={<MoreOutlined />} />
            </a>
          </Dropdown>
        );
      },
    },
  ];

  // ================== WAREHOUSE CATEGORIES ==================
  const warehouseCategories = (warehouse) => {
    if (!warehouse || !warehouse.categoryIds) return [];
    return categories.filter((cat) => warehouse.categoryIds.includes(cat.id));
  };

  return (
    <div>
      <Typography.Title
        level={1}
        style={{ margin: "32px 0px", color: "#0e2c53" }}
      >
        Warehouse
      </Typography.Title>
      <Flex justify="space-between">
        <Input
          placeholder="Search by warehouse name"
          onChange={(e) => onSearchChange(e)}
          style={{ marginBottom: 20, width: 300, padding: 8 }}
        />
        <Button
          type="primary"
          size="large"
          onClick={() => setAddModalOpen(true)}
        >
          + Add Warehouse
        </Button>
      </Flex>

      <Table columns={columns} dataSource={filterData} rowKey="id" />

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
            message="Are you sure you want to delete this warehouse?"
            type="error"
            showIcon
          />
        </Card>
      </Modal>

      <Modal
        title="Add Warehouse"
        open={addModalOpen}
        onCancel={() => setAddModalOpen(false)}
        onOk={() => form.submit()}
      >
        <Modal //**** */
          title="Add Category"
          open={addModalOpen}
          onCancel={() => setAddModalOpen(false)}
          onOk={() => form.submit()}
        ></Modal>
        <Form form={form} layout="vertical" onFinish={handleAdd}>
          <Form.Item
            name="warehouseName"
            label="Warehouse Name"
            rules={[{ required: true }]}
          >
            <Input />
          </Form.Item>
          <Form.Item
            name="location"
            label="Location"
            rules={[{ required: true }]}
          >
            <Input />
          </Form.Item>
          <Form.Item name="noOfProducts" label="No Of Products">
            <Input />
          </Form.Item>
          <Form.Item name="phoneNumber" label="Phone Number">
            <Input />
          </Form.Item>
        </Form>
      </Modal>

      {/* ================= EDIT FORM ================= */}
      <Modal
        title="Edit Warehouse"
        open={isEditModalOpen}
        onCancel={() => setIsEditModalOpen(false)}
        onOk={() => form.submit()}
      >
        <Form form={form} layout="vertical" onFinish={handleUpdate}>
          <Form.Item
            name="warehouseName"
            label="Warehouse Name"
            rules={[{ required: true }]}
          >
            <Input />
          </Form.Item>
          <Form.Item
            name="location"
            label="Location"
            rules={[{ required: true }]}
          >
            <Input />
          </Form.Item>

          <Form.Item name="phoneNumber" label="Phone Number">
            <Input />
          </Form.Item>
        </Form>
      </Modal>

      {/* ================= VIEW MODAL ================= */}
      <Modal
        title="Warehouse Details"
        open={isViewModalOpen}
        onCancel={() => setIsViewModalOpen(false)}
        footer={null}
      >
        {selectedWarehouse && (
          <Descriptions bordered column={1}>
            <Descriptions.Item label="ID">
              {selectedWarehouse.id}
            </Descriptions.Item>
            <Descriptions.Item label="Name">
              {selectedWarehouse.name}
            </Descriptions.Item>
            <Descriptions.Item label="Location">
              {selectedWarehouse.location}
            </Descriptions.Item>
            <Descriptions.Item label="No Of Products">
              {selectedWarehouse.products}
            </Descriptions.Item>
            <Descriptions.Item label="Phone">
              {selectedWarehouse.phone}
            </Descriptions.Item>

            <Descriptions.Item label="Categories">
              <Select
                mode="multiple"
                style={{ width: "100%" }}
                placeholder="Select categories"
                value={
                  warehouseCategories(selectedWarehouse).map((c) => c.id) || []
                }
                disabled
              >
                {warehouseCategories(selectedWarehouse).map((cat) => (
                  <Option key={cat.id} value={cat.id}>
                    {cat.categoryName}
                  </Option>
                ))}
              </Select>
            </Descriptions.Item>
          </Descriptions>
        )}
      </Modal>
    </div>
  );
};

// ================== HELPER ==================
const recordToForm = (record) => ({
  name: record.name,
  location: record.location,
  products: record.products,
  phone: record.phone,
});

export default Warehouse;
